#!/usr/bin/env python3
"""Where our dealt damage goes (ledger C6, read only): our shots by fate (hit the enemy, ran to the wall, vanished
mid-field = shot down or lost) by power class and range at fire, per arm.  A bullet's last tick decides: within 36 px of the
enemy = hit; outside 20..780 x 20..580 band = wall; else shot down. python3 dealt_read.py BATTLES_DIR OPP_PREFIX arm1 arm2"""
import sys,glob,gzip,math,collections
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
            ticks.append((int(r[1]),(float(r[3]),float(r[4])),(float(r[8]),float(r[9])),hb))
    return ticks
def cls(p): return 'tiny' if p<0.7 else ('mid' if p<1.7 else 'heavy')
def analyse(path):
    ticks=read(path); live={}; out=[]
    for i,(rd,me,en,hb) in enumerate(ticks):
        seen=set()
        for x,y,h,p in hb:
            k=(rd,round(h,5),round(p,3)); seen.add(k)
            if k in live: live[k][1]=i; live[k][4]=(x,y)
            else: live[k]=[i,i,p,math.hypot(me[0]-en[0],me[1]-en[1]) if i else 0,(x,y)]
        for k in [k for k in live if k not in seen]:
            f,l,p,d,pos=live.pop(k)
            if l+1>=len(ticks): continue
            e=ticks[min(l+1,len(ticks)-1)][2]
            if ticks[l+1][0]!=k[0]: continue
            dd=math.hypot(pos[0]-e[0],pos[1]-e[1])
            wall=pos[0]<24 or pos[0]>776 or pos[1]<24 or pos[1]>576
            fate='hit' if dd<=40 else ('wall' if wall else 'lost')
            out.append((p,d,fate,k[0]))
    n=len([1 for t in ticks])
    return out,n
if __name__=='__main__':
    d,opp=sys.argv[1],sys.argv[2];arms=sys.argv[3:]
    for arm in arms:
        rows=[];ticks=0;nb=0
        for p in sorted(glob.glob(f'{d}/{opp}*-{arm}/truth.log.gz')):
            try: r,n=analyse(p);rows+=r;ticks+=n;nb+=1
            except (EOFError,OSError): pass
        print(f'{opp} {arm}: {nb} battles, {len(rows)} shots, {100*ticks and len(rows)/ticks*100:.2f} shots per 100 ticks')
        def line(lab,sub):
            n=len(sub)
            if not n: return
            c=collections.Counter(s[2] for s in sub)
            print('  %-12s %6d  hit %5.1f%%  wall %5.1f%%  lost %5.1f%%'%(lab,n,100*c['hit']/n,100*c['wall']/n,100*c['lost']/n))
        for c in('tiny','mid','heavy'): line(c,[s for s in rows if cls(s[0])==c])
        for lab,lo,hi in(('<250',0,250),('250-400',250,400),('400-550',400,550),('550+',550,9999)): line('range '+lab,[s for s in rows if lo<=s[1]<hi])
