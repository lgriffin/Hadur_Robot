"""Lane reach for the team dodge: why a member that prices a lane still ends in it (ledger C12, the look-ahead row's next read).

Needs battle directories of the tmprof build (member-N.log PR records, one per tick for every shot in flight) and
bullets.log. For every enemy bullet and member with PR records (aimed weight 0.05 or more) it takes the member's place at the
first record (t0) and the last record (arrival or pass), the lines the dodge priced (headings with a share of LANE_MIN or more,
half a bot width each side) and sorts the pair:
  start safe     at t0 the member stood outside every priced lane
  boxed in       inside a lane, and no place within reach of its top speed and acceleration was outside all of them
  reach exists   inside a lane at t0, and a place outside all lanes was within reach (the drive had a way out)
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
    x1, y1 = end_xy if end_xy else (track[-1][1], track[-1][2])
    offs0 = offsets(heads0, (x0, y0), (sx, sy), floor)
    offs1 = offsets(heads1, (x1, y1), (sx, sy), floor)
    in_end = any(abs(o) < HALF for o, _ in offs1)
    if not offs0 or all(abs(o) >= HALF for o, _ in offs0):
        return 'safe', in_end, aimed, t1 - t0
    kind = 'reach' if safe_place_within(offs0, reach(t1 - t0)) else 'boxed'
    return kind, in_end, aimed, t1 - t0


def analyse(root, out):
    for d in sorted(glob.glob(os.path.join(root, 'battles', '*'))):
        if not os.path.exists(os.path.join(d, 'bullets.log')):
            continue
        opp = os.path.basename(d).rsplit('-', 1)[0]
        fires, hits = read_fires(d)
        tracks = read_tracks(d)
        for key, b in fires.items():
            rnd = key[0]
            for (r, cls, ft, qx, qy), mems in tracks.items():
                if (r != rnd or cls != klass(b['owner']) or abs(ft - b['turn']) > 6
                        or math.hypot(qx - b['x'], qy - b['y']) > 80):
                    continue
                for name, (mx, my) in b['members'].items():
                    best = None
                    for mem, tr in mems.items():
                        if not tr or math.hypot(tr[0][5] - b['x'], tr[0][6] - b['y']) > 80:
                            continue
                        near = [p for p in tr if abs(p[1] - mx) < 400 and abs(p[2] - my) < 400]
                        if not near:
                            continue
                        first = min(tr, key=lambda p: p[0])
                        dist = math.hypot(first[1] - mx, first[2] - my)
                        if dist <= 40 and (best is None or dist < best[0]):
                            best = (dist, tr)
                    if best is None:
                        continue
                    if hits.get(key) == name:
                        arrive = hits[key + ('turn',)]
                    else:
                        arrive = b['turn'] + math.hypot(mx - b['x'], my - b['y']) / b['speed']
                    track = [p for p in best[1] if p[0] <= arrive + 1]
                    hit_now = hits.get(key) == name
                    if hit_now and best[1]:
                        first = min(p[0] for p in best[1])
                        flight = max(1.0, arrive - b['turn'])
                        lat = first - b['turn']
                        out[opp]['lat_hits'] += 1
                        out[opp]['lat_sum'] += lat
                        out[opp]['lat_half'] += lat > flight / 2
                        out[opp]['lat_late'] += first >= arrive - 6
                    if not track:
                        out[opp]['late0'] += 1
                        out[opp]['late0_hit'] += hit_now
                        out[opp]['pairs_all'] += 1
                        continue
                    out[opp]['pairs_all'] += 1
                    best = (best[0], track)
                    kind, in_end, aimed, tl = classify(track, (b['x'], b['y']), arrive, place_at(rnd, name, int(arrive)))
                    if aimed < AIMED:
                        continue
                    hit = hits.get(key) == name
                    c = out[opp]
                    c['pairs'] += 1
                    c[kind] += 1
                    c[kind + '_end'] += in_end
                    c[kind + '_hit'] += hit
                    c['end'] += in_end
                    c['hit'] += hit
                    if hit:
                        c['stale'] += hits.get(key + ('turn',), 0) - max(p[0] for p in track)
                        c['hit_in_lane' if in_end else 'hit_off_lanes'] += 1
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
             'Aimed shot and member pairs by where the member stood when it first priced the shot. End = ended the flight in a lane priced 0.10 or more.', '',
             '| Opposing team | Pairs | Start safe | Boxed in | Reach exists | Ended in a lane | Hit |', '|---|---|---|---|---|---|---|']
    for opp, c in sorted(out.items()):
        tot.update(c)
        lines.append('| %s | %d | %s | %s | %s | %s | %s |' % (opp, c['pairs'], pct(c['safe'], c['pairs']), pct(c['boxed'], c['pairs']),
                                                        pct(c['reach'], c['pairs']), pct(c['end'], c['pairs']), pct(c['hit'], c['pairs'])))
    lines.append('| **All** | %d | %s | %s | %s | %s | %s |' % (tot['pairs'], pct(tot['safe'], tot['pairs']), pct(tot['boxed'], tot['pairs']),
                                                          pct(tot['reach'], tot['pairs']), pct(tot['end'], tot['pairs']), pct(tot['hit'], tot['pairs'])))
    lines += ['', 'By start class: share that ended in a lane, and hit rate:', '', '| Start | Pairs | Ended in a lane | Hit |', '|---|---|---|---|']
    for k in ('safe', 'boxed', 'reach'):
        lines.append('| %s | %d | %s | %s |' % (k, tot[k], pct(tot[k + '_end'], tot[k]), pct(tot[k + '_hit'], tot[k])))
    lines += ['', 'Hits on members by what the dodge priced at the last record (movement: it stood in a priced lane; aim set: the true line was not priced):', '',
              '| Opposing team | Hits | Stood in a priced lane | True line not priced | Started safe | Started in a lane with a way out | Boxed in |', '|---|---|---|---|---|---|---|']
    for opp, c in sorted(out.items()):
        lines.append('| %s | %d | %s | %s | %s | %s | %s |' % (opp, c['hit'], pct(c['hit_in_lane'], c['hit']), pct(c['hit_off_lanes'], c['hit']),
                                                        pct(c['hit_safe'], c['hit']), pct(c['hit_reach'], c['hit']), pct(c['hit_boxed'], c['hit'])))
    lines.append('| **All** | %d | %s | %s | %s | %s | %s |' % (tot['hit'], pct(tot['hit_in_lane'], tot['hit']), pct(tot['hit_off_lanes'], tot['hit']),
                                                          pct(tot['hit_safe'], tot['hit']), pct(tot['hit_reach'], tot['hit']), pct(tot['hit_boxed'], tot['hit'])))
    lines += ['', 'Shots by how early the member priced them (aimed pairs): records before arrival.', '',
              '| Opposing team | Pairs | Priced before arrival | Hit rate | First priced after arrival | Hit rate |',
              '|---|---|---|---|---|---|']
    for opp, c in sorted(list(out.items()) + [('**All**', tot)]):
        n2 = c['pairs']
        lines.append('| %s | %d | %s | %s | %s | %s |' % (opp, c['pairs_all'], pct(n2, c['pairs_all']), pct(c['hit'], n2),
                     pct(c['late0'], c['pairs_all']), pct(c['late0_hit'], c['late0'])))
    lines += ['', 'Hits by when the member first priced the shot (first record after the fire tick):', '',
              '| Opposing team | Hits with a record | Mean ticks after the fire | After half the flight | In the last 6 ticks |', '|---|---|---|---|---|']
    for opp, c in sorted(list(out.items()) + [('**All**', tot)]):
        n = c['lat_hits']
        lines.append('| %s | %d | %.1f | %s | %s |' % (opp, n, c['lat_sum'] / max(1, n), pct(c['lat_half'], n), pct(c['lat_late'], n)))
    lines += ['', 'Mean ticks from the last record to the hit: %.1f.' % (tot['stale'] / max(1, tot['hit']))]
    text = '\n'.join(lines) + '\n'
    if a.out == '-':
        print(text)
    else:
        with open(a.out, 'w') as fh:
            fh.write(text)


if __name__ == '__main__':
    main()
