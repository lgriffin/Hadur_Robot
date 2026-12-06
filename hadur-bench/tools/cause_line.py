#!/usr/bin/env python3
"""One-line cause per opponent, from the truth logs of a bench run's control arm.

    python3 tools/cause_line.py WORK_DIR OUT.tsv [ARM]

ARM is the arm read (default c). Per opponent: how its gun aims at us (the share of its hits that fit
head-on, linear or circular aim, and its hit rate by fire distance), how close we let it come (share of
ticks within 50 px), how often we stand still, and damage dealt against damage taken (from result.csv).
The 'cause' column names the largest lever those numbers point at; it is a reading to test, not a verdict.
"""
import csv, gzip, io, math, os, re, sys
from collections import defaultdict

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import bullet_rows
from antiram_diag import ticks_stats


def main():
    work, outp = sys.argv[1], sys.argv[2]
    arm_want = sys.argv[3] if len(sys.argv) > 3 else 'c'
    bd = os.path.join(work, 'battles')
    acc = defaultdict(lambda: dict(t=defaultdict(float), cls=defaultdict(lambda: [0, 0]), dist=[[0, 0] for _ in range(4)],
                                   dealt=0.0, taken=0.0, n=0))
    h = {k: i for i, k in enumerate(bullet_rows.HDR)}
    for name in sorted(os.listdir(bd)):
        m = re.match(r'(.*)-(\d+)-(\w+)$', name)
        p = os.path.join(bd, name, 'truth.log.gz')
        rc = os.path.join(bd, name, 'result.csv')
        if not m or m.group(3) != arm_want or not os.path.exists(p) or not os.path.exists(rc):
            continue
        row = next(csv.DictReader(open(rc)), {})
        if row.get('ok') != 'true':
            continue
        opp = m.group(1)
        try:
            ts = ticks_stats(p)
            buf = io.StringIO()
            bullet_rows.run(p, arm_want, opp, '0', buf)
        except Exception as e:
            sys.stderr.write('%s: %r\n' % (name, e))
            continue
        a = acc[opp]
        for k, v in ts.items():
            a['t'][k] += v
        a['n'] += 1
        for r in csv.reader(io.StringIO(buf.getvalue()), delimiter='\t'):
            hit = r[h['why']] == 'hit'
            d = float(r[h['dist']])
            c = a['cls'][r[h['cls']]]
            c[0] += 1
            c[1] += hit
            b = 0 if d < 150 else 1 if d < 300 else 2 if d < 500 else 3
            a['dist'][b][0] += 1
            a['dist'][b][1] += hit
    with open(outp, 'w', newline='') as f:
        w = csv.writer(f, delimiter='\t', lineterminator='\n')
        w.writerow(['opp', 'battles', 'bullets', 'hit_pct', 'gun', 'gun_hit_share', 'h150', 'h300', 'h500', 'hfar',
                    'contact_pct', 'still_pct', 'cause'])
        for opp, a in sorted(acc.items()):
            n = sum(c[0] for c in a['cls'].values())
            hits = sum(c[1] for c in a['cls'].values())
            if not n:
                continue
            gun, (gn, gh) = max(a['cls'].items(), key=lambda kv: kv[1][1])
            tk = a['t']['ticks'] or 1
            contact = 100.0 * a['t']['contact'] / tk
            still = 100.0 * a['t']['still'] / tk
            pc = lambda x: 100.0 * x[1] / x[0] if x[0] else float('nan')
            hr = [pc(x) for x in a['dist']]
            if not hits:
                cause = 'no hits: %d bullets, none landed' % n
            elif contact >= 5:
                close = 'hit %.0f%% inside 150 px' % hr[0] if hr[0] == hr[0] else 'no bullets inside 150 px'
                cause = 'charger: %.0f%% of ticks in contact, %s' % (contact, close)
            elif gh / hits >= 0.5 and gun in ('hot', 'lin'):
                cause = 'plain %s aim takes %.0f%% of its hits (%.0f%% hit rate): a simple-aim dodge or a stop-go reading' % (
                    gun, 100.0 * gh / hits, 100.0 * hits / n)
            elif hr[3] == hr[3] and hr[3] >= 0.6 * (100.0 * hits / n):
                cause = 'hit at long range too (%.0f%% beyond 500 px): reading of our path, a flattener or distance line' % hr[3]
            elif hr[0] == hr[0] and hr[0] > 1.5 * (100.0 * hits / n):
                cause = 'hit mostly close (%.0f%% inside 150 px against %.0f%% overall): a distance line' % (hr[0], 100.0 * hits / n)
            else:
                cause = 'learning gun (%s %.0f%% of hits, %.0f%% overall): surf-side, no single lever' % (
                    gun, 100.0 * gh / max(1, hits), 100.0 * hits / n)
            w.writerow([opp, a['n'], n, '%.1f' % (100.0 * hits / n), gun, '%.0f' % (100.0 * gh / max(1, hits)),
                        *['%.1f' % x for x in hr], '%.1f' % contact, '%.1f' % still, cause])


if __name__ == '__main__':
    main()
