from pathlib import Path as P
import sys, zipfile, json, re, os, subprocess, shutil

N = P(__file__).resolve().parent
M = N.parent
release = json.loads((M / "fabric.mod.json").read_text())["version"]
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

    def neo(kind):
        name = f"neoforge-{n}-{kind}.jar"
        return get(
            cache / name,
            "https://maven.neoforged.net/releases/net/neoforged/neoforge/"
            + n
            + "/"
            + name,
            pinned[name],
        )

    with zipfile.ZipFile(neo("installer")) as archive:
        manifest = json.loads(archive.read("version.json"))
    assert manifest["inheritsFrom"] == v
    yield C / v / "named.jar"
    yield neo("universal")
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
    # Keep Mojang class and method names. Fabric production remapping is deliberately
    # skipped because NeoForge uses the same names as the development game JAR.
    s = f.read_text().replace("@VERSION@", release)
    if f.name == "Target.java":
        return s.replace("TARGETS", ",".join(map(json.dumps, targets)))
    if f.stem in ("Stillwater", "Selector"):
        return s
    if f.stem == "NeoEvents":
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
            "NeoEvents.key",
            s,
        )
        s = s.replace(
            "ClientTickEvents.END_CLIENT_TICK.register", "NeoEvents.ticks.add"
        ).replace("ScreenEvents.AFTER_INIT.register", "NeoEvents.init.add")
        s = re.sub(r"Screens.get(?:Buttons|Widgets)\(screen\).add", "NeoEvents.add", s)
        s = s.replace(
            "ScreenEvents.afterTick(screen).register",
            "NeoEvents.panel(screen).tick.add",
        ).replace(
            "ScreenEvents.remove(screen).register", "NeoEvents.panel(screen).remove.add"
        )
        s = re.sub(
            r"ScreenEvents.after(?:Foreground|Render|Extract)\(screen\).register\(\(s,g[^)]*\)",
            "NeoEvents.panel(screen).draw.add((s,g)",
            s,
        )
        s = (
            s.replace(
                "ScreenMouseEvents.allowMouseClick(screen).register",
                "NeoEvents.panel(screen).click.add",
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
            b = s.index("NeoEvents.init.add", a)
            s = s[:a] + """NeoEvents.use=event->{
            if(event.getEntity()!=Minecraft.getInstance().player)return;
            lib.world(event.getLevel());
            lib.expect(locate(event.getLevel(),event.getHitVec().getBlockPos()));
        };
        """ + s[b:]
    return s.replace("hk.anson.grind", "hk.anson.grind." + tag(v)).replace(
        tag(v) + ".mixin", "mixin." + tag(v)
    )


def compile(v):
    w = N / "work" / v
    w.mkdir(exist_ok=True, parents=True)
    cp = os.pathsep.join(map(str, dependencies(v)))
    for f in [
        *M.glob("Batch*.java"),
        *(
            N / (stem + ".java")
            for stem in ("NeoEvents", "Selector", "Stillwater", "Target")
        ),
    ]:
        (w / f.name).write_text(gen(v, f).replace("hk.anson.", "hk.anson.neo."))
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


jar = N / f"Stillwater-{release}-neoforge-universal.jar"


def toml():
    return f"""modLoader="javafml"
loaderVersion="[1,)"
license="MIT"
[[mods]]
modId="batch_grindstone"
version="{release}"
displayName="Stillwater"
"""


def pack(games):
    with zipfile.ZipFile(jar.with_suffix(".tmp"), "w", zipfile.ZIP_DEFLATED) as z:
        z.writestr(
            "META-INF/neoforge.mods.toml",
            toml()
            + '''description="Client-side fishing, chest organization and enchantment planning."
[[mixins]]
config="stillwater.neo.mixins.json"
[[dependencies.batch_grindstone]]
modId="minecraft"
type="required"
side="CLIENT"
versionRange="'''
            + ",".join(
                "[" + x + "]"
                for x in sorted(games, key=lambda s: tuple(map(int, s.split("."))))
            )
            + '"\n',
        )
        z.writestr(
            "stillwater.neo.mixins.json",
            json.dumps(
                dict(
                    required=True,
                    minVersion="0.8",
                    package="hk.anson.neo.grind.mixin",
                    compatibilityLevel="JAVA_21",
                    plugin="hk.anson.neo.stillwater.Selector",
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
            out = w / "out"
            if not (out / "hk/anson/neo/grind" / tag(v) / "NeoEvents.class").is_file():
                raise RuntimeError("Missing " + v)
            for f in sorted(out.rglob("*.class")):
                name = str(f.relative_to(out))
                if "/stillwater/" in name and v != games[0]:
                    continue
                assert b"net/fabricmc/" not in f.read_bytes()
                z.write(f, name)
    jar.with_suffix(".tmp").replace(jar)


if __name__ == "__main__":
    if set(targets) != set(games):
        raise SystemExit("Check NeoForge target coverage")
    for version in targets:
        if not compile(version):
            raise SystemExit("Compilation failed for " + version)
    pack(list(targets))
