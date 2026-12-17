# raw inputs per ScalarR real bullet for the offline copy (v2: escape angles by a driven simulation)
import sys,glob,math,collections,multiprocessing,pickle,os,gzip
sys.path.insert(0,'/home/user/Hadur_Robot/hadur-bench/tools')
import cover_read as cr
import numpy as np
_e=np.linspace(-18,18,37)
PX=np.concatenate([_e,_e,np.full(37,-18.0),np.full(37,18.0)]);PY=np.concatenate([np.full(37,-18.0),np.full(37,18.0),_e,_e])
W,H=800.0,600.0
def norm(a):
    while a>math.pi:a-=2*math.pi
    while a<-math.pi:a+=2*math.pi
    return a
def wdist(x,y,h,m=18.1):
    dx,dy=math.sin(h),math.cos(h);best=1e9
    if dx>1e-12:best=min(best,(W-m-x)/dx)
    elif dx<-1e-12:best=min(best,(m-x)/dx)
    if dy>1e-12:best=min(best,(H-m-y)/dy)
    elif dy<-1e-12:best=min(best,(m-y)/dy)
    return best
def step(x,y,h,v,turn,dirn,maxv):
    lim=math.radians(10-0.75*abs(v)); h+=max(-lim,min(lim,turn))
    if dirn==0:
        v=math.copysign(max(0,abs(v)-2),v)
    elif v*dirn>=0:
        s=abs(v)
        if s>maxv: s=max(maxv,s-2)
        else: s=min(maxv,s+1)
        v=dirn*s
    else:
        s=abs(v)
        if s>=2: v=-dirn*(s-2)
        else: v=dirn*min(maxv,(1-s/2))
    x+=v*math.sin(h);y+=v*math.cos(h)
    x=min(max(x,18),W-18);y=min(max(y,18),H-18)
    return x,y,h,v
def smooth(tx,ty,px,py,n):
    d4=None;X=W-19;Y=H-19
    for _ in range(4):
        if tx<19:
            if d4 is None:d4=(tx-px)**2+(ty-py)**2
            tx=19;dx=px-19;ty=py+n*math.sqrt(max(0,d4-dx*dx));continue
        if tx>X:
            if d4 is None:d4=(tx-px)**2+(ty-py)**2
            tx=X;dx=X-px;ty=py-n*math.sqrt(max(0,d4-dx*dx));continue
        if ty<19:
            if d4 is None:d4=(tx-px)**2+(ty-py)**2
            dy=py-19;tx=px-n*math.sqrt(max(0,d4-dy*dy));ty=19;continue
        if ty>Y:
            if d4 is None:d4=(tx-px)**2+(ty-py)**2
            dy=Y-py;tx=px+n*math.sqrt(max(0,d4-dy*dy));ty=Y;continue
        break
    return tx,ty
def esc2(x,y,h,v,sx,sy,bs,n,pre):
    if pre: x,y,h,v=step(x,y,h,v,0,0,0)
    b0=math.atan2(x-sx,y-sy); rad=bs; k=0
    while rad*rad<=(x-sx)**2+(y-sy)**2 and k<200:
        k+=1
        a=b0+n*math.pi/2
        tx,ty=smooth(x+120*math.sin(a),y+120*math.cos(a),x,y,n)
        d3=math.atan2(tx-x,ty-y);d4=math.hypot(tx-x,ty-y)
        if d4>1:
            d7=h;d8=norm(d3-d7);n2=1
            if abs(d8)>math.pi/2: d7+=math.pi;d8=norm(d3-d7);n2=-1
            if n2*v<0:
                if abs(v)>2:
                    lim=math.radians(10-0.75*abs(v));d9=d7+max(-lim,min(lim,d8))
                    d10=wdist(x,y,d9+math.pi);s=abs(v);n3=int(s//2)
                    if max(0,(s-1-n3)*n3)>d10:d8=0
                x,y,h,v=step(x,y,h,v,d8,n2,8)
            else:
                d16=abs(min(d4,wdist(x,y,d7)))
                if d16<20:
                    n4=int((math.sqrt(d16*4+1)-1)/2);mv=min(8,n4+d16/(n4+1))
                else: mv=8
                if d16==0:mv=0
                x,y,h,v=step(x,y,h,v,d8,n2,mv)
        else: x,y,h,v=step(x,y,h,v,0,0,0)
        rad+=bs
    return abs(norm(math.atan2(x-sx,y-sy)-b0))
def an(path):
    cr.STATE.clear(); rounds=cr.read_battle(path); rows=[]
    EN={}
    for line in gzip.open(path,'rt'):
        if line.startswith('T,'):
            q=line.split(',',9); EN[(int(q[1]),int(q[2]))]=float(q[7])
    st=dict(cr.STATE); ourcnt=0
    for r,ticks in sorted(rounds.items()):
        bl=cr.track(ticks); tb={t:(me,en) for t,me,en,_ in ticks}
        ends=collections.defaultdict(list)
        for b in bl:
            if b['end_t'] is not None: ends[(b['owner'],b['end_t'])].append(b)
        ours=sorted(b['born'] for b in bl if b['owner']=='H')
        ts=sorted(tb)
        rec={}; vdir=1; sbrake=0; sdir=0; ldir=1; pv=0.0
        for t in ts:
            hd,vel=st.get((r,t),(0.0,0.0)); me,en=tb[t]
            acc=vel-pv
            nd=vdir if abs(vel)<1e-9 else (1 if vel>0 else -1)
            sdir=0 if nd*vdir<0 else sdir+1
            sg=(1 if acc>1e-9 else (-1 if acc<-1e-9 else 0))
            sbrake=0 if sg*nd<0 else sbrake+1
            vdir=nd; pv=vel
            brg=math.atan2(me[0]-en[0],me[1]-en[1]); latv=-math.sin(norm(brg-hd))*vel
            if latv>1e-12: ldir=1
            elif latv<-1e-12: ldir=-1
            rec[t]=(hd,vel,acc,sbrake,sdir,nd,ldir)
        import bisect
        for b in sorted([x for x in bl if x['owner']=='E' and x['end_t'] is not None],key=lambda x:x['born']):
            t0=b['born']-1
            if t0 not in tb or t0-3 not in tb or b['born'] not in tb: continue
            p=b['p']; v=20-3*p; ux,uy=math.sin(b['h']),math.cos(b['h'])
            ox,oy=b['path'][0][1]-ux*v,b['path'][0][2]-uy*v
            ref=math.atan2(tb[t0][0][0]-ox,tb[t0][0][1]-oy); ta=None; iv=[[None,None] for _ in range(3)]
            for t in range(t0+1,t0+90):
                if t not in tb: break
                me=tb[t][0]; d=math.hypot(me[0]-ox,me[1]-oy)
                if v*(t-t0+1)<d-26: continue
                if v*(t-t0-2)>d+26: break
                px=PX+me[0]-ox;py=PY+me[1]-oy;dd=np.hypot(px,py);aa=np.arctan2(px,py)-ref
                aa=(aa+np.pi)%(2*np.pi)-np.pi
                for j,off in enumerate((2,0,1)):
                    rad=v*(t-t0+off); m=(dd<=rad)&(dd>=rad-v)
                    if m.any():
                        a1=aa[m].min();a2=aa[m].max()
                        iv[j][0]=a1 if iv[j][0] is None else min(iv[j][0],a1); iv[j][1]=a2 if iv[j][1] is None else max(iv[j][1],a2)
                if ta is None and v*(t-t0)>=d: ta=t
            lo_,hi_=iv[1]
            if iv[0][0] is None or iv[2][0] is None: continue
            if lo_ is None or ta is None: continue
            last=b['path'][-1];et=b['end_t'];fate=0
            for x in ends.get(('H',et),[]):
                ol=x['path'][-1]
                if math.hypot(ol[1]-last[1],ol[2]-last[2])<25: fate=2;break
            if fate==0 and last[0] in tb:
                me2=tb[last[0]][0]
                if math.hypot(last[1]-me2[0],last[2]-me2[1])<=v+26:
                    for tt in (et-1,et,et+1,et+2):
                        a_=EN.get((r,tt-1));b_=EN.get((r,tt))
                        if a_ is not None and b_ is not None and a_-b_>=4*p-0.02: fate=1
            nrev=0;trev=-1;mins=9.0;pvs=rec[t0][5]
            for t in range(t0+1,ta+1):
                if t not in rec: break
                if rec[t][5]*pvs<0:
                    nrev+=1;pvs=rec[t][5]
                    if trev<0: trev=t-t0
                mins=min(mins,abs(rec[t][1]))
            out=[r,t0,p,fate,norm(b['h']-ref),lo_,hi_,ta,ox,oy,iv[0][0],iv[0][1],iv[2][0],iv[2][1],nrev,trev,mins,math.hypot(tb[ta][0][0]-ox,tb[ta][0][1]-oy)-math.hypot(tb[t0][0][0]-ox,tb[t0][0][1]-oy)]
            for lag in (0,1,2):
                t=t0-lag; me=tb[t][0]; en=tb[t][1]; hd,vel,acc,sbrake,sdir,nd,ldir=rec[t]
                brg=math.atan2(me[0]-en[0],me[1]-en[1]); dist=math.hypot(me[0]-en[0],me[1]-en[1])
                rel=norm(brg-hd); latf=-math.sin(rel); advf=math.cos(rel)
                q=tb.get(t-10); mv10=math.hypot(me[0]-q[0][0],me[1]-q[0][1]) if q else 0.0
                # wave source: its place one tick later if known, else now
                sx,sy=(tb[t+1][1][0],tb[t+1][1][1]) if t+1 in tb else (en[0],en[1])
                g2c=math.atan2(me[0]-sx,me[1]-sy)
                cnt=ourcnt+bisect.bisect_right(ours,t)
                e=[esc2(me[0],me[1],hd,vel,sx,sy,v,n,pre) for pre in (1,0) for n in (1,-1)]
                jj=0.0;k=0;lastq=None
                while k<120:
                    k+=1
                    if t+k not in tb: break
                    q2=tb[t+k][1]; lastq=q2
                    if v*(k+1)>math.hypot(q2[0]-me[0],q2[1]-me[1]): break
                if lastq is not None: jj=norm(math.atan2(lastq[0]-me[0],lastq[1]-me[1])-math.atan2(en[0]-me[0],en[1]-me[1]))
                out+=[dist,vel,acc,latf,advf,sbrake,sdir,mv10,nd,ldir,norm(g2c-ref),cnt]+e+[jj]
            rows.append(out)
        ourcnt+=len(ours)
    return rows
if __name__=='__main__':
    out={}
    for spec in sys.argv[2:]:
        d,arm,n=spec.split(':')
        fs=[os.path.dirname(f)+'/truth.log.gz' for f in sorted(glob.glob(d+'/*-'+arm+'/arm-row.tsv'))][:int(n)]
        with multiprocessing.Pool(4) as pl: rs=pl.map(an,fs)
        out[arm]=rs; print(arm,len(fs),sum(len(x) for x in rs),flush=True)
    pickle.dump(out,open(sys.argv[1],'wb'))
