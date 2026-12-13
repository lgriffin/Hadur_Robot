#!/usr/bin/env python3
"""Power-copy read from truth logs: the enemy's shot power against our last shots before it.

    python3 tools/power_copy_read.py WORK_DIR ARM

Per enemy shot: our last two shots' power (new 'H' bullets in the T rows, one shot before the enemy's fire tick),
and the enemy's energy. Prints mean enemy power after a tiny shot, after a lone heavy shot (the one before was tiny),
after a run of heavy shots, and by enemy energy.
"""
import gzip, glob, sys, collections, statistics as st

def battle(path):
    ours = []          # (tick_first_seen, power) per round
    fires = []         # (round, tick, power, enemy energy)
    prev = {}
    en = {}
    byround = collections.defaultdict(lambda: {'o': [], 'e': [], 'en': {}})
    seen = collections.defaultdict(set)
    for line in gzip.open(path, 'rt'):
        f = line.rstrip('\n').split(',')
        if f[0] == 'T':
            r, t = int(f[1]), int(f[2])
            byround[r]['en'][t] = float(f[12]) if len(f) > 12 and f[12] else None
            cur = set()
            tail = ','.join(f[13:]).split()
            for b in tail:
                p = b.split(':')
                if p[0] == 'H':
                    cur.add((p[3], p[4]))
            new = cur - seen[r] if t > 1 else set()
            # a bullet keeps its heading and power while it flies
            for k in new:
                byround[r]['o'].append((t, float(k[1])))
            seen[r] |= cur
        elif f[0] == 'F' and f[3] == 'E':
            byround[int(f[1])]['e'].append((int(f[2]), float(f[4])))
    return byround

def main():
    work, arm = sys.argv[1], sys.argv[2]
    cls = collections.defaultdict(list); byen = collections.defaultdict(list)
    n = 0
    for p in glob.glob(f'{work}/battles/*-{arm}/truth.log.gz'):
        n += 1
        for r, d in battle(p).items():
            o = sorted(d['o'])
            for t, pe in d['e']:
                prior = [pw for (tt, pw) in o if tt <= t]
                if len(prior) < 3: continue
                a, b, c = prior[-1], prior[-2], prior[-3]
                H = lambda x: x >= 1.5
                if not H(a): k = 'after tiny'
                elif not H(b): k = 'lone heavy' if not H(c) else 'heavy after tiny, heavy before'
                else: k = 'run of heavy'
                cls[k].append(pe)
                en_ = d['en'].get(t - 1) or d['en'].get(t)
                if en_ is not None: byen[(int(en_ // 20) * 20, 'heavy' if H(a) else 'tiny')].append(pe)
    print(arm, 'battles', n)
    for k in sorted(cls): print(f'  {k:34s} n={len(cls[k]):6d} mean enemy power {st.mean(cls[k]):.2f}  heavy(1.5+) share {100*sum(x>=1.5 for x in cls[k])/len(cls[k]):.0f}%')
    print('  enemy energy bin, our last shot class: mean enemy power (n)')
    for k in sorted(byen): print('   ', k, f'{st.mean(byen[k]):.2f} ({len(byen[k])})')
main()
