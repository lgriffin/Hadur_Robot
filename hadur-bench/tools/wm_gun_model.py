# Offline model of Wintermute 0.8's gun built from its own structure (study of its source; own implementation):
# a wave every tick, ten features at its own scalings, Manhattan nearest ceil(sqrt n) up to 100, flat weights,
# densest overlap of the stored guess-factor ranges. Replayed on truth logs of our master battles; gate = real hits
# flagged by the model's guess factor v the best fixed one.
# usage: wm_gun_model.py PICKLE_OF_REAL_ROWS BATTLES_DIR OPP_PREFIX ARM NBATTLES
import sys,math,gzip,glob,os,pickle,multiprocessing
import numpy as np
_e=np.linspace(-18,18,37)
PX=np.concatenate([_e,_e,np.full(37,-18.0),np.full(37,18.0)]);PY=np.concatenate([np.full(37,-18.0),np.full(37,18.0),_e,_e])
W,H=800.0,600.0
def norm(a): return (a+math.pi)%(2*math.pi)-math.pi
def wallbit(to,ed,ea,od):
    if ed<=to: return 1e9
    wa=math.acos(max(-1,min(1,-od*to/ed)))+od*math.pi/2
    return (od*(wa-ea))%(2*math.pi)
def walldist(ed,ea,od,fx,fy):
    N=H-18;E=W-18;S=18;Wm=18
    return min(wallbit(N-fy,ed,ea-math.pi/2,od),wallbit(E-fx,ed,ea+math.pi,od),wallbit(fy-S,ed,ea+math.pi/2,od),wallbit(fx-Wm,ed,ea,od))
def lim(a,v,b): return max(a,min(b,v))
def rows_for(path):
    R={}
    for ln in gzip.open(path,'rt'):
        if ln[0]!='T' or ln[1]!=',': continue
        q=ln.split(',',13)
        R.setdefault(int(q[1]),{})[int(q[2])]=tuple(float(x) for x in q[3:13])
    return R
def feats(st,t,p,lastdir_state):
    # st: tick tuple (mx,my,mh,mv,me,ex,ey,eh,ev,ee) ; features of Wintermute's view at tick t
    pass
def wave_data(path):
    R=rows_for(path); out={}
    for r,tb in R.items():
        ts=sorted(tb); locs=[]; lastdir=1; lastv=0.0; tsd=0; tsdec=0; curGF=0.0
        waves=[]
        for t in ts:
            mx,my,mh,mv,me,ex,ey,eh,ev,ee=tb[t]
            locs.append((mx,my))
            ab=math.atan2(mx-ex,my-ey); d=math.hypot(mx-ex,my-ey)
            off=(mh-ab)%(2*math.pi)
            latv=mv*math.sin(off); advv=-mv*math.cos(off)
            direction=math.copysign(1,latv) if latv!=0 else lastdir
            lastdir=direction
            acc=1
            if abs(mv)>abs(lastv): acc=2
            elif abs(mv)<abs(lastv): acc=0
            tsd+=1
            tsdec=0 if acc==0 else tsdec+1
            d10=math.hypot(mx-locs[max(0,len(locs)-1-10)][0],my-locs[max(0,len(locs)-1-10)][1])
            lastv=mv
            rammer=d<100
            pw=3.0 if rammer else max(0.1,min(2.0,min(ee/12,me/2)))
            waves.append(dict(t=t,ab=ab,d=d,dir=direction,acc=acc,tsd=tsd,tsdec=tsdec,d10=d10,latv=latv,advv=advv,pw=pw,ex=ex,ey=ey,mx=mx,my=my))
        # intervals
        for w in waves:
            t0=w['t']; v=20-3*w['pw']; mea=math.asin(8/v); lo=9e9; hi=-9e9; tp=None
            for T in range(t0+1,t0+160):
                if T not in tb: break
                m=tb[T]; d=v*(T-t0)
                px=PX+m[0]-w['ex'];py=PY+m[1]-w['ey']; dd=np.hypot(px,py)
                if (d-v)>dd.max(): tp=T;break
                if d<dd.min(): continue
                msk=(dd<=d)&(dd>=d-v)
                if msk.any():
                    aa=np.arctan2(px[msk],py[msk])-w['ab']; aa=(aa+np.pi)%(2*np.pi)-np.pi
                    g=aa*w['dir']/mea
                    lo=min(lo,g.min());hi=max(hi,g.max())
            w['lo']=lo;w['hi']=hi;w['tp']=tp;w['mea']=mea
        out[r]=waves
    return out
def vec(w,pw,cur):
    v=20-3*pw; mea=math.asin(8/v); bft=w['d']/v
    fw=walldist(w['d'],w['ab'],w['dir'],w['ex'],w['ey'])/mea
    rw=walldist(w['d'],w['ab'],-w['dir'],w['ex'],w['ey'])/mea
    return np.array([abs(w['latv']/8)*10,lim(0,w['advv']/16+0.5,1)*2,lim(0,w['d']/900,1)*5,w['acc']/2.0*10,lim(0,w['d10']/80,1)*3,
        lim(0,fw/1.5,1)*5,lim(0,rw,1)*2,1/(1+2*w['tsd']/bft)*3,1/(1+2*w['tsdec']/bft)*3,lim(0,cur+1,2)/2*3])
def peak(lo,hi):
    ev=sorted([(x,1) for x in lo]+[(x,-1) for x in hi])
    val=0;best=0;bi=0
    for i in range(len(ev)-1):
        val+=ev[i][1]
        if val>=best: best=val;bi=i
    return 0.5*(ev[bi][0]+ev[bi+1][0])
def replay(args):
    path,rows=args
    WD=wave_data(path)
    tree=[];F=np.zeros((0,10));LO=[];HI=[];res=[]
    Fl=[];cur=0.0
    # learn schedule per round in order
    rows_by_r={}
    for rw in rows: rows_by_r.setdefault(int(rw[0]),[]).append(rw)
    for r in sorted(WD):
        waves=WD[r]; bytick={w['t']:w for w in waves}
        learn=sorted([w for w in waves if w['tp'] is not None and w['lo']<=w['hi']],key=lambda w:w['tp'])
        li=0; curgf=0.0
        for rw in sorted(rows_by_r.get(r,[]),key=lambda z:z[1]):
            t0=int(rw[1]); p=rw[2]; fate=rw[3]; fa=rw[4]; alo=rw[10] if False else rw[5]
            while li<len(learn) and learn[li]['tp']<t0:
                w=learn[li]; li+=1
                curgf=lim(-1,0.5*(w['lo']+w['hi']),1)
                Fl.append(vec(w,w['pw'],curgf)); LO.append(w['lo']); HI.append(w['hi'])
            w=bytick.get(t0)
            if w is None or len(Fl)<20 or r<3: continue
            if len(Fl)>len(F): F=np.array(Fl)
            n=len(F); k=min(100,int(math.ceil(math.sqrt(n))))
            f=vec(w,p,curgf)
            d=np.abs(F-f).sum(1); idx=np.argpartition(d,k-1)[:k] if k<n else np.arange(n)
            g=peak(np.array(LO)[idx],np.array(HI)[idx])
            v=20-3*p; mea=math.asin(8/v); dirn=w['dir']
            # real arrival interval in this frame: rw[5],rw[6] are angle offsets (iv[1]) from ref bearing
            a1,a2=sorted((rw[5]*dirn/mea,rw[6]*dirn/mea))
            res.append((r,fate,g,a1,a2,fa*dirn/mea,p))
    return np.array(res)
if __name__=='__main__':
    D=pickle.load(open(sys.argv[1],'rb'))['c']
    bd,opp,arm,nb=sys.argv[2],sys.argv[3],sys.argv[4],int(sys.argv[5])
    fs=[os.path.dirname(f)+'/truth.log.gz' for f in sorted(glob.glob(bd+'/'+opp+'-*-'+arm+'/arm-row.tsv'))][:nb]
    with multiprocessing.Pool(4) as pl: out=pl.map(replay,[(f,D[i]) for i,f in enumerate(fs)])
    o=np.concatenate([x for x in out if len(x)])
    pickle.dump(o,open(sys.argv[1]+'.model','wb'))
    fate=o[:,1];g=o[:,2];a1=o[:,3];a2=o[:,4];hit=fate==1
    inside=(g>=a1)&(g<=a2)
    grid=np.linspace(-1,1,101)
    fx=max(((a1<=x)&(x<=a2)).mean() for x in grid); fh=max(((a1<=x)&(x<=a2))[hit].mean() for x in grid)
    print('bullets',len(o),'hits',int(hit.sum()))
    print('corr fired GF v model GF %.3f'%np.corrcoef(o[:,5],o[:,2])[0,1])
    print('model inside arrival interval %.3f  best fixed %.3f'%(inside.mean(),fx))
    print('hits flagged: model %.3f  fixed %.3f  ratio %.2f'%(inside[hit].mean(),fh,inside[hit].mean()/fh))
    print('hit rate flagged %.3f not %.3f'%(hit[inside].mean(),hit[~inside].mean()))
