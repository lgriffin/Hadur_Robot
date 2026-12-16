#!/usr/bin/env python3
"""Like-for-like check of the gun gate (ledger C6, read only). On exactly the shots of moz_gate (enemy under 30 ticks from its last shot, from the 3rd shot of a round), score three aims against where the enemy arrived (within 0.12 guess factor): the live gun's recorded aim, head-on, and a peak-of-kNN replay on the live gun's own feature definitions (GunFormula: flight time, speed, lateral share, advancing, acceleration, orbital wall ahead and behind, time since speed change; its weights; fixed [0,1] scaling, no battle-wide standardisation; neighbours from earlier rounds only).
python3 -I moz_like.py BATTLES_DIR OPP_PREFIX arm1 arm2 ..."""
import sys,glob,gzip,math
import numpy as np
BW=0.12;grid=np.linspace(-1,1,81);WT=np.array([3,4,3,2,2,4,2,3.0])
def read(path):
    T=[]
    with gzip.open(path,'rt') as fh:
        try:
            for line in fh:
                if not line.startswith('T,'):continue
                r=line.rstrip('\n').split(',');hb=[];eb=[]
                for f in ' '.join(r[13:]).split():
                    o,x,y,h,p=f.split(':');(hb if o=='H' else eb).append((float(x),float(y),float(h),float(p)))
                T.append((int(r[1]),int(r[2]),(float(r[3]),float(r[4])),(float(r[8]),float(r[9])),float(r[10]),float(r[11]),hb,eb))
        except EOFError:pass
    return T
def orbit(ox,oy,ex,ey,sign,mea):
    r=math.hypot(ex-ox,ey-oy);a0=math.atan2(ex-ox,ey-oy)
    for k in range(1,60):
        a=a0+sign*k*0.02;x=ox+r*math.sin(a);y=oy+r*math.cos(a)
        if x<18 or x>782 or y<18 or y>582:return min(1.0,(k-1)*0.02/mea)
    return 1.0
def shots(path):
    T=read(path);out=[];seen=set();ls=-999;rd0=-1;ebs=set();ss=[0]*len(T);vch=[0]*len(T);lc=0
    for i,t in enumerate(T):
        if t[0]!=rd0:rd0=t[0];ls=-999;ebs=set();lc=i
        for x,y,h,p in t[7]:
            k=(t[0],round(h,4),round(p,3))
            if k not in ebs:ebs.add(k);ls=i
        ss[i]=i-ls
        if i>0 and T[i-1][0]==t[0] and abs(t[5]-T[i-1][5])>0.5:lc=i
        vch[i]=i-lc
    for i,t in enumerate(T):
        for x,y,h,p in t[6]:
            k=(t[0],round(h,5),round(p,3))
            if k in seen:continue
            seen.add(k)
            if i<2 or T[i-1][0]!=t[0]:continue
            v=20-3*p;ox,oy=x-math.sin(h)*v,y-math.cos(h)*v
            e=T[i-1];ex,ey=e[3];eh,ev=e[4],e[5];b0=math.atan2(ex-ox,ey-oy)
            lat=ev*math.sin(eh-b0);adv=ev*math.cos(eh-b0);d=1 if lat>=0 else -1;mea=math.asin(min(1,8/v))
            off=math.atan2(math.sin(h-b0),math.cos(h-b0));fired=max(-1.3,min(1.3,d*off/mea))
            arr=None
            for j in range(i,min(len(T),i+120)):
                if T[j][0]!=t[0]:break
                px,py=T[j][3]
                if math.hypot(px-ox,py-oy)<=v*(j-i+1):
                    a=math.atan2(px-ox,py-oy);o2=math.atan2(math.sin(a-b0),math.cos(a-b0));arr=max(-1.3,min(1.3,d*o2/mea));break
            if arr is None:continue
            dist=math.hypot(ex-ox,ey-oy);ft=min(dist/v,91)
            f=np.array([ft/91,(abs(ev)+0.1)/8.1,abs(math.sin(eh-b0)),(1-math.cos(eh-b0))/2,(max(-1,min(1,(ev-T[i-2][5])/(1 if ev*T[i-2][5]>=0 and abs(ev)>=abs(T[i-2][5]) else 2)))+1)/2,
                        orbit(ox,oy,ex,ey,d,mea),orbit(ox,oy,ex,ey,-d,mea),min(1,vch[i-1]/max(ft,1))])
            out.append((t[0],arr,fired,f,ss[i-1]))
    return out
def pk(a):return grid[np.exp(-0.5*((grid[:,None]-a[None,:])/BW)**2).sum(1).argmax()]
if __name__=='__main__':
    d,pre=sys.argv[1],sys.argv[2]
    for arm in sys.argv[3:]:
        R={}
        for p in sorted(glob.glob('%s/%s*-%s/truth.log.gz'%(d,pre,arm))):
            S=shots(p)
            if len(S)<100:continue
            rd=np.array([s[0] for s in S]);a=np.array([s[1] for s in S]);fi=np.array([s[2] for s in S]);F=np.array([s[3] for s in S]);ss=np.array([s[4] for s in S])
            for i in range(len(S)):
                if ss[i]>=30:continue
                pv=np.where(rd<rd[i])[0]
                if len(pv)<100:continue
                R.setdefault('live gun recorded aim',[]).append(abs(a[i]-fi[i])<BW)
                R.setdefault('head-on',[]).append(abs(a[i])<BW)
                dd=np.sqrt((((F[pv]-F[i])*WT)**2).sum(1))
                for K in(30,100):
                    nn=pv[np.argsort(dd)[:K]];R.setdefault('kNN peak, live features, K=%d'%K,[]).append(abs(a[i]-pk(a[nn]))<BW)
        print(pre,arm,'shots',len(R.get('head-on',[])));
        for k,v in R.items():print('   %-34s %.3f'%(k,np.mean(v)))
