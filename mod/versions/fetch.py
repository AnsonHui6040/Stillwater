from pathlib import Path
import hashlib, json, os, re, subprocess, sys, zipfile

C = Path('cache')
targets = json.loads(Path('targets.json').read_text())
versions = list(targets)
apis = {k: t['api'] for k, t in targets.items()}

def get(path, url, digest):
    path.parent.mkdir(parents=True, exist_ok=True)
    tmp = path if path.exists() else path.with_suffix('.part')
    if tmp != path:
        subprocess.run(['curl', '-fsSL', '--retry', '3', '--proto', '=https', url, '-o', tmp], check=True)
    actual = hashlib.new('sha1' if len(digest)==40 else 'sha256', tmp.read_bytes()).hexdigest()
    if digest != actual:
        raise ValueError('Unexpected download checksum for ' + str(path))
    if tmp != path:
        tmp.replace(path)
    return path

def fetch(v):
    t = targets[v]
    p = C/v
    j = json.loads(get(p/'meta.json', t['meta'], t['sha1']).read_text())
    for name, file in [('client', 'client.jar'), ('client_mappings', 'mojang.txt')]:
        if name != 'client' and not v.startswith('1.'):
            continue
        a = j['downloads'][name]
        get(p/file, a['url'], a['sha1'])
    maven = 'https://maven.fabricmc.net/net/fabricmc/'
    a = t['api']
    get(p/'api.jar', maven+f'fabric-api/fabric-api/{a}/fabric-api-{a}.jar', t['api256'])
    if v.startswith('1.'):
        get(p/'inter.jar', maven+f'intermediary/{v}/intermediary-{v}-v2.jar', t['inter256'])
        with zipfile.ZipFile(p/'inter.jar') as z:
            (p/'inter.tiny').write_bytes(z.read('mappings/mappings.tiny'))
