"""Team bullets.log read (BENCH-573): how alike our five members move at each enemy shot, and the enemy's hit rate by that.

For every enemy bullet (an F row whose members field lists our members as name:x:y:heading:velocity) each living member's side of the
shot line is taken from the sign of its velocity across the line from the shooter, and the shot is binned by how many members share
the majority side (unanimous, all but one, split; with fewer than three members alive the shot is binned 'few'). A pooled enemy model
(one table fed every hit) should hit more when the members agree; a team that tracks members singly should not.
Output per team: shots, hit rate, and hit rate by agreement bin; and the spread of member speeds across the line.
Usage: python3 tools/team_styles.py work/RUN
"""
import collections
import glob
import math
import os
import sys


def lateral(shooter, member):
    """Signed speed of the member across the line from the shooter to it (0 when it has no velocity)."""
    mx, my, hd, v = member
    dx, dy = mx - shooter[0], my - shooter[1]
    d = math.hypot(dx, dy)
    if d < 1e-9:
        return 0.0
    vx, vy = v * math.sin(hd), v * math.cos(hd)
    return (vx * dy - vy * dx) / d


def members_of(field):
    out = {}
    for m in field.split(';'):
        a = m.split(':')
        if len(a) < 5:
            continue
        out[a[0]] = (float(a[1]), float(a[2]), float(a[3]), float(a[4]))
    return out


def agreement(shooter, members):
    """Bin label for the share of living members on the majority side, or 'few' under three alive."""
    if len(members) < 3:
        return 'few'
    sides = [1 if lateral(shooter, m) >= 0 else -1 for m in members.values()]
    top = max(sides.count(1), sides.count(-1))
    return 'unanimous' if top == len(sides) else ('majority-1' if top == len(sides) - 1 else 'split')


def read(root):
    res = collections.defaultdict(lambda: collections.defaultdict(lambda: [0, 0]))
    spread = collections.defaultdict(lambda: [0, 0.0])
    for d in sorted(glob.glob(root + '/battles/*')):
        p = d + '/bullets.log'
        if not os.path.exists(p):
            continue
        name = os.path.basename(d)
        if name.endswith('-baseline'):
            name = name[:-len('-baseline')]
        team = name.rsplit('-', 1)[0]
        shots = {}
        rows = [ln.rstrip('\n').split(',') for ln in open(p).read().splitlines()]
        for f in rows:
            if len(f) < 6:
                continue
            if f[2] == 'F' and len(f) > 9 and f[9] != '-':
                mem = members_of(f[9])
                shooter = (float(f[6]), float(f[7]))
                shots[(f[0], f[3])] = (agreement(shooter, mem), mem, shooter)
        mine = set()
        for _, mem, _ in shots.values():
            mine.update(mem)
        hit = set()
        for f in rows:
            if len(f) >= 7 and f[2] == 'H' and (f[0], f[3]) in shots and f[5] in mine:
                hit.add((f[0], f[3]))
        for k, (bin_, mem, shooter) in shots.items():
            h = 1 if k in hit else 0
            res[team][bin_][0] += 1
            res[team][bin_][1] += h
            lat = [abs(lateral(shooter, m)) for m in mem.values()]
            if len(lat) >= 3:
                mu = sum(lat) / len(lat)
                spread[team][0] += 1
                spread[team][1] += math.sqrt(sum((x - mu) ** 2 for x in lat) / len(lat))
    return res, spread


def main(root):
    res, spread = read(root)
    order = ['unanimous', 'majority-1', 'split', 'few']
    print('team | shots | hit%% | %s | mean spread of lateral speeds' % ' | '.join(order))
    for team in sorted(res):
        n = sum(v[0] for v in res[team].values())
        h = sum(v[1] for v in res[team].values())
        cells = []
        for b in order:
            s, k = res[team].get(b, [0, 0])
            cells.append('%.1f%% (%d)' % (100.0 * k / s, s) if s else '-')
        sp = spread[team]
        print('%s | %d | %.1f | %s | %.2f' % (team, n, 100.0 * h / max(1, n), ' | '.join(cells), sp[1] / max(1, sp[0])))


if __name__ == '__main__':
    main(sys.argv[1])
