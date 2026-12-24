"""Hit forensics for the team dodge (R1 of the per-team plan): what the dodge priced on the line each enemy bullet took.

Needs battle directories from a team run of the tmprof build (member-N.log with PR records, TMODE-75) and
TeamHarvester's bullets.log. Usage:
    python3 tools/team_forensics.py --out report.md work/RUN [work/RUN2 ...]

Each enemy bullet (F row, with the true heading and every member's state) is matched to the PR records the members
wrote for it: the same round, the shooter's class, the nearest fire tick (within 6) and a source within 80 px, nearest in time and place when several fit. A member's record
is matched to its member by the position it logged. For every bullet and member the weight on the true line is the
sum of the shares of the priced headings within the member's half-width angle of the true heading. A hit on a member
is then sorted:
  unseen        the member wrote no record for the bullet (the shot was not detected before it arrived)
  not for me    a record, with an aimed weight under 0.05 (the dodge thought the shot was meant for a teammate)
  priced wrong  weight on the true line under 0.10
  priced right  weight on the true line of 0.10 or more, and the member was still hit
The calibration table gives the hit rate of bullets by the weight put on their true line: a dodge that prices well
shows a hit rate falling as the weight rises.
"""
import argparse
import collections
import glob
import math
import os

HALF_WIDTH = 18.0
AIMED_FLOOR = 0.05
RIGHT = 0.10
BUCKETS = [(0.0, 0.01), (0.01, 0.10), (0.10, 0.25), (0.25, 0.50), (0.50, 1.01)]


def norm(a):
    while a > math.pi:
        a -= 2 * math.pi
    while a < -math.pi:
        a += 2 * math.pi
    return a


def klass(name):
    """A robot's class: the name without a trailing ' (n)' marker or a version."""
    s = name.strip()
    while s.endswith(')') and ' (' in s:
        s = s[:s.rindex(' (')].strip()
    return s.split(' ')[0]


def battles(root):
    return [d for d in sorted(glob.glob(os.path.join(root, 'battles', '*')))
            if os.path.exists(os.path.join(d, 'bullets.log'))]


def read_fires(d):
    fires, hits = {}, {}
    for line in open(os.path.join(d, 'bullets.log')):
        f = line.rstrip('\n').split(',')
        if len(f) >= 10 and f[2] == 'F' and f[9] != '-':
            members = {}
            for m in f[9].split(';'):
                if m.count(':') < 4:
                    continue
                name, x, y, h, v = m.rsplit(':', 4)
                members[name] = (float(x), float(y))
            fires[(f[0], f[3])] = dict(turn=int(f[1]), owner=f[4], power=float(f[5]), x=float(f[6]), y=float(f[7]),
                                       heading=float(f[8]), members=members)
        elif len(f) >= 6 and f[2] == 'H':
            hits[(f[0], f[3])] = f[5]
    return fires, hits


def read_records(d):
    """PR records by (round, shooter class): [(fireTick, sx, sy, aimed, [(heading, share)], meX, meY)]."""
    recs = collections.defaultdict(list)
    for path in sorted(glob.glob(os.path.join(d, 'member-*.log'))):
        with open(path, errors='replace') as fh:
            for line in fh:
                if ',PR,' not in line:
                    continue
                f = line.rstrip('\n').split(',')
                if len(f) < 12 or f[2] != 'PR':
                    continue
                try:
                    heads = []
                    if f[9] != '-':
                        for p in f[9].split(';'):
                            h, w = p.split(':')
                            heads.append((float(h), float(w)))
                    recs[(f[0], f[4])].append((int(f[3]), float(f[5]), float(f[6]), float(f[8]), heads,
                                               float(f[10]), float(f[11])))
                except ValueError:
                    continue
    return recs


def analyse(root, out):
    for d in battles(root):
        opp = os.path.basename(d).rsplit('-', 1)[0]
        fires, hits = read_fires(d)
        recs = read_records(d)
        if not recs:
            # No member wrote a profile record: the dodge was not playing against this team (no DODGE in its table entry).
            out[opp]['nododge'] += 1
            continue
        for key, b in fires.items():
            rnd = key[0]
            cands = recs.get((rnd, klass(b['owner'])), [])
            near = [r for r in cands if abs(r[0] - b['turn']) <= 6 and math.hypot(r[1] - b['x'], r[2] - b['y']) <= 80]
            for name, (mx, my) in b['members'].items():
                mine = [r for r in near if math.hypot(r[5] - mx, r[6] - my) <= 40]
                victim = hits.get(key) == name
                out[opp]['bullets'] += 1
                if victim:
                    out[opp]['hits'] += 1
                if not mine:
                    if victim:
                        out[opp]['unseen'] += 1
                    continue
                r = min(mine, key=lambda x: (abs(x[0] - b['turn']), math.hypot(x[1] - b['x'], x[2] - b['y'])))
                d_to = math.hypot(mx - b['x'], my - b['y'])
                half = math.atan2(HALF_WIDTH, max(d_to, 1.0))
                weight = sum(w for h, w in r[4] if abs(norm(h - b['heading'])) < half)
                out[opp]['seen'] += 1
                if r[3] < AIMED_FLOOR:
                    if victim:
                        out[opp]['notforme'] += 1
                    continue
                for i, (lo, hi) in enumerate(BUCKETS):
                    if lo <= weight < hi:
                        out[opp]['cal%d' % i] += 1
                        if victim:
                            out[opp]['calhit%d' % i] += 1
                if victim:
                    out[opp]['wrong' if weight < RIGHT else 'right'] += 1


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('roots', nargs='+')
    ap.add_argument('--out', default='-')
    a = ap.parse_args()
    out = collections.defaultdict(collections.Counter)
    for root in a.roots:
        analyse(root, out)
    lines = ['# Team hit forensics', '',
             'Every enemy bullet against every living member. Hits on a member by what the dodge priced on the true line.', '',
             '| Opposing team | Bullet-member pairs | Hits | Unseen | Not for me | Priced wrong | Priced right |',
             '|---|---|---|---|---|---|---|']
    tot = collections.Counter()
    for opp, c in sorted(out.items()):
        tot.update(c)
        lines.append('| %s | %d | %d | %s | %s | %s | %s |' % (opp, c['bullets'], c['hits'], *(share(c, k) for k in
                     ('unseen', 'notforme', 'wrong', 'right'))))
    skipped = sorted(o for o, c in out.items() if c['nododge'])
    lines.append('| **All** | %d | %d | %s | %s | %s | %s |' % (tot['bullets'], tot['hits'], *(share(tot, k) for k in
                 ('unseen', 'notforme', 'wrong', 'right'))))
    if skipped:
        lines += ['', 'Battles left out because no member wrote a profile record (the team dodge was not playing against them): '
                  + ', '.join('%s (%d)' % (o, out[o]['nododge']) for o in skipped) + '.']
    lines += ['', 'Hit rate by the weight the dodge put on the bullet\'s true line (seen, meant-for-me pairs only):', '',
              '| Weight on true line | Pairs | Hit rate |', '|---|---|---|']
    for i, (lo, hi) in enumerate(BUCKETS):
        n, h = tot['cal%d' % i], tot['calhit%d' % i]
        lines.append('| %.2f to %.2f | %d | %s |' % (lo, min(hi, 1.0), n, '%.1f%%' % (100.0 * h / n) if n else '-'))
    text = '\n'.join(lines) + '\n'
    if a.out == '-':
        print(text)
    else:
        with open(a.out, 'w') as fh:
            fh.write(text)


def share(c, k):
    h = c['hits']
    return '%d (%.0f%%)' % (c[k], 100.0 * c[k] / h) if h else '-'


if __name__ == '__main__':
    main()
