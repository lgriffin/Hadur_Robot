#!/usr/bin/env python3
"""Offline read: does a heavy-only wave view predict heavy arrivals better than the mixed view?

    python3 tools/heavy_view_read.py GLOB [GLOB...]

From truth logs: a counterfactual wave from our position at every 3rd tick, at heavy (1.9) and tiny (0.1) speed, with the
enemy's real arrival offset (guess factor). Chronological leave-future-out kNN, the main gun's way (k neighbours, densest
angle): mixed pool (85% tiny / 15% heavy waves, flight time a feature) v heavy-only pool, scored on heavy waves.
"""
import gzip, glob, math, sys, random
import numpy as np
VH, VT = 20 - 3 * 1.9, 20 - 3 * 0.1
def rounds(path):
    cur = {}; 
    for line in gzip.open(path, 'rt'):
        f = line.split(',')
        if f[0] != 'T': continue
        r = int(f[1])
        cur.setdefault(r, []).append((int(f[2]), float(f[3]), float(f[4]), float(f[8]), float(f[9]), float(f[10]), float(f[11]), float(f[12] or 0)))
    return cur
def waves(rows, step=3):
    a = np.array(rows)
    out = []
    n = len(a)
    for i in range(2, n - 90, step):
        t0, mx, my, ex, ey, ehd, ev, ee = a[i]
        if a[i][7] <= 0: break
        bear = math.atan2(ex - mx, ey - my); d = math.hypot(ex - mx, ey - my)
        lat = ev * math.sin(ehd - bear)
        acc = (ev - a[i - 1][6])
        for cls, v in ((1, VH), (0, VT)):
            # arrival
            seg = a[i + 1:min(n, i + 100)]
            ok = v * (seg[:, 0] - t0) >= np.hypot(seg[:, 3] - mx, seg[:, 4] - my)
            if not ok.any(): continue
            tb = i + 1 + int(ok.argmax())
            off = math.atan2(a[tb][3] - mx, a[tb][4] - my) - bear
            off = (off + math.pi) % (2 * math.pi) - math.pi
            dr = 1.0 if lat >= 0 else -1.0
            esc = math.asin(8.0 / v)
            gf = max(-1.5, min(1.5, off * dr / esc))
            # wall room ahead along direction: crude, distance to nearest wall of the enemy over 400
            w = min(a[i][3], 800 - a[i][3], a[i][4], 600 - a[i][4]) / 400.0
            feat = [min(91.0, d / v) / 91.0, abs(ev) / 8.1, abs(math.sin(ehd - bear)), (math.cos(ehd - bear) + 1) / 2, (max(-2, min(1, acc)) + 2) / 3, min(1.0, w)]
            out.append((t0, a[tb][0], cls, feat, gf, math.atan(18.0 / d) / esc))
    return out
W = np.array([3, 4, 3, 2, 2, 3.0])
def predict(train_f, train_g, q, k, bw):
    d = np.sqrt((((train_f - q) * W) ** 2).sum(1))
    idx = np.argpartition(d, min(k, len(d) - 1))[:k] if len(d) > k else np.arange(len(d))
    g = train_g[idx]
    dens = np.exp(-0.5 * ((g[:, None] - g[None, :]) / bw) ** 2).sum(1)
    return g[np.argmax(dens)]
def run(path, k=20):
    random.seed(1)
    ws = []
    for r, rows in sorted(rounds(path).items()):
        ws += [(r,) + w for w in waves(rows)]
    # pools: every (round,t0) picks one class for the "real" learner
    pickH = {}
    # chronological by (round, t0)
    ws.sort(key=lambda w: (w[0], w[1], w[3]))
    res = {'mixed': [0, 0], 'heavy': [0, 0], 'tiny': [0, 0]}
    mixF, mixG, hvF, hvG, tnF, tnG = [], [], [], [], [], []
    pending = []   # (arrival key, cls, feat, gf, chosen)
    for w in ws:
        r, t0, tb, cls, feat, gf, hw = w
        key = (r, t0)
        # release arrived samples into pools
        still = []
        for p in pending:
            if (p[0][0], p[0][1]) <= (r, t0):
                (_, _, ptb, pcls, pfeat, pgf, _), chosen = p
                if chosen:
                    mixF.append(pfeat); mixG.append(pgf)
                    if pcls == 1: hvF.append(pfeat); hvG.append(pgf)
                    else: tnF.append(pfeat); tnG.append(pgf)
            else: still.append(p)
        pending = still
        nq = res.setdefault('_n', [0]); nq[0] += 1
        if cls == 1 and nq[0] % 6 == 0 and len(hvF) > 60 and len(mixF) > 200 and len(tnF) > 200:
            q = np.array(feat)
            for name, F, G in (('mixed', mixF, mixG), ('heavy', hvF, hvG), ('tiny', tnF, tnG)):
                pg = predict(np.array(F), np.array(G), q, k, hw)
                res[name][0] += abs(pg - gf) < hw; res[name][1] += 1
        # real learner: heavy w.p. .15 else tiny, at this tick
        if cls == 1 and random.random() < 0.15: chosen = True
        elif cls == 0 and random.random() < 0.85: chosen = True
        else: chosen = False
        # arrival time as (round, tb) approximated by (r, tb)
        pending.append(((r, tb, tb, cls, feat, gf, hw), chosen))
    return res
if __name__ == '__main__':
    tot = {'mixed': [0, 0], 'heavy': [0, 0], 'tiny': [0, 0]}
    files = [p for g in sys.argv[1:] for p in sorted(glob.glob(g))]
    for p in files:
        r = run(p)
        for k in tot: tot[k][0] += r[k][0]; tot[k][1] += r[k][1]
        print(p.split('/')[-2][-24:], {k: '%.1f%% (%d)' % (100 * v[0] / max(v[1], 1), v[1]) for k, v in r.items() if k != '_n'}, flush=True)
    print('TOTAL', {k: '%.1f%% (%d)' % (100 * v[0] / max(v[1], 1), v[1]) for k, v in tot.items()})
