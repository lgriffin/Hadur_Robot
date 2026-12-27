"""Lane reach for the team dodge: why a member that prices a lane still ends in it (ledger C12, the look-ahead row's next read).

Needs battle directories of the tmprof build (member-N.log PR records, one per tick for every shot in flight) and
bullets.log. For every enemy bullet and member with PR records (aimed weight 0.05 or more) it takes the member's place at the
first record (t0) and the last record (arrival or pass), the lines the dodge priced (headings with a share of LANE_MIN or more,
half a bot width each side) and sorts the pair:
  start safe     at t0 the member stood outside every priced lane
  boxed in       inside a lane, and no place within reach of its top speed and acceleration was outside all of them
  reach exists   inside a lane at t0, and a place outside all lanes was within a standing start's reach
Then, for each class, how often the member ended the flight in a lane (a lane priced 0.10 or more at the last record) and how
often it was hit. python3 tools/team_reach.py [--out report.md] work/RUN [work/RUN2 ...]
"""
import argparse
import collections
import glob
import math
import os

HALF = 18.0
AIMED = 0.05
LANE_MIN = 0.10
MAX_V = 8.0


def klass(name):
    s = name.strip()
    while s.endswith(')') and ' (' in s:
        s = s[:s.rindex(' (')].strip()
    return s.split(' ')[0]


def reach(ticks):
    """Most a robot standing still can move sideways in the given ticks (accelerates 1 a tick to 8)."""
    t = max(0, int(ticks))
    return t * (t + 1) / 2.0 if t <= 8 else 36.0 + MAX_V * (t - 8)


def read_fires(d):
    fires, hits = {}, {}
    global POS
    POS = collections.defaultdict(dict)
    with open(os.path.join(d, 'bullets.log'), errors='replace') as fh:
        for line in fh:
            f = line.rstrip('\n').split(',')
            if len(f) >= 10 and f[2] == 'F':
                members = {}
                for m in f[9].split(';'):
                    if m.count(':') < 4:
                        continue
                    name, x, y, h, v = m.rsplit(':', 4)
                    members[name] = (float(x), float(y))
                for nm, xy in members.items():
                    POS[(f[0], nm)][int(f[1])] = xy
                fires[(f[0], f[3])] = dict(turn=int(f[1]), owner=f[4], x=float(f[6]), y=float(f[7]),
                                           heading=float(f[8]), speed=20 - 3 * float(f[5]), members=members)
            elif len(f) >= 6 and f[2] == 'H':
                hits[(f[0], f[3])] = f[5]
                hits[(f[0], f[3], 'turn')] = int(f[1])
    return fires, hits


def read_tracks(d):
    """(round, shooter class, fireTick, source x, source y) -> list of per-member tracks [(tick, meX, meY, aimed, [(heading, share)], sx, sy)]."""
    tracks = collections.defaultdict(lambda: collections.defaultdict(list))
    for path in sorted(glob.glob(os.path.join(d, 'member-*.log'))):
        mem = os.path.basename(path)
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
                    tracks[(f[0], f[4], int(f[3]), round(float(f[5])), round(float(f[6])))][mem].append((int(f[1]), float(f[10]), float(f[11]), float(f[8]), heads,
                                                                 float(f[5]), float(f[6])))
                except ValueError:
                    continue
    return tracks


def offsets(heads, pos, src, floor):
    """Sideways offsets of the priced lines from a place: the line's signed distance from the place, to the line (place + offset)."""
    out = []
    for h, w in heads:
        if w < floor:
            continue
        ux, uy = math.sin(h), math.cos(h)  # Robocode heading: 0 is north, clockwise
        out.append((-((pos[0] - src[0]) * uy - (pos[1] - src[1]) * ux), w))
    return out


def safe_place_within(offs, r):
    """Whether some sideways move of at most r px ends outside every lane (offs: line positions relative to the member)."""
    cands = [0.0, r, -r]
    for o, _ in offs:
        cands += [o + HALF + 1, o - HALF - 1]
    return any(abs(c) <= r and all(abs(c - o) >= HALF for o, _ in offs) for c in cands)


def place_at(rnd, name, tick):
    samples = POS.get((rnd, name), {})
    near = min(samples, key=lambda t: abs(t - tick)) if samples else None
    return samples[near] if near is not None and abs(near - tick) <= 4 else None


def classify(track, src, arrive, end_xy, floor=LANE_MIN):
    track = sorted(track)
    t0, x0, y0, aimed, heads0, sx, sy = track[0]
    _, _, _, _, heads1, _, _ = track[-1]
    t1 = arrive
    offs0 = offsets(heads0, (x0, y0), (sx, sy), floor)
    # The end state needs a place sample at the arrival; without one it is not classified (the caller leaves such pairs out).
    in_end = bool(end_xy) and any(abs(o) < HALF for o, _ in offsets(heads1, end_xy, (sx, sy), floor))
    if not offs0 or all(abs(o) >= HALF for o, _ in offs0):
        return 'safe', in_end, aimed, t1 - t0
    kind = 'reach' if safe_place_within(offs0, reach(t1 - t0)) else 'boxed'
    return kind, in_end, aimed, t1 - t0


def true_weight(heads, pos, src, heading):
    """Share the dodge put on the bullet's true line: headings within the member's half-width angle of it."""
    half = math.atan2(HALF, max(math.hypot(pos[0] - src[0], pos[1] - src[1]), 1.0))
    return sum(w for h, w in heads if abs(math.atan2(math.sin(h - heading), math.cos(h - heading))) < half)


def analyse(root, out):
    for d in sorted(glob.glob(os.path.join(root, 'battles', '*'))):
        if not os.path.exists(os.path.join(d, 'bullets.log')):
            continue
        opp = os.path.basename(d).rsplit('-', 1)[0]
        fires, hits = read_fires(d)
        tracks = read_tracks(d)
        for key, b in fires.items():
            rnd = key[0]
            cands = [(k, mems) for k, mems in tracks.items()
                     if k[0] == rnd and k[1] == klass(b['owner']) and abs(k[2] - b['turn']) <= 6
                     and math.hypot(k[3] - b['x'], k[4] - b['y']) <= 80]
            if not cands:
                continue
            for name, (mx, my) in b['members'].items():
                best = None  # the one track of this bullet and member: nearest source, then nearest fire tick
                for (r, cls, ft, qx, qy), mems in cands:
                    for mem, tr in mems.items():
                        first = min(tr, key=lambda p: p[0])
                        dist = math.hypot(first[1] - mx, first[2] - my)
                        if dist > 40:
                            continue
                        rank = (math.hypot(qx - b['x'], qy - b['y']), abs(ft - b['turn']), dist)
                        if best is None or rank < best[0]:
                            best = (rank, tr)
                if best is None:
                    continue
                hit = hits.get(key) == name
                # A hit arrives at its H row's tick; a miss at the tick the bullet would reach the member's place at the fire
                # (an estimate: the member may have moved).
                arrive = hits[key + ('turn',)] if hit else b['turn'] + math.hypot(mx - b['x'], my - b['y']) / b['speed']
                track = [p for p in best[1] if p[0] <= arrive + 1]
                if not track or sorted(track)[0][3] < AIMED:
                    continue  # priced only after arrival, or not aimed at this member
                c = out[opp]
                c['pairs'] += 1
                c['hit'] += hit
                first = min(p[0] for p in track)
                if hit:
                    flight = max(1.0, arrive - b['turn'])
                    c['lat_hits'] += 1
                    c['lat_sum'] += first - b['turn']
                    c['lat_half'] += (first - b['turn']) > flight / 2
                    c['lat_late'] += first >= arrive - 6
                lastrec = sorted(track)[-1]
                wl = true_weight(lastrec[4], (lastrec[1], lastrec[2]), (b['x'], b['y']), b['heading'])
                tag = 'w_priced' if wl >= LANE_MIN else 'w_unpriced'
                c[tag] += 1
                c[tag + '_hit'] += hit
                end_xy = place_at(rnd, name, int(arrive))
                kind, in_end, aimed, tl = classify(track, (b['x'], b['y']), arrive, end_xy)
                c[kind] += 1
                c[kind + '_hit'] += hit
                if end_xy is None:
                    c['noend'] += 1
                    continue
                c['withend'] += 1
                c['end'] += in_end
                c[kind + '_end'] += in_end
                if hit:
                    last = sorted(track)[-1]
                    w = true_weight(last[4], end_xy, (b['x'], b['y']), b['heading'])
                    c['hit_withend'] += 1
                    c['hit_in_lane' if in_end else 'hit_out_lane'] += 1
                    c['hit_true_priced' if w >= LANE_MIN else 'hit_true_unpriced'] += 1
                    c['stale'] += arrive - last[0]
                    c['hit_' + kind] += 1


def pct(a, b):
    return '%.1f%%' % (100.0 * a / b) if b else '-'


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('roots', nargs='+')
    ap.add_argument('--out', default='-')
    a = ap.parse_args()
    out = collections.defaultdict(collections.Counter)
    for r in a.roots:
        analyse(r, out)
    tot = collections.Counter()
    lines = ['# Team lane reach', '',
             'Aimed shot and member pairs (aimed weight 0.05 or more, priced before arrival) by where the member stood when it first priced the shot. '
             'Reach is a standing-start bound: the most a robot at rest moves sideways in the time left (accelerating 1 a tick to 8). '
             'A miss arrives when the bullet would reach the member\'s place at the fire (an estimate). End = the member\'s place at the arrival, from the nearest fire-tick '
             'sample within 4 ticks, in a lane priced 0.10 or more at the last record before arrival; pairs with no such sample are left out of the end columns.', '',
             '| Opposing team | Pairs | Start safe | Boxed in | Reach exists | Ended in a lane (of pairs with a sample) | Hit |', '|---|---|---|---|---|---|---|']
    rows = sorted(out.items())
    for opp, c in rows:
        tot.update(c)
    for opp, c in rows + [('**All**', tot)]:
        lines.append('| %s | %d | %s | %s | %s | %s | %s |' % (opp, c['pairs'], pct(c['safe'], c['pairs']), pct(c['boxed'], c['pairs']),
                                                        pct(c['reach'], c['pairs']), pct(c['end'], c['withend']), pct(c['hit'], c['pairs'])))
    lines += ['', 'By start class: share that ended in a lane, and hit rate:', '', '| Start | Pairs | Ended in a lane | Hit |', '|---|---|---|---|']
    for k in ('safe', 'boxed', 'reach'):
        lines.append('| %s | %d | %s | %s |' % (k, tot[k], pct(tot[k + '_end'], tot[k] - 0), pct(tot[k + '_hit'], tot[k])))
    lines += ['', 'Hits on members that have a place sample at arrival. Movement: the member stood in a lane priced 0.10 or more. '
              'True line: the weight the last record put on the bullet\'s own heading (within the member\'s half-width angle) was under 0.10 (unpriced) or not.', '',
              '| Opposing team | Hits | Stood in a priced lane | True line unpriced | Started safe | Started in a lane with a way out | Boxed in |', '|---|---|---|---|---|---|---|']
    for opp, c in rows + [('**All**', tot)]:
        n = c['hit_withend']
        lines.append('| %s | %d | %s | %s | %s | %s | %s |' % (opp, n, pct(c['hit_in_lane'], n), pct(c['hit_true_unpriced'], n),
                                                        pct(c['hit_safe'], c['hit']), pct(c['hit_reach'], c['hit']), pct(c['hit_boxed'], c['hit'])))
    lines += ['', 'Hit rate by the weight on the bullet\'s own heading at the last record before arrival (the record\'s own place for the member):', '',
              '| Opposing team | Priced (0.10 or more): pairs | Hit rate | Unpriced: pairs | Hit rate |', '|---|---|---|---|---|']
    for opp, c in rows + [('**All**', tot)]:
        lines.append('| %s | %d | %s | %d | %s |' % (opp, c['w_priced'], pct(c['w_priced_hit'], c['w_priced']), c['w_unpriced'], pct(c['w_unpriced_hit'], c['w_unpriced'])))
    lines += ['', 'Hits by when the member first priced the shot (first record after the fire tick):', '',
              '| Opposing team | Hits | Mean ticks after the fire | After half the flight | In the last 6 ticks |', '|---|---|---|---|---|']
    for opp, c in rows + [('**All**', tot)]:
        n = c['lat_hits']
        lines.append('| %s | %d | %.1f | %s | %s |' % (opp, n, c['lat_sum'] / max(1, n), pct(c['lat_half'], n), pct(c['lat_late'], n)))
    lines += ['', 'Mean ticks from the last record to the hit: %.1f.' % (tot['stale'] / max(1, tot['hit_withend']))]
    text = '\n'.join(lines) + '\n'
    if a.out == '-':
        print(text)
    else:
        with open(a.out, 'w') as fh:
            fh.write(text)


if __name__ == '__main__':
    main()
