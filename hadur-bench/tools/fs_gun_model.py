# Offline model of Firestarter 2.0f's gun built from its stated structure (13 features at fixed scalings, Manhattan metric,
# a wave every tick, learning from virtual waves only, K=clamp(ceil sqrt N,1,30), window 9999, 51 guess-factor bins,
# Cauchy kernel 1/(1+u^2) with u = bin gap / neighbour half-width, single peak bin). Own implementation, replayed on truth
# logs of our master battles. Gate = real hits flagged by the model's guess factor v the best fixed one.
# Approximations: wave power by the distance rule only (no energy terms); "GF of nearest in-flight wave" taken on the
# wave 10 ticks old; wall angle taken to the nearest wall point.
# usage: fs_gun_model.py PICKLE_OF_REAL_ROWS BATTLES_DIR ARM NBATTLES STRIDE
import sys,math,glob,os,pickle,multiprocessing
import numpy as np
sys.path.insert(0,os.path.dirname(os.path.abspath(__file__)))
import wm_gun_model as wm
lim=wm.lim
NB=51;BINS=np.linspace(-1,1,NB)
def build(path,real_t):
    R=wm.rows_for(path); out={}
    shots=0
    for r in sorted(R):
        tb=R[r]; ts=sorted(tb); locs=[]; lastv=0.0; lastlat=0.0; tsdec=0; ms=0.0; odir=1
        rt=sorted(real_t.get(r,[])); ri=0; lastshot=-999
        waves=[]
        for t in ts:
            mx,my,mh,mv,me,ex,ey,eh,ev,ee=tb[t]
            locs.append((mx,my))
            ab=math.atan2(mx-ex,my-ey); d=math.hypot(mx-ex,my-ey)
            off=(mh-ab)%(2*math.pi); latv=mv*math.sin(off); advv=-mv*math.cos(off)
            if latv!=0: odir=1 if latv>0 else -1
            tsdec=0 if abs(mv)<abs(lastv) else tsdec+1
            ms=ms*0.9+abs(mv); lat_acc=latv-lastlat; lastv=mv; lastlat=latv
            while ri<len(rt) and rt[ri]<=t: lastshot=rt[ri]; ri+=1; shots+=1
            p=2.999 if d<140 else 1.99
            v=20-3*p; mea=math.asin(8/v); bft=d/v
            fw=wm.walldist(d,ab,odir,ex,ey)/mea; rw=wm.walldist(d,ab,-odir,ex,ey)/mea
            dl,dr,db,dt=mx-18,800-18-mx,my-18,600-18-my; m=min(dl,dr,db,dt)
            wang={dl:math.pi*1.5,dr:math.pi*0.5,db:math.pi,dt:0.0}[m]
            wa=wm.norm(wang-ab)
            waves.append(dict(t=t,ab=ab,d=d,dir=odir,p=p,v=v,mea=mea,bft=bft,ex=ex,ey=ey,mx=mx,my=my,lat_acc=lat_acc,advv=advv,tsdec=tsdec,ms=ms,
                fw=fw,rw=rw,wa=wa,latv=latv,since=t-lastshot,shots=shots))
        for w in waves: wm_interval(w,tb)
        out[r]=waves
    return out
def wm_interval(w,tb):
    v=w['v'];mea=w['mea'];t0=w['t'];lo=9e9;hi=-9e9;tp=None
    for T in range(t0+1,t0+160):
        if T not in tb: break
        m=tb[T]; d=v*(T-t0)
        px=wm.PX+m[0]-w['ex'];py=wm.PY+m[1]-w['ey']; dd=np.hypot(px,py)
        if (d-v)>dd.max(): tp=T;break
        if d<dd.min(): continue
        msk=(dd<=d)&(dd>=d-v)
        if msk.any():
            aa=np.arctan2(px[msk],py[msk])-w['ab']; aa=(aa+np.pi)%(2*np.pi)-np.pi
            g=aa*w['dir']/mea; lo=min(lo,g.min());hi=max(hi,g.max())
    w['lo']=lo;w['hi']=hi;w['tp']=tp
def vec(w,curgf):
    return np.array([1/(1+w['bft']/10),w['lat_acc']/4,w['advv']/16,1/(1+w['tsdec']/7),w['ms']/80,lim(0,w['fw'],1.5),lim(0,w['rw'],1.5),
        w['dir']*math.sin(w['wa'])/2,math.cos(w['wa'])/2,1/(1+w['shots']/250),curgf/2,1/(1+w['since']/25),w['latv']/8])
def replay(args):
    path,rows,stride=args
    real_t={}
    for rw in rows: real_t.setdefault(int(rw[0]),[]).append(int(rw[1])+1)
    WD=build(path,real_t)
    CAP=9999; F=np.zeros((CAP,13)); G=np.zeros(CAP); HW=np.zeros(CAP); n=0; head=0
    rows_by_r={}
    for rw in rows: rows_by_r.setdefault(int(rw[0]),[]).append(rw)
    res=[]; cnt=0
    for r in sorted(WD):
        waves=WD[r]; bytick={w['t']:w for w in waves}
        learn=sorted([w for w in waves if w['tp'] is not None and w['lo']<=w['hi']],key=lambda w:w['tp'])
        li=0
        for rw in sorted(rows_by_r.get(r,[]),key=lambda z:z[1]):
            t0=int(rw[1])
            while li<len(learn) and learn[li]['tp']<t0:
                w=learn[li]; li+=1
                old=bytick.get(w['t']-10); gf=0.0
                F[head]=vec(w,0.0); G[head]=0.5*(w['lo']+w['hi']); HW[head]=max(0.5*(w['hi']-w['lo']),0.05)
                head=(head+1)%CAP; n=min(n+1,CAP)
            cnt+=1
            if cnt%stride: continue
            w=bytick.get(t0)
            if w is None or n<50 or r<2: continue
            p=rw[2]; fate=rw[3]; fa=rw[4]
            k=int(lim(1,math.ceil(math.sqrt(n)),30))
            f=vec(w,0.0); d=np.abs(F[:n]-f).sum(1); idx=np.argpartition(d,k-1)[:k] if k<n else np.arange(n)
            u=(BINS[None,:]-G[idx][:,None])/HW[idx][:,None]; sc=(1/(1+u*u)).sum(0); g=BINS[int(np.argmax(sc))]
            v=20-3*p; mea=math.asin(8/v); dirn=w['dir']
            a1,a2=sorted((rw[5]*dirn/mea,rw[6]*dirn/mea))
            res.append((r,fate,g,a1,a2,fa*dirn/mea,p))
    return np.array(res)
if __name__=='__main__':
    D=pickle.load(open(sys.argv[1],'rb'))['c']
    bd,arm,nb,stride=sys.argv[2],sys.argv[3],int(sys.argv[4]),int(sys.argv[5])
    fs=[os.path.dirname(f)+'/truth.log.gz' for f in sorted(glob.glob(bd+'/*-'+arm+'/arm-row.tsv'))][:nb]
    with multiprocessing.Pool(2) as pl: out=pl.map(replay,[(f,D[i],stride) for i,f in enumerate(fs)])
    o=np.concatenate([x for x in out if len(x)])
    fate=o[:,1];g=o[:,2];a1=o[:,3];a2=o[:,4];hit=fate==1
    inside=(g>=a1)&(g<=a2); grid=np.linspace(-1,1,101)
    fx=max(((a1<=x)&(x<=a2)).mean() for x in grid); fh=max(((a1<=x)&(x<=a2))[hit].mean() for x in grid)
    print('bullets',len(o),'hits',int(hit.sum()))
    print('corr fired GF v model GF %.3f'%np.corrcoef(o[:,5],o[:,2])[0,1])
    print('model inside arrival interval %.3f  best fixed %.3f'%(inside.mean(),fx))
    print('hits flagged: model %.3f  fixed %.3f  ratio %.2f'%(inside[hit].mean(),fh,inside[hit].mean()/fh))
    print('hit rate flagged %.3f not %.3f'%(hit[inside].mean(),hit[~inside].mean()))
