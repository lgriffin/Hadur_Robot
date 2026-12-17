# usage: aimcopy_gate_drv.py PICKLE NBATTLES  (PICKLE from aimcopy_extract.py; fixed-angle baseline is chosen in-sample, an upper bound)
import sys,os,pickle,numpy as np
OLD="D=pickle.load(open('/tmp/rng/gx2.pkl','rb'))"
src=open(os.path.join(os.path.dirname(os.path.abspath(__file__)),'aimcopy_run.py')).read()
assert src.count(OLD)==1, 'pickle load line not found in aimcopy_run.py'
src=src.replace(OLD,"D=pickle.load(open(%r,'rb'))"%sys.argv[1])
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
