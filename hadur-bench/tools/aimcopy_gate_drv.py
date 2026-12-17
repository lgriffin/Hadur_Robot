import sys,pickle,numpy as np
sys.argv=[sys.argv[0]]+sys.argv[1:]
import importlib.util
spec=importlib.util.spec_from_file_location('r','/tmp/ac/aimcopy_run_16dec.py')
src=open('/tmp/ac/aimcopy_run_16dec.py').read().replace("D=pickle.load(open('/tmp/rng/gx2.pkl','rb'))","D=pickle.load(open(%r,'rb'))"%sys.argv[1])
ns={'__name__':'x'}; exec(compile(src,'run','exec'),ns)
run=ns['run']; D=ns['D']
nb=int(sys.argv[2])
allo=[]
for rows in D['c'][:nb]:
    o=run(rows,1,{'iv':1}); o=o[o[:,0]>=3]; allo.append(o)
    print('battle',len(o),flush=True)
o=np.concatenate(allo)
fate=o[:,6]; g=o[:,5]; g1=o[:,13]; g2=o[:,14]
inside=(g>=g1)&(g<=g2)
hit=fate==1
grid=np.linspace(-1,1,101)
fixed_all=max(((g1<=x)&(x<=g2)).mean() for x in grid)
fixed_hit=max(((g1<=x)&(x<=g2))[hit].mean() for x in grid)
print('bullets',len(o),'hits',int(hit.sum()),'hit rate %.3f'%hit.mean())
print('corr angle %.3f gf %.3f'%(np.corrcoef(o[:,2],o[:,3])[0,1],np.corrcoef(o[:,4],o[:,5])[0,1]))
print('copy within arrival interval: all %.3f  fixed best %.3f'%(inside.mean(),fixed_all))
print('hits flagged: copy %.3f  fixed best %.3f  ratio %.2f'%(inside[hit].mean(),fixed_hit,inside[hit].mean()/fixed_hit))
print('hit rate flagged %.3f not flagged %.3f'%(hit[inside].mean(),hit[~inside].mean()))
