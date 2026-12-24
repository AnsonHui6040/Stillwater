"""Combine the exact targets produced by versions/all.py into one Fabric client mod."""
import io, json, zipfile
from pathlib import Path

root = Path(__file__).resolve().parent
dist = root/'dist/universal'
games = list(json.loads((root/'targets.json').read_text()))
version = json.loads((root.parent/'fabric.mod.json').read_text())['version']
runtime = 'stillwater_runtime'
dest = dist/f'Stillwater-{version}-fabric-universal.jar'

def write(z, name, content, method=zipfile.ZIP_DEFLATED):
    z.writestr(zipfile.ZipInfo(name), content, compress_type=method)

def build():
    dist.mkdir(parents=True,exist_ok=True)
    shared = None
    tmp = dest.with_suffix('.tmp')
    with zipfile.ZipFile(tmp,'w') as out:
        for game in games:
            with zipfile.ZipFile(root/'cache'/game/'release.jar') as src:
                meta = json.loads(src.read('fabric.mod.json'))
                if (meta['id'],meta['version'],meta['depends']['minecraft']) != ('batch_grindstone',version,game):
                    raise ValueError(game)
                assets = {n:src.read(n) for n in src.namelist() if (n.startswith('assets/') and not n.endswith('/')) or n=='LICENSE'}
                if shared is None:
                    shared = assets
                    for name,data in sorted(shared.items()):
                        write(out,name,data)
                    outer = {k:v for k,v in meta.items() if k not in ('entrypoints','mixins','depends')}
                    outer['depends'] = {'minecraft':['='+g for g in games], 'fabricloader':meta['depends']['fabricloader'],
                                        'fabric-api':'*',runtime:'='+version}
                    outer['jars'] = []
                if shared != assets:
                    raise ValueError('Inconsistent resources for '+game)
                path = 'META-INF/jars/stillwater-'+game+'.jar'
                outer['jars'].append({'file':path})
                meta.update(id=runtime,name='Stillwater Runtime '+game,version=version+'+mc.'+game)
                meta.pop('icon',None)
                meta['custom']={'modmenu':{'parent':'batch_grindstone','badges':['library']}}
                buf = io.BytesIO()
                with zipfile.ZipFile(buf,'w') as inner:
                    for name in sorted(src.namelist()):
                        if name.endswith('.class') or name in meta['mixins']:
                            write(inner,name,src.read(name))
                    write(inner,'fabric.mod.json',json.dumps(meta,ensure_ascii=False))
                write(out,path,buf.getvalue(),zipfile.ZIP_STORED)
        write(out,'fabric.mod.json',json.dumps(outer,ensure_ascii=False,indent=2))
    tmp.replace(dest)
    print(dest,len(games),dest.stat().st_size)

if __name__=='__main__':
    build()
