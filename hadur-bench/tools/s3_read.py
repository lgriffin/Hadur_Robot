#!/usr/bin/env python3
"""S3 battle-screen read on the 60-robot danger panel.

  python3 s3_read.py WORK PANEL CAND[,REF1,REF2] [FLIGHTS.tsv] > report.md

WORK = bench out dir; PANEL = danger-s3-panel-11dec.txt (role column s3-w<weight>[-learn24]); arms default cand v c and aa.
Per robot and arm: share (score / (score+theirScore), points), damage taken (theirBulletDamage), hits taken per round
(theirHitRate x enemyShots / rounds). Reports for CAND against each reference:
  weighted mean points per robot (= panel total x 192/183 / 192), 95% bootstrap over robots (seeds resampled inside),
  share of robots positive (weighted), worst tenth (mean of the worst 10% of robots), damage taken change %, hits/round,
  and from FLIGHTS (tools/s3_flights.py on a plan-trace run) each arm's cheapest-tenth hit rate (own price deciles).
"""
import csv, glob, os, sys, random, collections, re
work, panel = sys.argv[1], sys.argv[2]
arms = sys.argv[3].split(',') if len(sys.argv) > 3 else ['aa', 'c']
cand, refs = arms[0], (arms[1:] or ['c', 'aa'])
flights = sys.argv[4] if len(sys.argv) > 4 else None
key = lambda s: s.replace(' ', '_').replace('-', '_')
W = {}; L = set()
for l in open(panel):
    if '|' not in l: continue
    n, role, _ = [x.strip() for x in l.split('|')]
    m = re.search(r's3-w([0-9.]+)', role); W[key(n)] = float(m.group(1)) if m else 1.0
    if 'learn24' in role: L.add(key(n))
B = collections.defaultdict(lambda: collections.defaultdict(list))  # opp -> arm -> [(share, taken, hits/rd)]
bad = 0
for d in glob.glob(os.path.join(work, 'battles', '*')):
    name, seed, arm = os.path.basename(d).rsplit('-', 2)
    f = os.path.join(d, 'result.csv')
    if arm not in arms or not os.path.exists(f): continue
    r = next(csv.DictReader(open(f)), None)
    if r is None: continue
    if r['ok'] != 'true': bad += 1; continue
    s, t = float(r['score']), float(r['theirScore']); rd = float(r['rounds'])
    B[key(name)][arm].append((int(seed), 100*s/(s+t), float(r['theirBulletDamage']), float(r['theirHitRate'])*float(r['enemyShots'])/rd))
opps = [o for o in W if o in B and all(a in B[o] for a in arms)]
def mean(v): return sum(v)/len(v) if v else float('nan')
def diff(o, a, b, i):
    return mean([x[i] for x in B[o][a]]) - mean([x[i] for x in B[o][b]])
def wmean(os_, a, b, i=1):
    tw = sum(W[o] for o in os_); return sum(W[o]*diff(o, a, b, i) for o in os_)/tw
print(f'# S3 read: {cand} v {", ".join(refs)}\n\nwork {work}; {len(opps)} of {len(W)} panel robots with every arm; failed battles {bad}; panel weight {sum(W[o] for o in opps):.0f} (192 scale: x{192/sum(W[o] for o in opps):.3f} on totals)\n')
rnd = random.Random(1)
for ref in refs:
    d = {o: diff(o, cand, ref, 1) for o in opps}
    est = wmean(opps, cand, ref)
    bs = []
    for _ in range(2000):
        S = [rnd.choice(opps) for _ in opps]; tw = sum(W[o] for o in S)
        # resample seeds inside each robot
        v = 0
        for o in S:
            a = [rnd.choice(B[o][cand])[1] for _ in B[o][cand]]; b = [rnd.choice(B[o][ref])[1] for _ in B[o][ref]]
            v += W[o]*(mean(a)-mean(b))
        bs.append(v/tw)
    bs.sort()
    pos = sum(W[o] for o in opps if d[o] > 0)/sum(W[o] for o in opps)
    worst = sorted(d.values())[:max(1, len(d)//10)]
    tk = [W[o]*100*diff(o, cand, ref, 2)/max(1, mean([x[2] for x in B[o][ref]])) for o in opps]
    hits = mean([mean([x[3] for x in B[o][cand]]) for o in opps]), mean([mean([x[3] for x in B[o][ref]]) for o in opps])
    lm = mean([d[o] for o in opps if o in L])
    print(f'## {cand} v {ref}\n\n- weighted mean points per robot: **{est:+.2f}** [{bs[50]:+.2f}, {bs[1949]:+.2f}] (unweighted {mean(list(d.values())):+.2f}; 14 learners {lm:+.2f})')
    print(f'- share of robots positive (weighted): {100*pos:.0f}%\n- worst tenth ({len(worst)} robots): {mean(worst):+.2f}')
    print(f'- damage taken change (weighted, % of ref): {sum(tk)/sum(W[o] for o in opps):+.1f}%\n- hits taken per round: {hits[0]:.2f} v {hits[1]:.2f}\n')
if flights:
    F = collections.defaultdict(list)
    for r in csv.DictReader(open(flights), delimiter='\t'):
        if r['price'] and key(r['opp']) in W: F[r['arm']].append((float(r['price']), int(r['hit'])))
    print('## Cheapest-tenth hit rate (each arm\'s own price deciles, priced flights)\n\n| arm | flights | cheapest tenth hit | dearest tenth hit | all |\n|---|---|---|---|---|')
    for a in arms:
        v = sorted(F.get(a, []))
        if not v: continue
        n = len(v)//10
        print(f'| {a} | {len(v)} | {100*mean([h for _, h in v[:n]]):.1f}% | {100*mean([h for _, h in v[-n:]]):.1f}% | {100*mean([h for _, h in v]):.1f}% |')
print('\nPer robot:\n\n| robot | w | ' + ' | '.join(f'{cand}-{r}' for r in refs) + ' |\n|---|---|' + '---|'*len(refs))
for o in sorted(opps, key=lambda o: diff(o, cand, refs[0], 1)):
    print(f'| {o} | {W[o]:.2f} | ' + ' | '.join(f'{diff(o, cand, r, 1):+.2f}' for r in refs) + ' |')
