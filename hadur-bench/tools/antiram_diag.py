#!/usr/bin/env python3
"""Anti-ram diagnostic: how each defender (the arm) fares against each charger (the opponent), from truth logs.

    python3 tools/antiram_diag.py WORK_DIR OUT.tsv

One row for each arm and opponent, pooled over the battles in WORK_DIR/battles. Columns:
  rounds, ticks; contact_share (ticks within 50 px of the opponent); first_contact (mean tick of the first contact a round,
  rounds with none count as the round's length); contact_wall (mean distance to the nearest wall when contact begins);
  wall_mean (mean distance to the nearest wall over all ticks); pinned (share of ticks within 40 px of a wall and
  under 100 px of the opponent); speed (mean |velocity|); still (share of ticks under 0.5 px/tick);
  bullets (enemy bullets), close (those fired from under 200 px), close_hit (share of those that hit us), and the hit
  share by fire distance (d60, d100, d150, d200) and by our wall distance at fire (w40, w80, w130, wfar).
Bullet reading is the truth-log matcher of tools/bullet_rows.py.
"""
import gzip, math, os, re, sys, io, csv
from collections import defaultdict

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import bullet_rows

W, H = 800.0, 600.0
CONTACT = 50.0
# Shots fired from under FAR px count as close; the last distance bucket (d200) runs from 150 px to FAR.
# ANTIRAM_FAR=250 widens it for a card that tests a swerve zone beyond 200 px; the default is unchanged.
FAR = float(os.environ.get('ANTIRAM_FAR', '200'))


def ticks_stats(path):
    rounds = defaultdict(list)
    with gzip.open(path, 'rt') as f:
        for line in f:
            if not line.startswith('T,'):
                continue
            p = line.rstrip('\n').split(',', 13)
            rounds[int(p[1])].append((int(p[2]), [float(x) for x in p[3:8]], [float(x) for x in p[8:13]]))
    s = dict(rounds=len(rounds), ticks=0, contact=0, first=0.0, cwall=0.0, ncon=0, wall=0.0, pinned=0, speed=0.0, still=0)
    for tk in rounds.values():
        first = None
        for t, me, en in tk:
            d = math.hypot(me[0] - en[0], me[1] - en[1])
            w = min(me[0], W - me[0], me[1], H - me[1])
            s['ticks'] += 1
            s['wall'] += w
            s['speed'] += abs(me[3])
            s['still'] += abs(me[3]) < 0.5
            if d < CONTACT:
                s['contact'] += 1
                if first is None:
                    first = t
                    s['cwall'] += w
                    s['ncon'] += 1
            if w < 40 and d < 100:
                s['pinned'] += 1
        s['first'] += first if first is not None else tk[-1][0] + 1
    return s


def bullet_stats(path, arm, opp):
    buf = io.StringIO()
    bullet_rows.run(path, arm, opp, '0', buf)
    rows = list(csv.reader(io.StringIO(buf.getvalue()), delimiter='\t'))
    h = {k: i for i, k in enumerate(bullet_rows.HDR)}
    out = dict(n=0, close=0, hit=0, d=[[0, 0] for _ in range(4)], w=[[0, 0] for _ in range(4)])
    for r in rows:
        out['n'] += 1
        dist = float(r[h['dist']])
        if dist >= FAR:
            continue
        hit = r[h['why']] == 'hit'
        wall = float(r[h['wall']])
        out['close'] += 1
        out['hit'] += hit
        db = 0 if dist < 60 else 1 if dist < 100 else 2 if dist < 150 else 3
        wb = 0 if wall < 40 else 1 if wall < 80 else 2 if wall < 130 else 3
        out['d'][db][0] += 1; out['d'][db][1] += hit
        out['w'][wb][0] += 1; out['w'][wb][1] += hit
    return out


def main():
    work, outp = sys.argv[1], sys.argv[2]
    bd = os.path.join(work, 'battles')
    acc = defaultdict(lambda: dict(t=defaultdict(float), b=dict(n=0, close=0, hit=0, d=[[0, 0] for _ in range(4)], w=[[0, 0] for _ in range(4)])))
    for name in sorted(os.listdir(bd)):
        p = os.path.join(bd, name, 'truth.log.gz')
        rc = os.path.join(bd, name, 'result.csv')
        if not os.path.exists(rc) or not os.path.exists(p):
            continue
        with open(rc) as rf:
            ok = next(csv.DictReader(rf), {}).get('ok') == 'true'
        if not ok:
            sys.stderr.write('%s: battle failed, left out\n' % name)
            continue
        m = re.match(r'(.*)-(\d+)-(\w+)$', name)
        if not m:
            continue
        opp, arm = m.group(1), m.group(3)
        try:
            ts = ticks_stats(p)
            bs = bullet_stats(p, arm, opp)
        except Exception as e:
            sys.stderr.write('%s: %r\n' % (name, e))
            continue
        a = acc[(arm, opp)]
        for k, v in ts.items():
            a['t'][k] += v
        a['t']['battles'] += 1
        b = a['b']
        b['n'] += bs['n']; b['close'] += bs['close']; b['hit'] += bs['hit']
        for i in range(4):
            for j in range(2):
                b['d'][i][j] += bs['d'][i][j]
                b['w'][i][j] += bs['w'][i][j]

    def pct(x, n):
        return '%.1f' % (100.0 * x / n) if n else ''
    cols = ['arm', 'opp', 'battles', 'rounds', 'contact_share', 'first_contact', 'contact_wall', 'wall_mean', 'pinned', 'speed',
            'still', 'bullets', 'close', 'close_hit', 'd60', 'd100', 'd150', 'd200', 'w40', 'w80', 'w130', 'wfar']
    with open(outp, 'w', newline='') as f:
        w = csv.writer(f, delimiter='\t', lineterminator='\n')
        w.writerow(cols)
        for (arm, opp), a in sorted(acc.items()):
            t, b = a['t'], a['b']
            tk = t['ticks'] or 1
            r = t['rounds'] or 1
            w.writerow([arm, opp, int(t['battles']), int(t['rounds']), pct(t['contact'], tk), '%.0f' % (t['first'] / r),
                        '%.0f' % (t['cwall'] / t['ncon']) if t['ncon'] else '', '%.0f' % (t['wall'] / tk), pct(t['pinned'], tk),
                        '%.2f' % (t['speed'] / tk), pct(t['still'], tk), b['n'], b['close'], pct(b['hit'], b['close'])]
                       + [pct(x[1], x[0]) for x in b['d']] + [pct(x[1], x[0]) for x in b['w']])


if __name__ == '__main__':
    main()
