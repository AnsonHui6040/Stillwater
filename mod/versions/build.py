from prepare import *
import io
src=Path('..')
libs=Path(os.environ['MC'])/'libraries'
loader=next(libs.glob('net/fabricmc/fabric-loader/0.20.1/*.jar'))
with zipfile.ZipFile(loader) as z:
 for n in z.namelist():
  if n.endswith('.jar') and 'mixinextras' in n:(C/'extras.jar').write_bytes(z.read(n))
def compile(v):
 p=C/v
 code=p/'src';shutil.rmtree(code,ignore_errors=True);code.mkdir(exist_ok=True)
 for f in src.glob('Batch*.java'):
  s=f.read_text()
  if Path('adapt.py').exists():
   from adapt import port,mixin
   s=mixin(port(v,f.stem,s),v)
  (code/f.name).write_text(s)
 cp=[p/'named.jar',p/'api-named.jar',C/'extras.jar',*libs.rglob('*.jar')]
 cl=p/'classes';shutil.rmtree(cl,ignore_errors=True)
 with (p/'errors').open('w') as log:
  res=subprocess.run(java+['-jar',os.environ['ECJ'],'-21','-proc:none','-encoding','UTF-8','-warn:none','-maxProblems','500','-d',cl,'-cp',os.pathsep.join(map(str,cp)),*code.glob('*.java')],stdout=log,stderr=log)
 print(v,'exit',res.returncode,(p/'errors').read_text().count('ERROR in'),flush=True)
 return not res.returncode
if __name__=='__main__':
 for v in sys.argv[1:]:compile(v)
