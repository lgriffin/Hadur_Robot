#!/usr/bin/env python3
"""Per-robot leader trace: master v the leaders from truth-log bullet rows.

    python3 tools/leader_trace.py WORK_DIR OUT.tsv [CONTROL] [LEADER ...]

WORK_DIR is a multi-arm bench run (arms.tsv, battles/*/truth.log.gz). One row per opponent: each arm's
mean score share and damage taken (opponent bullet damage), then for the control and each leader the hit
rate on it (bullets of power 0.5 or more), the mean reversals per bullet flight, the share of flights with
0-1 reversals and the hit rate on those and on flights with 2 or more reversals. A flight counts reversals
from the tick the enemy fires, and hit rates are over resolved bullets (hit, wall or bullet-hit-bullet), so bullets
still in the air at the round's end are left out. Only battles arms.tsv lists as ok feed any column, and each
lead_ column is the mean over the seeds both arms finished of the leader's score less the control's.
"""
import csv, collections, os, shutil, statistics as st, subprocess, sys, tempfile

HERE = os.path.dirname(os.path.abspath(__file__))


def main():
    work, out = sys.argv[1], sys.argv[2]
    control = sys.argv[3] if len(sys.argv) > 3 else 'c'
    leaders = sys.argv[4:] or ['bb', 'dg']
    arms = [control] + leaders
    tmpdir = tempfile.mkdtemp()
    try:
        run(work, out, control, leaders, arms, tmpdir)
    finally:
        shutil.rmtree(tmpdir, ignore_errors=True)


def run(work, out, control, leaders, arms, tmpdir):
    bul = os.path.join(tmpdir, 'bul.tsv')
    subprocess.check_call([sys.executable, os.path.join(HERE, 'bullet_rows.py'), work, bul])
    sc = collections.defaultdict(lambda: collections.defaultdict(dict))
    ok = set()
    for r in csv.DictReader(open(os.path.join(work, 'arms.tsv')), delimiter='\t'):
        if r['ok'] == 'true' and r['arm'] in arms:
            o = r['opponent'].replace(' ', '_').replace('-', '_')
            sc[o][r['arm']][r['seed']] = (float(r['score_share']) * 100, float(r['theirBulletDamage']))
            ok.add((o, r['arm'], r['seed']))
    agg = collections.defaultdict(lambda: [0, 0, 0.0, 0, 0, 0, 0])
    for r in csv.DictReader(open(bul), delimiter='\t'):
        if r['arm'] not in arms or r['why'] not in ('hit', 'wall', 'bhb') or float(r['pow']) < 0.5:
            continue
        o = r['opp'].replace(' ', '_').replace('-', '_')
        if (o, r['arm'], r['seed']) not in ok:
            continue
        a = agg[(o, r['arm'])]
        hit = r['why'] == 'hit'
        low = float(r['revs']) <= 1
        a[0] += 1; a[1] += hit; a[2] += float(r['revs'])
        if low: a[3] += 1; a[4] += hit
        else: a[5] += 1; a[6] += hit
    missing = [(o, a) for o in sc for a in arms if a not in sc[o] or not agg.get((o, a))]
    print('leader_trace: %d opponents, %d arm cells without a score or flight rows' % (len(sc), len(missing)), file=sys.stderr)
    cols = ['opp']
    for a in arms: cols += ['score_' + a, 'dmg_taken_' + a, 'hit_pct_' + a, 'revs_per_flight_' + a,
                            'low_rev_share_' + a, 'hit_pct_low_rev_' + a, 'hit_pct_2plus_rev_' + a]
    for l in leaders: cols.append('lead_' + l)
    with open(out, 'w') as f:
        w = csv.writer(f, delimiter='\t'); w.writerow(cols)
        for o in sorted(sc):
            row = [o]
            for a in arms:
                v = list(sc[o].get(a, {}).values())
                s = st.mean(x[0] for x in v) if v else float('nan')
                d = st.mean(x[1] for x in v) if v else float('nan')
                g = agg.get((o, a))
                n = g[0] if g else 0
                row += ['%.1f' % s, '%.0f' % d,
                        '%.2f' % (100 * g[1] / n) if n else '', '%.2f' % (g[2] / n) if n else '',
                        '%.2f' % (g[3] / n) if n else '',
                        '%.2f' % (100 * g[4] / g[3]) if n and g[3] else '',
                        '%.2f' % (100 * g[6] / g[5]) if n and g[5] else '']
            for l in leaders:
                both = set(sc[o].get(l, {})) & set(sc[o].get(control, {}))
                row.append('%.1f' % st.mean(sc[o][l][k][0] - sc[o][control][k][0] for k in both) if both else '')
            w.writerow(row)


if __name__ == '__main__':
    main()
