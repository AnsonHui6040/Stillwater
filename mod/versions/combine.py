"""Build a single distribution from three independently verified loader inputs."""

import argparse
import hashlib
import json
import subprocess
import sys
import zipfile
from pathlib import Path

root = Path(__file__).resolve().parent
mod = root.parent
version = json.loads((mod / "fabric.mod.json").read_text())["version"]
dest = root / "dist" / f"Stillwater-{version}-universal.jar"


def collect():
    entries = {}
    for loader, directory, check in [
        ("fabric", root / "dist/universal", root / "verify_universal.py"),
        ("forge", mod / "forge", mod / "forge/verify_forge.py"),
        ("neoforge", mod / "neoforge", mod / "neoforge/verify_neo.py"),
    ]:
        subprocess.run([sys.executable, check], check=True)
        path = directory / f"Stillwater-{version}-{loader}-universal.jar"
        with zipfile.ZipFile(path) as source:
            for name in source.namelist():
                data = source.read(name)
                if name in entries:
                    if (
                        not (name == "LICENSE" or name.startswith("assets/"))
                        or entries[name] != data
                    ):
                        raise ValueError(
                            f"{loader} conflicts with another loader at {name}"
                        )
                else:
                    entries[name] = data
    for key in (
        "fabric.mod.json",
        "META-INF/mods.toml",
        "META-INF/neoforge.mods.toml",
        "META-INF/MANIFEST.MF",
        "pack.mcmeta",
    ):
        if key not in entries:
            raise ValueError(f"Missing {key}")
    return entries


def build():
    entries = collect()
    tmp = dest.with_suffix(".tmp")
    with zipfile.ZipFile(tmp, "w") as out:
        for name in sorted(entries, key=lambda n: (n != "META-INF/MANIFEST.MF", n)):
            method = (
                zipfile.ZIP_STORED if name.endswith(".jar") else zipfile.ZIP_DEFLATED
            )
            out.writestr(zipfile.ZipInfo(name), entries[name], compress_type=method)
    with zipfile.ZipFile(tmp) as archive:
        if len(entries) != len(archive.namelist()) or any(
            archive.read(k) != data for k, data in entries.items()
        ):
            raise ValueError("Incomplete universal JAR")
    tmp.replace(dest)
    print(hashlib.sha256(dest.read_bytes()).hexdigest(), dest)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--build",
        type=Path,
        metavar="MINECRAFT_ROOT",
        help="rebuild all loader inputs before combining",
    )
    args = parser.parse_args()
    if args.build:
        for command in (
            [root / "all.py", args.build.resolve()],
            [mod / "forge/build_forge.py"],
            [mod / "neoforge/build_neo.py"],
        ):
            subprocess.run([sys.executable, *command], check=True, cwd=mod)
    build()


if __name__ == "__main__":
    main()
