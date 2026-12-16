#!/usr/bin/env python3
"""Power by energy lead (ledger C6, read only): our shot power by our energy lead over the enemy at fire, and the
enemy's shot power against ours (does it copy our last shot's power?), per arm. python3 power_lead_read.py DIR OPP_PREFIX arm.."""
import sys,glob,gzip,math
def read(path):
    ours=[];theirs=[];seen=set()
    with gzip.open(path,'rt') as fh:
        for line in fh:
            if not line.startswith('T,'): continue
            r=line.rstrip('\n').split(',')
            rd=int(r[1]);tk=int(r[2]);me=float(r[7]);en=float(r[12])
            for f in ' '.join(r[13:]).split():
                o,x,y,h,p=f.split(':');k=(o,rd,round(float(h),5),p)
                if k in seen: continue
                seen.add(k)
                (ours if o=='H' else theirs).append((rd,tk,float(p),me,en))
    return ours,theirs
def corr(a,b):
    n=len(a)
    if n<10: return float('nan')
    ma=sum(a)/n;mb=sum(b)/n
    sa=math.sqrt(sum((x-ma)**2 for x in a));sb=math.sqrt(sum((x-mb)**2 for x in b))
    return sum((x-ma)*(y-mb) for x,y in zip(a,b))/(sa*sb) if sa*sb>0 else float('nan')
if __name__=='__main__':
    d,opp=sys.argv[1],sys.argv[2]
    for arm in sys.argv[3:]:
        O=[];T=[];pairs=[]
        for p in sorted(glob.glob(f'{d}/{opp}*-{arm}/truth.log.gz')):
            try: o,t=read(p)
            except (EOFError,OSError): continue
            O+=o;T+=t
            allv=sorted([(s[1],'H',s[2]) for s in o]+[(s[1],'E',s[2]) for s in t])
            last=None
            for tk,w,pw in allv:
                if w=='H': last=pw
                elif last is not None: pairs.append((last,pw))
        out=[]
        for lab,lo,hi in(('<-10',-999,-10),('-10..10',-10,10),('10..30',10,30),('30+',30,999)):
            x=[s[2] for s in O if lo<=s[3]-s[4]<hi]
            if x: out.append('%s n=%d %.2f'%(lab,len(x),sum(x)/len(x)))
        c=corr([a for a,b in pairs],[b for a,b in pairs])
        print('%s %s: our mean power %.2f; by our energy lead: %s | enemy power v our last shot power r=%.2f (n=%d)'%(opp[:14],arm,sum(s[2] for s in O)/len(O),'; '.join(out),c,len(pairs)))
