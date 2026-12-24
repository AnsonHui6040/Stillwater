"""Check the entire bundle against its individual input mods without launching Minecraft."""
import io
import json
import zipfile
from universal import dest, root, games, version, runtime

def check(condition, message):
    if not condition:
        raise ValueError(message)

def verify():
    with zipfile.ZipFile(dest) as bundle:
        meta=json.loads(bundle.read('fabric.mod.json'))
        check(meta['id']=='batch_grindstone' and meta['version']==version, 'wrong mod')
        check('mixins' not in meta and 'entrypoints' not in meta, 'unconditional game code')
        check(meta['depends']['minecraft']==['='+g for g in games], 'wrong targets')
        check(meta['depends'][runtime]=='='+version, 'missing runtime dependency')
        check(len(bundle.namelist())==len(set(bundle.namelist())) and not bundle.testzip(),'invalid archive')
        check([j['file'] for j in meta['jars']]==['META-INF/jars/stillwater-'+g+'.jar' for g in games], 'wrong nested list')
        for game,entry in zip(games,meta['jars']):
            with zipfile.ZipFile(io.BytesIO(bundle.read(entry['file']))) as nested, \
                 zipfile.ZipFile(root/'cache'/game/'release.jar') as src:
                inner=json.loads(nested.read('fabric.mod.json'))
                expected=json.loads(src.read('fabric.mod.json'))
                check(not any(n.endswith(('.jar','/MP.class','Probe.class')) for n in nested.namelist()),game+' unexpected payload')
                check(inner['id']==runtime and inner['version']==version+'+mc.'+game,game)
                check(inner['depends']['minecraft']==game,game)
                for key in ('depends','mixins','entrypoints','environment'):
                    check(inner[key]==expected[key],game+' '+key)
                for name in src.namelist():
                    if name.endswith('/') or name=='fabric.mod.json' or name.startswith('META-INF/'):
                        continue
                    archive=bundle if name.startswith('assets/') or name=='LICENSE' else nested
                    check(archive.read(name)==src.read(name),game+' '+name)
    print('Verified',len(games),'targets')

if __name__=='__main__':
    verify()
