#!/usr/bin/env python3
"""Heavy replies per extra heavy shot of ours: arm v control, from truth logs (power_copy_read's parsing).

    python3 tools/bait_ratio.py WORK_DIR OPPONENT_PREFIX CONTROL ARM [ARM...]
"""
import glob, sys
src = open(__file__.replace('bait_ratio', 'power_copy_read')).read().replace('\nmain()\n', '\n')
exec(src)
work, opp, ctl, arms = sys.argv[1], sys.argv[2], sys.argv[3], sys.argv[4:]
def tot(arm):
    n = oh = eh = el = ol = 0
    for p in glob.glob(f'{work}/battles/{opp}*-{arm}/truth.log.gz'):
        n += 1
        for r, d in battle(p).items():
            for _, pw in d['o']:
                if pw >= 1.5: oh += 1
                else: ol += 1
            for _, pe in d['e']:
                if pe >= 1.5: eh += 1
                else: el += 1
    n = max(n, 1)
    return n, oh / n, ol / n, eh / n, el / n
c = tot(ctl)
print(ctl, 'battles %d our heavy %.0f light %.0f | its heavy %.0f light %.0f' % c)
for a in arms:
    x = tot(a)
    dx = x[1] - c[1]; dy = x[3] - c[3]
    print(a, 'battles %d our heavy %.0f light %.0f | its heavy %.0f light %.0f' % x, '| extra heavy of ours %.0f, extra heavy replies %.0f, per bait shot %.2f' % (dx, dy, dy / dx if dx > 1 else float('nan')))
