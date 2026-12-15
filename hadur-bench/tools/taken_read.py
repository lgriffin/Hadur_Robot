#!/usr/bin/env python3
"""Which enemy bullets hit us, by feature, per arm (ledger C7): range, wall distance, our state at fire, class, and
what we do in the last 2 ticks before arrival.  python3 taken_read.py BATTLES_DIR OPPONENT_SLUG_PREFIX arm1 arm2
A hit = our energy fell by the bullet's damage within 2 ticks of the bullet's last tick. Same limits as slow_read."""
import sys,glob,gzip,math,collections
def read(path):
    rounds=collections.defaultdict(list)
    with gzip.open(path,'rt') as fh:
        for line in fh:
            if not line.startswith('T,'): continue
            r=line.rstrip('\n').split(',')
            bl=[]
            for f in ' '.join(r[13:]).split():
                o,x,y,h,p=f.split(':')
                if o=='E': bl.append((float(x),float(y),float(h),float(p)))
            rounds[int(r[1])].append(dict(me=(float(r[3]),float(r[4])),mh=float(r[5]),mv=float(r[6]),me_e=float(r[7]),en=(float(r[8]),float(r[9])),bl=bl))
    return rounds
def shots(ticks):
    live={};out=[]
    for i,t in enumerate(ticks):
        seen=set()
        for x,y,h,p in t['bl']:
            k=(round(h,5),round(p,3));seen.add(k)
            if k in live and live[k][1]==i-1: live[k][1]=i
            else:
                if k in live: out.append(live[k])
                live[k]=[i,i,p,h]
        for k in [k for k in live if k not in seen and live[k][1]<i-1]: out.append(live.pop(k))
    out.extend(live.values());return out
def cls(p): return 'tiny' if p<0.7 else ('mid' if p<1.7 else 'heavy')
def analyse(rounds):
    rows=[]
    for rd,ticks in rounds.items():
        for fi,li,p,h in shots(ticks):
            if fi<2 or li+3>=len(ticks) or li-2<0: continue
            f=ticks[fi-1]; dist=math.hypot(f['me'][0]-f['en'][0],f['me'][1]-f['en'][1])
            if dist<100: continue
            dmg=4*p+(2*(p-1) if p>1 else 0)
            e0=ticks[li-1]['me_e'];e1=min(ticks[k]['me_e'] for k in range(li,li+3))
            hit=abs((e0-e1)-dmg)<0.06
            # our state at fire
            bear=math.atan2(f['me'][0]-f['en'][0],f['me'][1]-f['en'][1])
            lat=abs(f['mv']*math.sin(f['mh']-bear)); wall=min(f['me'][0]-18,782-f['me'][0],f['me'][1]-18,582-f['me'][1])
            a=ticks[li-2];b=ticks[li]
            dv=abs(b['mv'])-abs(a['mv']); dh=abs(math.degrees(math.atan2(math.sin(b['mh']-a['mh']),math.cos(b['mh']-a['mh']))))
            brake=dv<-0.5; turn=dh>3
            rows.append(dict(c=cls(p),dist=dist,lat=lat,wall=wall,hit=hit,brake=brake,turn=turn,dmg=dmg))
    return rows
def rate(rows): return '%5.1f%% (%d)'%(100*sum(r['hit'] for r in rows)/max(1,len(rows)),len(rows))
if __name__=='__main__':
    d,opp=sys.argv[1],sys.argv[2];arms=sys.argv[3:]
    R={}
    for arm in arms:
        rows=[]
        for p in sorted(glob.glob(f'{d}/{opp}*-{arm}/truth.log.gz')):
            try: rows+=analyse(read(p))
            except EOFError: pass
        R[arm]=rows
    def sec(name,f,labels):
        print(name)
        for lab,fn in labels:
            print('  %-14s'%lab,' | '.join('%s %s'%(a,rate([r for r in R[a] if fn(r)])) for a in arms))
    sec('class',None,[(c,(lambda r,c=c:r['c']==c)) for c in('tiny','mid','heavy')])
    sec('range',None,[(n,(lambda r,lo=lo,hi=hi:lo<=r['dist']<hi)) for n,lo,hi in(('100-250',100,250),('250-400',250,400),('400-550',400,550),('550+',550,9999))])
    sec('our wall dist',None,[(n,(lambda r,lo=lo,hi=hi:lo<=r['wall']<hi)) for n,lo,hi in(('<60',-99,60),('60-150',60,150),('150-250',150,250),('250+',250,9999))])
    sec('lat speed fire',None,[(n,(lambda r,lo=lo,hi=hi:lo<=r['lat']<hi)) for n,lo,hi in(('<1',0,1),('1-4',1,4),('4-7',4,7),('7+',7,99))])
    sec('last 2 ticks',None,[('brake',lambda r:r['brake']),('turn',lambda r:r['turn']),('brake&turn',lambda r:r['brake'] and r['turn']),('neither',lambda r:not r['brake'] and not r['turn'])])
