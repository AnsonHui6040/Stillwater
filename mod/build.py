"""Build the Fabric client from a local Minecraft installation. Python 3.10+."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import shutil
import struct
import subprocess
import tempfile
import urllib.request
from zipfile import ZipFile, ZipInfo, ZIP_DEFLATED

ROOT = Path(__file__).resolve().parent
# Maven Central coordinates and SHA-256 of the exact tools used by the release build.
TOOLS = {
    "org/eclipse/jdt/ecj/3.43.0/ecj-3.43.0.jar": "c786468c65e906498e7e36ece4e0d04c6d3dd34c9a61b34a3a5b512801911a82",
    "org/mockito/mockito-core/5.18.0/mockito-core-5.18.0.jar": "a3d4e40f7fe66016fe42c00de4e343777d74132afc85018e0f03ac6334a60f29",
    "net/bytebuddy/byte-buddy/1.17.7/byte-buddy-1.17.7.jar": "3575dcb8a98faf943d3c1595c47a16047c4fce8a83ebbb26262f1a2f67546357",
    "net/bytebuddy/byte-buddy-agent/1.17.7/byte-buddy-agent-1.17.7.jar": "a9ba887dca252ad61b7d5153294f34e6f3bdf4b2736b04373d13615a695fc0ff",
    "org/objenesis/objenesis/3.3/objenesis-3.3.jar": "02dfd0b0439a5591e35b708ed2f5474eb0948f53abf74637e959b8e4ef69bfeb",
}


def require(ok, message):
    if not ok:
        raise SystemExit(message)


def tools(test, fetch):
    result = []
    for i, (coord, digest) in enumerate(TOOLS.items()):
        if i and not test:
            break
        file = ROOT / ".tools" / Path(coord).name
        if i == 0 and os.getenv("ECJ"):
            file = Path(os.environ["ECJ"]).resolve()
        elif i and os.getenv("TEST_DEPS"):
            file = Path(os.environ["TEST_DEPS"]).resolve() / file.name
        elif fetch and not file.exists():
            file.parent.mkdir(exist_ok=True)
            with urllib.request.urlopen("https://repo.maven.apache.org/maven2/" + coord, timeout=60) as r:
                data = r.read()
            require(hashlib.sha256(data).hexdigest() == digest, f"Invalid download {coord}")
            file.write_bytes(data)
        require(file.is_file(), f"Missing {file}. Use --fetch-tools or supply the pinned tools offline.")
        require(hashlib.sha256(file.read_bytes()).hexdigest() == digest, f"Unexpected SHA-256 for {file}")
        result.append(file)
    return result


def read(path):
    return path.read_text(encoding="utf-8")


def resources(meta):
    icon = ROOT / meta["icon"]
    png = icon.read_bytes()
    w, h = struct.unpack(">II", png[16:24])
    require(png.startswith(bytes.fromhex("89504e470d0a1a0a")) and w == h >= 400, "Invalid icon")
    files = sorted((icon.parent / "lang").glob("*.json"))
    langs = {p.stem: json.loads(read(p)) for p in files}
    require(set(langs) == set("en_us zh_hk zh_tw zh_cn th_th ja_jp ko_kr es_es pt_br".split()), "Check locales")
    require(langs["zh_hk"] != langs["zh_tw"], "Keep Hong Kong and Taiwan translations distinct")
    en = langs["en_us"]
    for code, text in langs.items():
        require(text.keys() == en.keys(), f"Check keys in {code}")
        for k, v in text.items():
            require(v.strip() and v.count("%") == v.count("%s") == en[k].count("%s"), f"{code} {k}")
        require(text["stillwater.tip.skip"].startswith("\n"), f"{code} tooltip line break")
    require("Stillwater " + meta["version"] + " " in read(ROOT / "BatchPlannerScreen.java"), "Panel version mismatch")
    print(f"PASS {len(langs)} languages, {len(en)} keys each, {w}x{h} icon", flush=True)
    return [ROOT / "LICENSE", ROOT / "fabric.mod.json", ROOT / "batch-grindstone.mixins.json", icon, *files]


def build(args, work):
    meta = json.loads(read(ROOT / "fabric.mod.json"))
    data = resources(meta)
    version = meta["depends"]["minecraft"]
    install = args.minecraft.resolve()
    client = install / "versions" / version / (version + ".jar")
    libs = install / "libraries"
    loader = libs / "net/fabricmc/fabric-loader/0.20.1/fabric-loader-0.20.1.jar"
    api = args.fabric_api.resolve()
    for path in (client, loader, api):
        require(path.is_file(), f"Missing {path}")
    compiler, *deps = tools(args.test, args.fetch_tools)
    # Fabric normally mounts nested modules via Knot. ECJ needs separate classpath entries.
    cp = [client, loader, api]
    for archive in (loader, api):
        with ZipFile(archive) as src:
            for name in sorted(src.namelist()):
                if name.startswith("META-INF/jars/") and name.endswith(".jar"):
                    target = work / f"module-{len(cp)}.jar"
                    target.write_bytes(src.read(name))
                    cp.append(target)
    cp.extend(p for p in sorted(libs.rglob("*.jar")) if "fabric-loader" not in p.parts)
    java = os.environ.get("JAVA", "java")
    if os.path.isfile(java):
        java = str(Path(java).resolve())

    def compile_java(sources, dest, classpath):
        dest.mkdir()
        subprocess.run([java, "-jar", compiler, "-proc:none", "-21", "-encoding", "UTF-8",
                        "-d", dest, "-cp", os.pathsep.join(map(str, classpath)), *sorted(sources)],
                       cwd=work, check=True)

    classes = work / "classes"
    compile_java(ROOT.glob("Batch*.java"), classes, cp)
    jar = work / f"Stillwater-{meta['version']}-fabric-{version}.jar"
    # Keep the payload independent of file modification times and local launch profiles.
    with ZipFile(jar, "w") as dest:
        for base, items in [(ROOT, data), (classes, sorted((classes / "hk/anson/grind").rglob("*.class")))]:
            for file in items:
                dest.writestr(ZipInfo(file.relative_to(base).as_posix()), file.read_bytes(), ZIP_DEFLATED)
    if args.test:
        tests = work / "tests"
        test_cp = [jar, *cp, *deps]
        compile_java((ROOT / "test").glob("*.java"), tests, test_cp)
        subprocess.run([java, "-XX:ActiveProcessorCount=2", "-Xmx1G", "-ea", "-cp",
                        os.pathsep.join(map(str, [tests, *test_cp])), "hk.anson.grind.Smoke"],
                       cwd=work, check=True)
    args.out.mkdir(parents=True, exist_ok=True)
    print(shutil.copyfile(jar, args.out / jar.name))


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--minecraft", type=Path, required=True, help="Clean game root with versions/ and libraries/")
    parser.add_argument("--fabric-api", type=Path, required=True, help="Fabric API aggregate JAR for 26.4")
    parser.add_argument("--fetch-tools", action="store_true", help="Download missing pinned build tools")
    parser.add_argument("--test", action="store_true", help="Compile tests separately and run against the JAR")
    parser.add_argument("--out", type=Path, default=ROOT / "build")
    with tempfile.TemporaryDirectory() as tmp:
        build(parser.parse_args(), Path(tmp))
