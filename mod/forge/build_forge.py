from events import modern, adapt
from pathlib import Path as P
import sys, zipfile, json, re, os, subprocess, shutil

N = P(__file__).resolve().parent
M = N.parent
C = M / "versions/cache"
os.chdir(M / "versions")
sys.path.insert(0, str(M / "versions"))
from adapt import port
from fetch import get, targets as games

targets = json.loads((N / "targets.json").read_text())


def tag(v):
    return "v" + v.replace(".", "_")


def dependencies(v):
    n = targets[v]
    cache = N / "cache"
    pinned = json.loads((N / "checksums.json").read_text())

    def forge(kind):
        name = f"forge-{n}-{kind}.jar"
        return get(
            cache / name,
            "https://maven.minecraftforge.net/net/minecraftforge/forge/"
            + n
            + "/"
            + name,
            pinned[name],
        )

    with zipfile.ZipFile(forge("installer")) as archive:
        manifest = json.loads(archive.read("version.json"))
    assert manifest["inheritsFrom"] == v
    yield C / v / "named.jar"
    yield forge("universal")
    yield C / "extras.jar"
    target = games[v]
    game = json.loads(
        get(C / v / "meta.json", target["meta"], target["sha1"]).read_text()
    )
    for index in (manifest, game):
        for lib in index["libraries"]:
            data = lib["downloads"].get("artifact")
            if not data or "natives-" in data["path"] or not data.get("url"):
                continue
            path = P(data["path"])
            if path.is_absolute() or ".." in path.parts:
                raise ValueError(path)
            yield get(cache / "libraries" / path, data["url"], data["sha1"])


def gen(v, f):
    s = f.read_text()
    if f.name == "Target.java":
        return s.replace("TARGETS", ",".join(map(json.dumps, targets)))
    if f.stem in ("Stillwater", "Selector"):
        return s
    if f.stem == "ForgeEvents":
        if v.startswith("1."):
            s = s.replace("GuiGraphicsExtractor", "GuiGraphics")
        if v.startswith(("1.", "26.1")):
            s = s.replace("mc.gui.screen()", "mc.screen")
    else:
        s = port(v, f.stem, s)
        s = re.sub("import net.fabricmc.*?;\n", "", s)
        s = s.replace(" implements ClientModInitializer", "").replace(
            "@Override public void onInitializeClient()",
            "public void onInitializeClient()",
        )
        s = re.sub(
            r"Key(?:Mapping|Binding)Helper.registerKey(?:Mapping|Binding)",
            "ForgeEvents.key",
            s,
        )
        s = s.replace(
            "ClientTickEvents.END_CLIENT_TICK.register", "ForgeEvents.ticks.add"
        ).replace("ScreenEvents.AFTER_INIT.register", "ForgeEvents.init.add")
        s = re.sub(
            r"Screens.get(?:Buttons|Widgets)\(screen\).add", "ForgeEvents.add", s
        )
        s = s.replace(
            "ScreenEvents.afterTick(screen).register",
            "ForgeEvents.panel(screen).tick.add",
        ).replace(
            "ScreenEvents.remove(screen).register",
            "ForgeEvents.panel(screen).remove.add",
        )
        s = re.sub(
            r"ScreenEvents.after(?:Foreground|Render|Extract)\(screen\).register\(\(s,g[^)]*\)",
            "ForgeEvents.panel(screen).draw.add((s,g)",
            s,
        )
        s = (
            s.replace(
                "ScreenMouseEvents.allowMouseClick(screen).register",
                "ForgeEvents.panel(screen).click.add",
            )
            .replace("(s,clickX,clickY,mouseButton)", "(s,e)")
            .replace("clickX", "e.x()")
            .replace("clickY", "e.y()")
            .replace("mouseButton", "e.button()")
            if "ScreenMouseEvents." in s
            else s
        )
        if f.stem == "BatchLibrary":
            a = s.index("UseBlockCallback.EVENT")
            b = s.index("ForgeEvents.init.add", a)
            s = s[:a] + """ForgeEvents.use=event->{
            if(event.getEntity()!=Minecraft.getInstance().player)return;
            lib.world(event.getLevel());
            lib.expect(locate(event.getLevel(),event.getHitVec().getBlockPos()));
        };
        """ + s[b:]
    s = adapt(v, f.stem, s)
    return (
        s.replace("hk.anson.grind", "hk.anson.grind." + tag(v))
        .replace(tag(v) + ".mixin", "mixin." + tag(v))
        .replace("Stillwater 1.7.4", "Stillwater 1.8.1")
    )


def compile(v):
    w = N / "work" / v
    w.mkdir(exist_ok=True, parents=True)
    cp = os.pathsep.join(map(str, dependencies(v)))
    for f in [*M.glob("Batch*.java"), *N.glob("*.java")]:
        (w / f.name).write_text(gen(v, f))
    shutil.rmtree(w / "out", ignore_errors=True)
    with (w / "errors").open("w") as stream:
        r = subprocess.run(
            [
                "java",
                "-XX:TieredStopAtLevel=1",
                "-XX:ActiveProcessorCount=2",
                "-jar",
                C / "ecj.jar",
                "-21",
                "-proc:none",
                "-warn:none",
                "-d",
                w / "out",
                "-cp",
                cp,
                *w.glob("*.java"),
            ],
            stderr=stream,
            stdout=stream,
        )
    print(v, r.returncode, flush=True)
    return not r.returncode


jar = N / "Stillwater-1.8.1-forge-universal.jar"


def toml(name, version):
    return f"""modLoader="javafml"
loaderVersion="[1,)"
license="MIT"
[[mods]]
modId="{name}"
version="{version}"
displayName="Stillwater"
"""


def pack(games):
    with zipfile.ZipFile(jar.with_suffix(".tmp"), "w", zipfile.ZIP_DEFLATED) as z:
        z.writestr(
            "pack.mcmeta",
            json.dumps(
                {
                    "pack": {
                        "description": "Stillwater",
                        "pack_format": 34,
                        "supported_formats": [34, 104],
                        "min_format": 34,
                        "max_format": 104,
                    }
                }
            ),
        )
        z.writestr(
            "META-INF/MANIFEST.MF",
            "Manifest-Version: 1.0\r\nMixinConfigs: stillwater.forge.mixins.json\r\n\r\n",
        )
        z.writestr(
            "META-INF/mods.toml",
            toml("batch_grindstone", "1.8.1")
            + '''description="Client-side fishing, chest organization and enchantment planning."
[[dependencies.batch_grindstone]]
modId="minecraft"
mandatory=true
side="CLIENT"
versionRange="'''
            + ",".join(
                "[" + x + "]"
                for x in sorted(games, key=lambda s: tuple(map(int, s.split("."))))
            )
            + '"\n',
        )
        z.writestr(
            "stillwater.forge.mixins.json",
            json.dumps(
                dict(
                    required=True,
                    minVersion="0.8",
                    package="hk.anson.grind.mixin",
                    compatibilityLevel="JAVA_21",
                    plugin="hk.anson.stillwater.Selector",
                    injectors=dict(defaultRequire=1),
                )
            ),
        )
        for f in sorted((M / "assets").rglob("*")):
            if f.is_file():
                z.write(f, str(f.relative_to(M)))
        z.write(M / "LICENSE", "LICENSE")
        for v in games:
            w = N / "work" / v
            assert (w / "errors").stat().st_size == 0
            out = w / "out"
            for f in sorted(out.rglob("*.class")):
                name = str(f.relative_to(out))
                if "/stillwater/" in name and v != games[0]:
                    continue
                assert b"net/fabricmc/" not in f.read_bytes()
                z.write(f, name)
    jar.with_suffix(".tmp").replace(jar)


if __name__ == "__main__":
    if set(targets) != set(games) - {"1.21.2"}:
        raise SystemExit("Check Forge target coverage")
    for version in targets:
        if not compile(version):
            raise SystemExit("Compilation failed for " + version)
    pack(list(targets))
