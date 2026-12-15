#!/usr/bin/env python3
"""Our gun by the target's state at fire, from truth logs (ledger C6, slow/stopped-state lead).

    python3 hadur-bench/tools/slow_read.py BATTLES_DIR [--arm c] [--min-dist 150]

Reads BATTLES_DIR/<opponent>-<seed>-<arm>/truth.log.gz (T rows: round, tick, our x y heading velocity energy, enemy x y
heading velocity energy, then the bullets in the air as owner:x:y:heading:power, owner H for ours, E for theirs).

For each bullet of ours (first tick it is seen = the tick after it left; its end = the last tick seen) it records the
target's lateral speed at fire (speed across our line of sight, px a tick), the outcome (a hit when the target's energy
fell by the bullet's damage within two ticks of the bullet's last tick) and, from the target's path after the shot, where
it was when the bullet reached its range: the landing offset as a fraction of the maximum escape angle, signed by the
direction the target was travelling at fire (or, when stopped, by its last run). Prints, per opponent and pooled:

 1. hit rate by state (stopped under 0.5, slow 0.5 to 2, mid 2 to 5, fast 5+) for tiny (under 0.7), mid and full power;
 2. in the stopped/slow state, how long until the target changes its velocity, and the share that restart the way
    it last ran (continue), the reverse, and toward the side with more wall room;
 3. what a shot aimed at each simple cue would have scored against the real landing (box of +-18 px at arrival):
    head-on, the reverse of its last run, toward more room, and our fired aim.

Limits: bullets stopped by other bullets or the wall end early and count as misses; shots at a dead enemy are dropped;
the landing is the target's place on the tick the bullet's range is reached, read off the logged path (not an engine
collision), so rates differ a little from the engine's own hit counts. Compare states within one reader only.
"""
import argparse, collections, glob, gzip, math, os

HALF = 18.0
STATES = (('stopped', 0.5), ('slow', 2.0), ('mid', 5.0), ('fast', 99.0))
POWERS = (('tiny', 0.7), ('mid', 1.7), ('heavy', 9.0))


def state_of(v):
    for n, hi in STATES:
        if v < hi:
            return n


def power_of(p):
    for n, hi in POWERS:
        if p < hi:
            return n


def read(path):
    rounds = collections.defaultdict(list)
    with gzip.open(path, 'rt') as fh:
        for line in fh:
            if not line.startswith('T,'):
                continue
            r = line.rstrip('\n').split(',')
            bl = []
            for f in ' '.join(r[13:]).split():
                if ':' in f:
                    o, x, y, h, p = f.split(':')
                    if o == 'H':
                        bl.append((float(x), float(y), float(h), float(p)))
            rounds[int(r[1])].append(dict(t=int(r[2]), me=(float(r[3]), float(r[4])), mh=float(r[5]), mv=float(r[6]),
                                          en=(float(r[8]), float(r[9])), eh=float(r[10]), ev=float(r[11]),
                                          ee=float(r[12]), bl=bl))
    return rounds


def shots_of(ticks):
    """Our bullets: (fire_index, last_index, power, heading) per bullet, tracked by heading and power."""
    live = {}
    out = []
    for i, tk in enumerate(ticks):
        seen = set()
        for x, y, h, p in tk['bl']:
            key = (round(h, 5), round(p, 3))
            seen.add(key)
            if key in live and live[key][1] == i - 1:
                live[key][1] = i
            else:
                if key in live:
                    out.append(live[key])
                live[key] = [i, i, p, h]
        for key in [k for k in live if k not in seen and live[k][1] < i - 1]:
            out.append(live.pop(key))
    out.extend(live.values())
    return out


def lateral(me, en, eh, ev):
    bearing = math.atan2(en[0] - me[0], en[1] - me[1])
    return ev * math.sin(eh - bearing)


def analyse(rounds, min_dist):
    rows = []
    for rd, ticks in rounds.items():
        for fi, li, p, h in shots_of(ticks):
            if fi < 1 or fi + 1 >= len(ticks):
                continue
            f = ticks[fi - 1]   # state when it left
            dist = math.hypot(f['en'][0] - f['me'][0], f['en'][1] - f['me'][1])
            if dist < min_dist or f['ee'] <= 0:
                continue
            speed = 20.0 - 3.0 * p
            dmg = 4 * p + (2 * (p - 1) if p > 1 else 0)
            # a drop of exactly the damage between the tick before the last and two after it
            e0 = ticks[max(li - 1, 0)]['ee']
            e1 = min(ticks[k]['ee'] for k in range(li, min(li + 3, len(ticks))))
            hit = abs((e0 - e1) - dmg) < 0.06
            lat = lateral(f['me'], f['en'], f['eh'], f['ev'])
            # arrival tick: when the bullet's travel reaches the distance
            ta = fi - 1 + max(1, int(round(dist / speed)))
            if ta >= len(ticks):
                continue
            # next change of the target's velocity after fire, and its lateral direction then
            v0 = f['ev']
            restart = None
            for k in range(fi, min(fi + 40, len(ticks))):
                if abs(ticks[k]['ev'] - v0) > 0.4 or abs(math.degrees(ticks[k]['eh'] - f['eh'])) > 3:
                    restart = k - (fi - 1)
                    break
            # last run direction: sign of lateral speed at the last tick before fire where it moved at 2+
            last = 0
            for k in range(fi - 1, max(fi - 80, -1), -1):
                lk = lateral(ticks[k]['me'], ticks[k]['en'], ticks[k]['eh'], ticks[k]['ev'])
                if abs(lk) >= 2.0:
                    last = 1 if lk > 0 else -1
                    break
            a = ticks[ta]
            # landing offset across the line of sight at fire, signed by clockwise (+) around us
            bearing = math.atan2(f['en'][0] - f['me'][0], f['en'][1] - f['me'][1])
            land_off = (a['en'][0] - f['en'][0]) * math.cos(bearing) - (a['en'][1] - f['en'][1]) * math.sin(bearing)
            fired_off = dist * math.tan(math.atan2(math.sin(h - bearing), math.cos(h - bearing)))
            esc = math.asin(8.0 / speed) * dist   # max escape offset in px (one side)
            # room: wall distance along each lateral side at fire (px), lateral + is clockwise-ish (cos,-sin axis)
            ax, ay = math.cos(bearing), -math.sin(bearing)
            def room(sgn):
                x, y, d = f['en'][0], f['en'][1], 0
                while 18 < x < 782 and 18 < y < 582 and d < 400:
                    x += sgn * ax * 8; y += sgn * ay * 8; d += 8
                return d
            more_room = 1 if room(1) >= room(-1) else -1
            mylat = lateral(f['en'], f['me'], f['mh'], f['mv'])
            rows.append(dict(p=p, st=state_of(abs(lat)), pc=power_of(p), hit=hit, lat=lat, dist=dist, restart=restart,
                             last=last, land=land_off / esc, fired=fired_off / esc, esc=esc, more=more_room,
                             land_px=land_off, fired_px=fired_off, mylat=mylat, tick=fi))
    return rows


def pct(n, d):
    return '%5.1f%%' % (100.0 * n / d) if d else '   -  '


def report(name, rows):
    print('\n== %s: %d shots at 150+ px' % (name, len(rows)))
    print('  hit rate by state (n, hit%) per power class')
    for pcn, _ in POWERS:
        cells = []
        for sn, _ in STATES:
            s = [r for r in rows if r['pc'] == pcn and r['st'] == sn]
            cells.append('%s %5d %s' % (sn, len(s), pct(sum(r['hit'] for r in s), len(s))))
        print('   %-6s ' % pcn + ' | '.join(cells))
    slow = [r for r in rows if r['st'] in ('stopped', 'slow')]
    if not slow:
        return
    with_restart = [r for r in slow if r['restart'] is not None]
    print('  slow/stopped shots: %d, restarts within 40 ticks %d; ticks to restart (median) %s; of shot flight (median) %.0f ticks' % (
        len(slow), len(with_restart), sorted(r['restart'] for r in with_restart)[len(with_restart) // 2] if with_restart else '-',
        sorted(r['dist'] / (20 - 3 * r['p']) for r in slow)[len(slow) // 2]))
    # landing side vs cues (landing offset sign: + clockwise around us)
    moved = [r for r in slow if abs(r['land_px']) > 12]
    print('  landed more than 12 px off its fire spot: %d of %d' % (len(moved), len(slow)))
    for label, f in (('reverse of last run', lambda r: -r['last'] if r['last'] else 0),
                     ('same as last run', lambda r: r['last']),
                     ('toward more wall room', lambda r: r['more']),
                     ('our own lateral dir (same)', lambda r: 1 if r['mylat'] > 0.5 else -1 if r['mylat'] < -0.5 else 0),
                     ('opposite our lateral dir', lambda r: -1 if r['mylat'] > 0.5 else 1 if r['mylat'] < -0.5 else 0)):
        pairs = [(f(r), 1 if r['land_px'] > 0 else -1) for r in moved if f(r) != 0]
        ok = sum(1 for a, b in pairs if a == b)
        print('   cue %-28s defined %5d, lands that side %s' % (label, len(pairs), pct(ok, len(pairs))))
    # score: shot aimed at the cue offset (as fraction of escape) lands in the box +-18 px of the real landing
    def score(off_of):
        s = [r for r in slow]
        h = sum(1 for r in s if abs(off_of(r) - r['land_px']) <= HALF)
        return h, len(s)
    print('  replay: would a shot at this offset have been within 18 px of the landing (no dodge of our shot assumed)')
    for label, off in (('head-on (offset 0)', lambda r: 0.0),
                       ('our fired aim', lambda r: r['fired_px']),
                       ('0.3 esc reverse of last run', lambda r: -r['last'] * 0.3 * r['esc']),
                       ('0.3 esc toward more room', lambda r: r['more'] * 0.3 * r['esc'])):
        h, n = score(off)
        print('   %-30s %s' % (label, pct(h, n)))
    print('  engine-like fired hit rate on the same shots: %s' % pct(sum(r['hit'] for r in slow), len(slow)))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('dir')
    ap.add_argument('--arm', default='c')
    ap.add_argument('--min-dist', type=float, default=150.0)
    a = ap.parse_args()
    by = collections.defaultdict(list)
    for d in sorted(glob.glob(os.path.join(a.dir, '*-%s' % a.arm))):
        p = os.path.join(d, 'truth.log.gz')
        if not os.path.exists(p):
            continue
        opp = os.path.basename(d).rsplit('-', 2)[0]
        try:
            rounds = read(p)
        except EOFError:
            continue  # a battle still being written
        by[opp].extend(analyse(rounds, a.min_dist))
    allr = []
    for opp, rows in sorted(by.items()):
        report(opp, rows)
        allr.extend(rows)
    report('ALL', allr)


if __name__ == '__main__':
    main()
