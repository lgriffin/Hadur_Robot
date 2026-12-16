#!/usr/bin/env python3
"""Which feature of our aim an enemy's surfer can learn (ledger C7/C10, read only). From a truth log, each of our shots
becomes (guess factor fired at, enemy state at fire). A shot's information gain is how much better the density of its guess
factor is under its nearest earlier shots in the battle by ONE feature (or all) than under all earlier shots:
mean log2( kernel density among 40 nearest by that feature / kernel density among all earlier ). Positive = that feature
carries information about where we aim that a surfer learning our shots can use. Reported by round band, per arm.
python3 gun_learn_read.py BATTLES_DIR OPPONENT_PREFIX arm1 arm2 ..."""
import sys,glob,gzip,math,collections
import numpy as np
BW=0.12; K=40
FEATS=['lat','adv','dist','pow','acc','wall','rnd']
def read(path):
    ticks=[]
    with gzip.open(path,'rt') as fh:
        for line in fh:
            if not line.startswith('T,'): continue
            r=line.rstrip('\n').split(',')
            hb=[]
            for f in ' '.join(r[13:]).split():
                o,x,y,h,p=f.split(':')
                if o=='H': hb.append((float(x),float(y),float(h),float(p)))
            ticks.append((int(r[1]),int(r[2]),(float(r[3]),float(r[4])),(float(r[8]),float(r[9])),float(r[10]),float(r[11]),float(r[12]),hb))
    return ticks
def shots(ticks):
    out=[];seen={}
    for i,t in enumerate(ticks):
        rd=t[0]
        for x,y,h,p in t[7]:
            k=(rd,round(h,5),round(p,3))
            if k not in seen:
                seen[k]=i
                if i<2 or ticks[i-1][0]!=rd: continue
                v=20-3*p
                ox,oy=x-math.sin(h)*v,y-math.cos(h)*v
                e=ticks[i-1]; e2=ticks[i-2]
                ex,ey=e[3];eh,ev=e[4],e[5]
                b0=math.atan2(ex-ox,ey-oy)
                lat=ev*math.sin(eh-b0); adv=ev*math.cos(eh-b0)
                off=math.atan2(math.sin(h-b0),math.cos(h-b0))
                d=1 if lat>=0 else -1
                mea=math.asin(min(1,8/v))
                gf=max(-1.3,min(1.3,d*off/mea))
                dist=math.hypot(ex-ox,ey-oy)
                wall=min(ex-18,782-ex,ey-18,582-ey)
                out.append((rd,gf,[abs(lat),adv*d if False else adv,dist,p,ev-e2[5],wall]))
    return out
def kd(gfs,g):
    return np.exp(-0.5*((gfs-g)/BW)**2).mean()+1e-6
def analyse(path):
    S=shots(read(path))
    if len(S)<60: return []
    rd=np.array([s[0] for s in S]);gf=np.array([s[1] for s in S]);F=np.array([s[2]+[np.random.randn()] for s in S])
    sd=F.std(axis=0)+1e-9
    rows=[]
    for i in range(len(S)):
        prev=np.where(rd<rd[i])[0]
        if len(prev)<80: continue
        base=kd(gf[prev],gf[i]);rec=[rd[i],math.log2(base)]
        for j in range(len(FEATS)+1):
            
            cols=[j] if j<len(FEATS) else list(range(len(FEATS)-1))
            d=(((F[prev][:,cols]-F[i,cols])/sd[cols])**2).sum(axis=1)
            nn=prev[np.argsort(d)[:K]]
            rec.append(math.log2(kd(gf[nn],gf[i]))-math.log2(base))
        rows.append(rec)
    return rows
if __name__=='__main__':
    d,opp=sys.argv[1],sys.argv[2];arms=sys.argv[3:]
    for arm in arms:
        rows=[];n=0
        for p in sorted(glob.glob(f'{d}/{opp}*-{arm}/truth.log.gz')):
            try: rows+=analyse(p);n+=1
            except (EOFError,OSError): pass
        R=np.array(rows)
        print(f'{opp} {arm}: {n} battles, {len(R)} shots; unconditional log2 density (higher = more predictable) by round band, then gain per feature over a random-number control (rnd: the control itself)')
        for lo,hi in((2,6),(7,15),(16,35)):
            m=(R[:,0]>=lo)&(R[:,0]<=hi)
            if m.sum()<30: continue
            print('  rounds %2d-%2d n=%5d base %.2f | '%(lo,hi,m.sum(),R[m,1].mean())+' '.join('%s %+.3f'%(f,R[m,2+k].mean()-(R[m,2+len(FEATS)-1].mean() if f!='rnd' else 0)) for k,f in enumerate(FEATS+['all'])))
