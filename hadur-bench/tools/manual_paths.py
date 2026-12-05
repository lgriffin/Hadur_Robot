#!/usr/bin/env python3
"""Plot our path and the enemy's, round by round, from a truth log.

    python3 manual_paths.py RECORDING OUT.png [--rounds 0,3,6] [--us me|enemy]

RECORDING is a folder with truth.log.gz (or the log). The path is coloured from dark (round start) to
light (round end); a red cross marks every tick our energy fell by 1 or more (a bullet hit); the
enemy's path is the grey line. --us enemy plots the second robot's path as ours (for logs where the
bench recorded the other way round).
"""
import gzip, os, sys
import matplotlib
matplotlib.use('Agg')
import matplotlib.pyplot as plt

def load(path):
    log = path if path.endswith('.gz') else os.path.join(path, 'truth.log.gz')
    rounds = {}
    with gzip.open(log, 'rt') as f:
        for line in f:
            if not line.startswith('T,'): continue
            p = line.split(',')
            r = int(p[1])
            shots = [b.split(':') for b in p[13].split() if b.startswith('H:')] if len(p) > 13 else []
            rounds.setdefault(r, []).append((int(p[2]), [float(x) for x in p[3:8]], [float(x) for x in p[8:13]], shots))
    return rounds

def main(argv):
    if len(argv) < 2: sys.exit(__doc__)
    rec, out = argv[0], argv[1]
    sel = None; enemy = False
    it = iter(argv[2:])
    for a in it:
        if a == '--rounds': sel = [int(x) for x in next(it).split(',')]
        elif a == '--us': enemy = next(it) == 'enemy'
    rounds = load(rec)
    ids = sel if sel is not None else sorted(rounds)
    cols = min(3, len(ids)); rows = (len(ids) + cols - 1) // cols
    fig, axes = plt.subplots(rows, cols, figsize=(5.2 * cols, 4.1 * rows), squeeze=False)
    if len(ids) > 12: print('plotting %d rounds; pass --rounds for a few' % len(ids))
    for ax, r in zip(axes.flat, ids):
        ticks = rounds[r]
        mine = [(t, (e if enemy else m), (m if enemy else e), sh) for t, m, e, sh in ticks]
        xs = [m[1][0] for m in mine]; ys = [m[1][1] for m in mine]
        ax.plot([m[2][0] for m in mine], [m[2][1] for m in mine], color='#aaaaaa', lw=0.8, label='enemy')
        ax.scatter(xs, ys, c=[m[0] for m in mine], cmap='viridis', s=3, label='us')
        hx, hy = [], []
        for i in range(1, len(mine)):
            drop = mine[i - 1][1][4] - mine[i][1][4]
            # Energy spent firing shows as a drop too: a bullet of ours that has just left our centre is that cost.
            for b in mine[i][3]:
                if not enemy and abs(float(b[1]) - mine[i][1][0]) < 25 and abs(float(b[2]) - mine[i][1][1]) < 25:
                    drop -= float(b[4])
            if drop >= 1.0:
                hx.append(mine[i][1][0]); hy.append(mine[i][1][1])
        ax.scatter(hx, hy, marker='x', color='red', s=60, zorder=5, label='hit taken')
        ax.set_xlim(0, 800); ax.set_ylim(0, 600); ax.set_aspect('equal')
        ax.set_title('round %d: %d ticks, %d hits' % (r, len(mine), len(hx)), fontsize=9)
        ax.tick_params(labelsize=7)
    for ax in list(axes.flat)[len(ids):]: ax.axis('off')
    axes.flat[0].legend(fontsize=7, loc='lower left')
    fig.tight_layout()
    fig.savefig(out, dpi=110)

if __name__ == '__main__': main(sys.argv[1:])
