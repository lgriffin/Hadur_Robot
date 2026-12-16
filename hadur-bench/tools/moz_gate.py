#!/usr/bin/env python3
"""Offline gate for a gun feature (ledger C6, read only): in the state where the enemy has a shot in flight (under 30 ticks since its last shot), the hit rate of a peak-of-kNN aim (K 30 and 100, nearest earlier arrivals by the chosen features) against where the enemy really arrived (within 0.12 guess factor), with and without enemy shot timing, v head-on. Enemy reaction fixed. Run from hadur-bench: python3 -I tools/moz_gate.py (edit the glob and arms below)."""
import sys,glob,math,numpy as np
sys.path.insert(0,'tools')
import moz_read as M
rng=np.random.default_rng(1)
grid=np.linspace(-1,1,81);BW=0.12
def pk(a,w):
    return grid[(np.exp(-0.5*((grid[:,None]-a[None,:])/BW)**2)*w[None,:]).sum(1).argmax()]
fi={n:j for j,n in enumerate(M.FEATS)}
base=['lat','adv','dist','pow','wall','accel','sinceRev']
sets={'ours':base,'ours+sES':base+['sinceEShot'],'ours+sES+air':base+['sinceEShot','eBulletsAir']}
W={'sinceEShot':3,'eBulletsAir':3}
for arm in('off','bb'):
    res={}
    for p in sorted(glob.glob('work/moz1/battles/sL300*-%s/truth.log.gz'%arm)):
        A=M.analyse(p);n=len(A)
        rd=np.array([s[0] for s in A]);a=np.array([s[1] for s in A]);F=np.array([s[2] for s in A]);F=(F-F.mean(0))/(F.std(0)+1e-9)
        act=F[:,fi['sinceEShot']]*0+np.array([s[2][5] for s in A])<30
        for i in range(0,n,2):
            if not act[i]:continue
            pv=np.where(rd<rd[i])[0]
            if len(pv)<100:continue
            for nm,fs in sets.items():
                idx=[fi[f] for f in fs];w=np.array([W.get(f,1) for f in fs])
                d=np.sqrt((((F[pv][:,idx]-F[i,idx])*w)**2).sum(1))
                for K in(30,100):
                    nn=pv[np.argsort(d)[:K]];res.setdefault((nm,K),[]).append(abs(a[i]-pk(a[nn],np.ones(len(nn))))<0.12)
            res.setdefault(('head-on',0),[]).append(abs(a[i])<0.12)
    print(arm,'active shots',len(res[('head-on',0)]))
    for k,v in sorted(res.items()):print('   %-14s K=%3d hit %.3f'%(k[0],k[1],np.mean(v)))
