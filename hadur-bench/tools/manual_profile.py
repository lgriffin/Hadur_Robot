#!/usr/bin/env python3
"""Movement profile of a hand-driven (or any) 1v1 battle recording.

    python3 manual_profile.py RECORDING [RECORDING ...] [--vs BENCH_WORK_DIR [--opponent NAME]] [--json OUT.json]

RECORDING is a folder with truth.log.gz (what ManualPlay writes, and what every bench battle
writes) or the log itself. Per enemy shot it takes the rows bullet_rows.py builds, and reduces
them to the numbers a movement setting can be matched to: how often we were hit, how the shots
passed us (guess factor), how far we stood, how long after our last reversal each shot came, how
often we reversed or stood still while a shot was in the air, and how close to a wall we were.

--vs BENCH_WORK_DIR adds the same profile for the bench battles in that work folder
(BENCH_WORK_DIR/battles/*/truth.log.gz; --opponent keeps only battle folders whose name starts with NAME, and without it every battle in the folder is pooled, so point it at a one-opponent run) so a human run reads against Hadur's play on the same
opponent. The K lines in hadur.log (the keys) add the human's own reversal rhythm.
"""
import gzip, io, json, os, re, statistics, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import bullet_rows
from bullet_rows import HDR

def rows_of(path, label):
    log = path if path.endswith('.gz') else os.path.join(path, 'truth.log.gz')
    buf = io.StringIO()
    bullet_rows.run(log, label, label, 0, buf)
    return [dict(zip(HDR, line.split('\t'))) for line in buf.getvalue().splitlines() if line]

def key_rhythm(path):
    """Ticks between direction changes taken from the K lines: A/D taps in car mode, or W/S."""
    log = os.path.join(path if os.path.isdir(path) else os.path.dirname(path) or '.', 'hadur.log')
    if not os.path.exists(log): return None
    last, gaps, prev = {}, [], None
    with open(log) as f:
        for line in f:
            p = line.rstrip('\n').split(',')
            if len(p) < 6 or p[2] != 'K': continue
            rnd, tick, keys = int(p[0]), int(p[3]), p[4]
            side = 'L' if 'A' in keys and 'D' not in keys else 'R' if 'D' in keys and 'A' not in keys else None
            fwd = 'F' if 'W' in keys and 'S' not in keys else 'B' if 'S' in keys and 'W' not in keys else None
            for axis, v in (('turn', side), ('drive', fwd)):
                if v is None: continue
                k = (rnd, axis)
                if k not in last: last[k] = (v, tick)
                elif last[k][0] != v:
                    gaps.append(tick - last[k][1])
                    last[k] = (v, tick)
    return statistics.median(gaps) if gaps else None

def fl(r, k): return float(r[k])

def profile(rows):
    n = len(rows)
    if n == 0: return {'shots': 0}
    hits = [r for r in rows if r['why'] == 'hit']
    gfs = [fl(r, 'gfme') for r in rows if r['gfme'] != 'nan']
    sr = [fl(r, 'sincerev') for r in rows]
    def pct(x): return round(100.0 * x, 1)
    return {
        'shots': n,
        'hit_pct': pct(len(hits) / n),
        'power': round(statistics.mean(fl(r, 'pow') for r in rows), 2),
        'dist': round(statistics.mean(fl(r, 'dist') for r in rows)),
        'dist_p10_p90': [round(q) for q in quantiles(sorted(fl(r, 'dist') for r in rows))],
        'speed': round(statistics.mean(abs(fl(r, 'vel')) for r in rows), 2),
        'advance': round(statistics.mean(fl(r, 'adv') for r in rows), 2),
        'wall': round(statistics.mean(fl(r, 'wall') for r in rows)),
        'gf_abs_mean': round(statistics.mean(abs(g) for g in gfs), 3) if gfs else None,
        'gf_mid_pct': pct(sum(1 for g in gfs if abs(g) < 0.2) / len(gfs)) if gfs else None,
        'since_reversal_median': statistics.median(sr),
        'reversed_in_flight_pct': pct(sum(1 for r in rows if int(r['revs']) > 0) / n),
        'stopped_in_flight_pct': pct(sum(1 for r in rows if fl(r, 'stopfrac') > 0) / n),
        'stationary_time_pct': pct(statistics.mean(fl(r, 'stopfrac') for r in rows)),
    }

def quantiles(xs):
    return xs[int(0.1 * (len(xs) - 1))], xs[int(0.9 * (len(xs) - 1))]

def bench_battles(work, opponent=None):
    """Battle folders with a truth log; with opponent, only those whose name starts with it."""
    d = os.path.join(work, 'battles')
    return [os.path.join(d, n) for n in sorted(os.listdir(d))
            if os.path.exists(os.path.join(d, n, 'truth.log.gz')) and (not opponent or n.startswith(opponent))]

def main(argv):
    vs = None; jout = None; opponent = None; recs = []
    it = iter(argv)
    for a in it:
        if a == '--vs': vs = next(it)
        elif a == '--json': jout = next(it)
        elif a == '--opponent': opponent = next(it)
        else: recs.append(a)
    if not recs:
        sys.exit(__doc__)
    out = {}
    for rec in recs:
        p = profile(rows_of(rec, 'manual'))
        p['key_gap_median_ticks'] = key_rhythm(rec)
        out[rec] = p
    if vs:
        rows = []
        for b in bench_battles(vs, opponent):
            rows += rows_of(b, 'hadur')
        out['bench:' + vs] = profile(rows)
    names = list(out)
    keys = sorted({k for p in out.values() for k in p})
    print('%-26s' % 'metric' + ''.join('%-24s' % os.path.basename(n.rstrip('/'))[:22] for n in names))
    for k in keys:
        print('%-26s' % k + ''.join('%-24s' % (out[n].get(k),) for n in names))
    if jout:
        with open(jout, 'w') as f: json.dump(out, f, indent=1)

if __name__ == '__main__': main(sys.argv[1:])
