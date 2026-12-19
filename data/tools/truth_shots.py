#!/usr/bin/env python3
"""Read bench truth logs: per-opponent shot outcomes for both robots.

usage: truth_shots.py WORKDIR [--tsv OUT]
H = the bench's robot (the subject), E = the opponent in the battle directory name.
Every bullet is followed tick by tick to its end: hit (its last step crosses the
target's 36 px box), shot down (it vanished with an enemy bullet within 30 px),
or miss (left the field).
"""
import gzip, sys, os, math, collections, glob

W, HGT = 800.0, 600.0


def dmg(p):
    return 4 * p + (2 * (p - 1) if p > 1 else 0)


def pclass(p):
    return 'tiny' if p < 0.5 else ('mid' if p < 1.5 else 'heavy')


def seg_box(x0, y0, x1, y1, cx, cy, half):
    # does the segment come within the square of half-width `half` centred cx,cy
    n = 8
    for i in range(n + 1):
        t = i / n
        x = x0 + (x1 - x0) * t
        y = y0 + (y1 - y0) * t
        if abs(x - cx) <= half and abs(y - cy) <= half:
            return True
    return False


def read_battle(path, stats, opp):
    rounds = collections.defaultdict(lambda: dict(ticks=0, dist=0.0, n=0, endH=0.0, endE=0.0))
    live = {}  # key -> bullet dict
    prev_round = None
    prevH = prevE = None
    try:
        f = gzip.open(path, 'rt')
        for line in f:
            if not line.startswith('T,'):
                continue
            parts = line.rstrip('\n').split(',')
            rnd, turn = int(parts[1]), int(parts[2])
            hx, hy, hh, hv, he = map(float, parts[3:8])
            ex, ey, eh, ev, ee = map(float, parts[8:13])
            if rnd != prev_round:
                live = {}
                prev_round = rnd
                prevH = prevE = None
            r = rounds[rnd]
            r['ticks'] = turn
            if he > 0 and ee > 0:
                r['dist'] += math.hypot(hx - ex, hy - ey)
                r['n'] += 1
            r['endH'], r['endE'] = he, ee
            seen = {}
            toks = parts[13].split() if len(parts) > 13 and parts[13] else []
            for t in toks:
                o, x, y, hd, p = t.split(':')
                x, y, hd, p = float(x), float(y), float(hd), float(p)
                sp = 20 - 3 * p
                # match to a live bullet: same owner, heading, power, position advanced one step
                key = None
                for k, b in live.items():
                    if k in seen or b['o'] != o or abs(b['p'] - p) > 1e-6 or abs(b['hd'] - hd) > 1e-6:
                        continue
                    px = b['x'] + math.sin(hd) * sp
                    py = b['y'] + math.cos(hd) * sp
                    if abs(px - x) < 1.0 and abs(py - y) < 1.0:
                        key = k
                        break
                if key is None:
                    key = (o, turn, x, y, hd, p)
                    dist = math.hypot(hx - ex, hy - ey)
                    b = dict(o=o, p=p, hd=hd, x=x, y=y, rnd=rnd, t0=turn, dist=dist,
                             tgt_alive=(ee > 0 if o == 'H' else he > 0))
                    # lateral speed of the target at fire
                    if o == 'H':
                        brg = math.atan2(ex - hx, ey - hy)
                        b['lat'] = abs(ev * math.sin(eh - brg))
                    else:
                        brg = math.atan2(hx - ex, hy - ey)
                        b['lat'] = abs(hv * math.sin(hh - brg))
                    seen[key] = b
                else:
                    b = live[key]
                    b['x'], b['y'] = x, y
                    seen[key] = b
            # bullets that vanished this tick
            gone = [b for k, b in live.items() if k not in seen]
            for b in gone:
                sp = 20 - 3 * b['p']
                nx = b['x'] + math.sin(b['hd']) * sp
                ny = b['y'] + math.cos(b['hd']) * sp
                if b['o'] == 'H':
                    tx, ty = ex, ey
                    ptx, pty = prevE if prevE else (ex, ey)
                else:
                    tx, ty = hx, hy
                    ptx, pty = prevH if prevH else (hx, hy)
                out = None
                if seg_box(b['x'], b['y'], nx, ny, tx, ty, 22) or seg_box(b['x'], b['y'], nx, ny, ptx, pty, 22):
                    out = 'hit'
                else:
                    for c in gone:
                        if c['o'] != b['o'] and math.hypot(c['x'] - b['x'], c['y'] - b['y']) < 45:
                            out = 'down'
                            break
                    if out is None:
                        out = 'miss'
                if not b['tgt_alive']:
                    continue
                s = stats[(opp, b['o'])]
                s['shots'] += 1
                s['pow'] += b['p']
                s[out] += 1
                if out == 'hit':
                    s['dmg'] += dmg(b['p'])
                pc = pclass(b['p'])
                s['n_' + pc] += 1
                s['hit_' + pc] += out == 'hit'
                db = 'near' if b['dist'] < 300 else ('mid' if b['dist'] < 500 else 'far')
                s['nd_' + db] += 1
                s['hd_' + db] += out == 'hit'
                rb = 'r0-4' if b['rnd'] < 5 else ('r5-14' if b['rnd'] < 15 else 'r15+')
                s['nr_' + rb] += 1
                s['hr_' + rb] += out == 'hit'
                lb = 'slow' if b['lat'] < 2 else ('medl' if b['lat'] < 6 else 'fast')
                s['nl_' + lb] += 1
                s['hl_' + lb] += out == 'hit'
            live = seen
            prevH, prevE = (hx, hy), (ex, ey)
    except (EOFError, OSError):
        pass
    g = stats[(opp, 'R')]
    for rnd, r in rounds.items():
        g['rounds'] += 1
        g['ticks'] += r['ticks']
        g['dist'] += r['dist']
        g['distn'] += r['n']
        g['winH'] += r['endH'] > r['endE']
        g['endH'] += r['endH']
        g['endE'] += r['endE']


def pct(a, b):
    return '%5.1f' % (100.0 * a / b) if b else '    -'


def main():
    work = sys.argv[1]
    stats = collections.defaultdict(lambda: collections.defaultdict(float))
    for d in sorted(glob.glob(os.path.join(work, 'battles', '*'))):
        if not os.path.exists(os.path.join(d, 'result.csv')):
            continue
        opp = os.path.basename(d).rsplit('-', 1)[0]
        read_battle(os.path.join(d, 'truth.log.gz'), stats, opp)
    opps = sorted({k[0] for k in stats})
    print('opp\tside\tshots/rd\tpower\thit%\tdown%\tdmg/rd\ttiny n/hit%\tmid n/hit%\theavy n/hit%\tnear n/hit%\tmid-d n/hit%\tfar n/hit%\tr0-4\tr5-14\tr15+\tslow\tmedl\tfast')
    for o in opps:
        g = stats[(o, 'R')]
        rd = g['rounds'] or 1
        for side in 'HE':
            s = stats[(o, side)]
            n = s['shots'] or 1
            cols = [o, 'subject' if side == 'H' else 'opponent', '%.1f' % (s['shots'] / rd), '%.2f' % (s['pow'] / n),
                    pct(s['hit'], s['shots']), pct(s['down'], s['shots']), '%.1f' % (s['dmg'] / rd)]
            for pc in ('tiny', 'mid', 'heavy'):
                cols.append('%d/%s' % (s['n_' + pc] / rd, pct(s['hit_' + pc], s['n_' + pc])))
            for db in ('near', 'mid', 'far'):
                cols.append('%d%%/%s' % (100 * s['nd_' + db] / n, pct(s['hd_' + db], s['nd_' + db])))
            for rb in ('r0-4', 'r5-14', 'r15+'):
                cols.append(pct(s['hr_' + rb], s['nr_' + rb]))
            for lb in ('slow', 'medl', 'fast'):
                cols.append('%d%%/%s' % (100 * s['nl_' + lb] / n, pct(s['hl_' + lb], s['nl_' + lb])))
            print('\t'.join(cols))
        print('%s\trounds %d\tsubject won %d (%.0f%%)\tticks/rd %.0f\tmean dist %.0f\tend energy subject %.1f opp %.1f' % (
            o, g['rounds'], g['winH'], 100 * g['winH'] / rd, g['ticks'] / rd, g['dist'] / (g['distn'] or 1), g['endH'] / rd, g['endE'] / rd))


main()
