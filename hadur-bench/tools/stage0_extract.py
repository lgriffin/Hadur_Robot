#!/usr/bin/env python3
"""Stage 0 timing extract (BENCH-417): reads a bench run's truth logs and writes two small count tables.

Usage: stage0_extract.py WORKDIR-scan OUT-PREFIX [--jobs N]
  OUT-PREFIX-cells.tsv.gz  robot, arm, band, early, cls, commit, skip -> n, hits (miss < 18 px), sum |v|, sum |lateral v|
  OUT-PREFIX-battles.tsv    every battle directory taken and whether its log was read (a truncated log is listed as unreadable)
  OUT-PREFIX-miss.tsv.gz   robot, arm, band, cls, miss bin (5 px, capped 100) -> n
Per enemy bullet of power >= 0.5: distance band (0-100, 100-250, 250-450, 450+), first five rounds or not, the aim class
(head-on / linear / circular within 9 px of the shot at our range, else none), the tick our lateral direction or speed last
changed relative to the shot (pre -3..-1, on 0..1, post 2..4, oth, none), whether Hadur skipped a turn within +-5 ticks of
the shot (yes / no / na when there is no hadur.log), and whether the bullet's line passed within 18 px of where we were on arrival.
Read-only: it opens truth.log.gz and hadur.log, nothing else.
"""
import gzip,glob,math,os,sys,collections,re,csv
BANDS=[(0,100),(100,250),(250,450),(450,2000)]
def band(d):
    for i,(a,b) in enumerate(BANDS):
        if a<=d<b: return i
def read(path):
    rows={}
    with gzip.open(path,'rt') as f:
        for line in f:
            if not line.startswith('T,'): continue
            p=line.rstrip('\n').split(',',13)
            if len(p)<13: continue
            r=int(p[1]);t=int(p[2])
            bl=[]
            if len(p)>13 and p[13]:
                for b in p[13].split(' '):
                    q=b.split(':')
                    if q[0]=='E' and len(q)>=5: bl.append((float(q[1]),float(q[2]),float(q[3]),float(q[4])))
            rows.setdefault(r,[]).append((t,float(p[3]),float(p[4]),float(p[5]),float(p[6]),float(p[8]),float(p[9]),bl))
    return rows
def skips(bd):
    S=collections.defaultdict(set)
    try:
        for l in open(bd+'/hadur.log',errors='replace'):
            m=re.match(r'(\d+),(\d+),SYSTEM: .* skipped turn (\d+)',l)
            if m: S[int(m[1])].add(int(m[3]))
    except FileNotFoundError: return None
    return S
def lat(mx,my,ex,ey,hd,v):
    a=math.atan2(ex-mx,ey-my); vx=v*math.sin(hd); vy=v*math.cos(hd)
    return vx*math.cos(a)-vy*math.sin(a)
def one(bd,withskip):
    rows=read(bd+'/truth.log.gz'); S=skips(bd) if withskip else None
    out=[]
    for r,R in rows.items():
        R.sort(key=lambda x:x[0]); n=len(R)
        ev=[0]*n; last=0
        for i in range(1,n):
            t,mx,my,hd,v,ex,ey,_=R[i]; p=R[i-1]
            ls=lat(mx,my,ex,ey,hd,v); e=0
            if abs(ls)>=1.0:
                sg=1 if ls>0 else -1
                if last and sg!=last: e|=1
                last=sg
            if abs(v-p[4])>=1.0: e|=2
            ev[i]=e
        seen=set()
        for i,(t,mx,my,hd,v,ex,ey,bl) in enumerate(R):
            if i<2: continue
            for (bx,by,bh,bp) in bl:
                k=(round(bh,4),bp)
                if k in seen: continue
                seen.add(k); sp=20-3*bp
                if math.hypot(bx-ex,by-ey)>sp+3.5: continue
                # enemy origin = bullet position minus one step back along heading
                ox=bx-sp*math.sin(bh); oy=by-sp*math.cos(bh)
                d=math.hypot(mx-ox,my-oy)
                if bp<0.5: continue
                pm=R[i-1]  # state the gun aimed from (previous tick)
                px,py,phd,pv=pm[1],pm[2],pm[3],pm[4]
                tt=d/sp
                # rays: head-on, linear, circular (turn rate from last two ticks)
                rays={}
                rays['head']=math.atan2(px-ox,py-oy)
                vx=pv*math.sin(phd); vy=pv*math.cos(phd)
                # linear intercept iteration
                tx,ty=px,py
                for _ in range(8):
                    tm=math.hypot(tx-ox,ty-oy)/sp
                    tx=px+vx*tm; ty=py+vy*tm
                rays['lin']=math.atan2(tx-ox,ty-oy)
                dh=phd-R[i-2][3]; dh=(dh+math.pi)%(2*math.pi)-math.pi
                cx,cy,ch=px,py,phd
                for _ in range(6):
                    tm=math.hypot(cx-ox,cy-oy)/sp
                    cx,cy,ch=px,py,phd
                    for _s in range(int(tm)):
                        ch+=dh; cx+=pv*math.sin(ch); cy+=pv*math.cos(ch)
                rays['circ']=math.atan2(cx-ox,cy-oy)
                best=None
                for nm,a in rays.items():
                    df=abs((bh-a+math.pi)%(2*math.pi)-math.pi)*d
                    if best is None or df<best[1]: best=(nm,df)
                cls=best[0] if best[1]<=9 else 'none'   # within half a bot width of a ray at our range
                # arrival tick and miss distance of our real position to the bullet's line
                j=min(n-1,i+max(1,int(round(tt))))
                for jj in range(i,min(n,i+80)):
                    dd=math.hypot(R[jj][1]-ox,R[jj][2]-oy)
                    if sp*(jj-i)>=dd: j=jj;break
                ax,ay=R[j][1],R[j][2]
                # perpendicular distance of arrival position from the bullet line
                miss=abs((ax-ox)*math.cos(bh)-(ay-oy)*math.sin(bh))
                # commit tick: nearest event to fire tick within +-10
                offs=[(abs(jx-i),jx-i) for jx in range(max(1,i-10),min(n,i+11)) if ev[jx]]
                commit=min(offs)[1] if offs else None
                sk=None
                if S is not None:
                    sk=any(any((tk in S.get(r,())) for tk in range(t-5,t+6)) for _ in (0,))
                out.append((band(d),r<5,cls,miss,commit,sk,bp,miss<18,abs(pv),abs(lat(px,py,ox,oy,phd,pv)),os.path.basename(bd)))
    return out

def commit_cat(x):
    if x is None: return 'none'
    if -3<=x<=-1: return 'pre'
    if 0<=x<=1: return 'on'
    if 2<=x<=4: return 'post'
    return 'oth'
def work(bd):
    name=os.path.basename(bd); robot,seed,arm=name.rsplit('-',2)
    cells=collections.Counter(); sv=collections.Counter(); sl=collections.Counter(); miss=collections.Counter()
    try: rows=one(bd,True)
    except Exception as e:
        sys.stderr.write("unreadable %s: %s\n"%(name,type(e).__name__)); return name,None,None,None,None
    for (b,early,cls,ms,commit,sk,bp,hit,av,al,_) in rows:
        k=(robot,arm,b,int(early),cls,commit_cat(commit),'na' if sk is None else str(int(sk)))
        cells[k,'n']+=1; cells[k,'h']+=int(hit); sv[k]+=av; sl[k]+=al
        miss[(robot,arm,b,cls,min(20,int(ms//5)))]+=1
    return name,cells,sv,sl,miss
if __name__=='__main__':
    import multiprocessing
    args=[a for a in sys.argv[1:] if not a.startswith('--')]
    jobs=int(sys.argv[sys.argv.index('--jobs')+1]) if '--jobs' in sys.argv else 4
    if '--jobs' in sys.argv: args.remove(sys.argv[sys.argv.index('--jobs')+1])
    scan,out=args[0],args[1]
    bds=[b for b in sorted(glob.glob(scan+'/battles/*')) if b.rsplit('-',1)[1] in ('c','bb') and os.path.exists(b+'/truth.log.gz')]
    if not bds: sys.exit('no truth logs under '+scan+'/battles')
    C=collections.Counter(); V=collections.Counter(); L=collections.Counter(); M=collections.Counter(); done=0; bad=0; got=[]; unread=[]
    with multiprocessing.Pool(jobs) as p:
        for name,cells,sv,sl,miss in p.imap_unordered(work,bds,chunksize=4):
            if cells is None: bad+=1; unread.append(name); continue
            done+=1; got.append(name); C.update(cells); V.update(sv); L.update(sl); M.update(miss)
    keys=sorted({k for (k,_) in C})
    with gzip.open(out+'-cells.tsv.gz','wt') as f:
        w=csv.writer(f,delimiter='\t'); w.writerow(['robot','arm','band','early','cls','commit','skip','n','hits','sum_speed','sum_lat'])
        for k in keys: w.writerow(list(k)+[C[k,'n'],C[k,'h'],round(V[k],2),round(L[k],2)])
    with gzip.open(out+'-miss.tsv.gz','wt') as f:
        w=csv.writer(f,delimiter='\t'); w.writerow(['robot','arm','band','cls','miss_bin5','n'])
        for k in sorted(M): w.writerow(list(k)+[M[k]])
    with open(out+'-battles.tsv','w') as f:
        f.write('battle\tstatus\n')
        for n in sorted(got): f.write(n+'\tread\n')
        for n in sorted(unread): f.write(n+'\tunreadable\n')
    print('battles read %d, unreadable %d, cells %d'%(done,bad,len(keys)))
