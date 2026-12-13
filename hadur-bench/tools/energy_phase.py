#!/usr/bin/env python3
"""Lead value of every bullet by the enemy's energy band when it was FIRED, from truth logs.

    python3 tools/energy_phase.py LOG_GLOB...

A shot of power p changes the lead (ours minus theirs) by -p for us (+p for them) at fire, and on a hit by damage 4p+2(p-1)
(above 1) plus the 3p the shooter regains. A hit is read from the target's energy drop on the tick the bullet ends, less the
target's own fire that tick. Value is booked to the band of the enemy's energy at fire, so cost and return stay together.
"""
import gzip, glob, sys, collections
def dm(p): return 4 * p + max(0.0, 2 * (p - 1))
tot = collections.defaultdict(lambda: collections.defaultdict(float)); rounds = 0
for pat in sys.argv[1:]:
    for path in glob.glob(pat):
        pm = {'H': {}, 'E': {}}; pe = None; R = None
        for line in gzip.open(path, 'rt'):
            f = line.rstrip('\n').split(',')
            if f[0] != 'T': continue
            r, t = int(f[1]), int(f[2])
            if r != R: R = r; rounds += 1; pm = {'H': {}, 'E': {}}; pe = None
            me = float(f[7]); en = float(f[12]) if f[12] else 0.0
            cur = {'H': {}, 'E': {}}
            for b in ','.join(f[13:]).split():
                q = b.split(':')
                if q[0] in cur: cur[q[0]][(q[3], q[4])] = float(q[4])
            if pe is not None and t > 1:
                band = min(int(en // 20) * 20, 80)
                drop = {'H': pe[1] - en, 'E': pe[0] - me}
                newp = {s: [pw for k, pw in cur[s].items() if k not in pm[s]] for s in 'HE'}
                extra = {'H': sum(newp['E']), 'E': sum(newp['H'])}
                for s in 'HE':
                    for k, (pw, b0) in pm[s].items():
                        if k not in cur[s]:
                            hit = abs(drop[s] - extra[s] - dm(pw)) < 0.05
                            d = tot[b0]
                            kind = 'h' if pw >= 1.5 else 't'
                            side = 'us' if s == 'H' else 'them'
                            d[side + kind + '_n'] += 1; d[side + kind + '_hit'] += hit
                            v = -pw + (dm(pw) + 3 * pw if hit else 0.0)
                            d[side + kind + '_val'] += v * (1 if s == 'H' else -1)
                    for k, pw in list(cur[s].items()):
                        cur[s][k] = pm[s][k] if k in pm[s] else (pw, band)
            else:
                for s in 'HE':
                    for k, pw in list(cur[s].items()): cur[s][k] = (pw, 80)
            pm = cur
            pe = (me, en)
print('rounds', rounds, '- lead per round booked to the enemy energy band at fire (ours minus theirs); n = shots per round, hit % in brackets')
print('band | net | us heavy n (hit%) val | us tiny n (hit%) val | them heavy n (hit%) val | them tiny n (hit%) val')
tn = 0
for b in sorted(tot):
    d = tot[b]; n = rounds
    def c(k):
        m = d[k + '_n']
        return f"{m/n:5.1f} ({100*d[k+'_hit']/m if m else 0:4.1f}%) {d[k+'_val']/n:+6.2f}"
    net = sum(d[k + '_val'] for k in ('ush', 'ust', 'themh', 'themt') ) if False else sum(d[k] for k in d if k.endswith('_val'))
    tn += net
    print(f"{b:3d} | {net/n:+6.2f} | {c('ush')} | {c('ust')} | {c('themh')} | {c('themt')}")
print('total', round(tn / rounds, 2))
