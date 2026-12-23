from build import *
out=Path('dist/mod')
out.mkdir(parents=True,exist_ok=True)
def pack(v):
 p=C/v
 meta=json.loads((src/'fabric.mod.json').read_text())
 meta['depends'].update({'minecraft':v,'fabric-api':'>='+apis[v].split('+')[0],'fabric-screen-api-v1':'>='+(p/'screen').read_text(),'java':'>=21' if v.startswith('1.') else '>=25'})
 with zipfile.ZipFile(p/'dev.jar','w',zipfile.ZIP_DEFLATED) as z:
  z.writestr('fabric.mod.json',json.dumps(meta,ensure_ascii=False))
  for a in ['batch-grindstone.mixins.json','LICENSE']:z.write(src/a,a)
  for f in (src/'assets').rglob('*'):
   if f.is_file():z.write(f,f.relative_to(src))
  for f in (p/'classes').rglob('*.class'):z.write(f,f.relative_to(p/'classes'))
 if v.startswith('1.'):
  with (p/'map.tiny').open() as f,(p/'prod.tiny').open('w') as g:
   for line in f:
    fields=line.strip().split('\t')
    if fields[0] in ('m','f') and fields[2]==fields[3] and fields[2]!=fields[4]:continue
    g.write(line)
  (p/"release.jar").unlink(missing_ok=True)
  subprocess.run(java+['-jar',C/'tiny.jar',p/'dev.jar',p/'release.jar',p/'prod.tiny','named','intermediary',p/'named.jar',p/'api-named.jar','--ignoreConflicts'],check=True)
 else:shutil.copyfile(p/'dev.jar',p/'release.jar')
 dest=out/f"Stillwater-{meta['version']}-fabric-{v}.jar"
 shutil.copyfile(p/'release.jar',dest)
if __name__=='__main__':
 for v in sys.argv[1:] or versions:
  if not compile(v):raise RuntimeError(v)
  pack(v)
