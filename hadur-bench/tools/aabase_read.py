#!/usr/bin/env python3
"""A/A baseline read (pc-aabase): per-opponent noise of master against its A/A copy.

Reads a two-arm arms.tsv from bench-top20.sh (arms c and aa, same opponents and seeds). Per opponent: mean score
share of each arm, the paired difference aa - c over the seeds both finished, its standard deviation and the
standard error of the mean. A later screen on the same panel counts a per-robot gain as real only when it clears
this robot's own A/A spread (the guard for the movement rebuild's Stage 2 screens).

guard_sd in the TSV is the robot's sd shrunk toward the panel median spread (6 seeds give only 5 degrees of
freedom, so one robot's own sd can be far off); a later screen's per-seed difference is judged against it.
Failed battles (ok not true) are left out: their 50% share is made up.

Writes a markdown report (pooled A/A, spread percentiles, the noisiest 30 robots) and a TSV of every robot.

Usage: aabase_read.py ARMS.tsv --out REPORT.md --tsv PER_ROBOT.tsv
"""
import argparse
import csv
import statistics as st
import sys
from collections import defaultdict

PRIOR_DF = 5


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('arms')
    ap.add_argument('--out', required=True)
    ap.add_argument('--tsv', required=True)
    ap.add_argument('--panel', help='panel file: robots with no paired seed are listed in the report')
    a = ap.parse_args()
    d = defaultdict(lambda: defaultdict(dict))
    failed = 0
    with open(a.arms, newline='') as f:
        for r in csv.DictReader(f, delimiter='\t'):
            if r.get('ok', 'true').strip().lower() != 'true':
                failed += 1
                continue  # a failed battle carries a made-up 50% share
            try:
                d[r['opponent']][r['arm']][r['seed']] = float(r['score_share']) * 100
            except (KeyError, ValueError):
                continue
    rows = []
    thin = []
    for o, arms in d.items():
        c, aa = arms.get('c', {}), arms.get('aa', {})
        keys = sorted(set(c) & set(aa))
        if not keys:
            continue
        if len(keys) < 2:
            thin.append(o)
        diffs = [aa[k] - c[k] for k in keys]
        sd = st.stdev(diffs) if len(diffs) > 1 else float('nan')
        se = sd / len(diffs) ** 0.5 if len(diffs) > 1 else float('nan')
        rows.append((o, len(keys), st.mean(c[k] for k in keys), st.mean(aa[k] for k in keys), st.mean(diffs), sd, se))
    if not rows:
        sys.exit('no opponent has both arms')
    rows.sort(key=lambda x: -(x[5] if x[5] == x[5] else 0))
    # A robot's own sd from a few seeds is itself noisy: the guard shrinks it toward the panel median spread, weighting
    # the robot's own seeds (n - 1 degrees of freedom) against PRIOR_DF of the median.
    med = st.median([r[5] for r in rows if r[5] == r[5]]) if any(r[5] == r[5] for r in rows) else float('nan')
    def guard(n, sd):
        if sd != sd:
            return med
        return ((max(n - 1, 0) * sd * sd + PRIOR_DF * med * med) / (max(n - 1, 0) + PRIOR_DF)) ** 0.5
    with open(a.tsv, 'w') as f:
        f.write('opponent\tseeds\tc\taa\taa_minus_c\tsd\tse\tguard_sd\n')
        for o, n, c, aa, m, sd, se in sorted(rows):
            f.write(f'{o}\t{n}\t{c:.2f}\t{aa:.2f}\t{m:+.2f}\t{sd:.2f}\t{se:.2f}\t{guard(n, sd):.2f}\n')
    all_d = [m for _, _, _, _, m, _, _ in rows]
    sds = sorted(r[5] for r in rows if r[5] == r[5])
    pct = lambda p: sds[min(len(sds) - 1, int(p * len(sds)))] if sds else float('nan')
    with open(a.out, 'w') as f:
        f.write('# pc-aabase: master v its A/A copy on the 85-97 lower-half panel\n\n')
        f.write(f'- Opponents with both arms: {len(rows)}; c mean {st.mean(r[2] for r in rows):.2f}, aa mean {st.mean(r[3] for r in rows):.2f}.\n')
        f.write(f'- Pooled aa - c: {st.mean(all_d):+.3f} +- {st.stdev(all_d) / len(all_d) ** 0.5:.3f} (per-robot means, SE over robots).\n')
        f.write(f'- Failed battles left out: {failed}. Robots with under 2 paired seeds (no spread): {len(thin)}'
                + (' (' + ', '.join(sorted(thin)) + ')' if thin else '') + '.\n')
        if a.panel:
            want = [l.split(' | ')[0].strip() for l in open(a.panel) if l.strip() and not l.startswith('#')]
            have = {r[0] for r in rows}
            miss = [w for w in want if w not in have]
            f.write(f'- Panel robots with no paired seed: {len(miss)} of {len(want)}' + (' (' + ', '.join(miss) + ')' if miss else '') + '.\n')
        f.write(f'- Per-robot seed-to-seed spread of aa - c (sd): median {pct(0.5):.2f}, 75th {pct(0.75):.2f}, 90th {pct(0.9):.2f}.\n\n')
        f.write('## Noisiest 30 robots (largest sd of aa - c)\n\n| robot | seeds | c | aa | aa - c | sd |\n|---|---|---|---|---|---|\n')
        for o, n, c, aa, m, sd, se in rows[:30]:
            f.write(f'| {o} | {n} | {c:.1f} | {aa:.1f} | {m:+.2f} | {sd:.2f} |\n')


if __name__ == '__main__':
    main()
