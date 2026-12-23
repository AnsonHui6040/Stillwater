from fetch import *
from io import BytesIO
import shutil
java=['java','-XX:ActiveProcessorCount=3','-Xmx1750m']
def remap(p,f,out,src,dst,cp=[]):
 temp=p/('tmp'+out)
 temp.unlink(missing_ok=True)
 subprocess.run(java+['-jar',C/'tiny.jar',p/f,temp,p/'map.tiny',src,dst,*cp,'--ignoreConflicts'],check=True)
 temp.replace(p/out)
def setup(v):
 p=C/v
 print(v,flush=True)
 if not (p/'api-thin.jar').exists():
  with zipfile.ZipFile(p/'api.jar') as z,zipfile.ZipFile(p/'api-thin.jar','w') as dst:
   for name in z.namelist():
    if name.endswith('.jar') and re.search(r'fabric-(api-base|events-interaction|key-binding|key-mapping|lifecycle-events|screen-api)',name):
     module=zipfile.ZipFile(BytesIO(z.read(name)))
     meta=json.loads(module.read('fabric.mod.json'))
     if meta['id']=='fabric-screen-api-v1':(p/'screen').write_text(meta['version'].split('+')[0])
     for k in module.namelist():
      if k.endswith('.class') and k not in dst.NameToInfo:dst.writestr(k,module.read(k))
 if v.startswith('1.'):
  if not (p/'map.tiny').exists():subprocess.run(java+['-cp','.:cache/tiny.jar','Maps',p],check=True)
  if not (p/'api-named.jar').exists():remap(p,'api-thin.jar','api-named.jar','intermediary','named')
  if not (p/'named.jar').exists():remap(p,'client.jar','named.jar','official','named')
 else:
  for a,b in [('api-thin.jar','api-named.jar'),('client.jar','named.jar')]:
   if not (p/b).exists():(p/b).symlink_to(a)
if __name__=='__main__':
 for v in (sys.argv[1:] or versions):setup(v)
