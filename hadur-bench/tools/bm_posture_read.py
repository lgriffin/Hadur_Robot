# Posture read of master v a hybrid arm on one robot from truth logs (enemy bullets by wall distance and range, hit when our energy falls by the bullet damage within 2 ticks).
# Usage: python3 bm_posture_read.py work/X/battles   (arms c and bm, Firestarter paths as written)
# Bullet fields in a T line are space-separated inside one comma field; read them with split().
import gzip,glob,math,sys,collections,statistics as st
W,H=800,600
def dmg(p): return 4*p+max(0,2*(p-1))
def wall(x,y): return min(x,W-x,y,H-y)
res=collections.defaultdict(lambda:collections.defaultdict(list))
for d in sorted(glob.glob(sys.argv[1]+'/cb.fire.Firestarter_2.0f-*-*')):
    arm=d.rsplit('-',1)[1]
    if arm not in('c','bm'): continue
    prev_e=None;live={};vprev=None;rev=0;ticks=0;lastsign=0
    ticksrec=[]
    shots=[]
    pend=[]
    for l in gzip.open(d+'/truth.log.gz','rt'):
        if not l.startswith('T,'): continue
        p=l.rstrip().split(',')
        r=int(p[1]);t=int(p[2]);mx,my,mh,mv,me,ex,ey,eh,ev,ee=[float(v) for v in p[3:13]]
        bl=[b.split(':') for b in ' '.join(p[13:]).split() if b.count(':')==4 and b.startswith('E')]
        if prev_e is not None and prev_e[0]!=r: live={};vprev=None
        # new enemy bullets
        for b in bl:
            key=(b[3],b[4])
            # identify by heading+power; first sight
            k=(r,b[3],b[4])
            if k not in live:
                live[k]=dict(t=t,fx=mx,fy=my,ex=float(b[1]),ey=float(b[2]),pw=float(b[4]),en=me,rd=r)
                d0=math.hypot(mx-ex,my-ey)
                live[k].update(dist=d0,w=wall(mx,my),lat=abs(mv*math.sin(mh-math.atan2(ex-mx,ey-my))) if True else 0)
                live[k]['seen']=t
            live[k]['last']=t
        # resolve: bullets not present now
        cur={(r,b[3],b[4]) for b in bl}
        for k in list(live):
            if k[0]==r and k not in cur and live[k]['last']<t:
                s=live.pop(k)
                # hit if our energy dropped by dmg within 2 ticks
                pend.append([s,prev_e[1] if prev_e else me,t,r])
        for q in list(pend):
            if q[3]!=r or t-q[2]>2:
                shots.append((q[0],False)) if q[3]==r or True else None; pend.remove(q); continue
            if q[1]-me>=dmg(q[0]['pw'])-0.05:
                shots.append((q[0],True)); pend.remove(q)
        prev_e=(r,me)
        # reversal stats
        if abs(mv)>1:
            sg=1 if mv>0 else -1
            if lastsign and sg!=lastsign: rev+=1
            lastsign=sg
        ticksrec.append((wall(mx,my),math.hypot(mx-ex,my-ey),abs(mv)))
    R=res[arm]
    R['shots']+= [ (s['dist'],s['w'],s['pw'],hit) for s,hit in shots if s['dist']>=100]
    R['rev'].append(rev/max(1,len(ticksrec))*100)
    R['wallt'].append(st.mean(x[0] for x in ticksrec)); R['distt'].append(st.mean(x[1] for x in ticksrec)); R['speed'].append(st.mean(x[2] for x in ticksrec))
for arm in('c','bm'):
    R=res[arm]; S=R['shots']
    print(arm,'battles',len(R['rev']),'enemy shots',len(S),'hit%',round(100*sum(s[3] for s in S)/len(S),1),'mean pow',round(st.mean(s[2] for s in S),2))
    print('  per-tick: wall',round(st.mean(R['wallt'])),'dist',round(st.mean(R['distt'])),'speed',round(st.mean(R['speed']),2),'reversals/100 ticks',round(st.mean(R['rev']),2))
    for lo,hi in((0,30),(30,60),(60,120),(120,999)):
        b=[s for s in S if lo<=s[1]<hi]
        if b: print('  wall bin',lo,hi,'share',round(100*len(b)/len(S)),'% hit',round(100*sum(s[3] for s in b)/len(b),1))
    for lo,hi in((100,250),(250,400),(400,999)):
        b=[s for s in S if lo<=s[0]<hi]
        if b: print('  dist bin',lo,hi,'share',round(100*len(b)/len(S)),'% hit',round(100*sum(s[3] for s in b)/len(b),1))
