#!/usr/bin/env python3
"""Per-opponent battle wins and mean score share by arm, from a bench arms.tsv (BENCH-436).

Usage: win_table.py ARMS.TSV OUT.tsv
A battle is a win when our score is above the opponent's. Rows: opponent, arm, battles, wins, win rate, mean score share."""
import csv, sys, collections
rows = collections.defaultdict(lambda: [0, 0, 0.0])
for r in csv.DictReader(open(sys.argv[1]), delimiter='\t'):
    if r.get('ok') != 'true': continue
    k = (r['opponent'], r['arm']); a = rows[k]
    a[0] += 1; a[1] += float(r['score']) > float(r['theirScore']); a[2] += float(r['score_share'])
with open(sys.argv[2], 'w') as f:
    w = csv.writer(f, delimiter='\t'); w.writerow('opponent arm battles wins win_rate mean_share'.split())
    for (o, arm), (n, wn, sh) in sorted(rows.items()):
        w.writerow([o, arm, n, wn, '%.3f' % (wn / n), '%.4f' % (sh / n)])
