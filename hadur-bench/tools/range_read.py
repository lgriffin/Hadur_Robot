#!/usr/bin/env python3
"""Range read (BENCH-420): where we stand, and what happens to the bullets fired from each range, from truth logs.

Usage: range_read.py WORKDIR-scan OUT-PREFIX [--jobs N] [--arms c,bb]
Writes small tables, one row per robot x arm x cell, never the logs:
  OUT-PREFIX-occ.tsv.gz      robot, arm, band, ticks, wall_ticks (our wall distance under 60 px), enemy_air (sum of enemy bullets in flight), our_air
  OUT-PREFIX-bullets.tsv.gz  robot, arm, owner (H = ours, E = enemy), band (distance at fire), power class (tiny under 0.3, mid 0.3-1.5, heavy 1.5+), outcome -> n
  OUT-PREFIX-rounds.tsv      robot, arm, seed, rounds, damage we dealt, damage we took, our shots, enemy shots
  OUT-PREFIX-battles.tsv     every battle directory taken and whether its log was read
Bands are the distance in px (0-100, 100-250, 250-450, 450+). Read-only: it opens truth.log.gz and nothing else.
"""
import collections, csv, glob, gzip, math, multiprocessing, os, sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import bullet_outcomes as bo  # noqa: E402

BANDS = [(0, 100), (100, 250), (250, 450), (450, 100000)]


def band(d):
    for i, (a, b) in enumerate(BANDS):
        if a <= d < b:
            return i
    return len(BANDS) - 1


def pclass(p):
    return 'tiny' if p < 0.3 else ('mid' if p <= 1.5 else 'heavy')


class Sink:
    def __init__(self, fn):
        self.fn = fn

    def writerow(self, row):
        self.fn(row)


def one(args):
    bd, = args
    name = os.path.basename(bd)
    robot, seed, arm = name.rsplit('-', 2)
    bul = collections.Counter(); occ = collections.Counter(); rnd = [0, 0.0, 0.0, 0, 0]

    def on_bullet(r):
        # arm seed round owner t0 power d0 tend out ...
        bul[(r[3], band(float(r[6])), pclass(float(r[5])), r[8])] += 1

    def on_round(r):
        # arm seed round ticks He Ee Hspend Espend Hshots Eshots Hhits Ehits Hdealt Edealt ...
        rnd[0] += 1; rnd[1] += float(r[12]); rnd[2] += float(r[13]); rnd[3] += int(r[8]); rnd[4] += int(r[9])

    def on_tick(r):
        # arm seed round t dist He Ee Hv Ev Hwall Ewall Hair Eair
        b = band(float(r[4]))
        occ[(b, 'ticks')] += 1
        if float(r[9]) < 60: occ[(b, 'wall')] += 1
        occ[(b, 'eair')] += int(r[12]); occ[(b, 'hair')] += int(r[11])

    try:
        bo.run(bd, arm, seed, Sink(on_bullet), Sink(on_round), Sink(on_tick))
    except Exception as e:  # a truncated or odd log is listed, not fatal
        sys.stderr.write('unreadable %s: %s\n' % (name, type(e).__name__))
        return name, None
    return name, (robot, arm, seed, bul, occ, rnd)


def main():
    argv = sys.argv[1:]
    jobs = 4; arms = ('c', 'bb')
    if '--jobs' in argv:
        i = argv.index('--jobs'); jobs = int(argv[i + 1]); del argv[i:i + 2]
    if '--arms' in argv:
        i = argv.index('--arms'); arms = tuple(argv[i + 1].split(',')); del argv[i:i + 2]
    scan, out = argv[0], argv[1]
    bds = [b for b in sorted(glob.glob(scan + '/battles/*'))
           if b.rsplit('-', 1)[1] in arms and os.path.exists(b + '/truth.log.gz')]
    if not bds:
        sys.exit('no truth logs under ' + scan + '/battles')
    B = collections.Counter(); O = collections.Counter(); R = []; listed = []
    with multiprocessing.Pool(jobs) as pool:
        for name, res in pool.imap_unordered(one, [(b,) for b in bds]):
            if res is None:
                listed.append((name, 'unreadable')); continue
            robot, arm, seed, bul, occ, rnd = res
            listed.append((name, 'read'))
            for (o, b, c, outc), n in bul.items():
                B[(robot, arm, o, b, c, outc)] += n
            for (b, k), n in occ.items():
                O[(robot, arm, b, k)] += n
            R.append((robot, arm, seed, rnd[0], '%.1f' % rnd[1], '%.1f' % rnd[2], rnd[3], rnd[4]))
    with gzip.open(out + '-bullets.tsv.gz', 'wt') as f:
        w = csv.writer(f, delimiter='\t'); w.writerow('robot arm owner band cls outcome n'.split())
        for k in sorted(B): w.writerow(list(k) + [B[k]])
    with gzip.open(out + '-occ.tsv.gz', 'wt') as f:
        w = csv.writer(f, delimiter='\t'); w.writerow('robot arm band ticks wall_ticks enemy_air our_air'.split())
        keys = sorted({(r, a, b) for (r, a, b, _) in O})
        for r, a, b in keys:
            w.writerow([r, a, b, O[(r, a, b, 'ticks')], O[(r, a, b, 'wall')], O[(r, a, b, 'eair')], O[(r, a, b, 'hair')]])
    with open(out + '-rounds.tsv', 'w') as f:
        w = csv.writer(f, delimiter='\t'); w.writerow('robot arm seed rounds dealt taken our_shots enemy_shots'.split())
        for r in sorted(R): w.writerow(r)
    with open(out + '-battles.tsv', 'w') as f:
        w = csv.writer(f, delimiter='\t'); w.writerow(['battle', 'status'])
        for r in sorted(listed): w.writerow(r)
    bad = sum(1 for _, s in listed if s != 'read')
    print('%d battles read, %d unreadable' % (len(listed) - bad, bad))
    if bad * 10 > len(listed): sys.exit('more than a tenth of the logs were unreadable')


if __name__ == '__main__':
    main()
