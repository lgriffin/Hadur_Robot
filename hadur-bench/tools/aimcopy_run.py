import pickle,math,sys,numpy as np
D=pickle.load(open('/tmp/rng/gx2.pkl','rb'))
def run(rows,lag,opt):
    pend=[]; lastb=0.0; out=[]
    F=np.zeros((len(rows),12));L=np.zeros((len(rows),2));n=0
    for i,rw in enumerate(rows):
        r,t0,p,fate,fa,alo,ahi,ta=rw[:8]; s=rw[18+17*lag:35+17*lag]
        dist,vel,acc,latf,advf,sb,sd,mv10,nd,ld,dref,cnt=s[:12]
        eP,eM=(s[12],s[13]) if not opt.get('nopre') else (s[14],s[15])
        v=20-3*p; bft=dist/v; mea=math.asin(8/v)
        tg=r*100000+t0-lag
        keep=[]
        for q in sorted(pend,key=lambda z:z[0]):
            if q[0]<=tg:
                F[n]=q[1];L[n]=(q[2],q[3]);n+=1; lastb=q[4]
            else: keep.append(q)
        pend=keep
        n2=ld
        if abs(vel)<1e-9 or (abs(acc)>1e-9 and acc*vel<0): n2=-ld
        ef,eb=(eP,eM) if n2>0 else (eM,eP)
        ef=max(ef,1e-3);eb=max(eb,1e-3)
        def gf(a):
            a=(a-dref)*n2
            return max(-2,min(2,a/ef if a>=0 else a/eb))
        f=np.array([(v-11)*0.498634741511018, (cnt*0.9)**0.3*0.43086611665152685, vel*latf*n2*0.23568295334651113, vel*advf*0.882655512591198, acc*n2*0.8972760202043474,
           1/(1+bft/20)*28.78541392094632, ef/mea*8.592643880128877, eb/mea*8.668220552408238, 1/(1+sb/(bft*0.25))*4.536114903395647, mv10*0.039429028096784675, lastb*n2*2.1975503992602103, s[16]/mea*n2*1.4058491908809632*opt.get('jw',1)])
        if opt.get('drop') is not None: f[opt['drop']]=0
        if opt.get('iv')==-1: alo,ahi=rw[10],rw[11]
        if opt.get('iv')==1: alo,ahi=rw[12],rw[13]
        g1,g2=sorted((gf(alo),gf(ahi)))
        if n>0:
            k=min(100,int(math.ceil(math.sqrt(n))))
            d=np.abs(F[:n]-f).sum(1)
            idx=np.argpartition(d,k-1)[:k] if k<n else np.arange(n)
            dd=d[idx]; o=np.sort(dd); m=min(11,len(o)); sc=m/max(o[:m].sum(),1e-20)
            w=np.exp(-0.5*(dd*sc)**2); w/=w.sum()
            lo=L[idx,0];hi=L[idx,1]; ok=~((hi<-1.01)|(lo>1.01))&(lo<hi)
            ev=sorted([(x,ww) for x,ww in zip(lo[ok],w[ok])]+[(x,-ww) for x,ww in zip(hi[ok],w[ok])])
            best=0;cur=0;bl=bh=None;op=False
            for x,ww in ev:
                if ww<0 and op: bh=x;op=False
                cur+=ww
                if cur>best: best=cur;op=True;bl=x
            if bl is None or bh is None: g=0.0
            else: g=max(-1,min(1,0.5*(bl+bh)))
            ang=(g*ef if g>=0 else g*eb)*n2
            out.append((r,p,fa-dref,ang,gf(fa),g,fate,n2,ld,t0,vel,acc,i,g1,g2,rw[14],rw[15],rw[16],ef,eb,dist,sb,rw[17],advf*vel))
        if fate in (0,3):
            pend.append((r*100000+ta,f,g1,g2,0.5*(g1+g2)*n2))
    return np.array(out)
if __name__=='__main__':
    nb=int(sys.argv[1]) if len(sys.argv)>1 else 4
    V=[('ivp',{'iv':1}),('ivp2',{'iv':-1}),('ivp_nopre',{'iv':1,'nopre':1})]
    for arm in ('c','bq'):
        for lag in (0,1,2):
            for name,opt in V:
                if lag!=1 and name!='base': continue
                cs=[];cg=[];ff=[];fp=[];cl=[]
                for b in D[arm][:nb]:
                    o=run(b,lag,opt); o=o[o[:,0]>=3]
                    cs.append(np.corrcoef(o[:,2],o[:,3])[0,1]); cg.append(np.corrcoef(o[:,4],o[:,5])[0,1])
                    ff.append((o[:,4]>0.6).mean()); fp.append((o[:,5]>0.6).mean()); cl.append((np.abs(o[:,2]-o[:,3])<0.02).mean())
                print(arm,lag,name,'corr angle %.3f gf %.3f  real fwd>0.6 %.3f copy %.3f  within .02 rad %.3f'%(np.mean(cs),np.mean(cg),np.mean(ff),np.mean(fp),np.mean(cl)),flush=True)
