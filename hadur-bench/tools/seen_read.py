#!/usr/bin/env python3
"""What the enemy's learner has seen of us (ledger C7, read only): for each enemy bullet that reached us, our
guess factor at arrival, and how dense the enemy's EARLIER HITS (hit-only learner) and EARLIER ARRIVALS (visit learner)
sit there (Gaussian 0.07 GF, same battle, earlier waves only, nearest by state not used). Hit rate by density third.
python3 seen_read.py BATTLES_DIR OPPONENT_PREFIX arm1 arm2"""
import sys,glob,math,collections
sys.path.insert(0,__file__.rsplit('/',1)[0])
from taken_read import read,shots
S=0.07
def dens(gfs,g):
    return sum(math.exp(-0.5*((g-x)/S)**2) for x in gfs)
def analyse(rounds):
    rows=[];hits=[];allg=[]
    for rd in sorted(rounds):
        ticks=rounds[rd]
        for fi,li,p,h in sorted(shots(ticks),key=lambda s:s[1]):
            if fi<2 or li+3>=len(ticks): continue
            f=ticks[fi-1];a=ticks[li]
            dist=math.hypot(f['me'][0]-f['en'][0],f['me'][1]-f['en'][1])
            if dist<100: continue
            dmg=4*p+(2*(p-1) if p>1 else 0)
            e0=ticks[li-1]['me_e'];e1=min(ticks[k]['me_e'] for k in range(li,li+3))
            hit=abs((e0-e1)-dmg)<0.06
            b0=math.atan2(f['me'][0]-f['en'][0],f['me'][1]-f['en'][1])
            b1=math.atan2(a['me'][0]-f['en'][0],a['me'][1]-f['en'][1])
            off=math.atan2(math.sin(b1-b0),math.cos(b1-b0))
            lat=f['mv']*math.sin(f['mh']-b0); d=1 if lat>=0 else -1
            mea=math.asin(min(1,8/(20-3*p)))
            gf=max(-1.5,min(1.5,d*off/mea))
            if len(hits)>=5 and len(allg)>=20:
                rows.append((dens(hits,gf)/len(hits),dens(allg,gf)/len(allg),hit))
            allg.append(gf)
            if hit: hits.append(gf)
    return rows
def thirds(rows,k):
    r=sorted(rows,key=lambda x:x[k]);n=len(r)
    return [r[i*n//3:(i+1)*n//3] for i in range(3)]
if __name__=='__main__':
    d,opp=sys.argv[1],sys.argv[2];arms=sys.argv[3:]
    for arm in arms:
        rows=[]
        for p in sorted(glob.glob(f'{d}/{opp}*-{arm}/truth.log.gz')):
            try: rows+=analyse(read(p))
            except EOFError: pass
        out=[]
        for k,nm in((0,'hit-density'),(1,'visit-density')):
            t=thirds(rows,k)
            out.append('%s low/mid/high third hit%% %s mean-density %.2f'%(nm,' / '.join('%.1f'%(100*sum(x[2] for x in g)/max(1,len(g))) for g in t),sum(x[k] for x in rows)/max(1,len(rows))))
        print(arm,len(rows),'|',' | '.join(out))
