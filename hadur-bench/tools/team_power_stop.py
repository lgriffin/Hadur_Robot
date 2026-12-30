"""Team bullets.log read (26 Dec): per team, the share of each side's shots stopped by bullets (X rows, BENCH-572), hit rates, and the enemy shooters' mean power by the hit rate they had so far on the member the shot was aimed at. Usage: python3 tools/team_power_stop.py work/RUN"""
import sys, glob, os, math, collections
root=sys.argv[1]
def kl(n): 
    s=n.strip()
    while s.endswith(')') and ' (' in s: s=s[:s.rindex(' (')].strip()
    return s
res=collections.defaultdict(lambda: collections.defaultdict(float))
bucket=collections.defaultdict(lambda: collections.defaultdict(lambda:[0,0.0]))
for d in sorted(glob.glob(root+'/battles/*')):
    p=d+'/bullets.log'
    if not os.path.exists(p): continue
    name=os.path.basename(d)
    if name.endswith('-baseline'): name=name[:-len('-baseline')]
    team=name.rsplit('-',1)[0]
    mine=set(); fires={}; aimed={}; shots=collections.Counter(); hits=collections.Counter()
    for ln in open(p):
        f=ln.rstrip('\n').split(',')
        if len(f)<6: continue
        rnd,t,k,i=f[0],f[1],f[2],f[3]
        if k=='F':
            owner=f[4]; ours=f[9]=='-' if len(f)>9 else False  # our bullets carry '-' in the members field; an enemy bullet lists our members
            fires[i]=(ours,owner,float(f[5]))
            r=res[team]
            if ours: r['our_f']+=1
            else:
                r['their_f']+=1
                x,y,h=float(f[6]),float(f[7]),float(f[8]); pw=float(f[5])
                if f[9]!='-':
                    mine.update(m.split(':')[0] for m in f[9].split(';'))
                    best=None
                    for m in f[9].split(';'):
                        a=m.split(':')
                        if len(a)<5: continue
                        mx,my=float(a[1]),float(a[2])
                        dx,dy=mx-x,my-y
                        along=dx*math.sin(h)+dy*math.cos(h)
                        across=abs(dx*math.cos(h)-dy*math.sin(h))
                        if along>0 and (best is None or across<best[0]): best=(across,a[0])
                    if best and best[0]<60:
                        mem=(rnd,best[1]); aimed[i]=best[1]
                        n=shots[best[1]]; hr=hits[best[1]]/n if n else None
                        if n>=6:
                            b='<10%' if hr<.10 else ('10-25%' if hr<.25 else '>25%')
                            bucket[team][b][0]+=1; bucket[team][b][1]+=pw
                        shots[best[1]]+=1
        elif k=='H':
            if i in fires and not fires[i][0] and i in aimed and aimed[i]==f[5]: hits[aimed[i]]+=1
            if i in fires and not fires[i][0] and f[5] in mine: res[team]['their_h']+=1
            elif i in fires and fires[i][0] and f[5] not in mine: res[team]['our_h']+=1
        elif k=='X':
            if i in fires:
                res[team]['our_x' if fires[i][0] else 'their_x']+=1
for t,r in res.items():
    print(t[:40].ljust(40),'our shots',int(r['our_f']),'stopped %.1f%%'%(100*r['our_x']/max(1,r['our_f'])),'hit %.1f%%'%(100*r['our_h']/max(1,r['our_f'])),'| their shots',int(r['their_f']),'stopped %.1f%%'%(100*r['their_x']/max(1,r['their_f'])),'hit %.1f%%'%(100*r['their_h']/max(1,r['their_f'])))
    for b in ['<10%','10-25%','>25%']:
        n,s=bucket[t][b]
        if n: print('   their power at a member they hit',b,': n=%d mean power %.2f'%(n,s/n))
