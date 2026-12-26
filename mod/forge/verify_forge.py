"""Validate the release ZIP and all loader-specific variants. Run after build_forge.py."""

import json
import tomllib
import zipfile
from pathlib import Path

root = Path(__file__).resolve().parent
targets = json.loads((root / "targets.json").read_text())
games = json.loads((root.parent / "versions/targets.json").read_text())
version = json.loads((root.parent / "fabric.mod.json").read_text())["version"]
artifact = root / f"Stillwater-{version}-forge-universal.jar"


def require(ok, message):
    if not ok:
        raise ValueError(message)


with zipfile.ZipFile(artifact) as archive:
    names = set(archive.namelist())
    require(
        not archive.testzip() and len(names) == len(archive.namelist()), "Invalid ZIP"
    )
    require(set(targets) == set(games) - {"1.21.2"}, "Incomplete target list")
    meta = tomllib.loads(archive.read("META-INF/mods.toml").decode())
    (mod,) = meta["mods"]
    require(
        mod["modId"] == "batch_grindstone" and mod["version"] == version,
        "Unexpected identity",
    )
    (dep,) = meta["dependencies"][mod["modId"]]
    require(dep["modId"] == "minecraft" and dep["side"] == "CLIENT", "Wrong dependency")
    require(
        set(dep["versionRange"].split(",")) == {f"[{v}]" for v in targets},
        "Wrong game range",
    )
    require(
        b"MixinConfigs: stillwater.forge.mixins.json"
        in archive.read("META-INF/MANIFEST.MF"),
        "Missing mixin config",
    )
    cfg = json.loads(archive.read("stillwater.forge.mixins.json"))
    require(
        cfg["plugin"].replace(".", "/") + ".class" in names, "Missing mixin selector"
    )
    for path in (root.parent / "assets").rglob("*"):
        if path.is_file():
            require(
                archive.read(path.relative_to(root.parent).as_posix())
                == path.read_bytes(),
                str(path),
            )
    expected = set()
    for v in targets:
        out = root / "work" / v / "out"
        variant = "v" + v.replace(".", "_")
        for cls in (
            "BatchClient",
            "BatchLibrary",
            "BatchStorage",
            "BatchFishing",
            "BatchFetch",
            "ForgeEvents",
        ):
            require(
                f"hk/anson/grind/{variant}/{cls}.class" in names, f"{v} missing {cls}"
            )
        for cls in (
            "BatchHookAccessor",
            "BatchRodUseMixin",
            "BatchWalkMixin",
            "BatchCostMixin",
            "BatchXPlusMixin",
        ):
            require(
                f"hk/anson/grind/mixin/{variant}/{cls}.class" in names,
                f"{v} missing {cls}",
            )
        for path in out.rglob("*.class"):
            name = path.relative_to(out).as_posix()
            expected.add(name)
            data = archive.read(name)
            require(data == path.read_bytes(), "Stale class " + name)
            require(b"net/fabricmc/" not in data, "Fabric dependency " + name)
    require(expected == {n for n in names if n.endswith(".class")}, "Unexpected class")
    require(
        not any(
            n.endswith(
                (".jar", "/MP.class", "/Driver.class", "probe.bin", "fabric.mod.json")
            )
            for n in names
        ),
        "Unwanted entry",
    )
    print(f"Verified {len(targets)} game versions and {len(expected)} classes.")
