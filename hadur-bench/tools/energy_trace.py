#!/usr/bin/env python3
"""Energy trace per round from truth logs: lead by tick, energy spent per bullet damage dealt, both sides.

    python3 tools/energy_trace.py LOG_GLOB... > rounds.tsv   (then: python3 tools/energy_trace.py --sum rounds.tsv)

Bullet damage: 4p, plus 2(p-1) above 1. A bullet is a hit when the shooter's target loses exactly that damage on the tick it
ends (ours read on the enemy's energy, theirs on ours). Spend is the energy put into fired bullets.
"""
import gzip, glob, sys, statistics as st

def dm(p): return 4 * p + max(0.0, 2 * (p - 1))

def battle(path):
    rows = {}
    cur = None
    pm = {'H': {}, 'E': {}}
    prevE = {'me': None, 'en': None}
    for line in gzip.open(path, 'rt'):
        f = line.rstrip('\n').split(',')
        if f[0] != 'T': continue
        r, t = int(f[1]), int(f[2])
        if r not in rows:
            rows[r] = dict(r=r, lead={}, fo=0.0, fe=0.0, dmo=0.0, dme=0.0, ho=0, he=0, no=0, ne=0, win=None, last=0, tick=0)
            pm = {'H': {}, 'E': {}}
            prevE = {'me': None, 'en': None}
        R = rows[r]
        me = float(f[7]); en = float(f[12]) if f[12] else 0.0
        R['lead'][t] = me - en
        R['last'] = me - en; R['tick'] = t
        drop = {'H': (prevE['en'] - en) if prevE['en'] is not None else 0.0,
                'E': (prevE['me'] - me) if prevE['me'] is not None else 0.0}
        prevE['me'], prevE['en'] = me, en
        cur = {'H': {}, 'E': {}}
        for b in ','.join(f[13:]).split():
            p = b.split(':')
            if p[0] in cur: cur[p[0]][(p[3], p[4])] = float(p[4])
        newp = {s: [pw for k, pw in cur[s].items() if k not in pm[s] and t > 1] for s in 'HE'}
        # the target of a bullet also loses its own fire cost on the tick it is hit; a bullet of its own that ends the same tick is hit-gain
        extra = {'H': sum(newp['E']), 'E': sum(newp['H'])}
        for s in 'HE':
            for pw in newp[s]:
                if s == 'H': R['fo'] += pw; R['no'] += 1
                else: R['fe'] += pw; R['ne'] += 1
            for k, pw in pm[s].items():
                if k not in cur[s] and abs(drop[s] - extra[s] - dm(pw)) < 0.05:
                    if s == 'H': R['dmo'] += dm(pw); R['ho'] += 1
                    else: R['dme'] += dm(pw); R['he'] += 1
        pm = cur
    for R in rows.values():
        R['win'] = int(R['last'] > 0)
    return rows

HDR = ['arm', 'file', 'round', 'l100', 'l200', 'l400', 'end', 'ticks', 'fo', 'fe', 'dmo', 'dme', 'ho', 'he', 'no', 'ne', 'win']
def lead(R, t):
    ks = [k for k in R['lead'] if k <= t]
    return R['lead'][max(ks)] if ks and R['tick'] >= t else ''

def main():
    if sys.argv[1] == '--sum': return summ(sys.argv[2])
    print('\t'.join(HDR))
    for pat in sys.argv[1:]:
        arm = pat.split('-')[-2] if False else pat.rsplit('/', 2)[-2].rsplit('-', 1)[-1]
        for p in sorted(glob.glob(pat)):
            for R in battle(p).values():
                v = [arm, p.split('/')[-2], R['r'], lead(R, 100), lead(R, 200), lead(R, 400), R['last'], R['tick'],
                     R['fo'], R['fe'], R['dmo'], R['dme'], R['ho'], R['he'], R['no'], R['ne'], R['win']]
                print('\t'.join(str(round(x, 2)) if isinstance(x, float) else str(x) for x in v))

def summ(path):
    rows = [dict(zip(HDR, l.rstrip('\n').split('\t'))) for l in open(path)][1:]
    def f(x): return float(x) if x != '' else None
    def mean(k, rs): 
        v = [f(r[k]) for r in rs if f(r[k]) is not None]; return st.mean(v) if v else float('nan')
    for lab, rs in (('all', rows), ('rounds won', [r for r in rows if r['win'] == '1']), ('rounds lost', [r for r in rows if r['win'] == '0'])):
        if not rs: continue
        fo, fe, dmo, dme = (sum(f(r[k]) for r in rs) for k in ('fo', 'fe', 'dmo', 'dme'))
        print(f"{lab}: n={len(rs)} lead@100 {mean('l100',rs):+.1f} @200 {mean('l200',rs):+.1f} @400 {mean('l400',rs):+.1f} end {mean('end',rs):+.1f}"
              f" | spend/rd us {fo/len(rs):.1f} them {fe/len(rs):.1f} | dmg/rd us {dmo/len(rs):.1f} them {dme/len(rs):.1f}"
              f" | energy per damage us {fo/max(dmo,1e-9):.2f} them {fe/max(dme,1e-9):.2f}")
if __name__ == '__main__': main()
