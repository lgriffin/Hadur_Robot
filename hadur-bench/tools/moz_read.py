#!/usr/bin/env python3
"""What an enemy's movement keys on (ledger C6, read only). For each of our shots in a truth log, the enemy's guess factor at
the tick our bullet reaches its distance (arrival GF), then the information gain of that arrival GF by ONE fire-time feature
(40 nearest earlier shots in the battle by that feature v all earlier), against a random-feature control. Also the share of
arrivals inside our hit window (|gf offset| under half a body width) and the mean GF by feature tercile.
python3 moz_read.py BATTLES_DIR OPPONENT_PREFIX arm1 arm2 ..."""
import sys,glob,gzip,math
import numpy as np
BW=0.12;K=40
FEATS=['lat','adv','dist','pow','sinceRev','sinceEShot','eShotPow','wall','accel','lead','eBulletsAir']
def read(path):
    T=[]
    with gzip.open(path,'rt') as fh:
        try:
            for line in fh:
                if not line.startswith('T,'):continue
                r=line.rstrip('\n').split(',')
                hb=[];eb=[]
                for f in ' '.join(r[13:]).split():
                    o,x,y,h,p=f.split(':')
                    (hb if o=='H' else eb).append((float(x),float(y),float(h),float(p)))
                T.append((int(r[1]),int(r[2]),(float(r[3]),float(r[4])),(float(r[8]),float(r[9])),float(r[10]),float(r[11]),float(r[7]),float(r[12]),hb,eb))
        except EOFError: pass
    return T
def analyse(path):
    T=read(path);out=[];seen={}
    lastRev=-999;lastSh=-999;lastShP=0;ebseen=set();rd0=-1
    sr=[0]*len(T);ss=[0]*len(T);sp=[0]*len(T);nair=[0]*len(T)
    lr=-999;ls=-999;lp=0;prev=None;ebs=set()
    for i,t in enumerate(T):
        if t[0]!=rd0: rd0=t[0];lr=-999;ls=-999;ebs=set();prev=None
        if prev is not None and t[5]*prev[5]<0 or (prev is not None and abs(t[5])<0.01 and abs(prev[5])>=0.01): lr=i
        for x,y,h,p in t[9]:
            k=(t[0],round(h,4),round(p,3))
            if k not in ebs: ebs.add(k);ls=i;lp=p
        sr[i]=i-lr;ss[i]=i-ls;sp[i]=lp;nair[i]=len(t[9]);prev=t
    for i,t in enumerate(T):
        for x,y,h,p in t[8]:
            k=(t[0],round(h,5),round(p,3))
            if k in seen:continue
            seen[k]=i
            if i<2 or T[i-1][0]!=t[0]:continue
            v=20-3*p;ox,oy=x-math.sin(h)*v,y-math.cos(h)*v
            e=T[i-1];ex,ey=e[3];eh,ev=e[4],e[5]
            b0=math.atan2(ex-ox,ey-oy);lat=ev*math.sin(eh-b0);adv=ev*math.cos(eh-b0)
            d=1 if lat>=0 else -1;mea=math.asin(min(1,8/v))
            # arrival
            gfA=None
            for j in range(i,min(len(T),i+120)):
                if T[j][0]!=t[0]:break
                px,py=T[j][3];dist=math.hypot(px-ox,py-oy)
                if dist<=v*(j-i+1)+18*0:
                    a=math.atan2(px-ox,py-oy);off=math.atan2(math.sin(a-b0),math.cos(a-b0))
                    gfA=max(-1.3,min(1.3,d*off/mea));break
            if gfA is None:continue
            wall=min(ex-18,782-ex,ey-18,582-ey)
            dist0=math.hypot(ex-ox,ey-oy)
            out.append((t[0],gfA,[abs(lat),adv,dist0,p,min(sr[i-1],60),min(ss[i-1],60),sp[i-1],wall,ev-T[i-2][5],t[6]-t[7],nair[i-1]]))
    return out
def kd(g,x):return np.exp(-0.5*((g-x)/BW)**2).mean()+1e-6
def run(path):
    S=analyse(path)
    if len(S)<80:return None
    rd=np.array([s[0] for s in S]);gf=np.array([s[1] for s in S]);F=np.array([s[2]+[np.random.randn()] for s in S]);F=(F-F.mean(0))/(F.std(0)+1e-9)
    rows=[]
    for i in range(len(S)):
        prev=np.where(rd<rd[i])[0]
        if len(prev)<80:continue
        rec=[rd[i],math.log2(kd(gf[prev],gf[i]))]
        for j in range(F.shape[1]):
            nn=prev[np.argsort(np.abs(F[prev,j]-F[i,j]))[:K]]
            rec.append(math.log2(kd(gf[nn],gf[i])/kd(gf[prev],gf[i])))
        rows.append(rec)
    return np.array(rows),gf,F
if __name__=='__main__':
    d,pre=sys.argv[1],sys.argv[2]
    for arm in sys.argv[3:]:
        R=[];G=[];FF=[]
        for p in sorted(glob.glob('%s/%s*-%s/truth.log.gz'%(d,pre,arm))):
            r=run(p)
            if r is None:continue
            R.append(r[0]);G.append(r[1]);FF.append(r[2])
        if not R:print(arm,'none');continue
        A=np.vstack(R);print('%s %s: %d arrival shots across %d battles'%(pre,arm,len(A),len(R)))
        for lo,hi in((2,6),(7,15),(16,35)):
            m=(A[:,0]>=lo)&(A[:,0]<=hi)
            print('  rounds %2d-%2d n=%d base %.2f | '%(lo,hi,m.sum(),A[m,1].mean())+' '.join('%s %+.3f'%(f,A[m,2+j].mean()) for j,f in enumerate(FEATS+['rnd'])))
        g=np.concatenate(G);print('  arrival GF mean %.2f sd %.2f, share within 0.12 of 0: %.1f%%, of GF=-1: %.1f%%, +1: %.1f%%'%(g.mean(),g.std(),100*(abs(g)<0.12).mean(),100*(abs(g+1)<0.12).mean(),100*(abs(g-1)<0.12).mean()))
