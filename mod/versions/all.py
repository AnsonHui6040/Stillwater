"""Build the client mod. Run with the Fabric installation root and optional game versions."""
import os, sys, subprocess
from pathlib import Path

if len(sys.argv) < 2:
    sys.exit('Usage: python3 versions/all.py MINECRAFT_ROOT [VERSION ...]')
os.environ['MC'] = str(Path(sys.argv[1]).resolve())
os.chdir(Path(__file__).resolve().parent)
from fetch import C, get, fetch, versions
selected = sys.argv[2:] or versions
if not set(selected).issubset(versions):
    sys.exit('Unsupported target. See targets.json.')
os.environ['ECJ'] = str(get(C/'ecj.jar',
    'https://repo.maven.apache.org/maven2/org/eclipse/jdt/ecj/3.43.0/ecj-3.43.0.jar',
    'c786468c65e906498e7e36ece4e0d04c6d3dd34c9a61b34a3a5b512801911a82'))
get(C/'tiny.jar',
    'https://maven.fabricmc.net/net/fabricmc/tiny-remapper/0.12.2/tiny-remapper-0.12.2-fat.jar',
    '6c4b7f1ad6cf00a78cca83ed99d4e12b9ecfa7e1863a1f31a7554c7d5b3da0dd')
subprocess.run(['java','-jar',os.environ['ECJ'],'-21','-proc:none','-cp',C/'tiny.jar','Maps.java'], check=True)
from pack import setup, compile, pack
for v in selected:
    fetch(v)
    setup(v)
    if not compile(v):
        sys.exit(f'Compilation failed. See cache/{v}/errors')
    pack(v)

# A partial build populates the internal cache only.
if set(selected)==set(versions):
    from universal import build
    from verify_universal import verify
    build()
    verify()
