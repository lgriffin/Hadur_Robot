import gzip,sys,math,glob,collections
BASE=sys.argv[1] if len(sys.argv)>1 else 'hadur-bench/work/wf4/battles'
OPP=sys.argv[2] if len(sys.argv)>2 else 'cb.fire.Firestarter_2.0f'
import numpy as np
def seg_hit(x0,y0,x1,y1,ax,ay,bx,by):
    # bullet segment against our 36 px box at either snapshot (engine box is 18 px half-width)
    for (cx,cy) in ((ax,ay),(bx,by)):
        for k in range(0,9):
            px=x0+(x1-x0)*k/8; py=y0+(y1-y0)*k/8
            if abs(px-cx)<=18 and abs(py-cy)<=18: return True
    return False
CENS=collections.Counter()
def run(arm):
    hist=collections.defaultdict(lambda:[0,0]); n=0;nh=0
    lat=collections.defaultdict(lambda:[0,0])
    for f in sorted(glob.glob(f'{BASE}/{OPP}-*-{arm}/truth.log.gz')):
        live={}  # key->(x,y,h,p,origin,me_at_fire,en_at_fire,aim)
        prevme=None; rnd=None; tick_prev=None; mes={}
        for ln in gzip.open(f,'rt'):
            p=ln.rstrip('\n').split(',')
            if p[0]!='T': continue
            r=int(p[1]); t=int(p[2])
            if r!=rnd:
                CENS[arm]+=sum(1 for v in live.values() if v[4][0]>=100); live={}; rnd=r; prev=None
            mx,my=float(p[3]),float(p[4]); ex,ey=float(p[8]),float(p[9])
            mv=float(p[6]); mh=float(p[5])
            if prev is None: prev=(mx,my,ex,ey,mv,mh)
            pmx,pmy,pex,pey,pmv,pmh=prev
            prev=(mx,my,ex,ey,mv,mh)
            bl=[b for b in ' '.join(p[13:]).split() if b[0]=='E']
            cur=[]
            for b in bl:
                q=b.split(':'); cur.append((float(q[1]),float(q[2]),float(q[3]),float(q[4])))
            # match
            new={}
            used=set()
            for k,(x,y,h,pw,info) in live.items():
                v=20-3*pw; nx=x+math.sin(h)*v; ny=y+math.cos(h)*v
                best=None
                for i,c in enumerate(cur):
                    if i in used: continue
                    if abs(c[2]-h)<1e-3 and abs(c[3]-pw)<1e-3 and abs(c[0]-nx)<2 and abs(c[1]-ny)<2:
                        best=i;break
                if best is None:
                    # vanished: hit if predicted pos within box of me
                    if seg_hit(x,y,nx,ny,pmx,pmy,mx,my) and info[0]>=100:
                        info[1]['hit']=True
                    info[2](info[1])
                else:
                    used.add(best); c=cur[best]; new[len(new)+1000000*t+best]=(c[0],c[1],c[2],c[3],info)
            for i,c in enumerate(cur):
                if i in used: continue
                # fresh bullet; origin ~ enemy pos
                dist=math.hypot(pmx-pex,pmy-pey)
                if dist<100: 
                    new[('d',t,i)]=(c[0],c[1],c[2],c[3],(0,{},lambda d:None)); continue
                bear=math.atan2(pmx-pex,pmy-pey)
                v=20-3*c[3]; mea=math.asin(8/v)
                off=(c[2]-bear+math.pi)%(2*math.pi)-math.pi
                # lat dir of us relative to enemy at fire
                lv=pmv*math.sin(pmh-bear)
                ld=1 if lv>=0 else -1
                gf=max(-1.5,min(1.5,off/mea*ld))
                d={'gf':gf,'hit':False,'lat':ld,'dist':dist}
                def fin(d,hist=hist):
                    k=round(d['gf']*5)/5
                    hist[k][0]+=1; hist[k][1]+=d['hit']
                new[('b',t,i)]=(c[0],c[1],c[2],c[3],(dist,d,fin))
            live=new
    return hist
for arm in ['c','bm']:
    h=run(arm)
    tot=sum(v[0] for v in h.values()); th=sum(v[1] for v in h.values())
    print(arm,'censored at round end',CENS[arm]); print(arm,'bullets',tot,'hits',th,'rate %.2f'%(100*th/tot))
    for k in sorted(h): print('  gf %+.1f n %6d share %5.1f%% hit %5.2f%%'%(k,h[k][0],100*h[k][0]/tot,100*h[k][1]/max(1,h[k][0])))
