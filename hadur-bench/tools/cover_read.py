#!/usr/bin/env python3
"""Own-bullet cover read from truth logs (C10): for each enemy bullet, did it end on course, and was it shot
down by one of our bullets; plus our own bullets' hit rate.

  cover_read.py BATTLES_DIR

Reads BATTLES_DIR/<opponent>-<seed>-<arm>/truth.log.gz. A bullet is tracked tick to tick (position advances by
20 - 3 * power along its heading). It is on course when the target's position, at the tick the bullet reaches that
range, is within 18 px of the bullet's line. It ends as a hit (inside the target's 36 px box at its last tick),
shot down (an opposing bullet ends the same tick within one step of it) or other (wall, out of field).

Read limits: shot-down is a same-tick, 25 px proximity test on last recorded positions (not the engine's collision
flag), so it is a close estimate, not exact; the cover error is measured from the first recorded position of our
bullet and counts only on-course enemy bullets for which an intercepting shot exists, so the percentages are
conditional on that. Compare arms with the same tool, never its absolute values with another reader's.

Tiny (under 0.7) and full-power (1.95+) enemy bullets are read on separate rows. For each on-course bullet the
second table gives the cover error at four limits, how many shots of ours left during its flight, the flight
ticks left when the nearest one left, our reversals of lateral direction during the flight, and how far we ended
from the straight-line point we were heading for when that nearest shot left.
"""
import argparse, collections, glob, gzip, math, os, sys

HALF = 18.0


def bullets_of(rec):
    out = []
    for f in ' '.join(rec[13:]).split():
        if ':' not in f:
            continue
        o, x, y, h, p = f.split(':')
        out.append((o, float(x), float(y), float(h), float(p)))
    return out


def read_battle(path):
    rounds = collections.defaultdict(list)
    with gzip.open(path, 'rt') as fh:
        for line in fh:
            if not line.startswith('T,'):
                continue
            r = line.rstrip('\n').split(',')
            rounds[int(r[1])].append((int(r[2]), (float(r[3]), float(r[4])), (float(r[8]), float(r[9])), bullets_of(r)))
            STATE[(int(r[1]), int(r[2]))] = (float(r[5]), float(r[6]))
    return rounds


# (round, tick) -> our heading (radians) and velocity, filled by read_battle for the battle being analysed.
STATE = {}


def step(b):
    v = 20.0 - 3.0 * b[4]
    return v * math.sin(b[3]), v * math.cos(b[3]), v


def track(ticks):
    """Return list of bullets: dict(owner, power, born, path=[(t,x,y)], end_t)."""
    live = []  # active bullet dicts
    done = []
    for t, me, en, bl in ticks:
        pool = list(bl)
        nxt = []
        for b in live:
            lx, ly = b['path'][-1][1], b['path'][-1][2]
            dx, dy, _ = step((b['owner'], 0, 0, b['h'], b['p']))
            px, py = lx + dx, ly + dy
            best = None
            for c in pool:
                if c[0] == b['owner'] and abs(c[4] - b['p']) < 1e-6 and abs(c[1] - px) < 0.6 and abs(c[2] - py) < 0.6:
                    best = c
                    break
            if best is None:
                b['end_t'] = t
                done.append(b)
            else:
                pool.remove(best)
                b['path'].append((t, best[1], best[2]))
                nxt.append(b)
        for c in pool:
            nxt.append({'owner': c[0], 'p': c[4], 'h': c[3], 'born': t, 'path': [(t, c[1], c[2])]})
        live = nxt
    for b in live:
        b['end_t'] = None
        done.append(b)
    return done


def classify(b, ticks_by_t, other_ends):
    """Return (on_course, kind) for a finished bullet; the target is the other robot."""
    x0, y0 = b['path'][0][1], b['path'][0][2]
    _, _, v = step((b['owner'], 0, 0, b['h'], b['p']))
    # target positions per tick
    best = None
    for t, (me, en) in ticks_by_t.items():
        tgt = me if b['owner'] == 'E' else en
        d = math.hypot(tgt[0] - x0, tgt[1] - y0)
        tb = b['born'] + d / v
        gap = abs(t - tb)
        if best is None or gap < best[0]:
            best = (gap, tgt)
    if best is None or best[0] > 1.5:
        return None, 'na'
    tgt = best[1]
    # perpendicular distance from the target to the bullet line
    ux, uy = math.sin(b['h']), math.cos(b['h'])
    rx, ry = tgt[0] - x0, tgt[1] - y0
    along = rx * ux + ry * uy
    perp = abs(rx * uy - ry * ux)
    on = along > 0 and perp <= HALF
    return on, perp


LIMITS = (0.006, 0.012, 0.036, 0.072)
LAT_MIN = 0.5   # px a tick of sideways speed below which a tick has no lateral direction


def tb_last(tb, t):
    """The last tick at or before t that the log holds."""
    while t not in tb and t > 0:
        t -= 1
    return t


def cover_error(eb, hbullets, t_end=None):
    """Smallest angle between a real shot of ours fired during enemy bullet eb's flight and the angle that would
    have met eb, with the tick that shot left: (error, tick), or None when no shot of ours could meet it.
    A meeting counts only up to one tick past the enemy bullet's tracked end t_end (bullet rows lag a step);
    with no t_end the limit is 60 ticks after its birth."""
    ex, ey = eb['path'][0][1], eb['path'][0][2]
    tb = eb['born']
    uex, uey = math.sin(eb['h']), math.cos(eb['h'])
    ve = 20.0 - 3.0 * eb['p']
    deadline = eb['born'] + 60 if t_end is None else t_end + 1
    best = None
    for hb in hbullets:
        s = hb['born']
        if s < tb:
            continue
        px, py = hb['path'][0][1], hb['path'][0][2]
        vh = 20.0 - 3.0 * hb['p']
        # |E(t) - P| = vh (t - s): E(t) = E0 + ue ve (t - tb)
        ax, ay = ex - uex * ve * tb - px, ey - uey * ve * tb - py   # E(t) - P = A + ue ve t
        bx, by = uex * ve, uey * ve
        # (A + B t)^2 = vh^2 (t - s)^2
        qa = bx * bx + by * by - vh * vh
        qb = 2 * (ax * bx + ay * by) + 2 * vh * vh * s
        qc = ax * ax + ay * ay - vh * vh * s * s
        roots = []
        if abs(qa) < 1e-9:
            if abs(qb) > 1e-9:
                roots = [-qc / qb]
        else:
            disc = qb * qb - 4 * qa * qc
            if disc >= 0:
                r = math.sqrt(disc)
                roots = [(-qb - r) / (2 * qa), (-qb + r) / (2 * qa)]
        for t in roots:
            if t <= s or t > deadline:
                continue
            qx, qy = ex + uex * ve * (t - tb), ey + uey * ve * (t - tb)
            theta = math.atan2(qx - px, qy - py)
            err = abs((theta - hb['h'] + math.pi) % (2 * math.pi) - math.pi)
            if best is None or err < best[0]:
                best = (err, s)
    return best


def movement(eb, r, tb, t_shot, t_end):
    """Our reversals of lateral direction (about the enemy bullet's origin) during its flight, and how far we
    were at its end from the straight-line point we were heading for when our nearest shot left."""
    ex, ey = eb['path'][0][1], eb['path'][0][2]
    rev, last = 0, 0
    for t in range(eb['born'], t_end + 1):
        st = STATE.get((r, t))
        if st is None or t not in tb:
            continue
        me = tb[t][0]
        bearing = math.atan2(me[0] - ex, me[1] - ey)
        lat = st[1] * math.sin(st[0] - bearing)
        if abs(lat) < LAT_MIN:   # stopped, or moving straight at or away from the origin: no direction
            continue
        sign = 1 if lat > 0 else -1
        if last and sign != last:
            rev += 1
        last = sign
    drift = None
    st = STATE.get((r, t_shot)) if t_shot is not None else None
    if st is not None and t_shot in tb and t_end in tb:
        me0, me1 = tb[t_shot][0], tb[t_end][0]
        n = t_end - t_shot
        drift = math.hypot(me0[0] + st[1] * math.sin(st[0]) * n - me1[0], me0[1] + st[1] * math.cos(st[0]) * n - me1[1])
    return rev, drift


def battle_interval(values):
    """Mean of one value a battle and two standard errors of that mean (nan with fewer than two battles)."""
    n = len(values)
    mean = sum(values) / n
    if n < 2:
        return mean, float('nan')
    var = sum((v - mean) ** 2 for v in values) / (n - 1)
    return mean, 2.0 * math.sqrt(var / n)


def analyse(path):
    STATE.clear()
    rounds = read_battle(path)
    res = collections.Counter()
    for r, ticks in rounds.items():
        bl = track(ticks)
        tb = {t: (me, en) for t, me, en, _ in ticks}
        ends = collections.defaultdict(list)
        for b in bl:
            if b['end_t'] is not None:
                ends[(b['owner'], b['end_t'])].append(b)
        for b in bl:
            kind_heavy = 'full' if b['p'] >= 1.95 else ('mid' if b['p'] >= 0.7 else 'tiny')
            on, perp = classify(b, tb, ends)
            owner = b['owner']
            last = b['path'][-1]
            et = b['end_t']
            # how it ended
            fate = 'other'
            if et is None:
                fate = 'round_end'
            else:
                t_last = last[0]
                me, en = tb[t_last]
                tgt = me if owner == 'E' else en
                opp = 'H' if owner == 'E' else 'E'
                for o in ends.get((opp, et), []):
                    ol = o['path'][-1]
                    if math.hypot(ol[1] - last[1], ol[2] - last[2]) < 25:
                        fate = 'shot_down'
                        break
                if fate == 'other':
                    _, _, vv = step((owner, 0, 0, b['h'], b['p']))
                    if math.hypot(last[1] - tgt[0], last[2] - tgt[1]) <= vv + 26:
                        fate = 'hit'
            res[(owner, kind_heavy, 'n')] += 1
            if owner == 'E' and on and kind_heavy in ('tiny', 'full') and et is not None:
                hs = [h for h in bl if h['owner'] == 'H' and h['born'] >= b['born'] and h['born'] <= et]
                found = cover_error(b, hs, et)
                rev, drift = movement(b, r, tb, None if found is None else found[1], tb_last(tb, et))
                for tag in ('all', 'down' if fate == 'shot_down' else 'through'):
                    k = kind_heavy + '/' + tag
                    res[('E', k, 'opn')] += 1
                    res[('E', k, 'shots')] += len(hs)
                    res[('E', k, 'flight')] += et - b['born']
                    res[('E', k, 'rev%d' % min(rev, 2))] += 1
                    if found is None:
                        continue
                    err, t_shot = found
                    for lim in LIMITS:
                        if err <= lim:
                            res[('E', k, 'cov%.3f' % lim)] += 1
                    res[('E', k, 'covn')] += 1
                    res[('E', k, 'left')] += et - t_shot
                    if drift is not None:
                        res[('E', k, 'drift')] += drift
                        res[('E', k, 'driftn')] += 1
            if owner == 'E':
                if on:
                    res[(owner, kind_heavy, 'on')] += 1
                    res[(owner, kind_heavy, 'on_' + fate)] += 1
            else:
                res[(owner, kind_heavy, fate)] += 1
    return res


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('dir')
    a = ap.parse_args()
    groups = collections.defaultdict(collections.Counter)
    rates = collections.defaultdict(list)   # (opponent, arm, class) -> on-course stop rate of each battle
    import multiprocessing
    jobs = []
    for d in sorted(glob.glob(os.path.join(a.dir, '*'))):
        p = os.path.join(d, 'truth.log.gz')
        if not os.path.exists(p):
            continue
        name = os.path.basename(d)
        opp, _, rest = name.rpartition('-')
        opp, _, seed = opp.rpartition('-')
        jobs.append(((opp, rest), p))
    with multiprocessing.Pool(4) as pool:
        for (key, _), r in zip(jobs, pool.map(analyse, [p for _, p in jobs])):
            groups[key].update(r)
            groups[key]['battles'] += 1
            for kind in ('tiny', 'full'):
                if r[('E', kind, 'on')]:
                    rates[key + (kind,)].append(100.0 * r[('E', kind, 'on_shot_down')] / r[('E', kind, 'on')])
    print('opponent | arm | battles | E on-course tiny: n, shot down %, hit % | E on-course full: n, shot down %, hit % | H tiny: n, hit % | H full: n, hit %')
    for (opp, arm), c in sorted(groups.items()):
        def pct(a_, b_):
            return 100.0 * a_ / b_ if b_ else float('nan')
        et, ef = c[('E', 'tiny', 'on')], c[('E', 'full', 'on')]
        ht, hf = c[('H', 'tiny', 'n')], c[('H', 'full', 'n')]
        print(f"{opp[:30]} | {arm} | {c['battles']} | "
              f"{et}, {pct(c[('E','tiny','on_shot_down')], et):.1f}, {pct(c[('E','tiny','on_hit')], et):.1f} | "
              f"{ef}, {pct(c[('E','full','on_shot_down')], ef):.1f}, {pct(c[('E','full','on_hit')], ef):.1f} | "
              f"{ht}, {pct(c[('H','tiny','hit')], ht):.1f} | {hf}, {pct(c[('H','full','hit')], hf):.1f} | "
              f"cover err <=0.012/0.036/0.072 of {c[('E','tiny/all','covn')]}: "
              f"{pct(c[('E','tiny/all','cov0.012')], c[('E','tiny/all','covn')]):.1f} / {pct(c[('E','tiny/all','cov0.036')], c[('E','tiny/all','covn')]):.1f} / {pct(c[('E','tiny/all','cov0.072')], c[('E','tiny/all','covn')]):.1f}")
    print()
    print('opponent | arm | on-course enemy bullets | n | our shots in its flight | flight ticks | with a shot that could meet it % | '
          'nearest shot within 0.006 / 0.012 / 0.036 / 0.072 rad % | flight ticks left when it left | our reversals 0 / 1 / 2+ % | px from our heading point')
    for (opp, arm), c in sorted(groups.items()):
        for k in ('tiny/all', 'tiny/down', 'tiny/through', 'full/all', 'full/down', 'full/through'):
            n, m = c[('E', k, 'opn')], c[('E', k, 'covn')]
            if not n:
                continue
            def per(a_, b_):
                return a_ / b_ if b_ else float('nan')
            lims = ' / '.join('%.1f' % (100.0 * per(c[('E', k, 'cov%.3f' % lim)], m)) for lim in LIMITS)
            revs = ' / '.join('%.0f' % (100.0 * per(c[('E', k, 'rev%d' % i)], n)) for i in range(3))
            print(f"{opp[:30]} | {arm} | {k} | {n} | {per(c[('E', k, 'shots')], n):.2f} | {per(c[('E', k, 'flight')], n):.1f} | "
                  f"{100.0 * per(m, n):.1f} | {lims} | {per(c[('E', k, 'left')], m):.1f} | {revs} | {per(c[('E', k, 'drift')], c[('E', k, 'driftn')]):.0f}")
    print()
    print('opponent | arm | class | battles | on-course stop rate a battle: mean % | +- 2 standard errors over battles')
    for (opp, arm, kind), v in sorted(rates.items()):
        mean, half = battle_interval(v)
        print(f"{opp[:30]} | {arm} | {kind} | {len(v)} | {mean:.1f} | {half:.1f}")


if __name__ == '__main__':
    main()
