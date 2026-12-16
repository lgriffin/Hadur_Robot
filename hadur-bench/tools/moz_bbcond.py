#!/usr/bin/env python3
"""What an enemy gun's fired guess factor is conditioned on (ledger C6, read only): per-feature information gain of the fired guess factor over a random-feature control, from truth logs. Reads work/moz1 (hard-coded) with moz_like.py. python3 -I tools/moz_bbcond.py"""
import sys,glob,math,numpy as np
sys.path.insert(0,'tools')
import moz_like as L
rng=np.random.default_rng(3);BW=0.12
def kd(g,x):return np.exp(-0.5*((g-x)/BW)**2).mean()+1e-6
names=['flight','speed','lateral','advancing','accel','wallAhead','wallBehind','sinceSpeedChg','sinceEShot','round','tickInRound','power','myspeed','myEnergy','enEnergy','shotsInRound']
def feats(path):
    T=L.read(path);S=L.shots(path);return T,S
def extra(path):
    T=L.read(path);seen=set();out=[];cnt={};
    for i,t in enumerate(T):
        for x,y,h,p in t[6]:
            k=(t[0],round(h,5),round(p,3))
            if k in seen:continue
            seen.add(k)
            if i<2 or T[i-1][0]!=t[0]:continue
            cnt[t[0]]=cnt.get(t[0],0)+1
            out.append((t[0],i-sum(1 for _ in [0]) ,p,0,cnt[t[0]]))
    return out
for arm in('bb','off'):
    R=[]
    for path in sorted(glob.glob('work/moz1/battles/sL300*-%s/truth.log.gz'%arm)):
        S=L.shots(path)
        if len(S)<200:continue
        # extra: round, power via re-walk aligned order
        T=L.read(path);seen=set();ex=[];cnt={}
        for i,t in enumerate(T):
            for x,y,h,p in t[6]:
                k=(t[0],round(h,5),round(p,3))
                if k in seen:continue
                seen.add(k)
                if i<2 or T[i-1][0]!=t[0]:continue
                cnt[t[0]]=cnt.get(t[0],0)+1
                ex.append([t[0],p,t[2][0],0])  # placeholder
                ex[-1]=[t[0],p,abs(t[5]),T[i-1][3][0]*0,cnt[t[0]],i]
        n=min(len(S),len(ex))
        rd=np.array([S[i][0] for i in range(n)]);g=np.array([S[i][2] for i in range(n)])
        F=np.array([list(S[i][3])+[S[i][4]/60.0,S[i][0]/35.0,ex[i][5]/2000.0,ex[i][1]/3,ex[i][2]/8,0,0,ex[i][4]/60.0] for i in range(n)])
        F=np.hstack([F[:,:13],F[:,15:16]]) if False else F
        F=np.hstack([F,rng.standard_normal((n,1))])
        for i in range(n):
            pv=np.where(rd<rd[i])[0]
            if len(pv)<100:continue
            base=kd(g[pv],g[i]);rec=[math.log2(base)]
            for j in range(F.shape[1]):
                nn=pv[np.argsort(np.abs(F[pv,j]-F[i,j]))[:40]];rec.append(math.log2(kd(g[nn],g[i])/base))
            R.append(rec)
    R=np.array(R);print(arm,len(R),'base %.2f'%R[:,0].mean())
    nm=names[:8]+['sinceEShot','round','tickInRound','power','mySpeed','-','-','shotsInRound','control']
    print('  '+' '.join('%s %+.3f'%(nm[j],R[:,1+j].mean()) for j in range(F.shape[1]) if nm[j]!='-'))
