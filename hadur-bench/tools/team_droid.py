"""Team bullets.log read (26 Dec): NightmareTeam shooters' hit rate on our members before and after their droid dies. Usage: python3 tools/team_droid.py (edits the glob below to the run directory)"""
import glob,collections
tot=collections.Counter()
for d in glob.glob('work/teamread26/battles/ustimaw*'):
    dd=collections.defaultdict(dict)
    for ln in open(d+'/deaths.log'):
        f=ln.strip().split(',')
        if len(f)<6: continue
        dd[f[0]][f[5]]=int(f[1])
    mine=set(); rend=collections.defaultdict(int); fire={};
    for ln in open(d+'/bullets.log'):
        f=ln.split(',')
        if len(f)<6: continue
        r,t,k,i=f[0],int(f[1]),f[2],f[3]
        rend[r]=max(rend[r],t)
        if k=='F' and f[9]!='-': mine.update(m.split(':')[0] for m in f[9].split(';'))
        if k=='F' and not f[4].startswith('hadur117'):
            dt=dd[r].get([n for n in dd[r] if 'Droid' in n and 'hadur' not in n][0] if [n for n in dd[r] if 'Droid' in n and 'hadur' not in n] else '',None)
            side='after' if dt is not None and t>dt else 'before'
            fire[(r,i)]=side; tot[side+'_f']+=1
        elif k=='H' and (r,i) in fire and f[5] in mine:
            tot[fire[(r,i)]+'_h']+=1
    for r,v in dd.items():
        dn=[t for n,t in v.items() if 'Droid' in n and 'hadur' not in n]
        if dn:
            tot['rounds']+=1; tot['droid_dead_ticks']+=dn[0]
            tot['round_ticks']+=rend[r]
for s in ['before','after']:
    print(s,'their shots',tot[s+'_f'],'hit %.1f%%'%(100*tot[s+'_h']/max(1,tot[s+'_f'])))
print('rounds',tot['rounds'],'droid dies at mean tick',tot['droid_dead_ticks']/max(1,tot['rounds']),'last logged bullet turn, mean',tot['round_ticks']/max(1,tot['rounds']))
