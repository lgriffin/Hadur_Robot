#!/usr/bin/env python3
"""Per enemy bullet records from truth logs, for whichever robot the bench ran as 'us'.

    python3 bullet_rows.py WORK_DIR OUT.tsv

One row per enemy bullet: who fired when, our state at fire time, how the gun aimed
(head-on / linear / circular fit), what we did in flight, and whether it hit.
"""
import gzip, math, os, sys, re

W, H = 800.0, 600.0
def nrel(a):
    while a > math.pi: a -= 2 * math.pi
    while a < -math.pi: a += 2 * math.pi
    return a
def dmg(p): return 4 * p + max(0.0, 2 * (p - 1))
def brg(a, b): return math.atan2(b[0] - a[0], b[1] - a[1])
def dist(a, b): return math.hypot(a[0] - b[0], a[1] - b[1])

def seg_box(p, q, c, half):
    """segment p-q vs axis-aligned box centred c."""
    x0, y0 = p; x1, y1 = q
    dx, dy = x1 - x0, y1 - y0
    t0, t1 = 0.0, 1.0
    for d, lo, hi, s in ((dx, c[0] - half, c[0] + half, x0), (dy, c[1] - half, c[1] + half, y0)):
        if abs(d) < 1e-12:
            if s < lo or s > hi: return False
        else:
            a, b = (lo - s) / d, (hi - s) / d
            if a > b: a, b = b, a
            t0, t1 = max(t0, a), min(t1, b)
            if t0 > t1: return False
    return True

def lin_aim(origin, me, hd, v, vb, turn=0.0, clip=True):
    """Iterative linear/circular intercept aim angle from origin at a target at me moving hd, v."""
    x, y = me; h = hd; t = 0
    while t < 200:
        t += 1
        h += turn
        nx, ny = x + math.sin(h) * v, y + math.cos(h) * v
        if clip and (nx < 18 or nx > W - 18 or ny < 18 or ny > H - 18):
            break
        x, y = nx, ny
        if math.hypot(x - origin[0], y - origin[1]) <= vb * t: break
    return brg(origin, (x, y))

class B:
    __slots__ = ('t0', 'p', 'pos0', 'pos', 'h2', 'last')

def run(path, arm, opp, seed, out):
    rounds = {}
    with gzip.open(path, 'rt') as f:
        for line in f:
            if not line.startswith('T,'): continue
            p = line.rstrip('\n').split(',', 13)
            r = int(p[1]); t = int(p[2])
            me = tuple(float(x) for x in p[3:8]); en = tuple(float(x) for x in p[8:13])
            bl = []
            if len(p) > 13 and p[13]:
                for b in p[13].split(' '):
                    q = b.split(':')
                    bl.append((q[0], float(q[1]), float(q[2]), float(q[3]), float(q[4])))
            rounds.setdefault(r, []).append((t, me, en, bl))
    for r, ticks in rounds.items():
        idx = {tk[0]: i for i, tk in enumerate(ticks)}
        live = []  # active enemy bullets
        liveH = []
        endt = ticks[-1][0]
        # direction-change bookkeeping for us
        lastrev = {}; lr = 0; prevsign = 0
        for (t, me, en, bl) in ticks:
            s = 1 if me[3] > 0.01 else -1 if me[3] < -0.01 else 0
            if s != 0 and prevsign != 0 and s != prevsign: lr = t
            if s != 0: prevsign = s
            lastrev[t] = lr
        done = []
        for i, (t, me, en, bl) in enumerate(ticks):
            eb = [b for b in bl if b[0] == 'E']
            hb = [b for b in bl if b[0] == 'H']
            used = [False] * len(eb)
            nxt = []
            for b in live:
                v = 20 - 3 * b.p
                px, py = b.pos[0] + math.sin(b.h2) * v, b.pos[1] + math.cos(b.h2) * v
                best = -1; bd = 1.5
                for j, e in enumerate(eb):
                    if used[j] or abs(e[4] - b.p) > 0.006: continue
                    d = math.hypot(e[1] - px, e[2] - py)
                    if d < bd: bd = d; best = j
                if best >= 0:
                    used[best] = True
                    e = eb[best]
                    b.pos = (e[1], e[2]); b.last = t
                    if b.pos != b.pos0: b.h2 = brg(b.pos0, b.pos)
                    nxt.append(b)
                else:
                    # bullet ended between t-1 and t
                    q = (px, py)
                    why = 'gone'
                    pme = ticks[i - 1][1]
                    drop = pme[4] - me[4]
                    if seg_box(b.pos, q, (pme[0], pme[1]), 18.0): why = 'hit'
                    elif px <= 3 or px >= W - 3 or py <= 3 or py >= H - 3: why = 'wall'
                    elif t >= endt - 1: why = 'end'
                    else: why = 'bhb'
                    done.append((b, why, t))
            for j, e in enumerate(eb):
                if used[j]: continue
                b = B(); b.t0 = t; b.p = e[4]; b.pos0 = (e[1], e[2]); b.pos = b.pos0; b.h2 = e[3]; b.last = t
                nxt.append(b)
            live = nxt
        for b in live: done.append((b, 'end', endt))
        for b, why, tend in done:
            i0 = idx[b.t0]
            if i0 < 4: continue
            vb = 20 - 3 * b.p
            _, me1, en1, bl1 = ticks[i0 - 2]
            _, me2, en2, _ = ticks[i0 - 3]
            enf = ticks[i0 - 1][2]
            origin = (b.pos0[0] - math.sin(b.h2) * vb, b.pos0[1] - math.cos(b.h2) * vb)
            oerr = dist(origin, enf)
            i0 -= 1
            d = dist(origin, me1)
            b0 = brg(origin, me1)
            off = nrel(b.h2 - b0)
            lat = me1[3] * math.sin(me1[2] - b0)
            adv = -me1[3] * math.cos(me1[2] - b0)
            # direction: sign of lateral velocity, falling back to later motion
            sgn = 1 if lat > 0.05 else -1 if lat < -0.05 else 0
            if sgn == 0:
                for k in range(i0, min(i0 + 30, len(ticks))):
                    m = ticks[k][1]; l = m[3] * math.sin(m[2] - b0)
                    if abs(l) > 0.05: sgn = 1 if l > 0 else -1; break
                if sgn == 0: sgn = 1
            mea = math.asin(8.0 / vb)
            gf = off * sgn / mea
            # aim fits, px error at our distance
            fits = {}
            for tag, m, mprev in (('1', me1, me2), ('2', me2, ticks[i0 - 3][1])):
                o = origin
                dd = dist(o, m)
                fits['hot' + tag] = abs(nrel(b.h2 - brg(o, m))) * dd
                fits['lin' + tag] = abs(nrel(b.h2 - lin_aim(o, (m[0], m[1]), m[2], m[3], vb))) * dd
                fits['lnw' + tag] = abs(nrel(b.h2 - lin_aim(o, (m[0], m[1]), m[2], m[3], vb, clip=False))) * dd
                fits['cir' + tag] = abs(nrel(b.h2 - lin_aim(o, (m[0], m[1]), m[2], m[3], vb, turn=nrel(m[2] - mprev[2])))) * dd
            bestk = min(fits, key=fits.get)
            cls = bestk[:3] if fits[bestk] < 9.0 else 'oth'
            if cls == 'lnw': cls = 'lin'
            if cls in ('lin', 'cir') and min(fits['hot1'], fits['hot2']) < 9.0 and abs(me1[3]) < 0.5: cls = 'hot'
            if cls == 'cir' and min(fits['lin1'], fits['lin2'], fits['lnw1'], fits['lnw2']) < 9.0: cls = 'lin'
            # flight
            i1 = idx.get(tend, len(ticks) - 1)
            revs = 0; stopped = 0; ps = 0; n = 0
            for k in range(i0, i1 + 1):
                m = ticks[k][1]; n += 1
                s = 1 if m[3] > 0.01 else -1 if m[3] < -0.01 else 0
                if s != 0 and ps != 0 and s != ps: revs += 1
                if s != 0: ps = s
                if abs(m[3]) < 0.5: stopped += 1
            # where we were when the bullet reached our range: nearest approach of bullet path to us over its life
            miss = 1e9; gfme = float('nan')
            for k in range(i0, i1 + 1):
                tk = ticks[k]; m = tk[1]
                trav = vb * (tk[0] - b.t0 + 1)
                bp = (origin[0] + math.sin(b.h2) * trav, origin[1] + math.cos(b.h2) * trav)
                dm = dist(bp, m)
                if dm < miss:
                    miss = dm
                    gfme = nrel(brg(origin, m) - b0) * sgn / mea
            # gfw: our guess factor on the tick the expanding wave first reaches our body, 26 px short of our centre (the hit box corner) (origin, speed and our path only,
            # never the bullet's heading, so it is the same whatever the bullet did): for the position-shuffle read
            gfw = float('nan')
            for k in range(i0, i1 + 1):
                tk = ticks[k]; m = tk[1]
                if vb * (tk[0] - b.t0 + 1) >= dist(origin, m) - 26.0:
                    gfw = nrel(brg(origin, m) - b0) * sgn / mea
                    break
            wall = min(me1[0], W - me1[0], me1[1], H - me1[1])
            ewall = min(origin[0], W - origin[0], origin[1], H - origin[1])
            inair = sum(1 for x in bl1 if x[0] == 'E')
            ours = sum(1 for x in bl1 if x[0] == 'H')
            out.write('\t'.join(str(x) for x in (
                arm, opp, seed, r, b.t0, why, '%.2f' % b.p, '%.1f' % d, '%.3f' % gf, '%.3f' % gfme, '%.1f' % miss,
                cls, '%.1f' % min(fits['hot1'], fits['hot2']), '%.1f' % min(fits['lin1'], fits['lin2'], fits['lnw1'], fits['lnw2']),
                '%.1f' % min(fits['cir1'], fits['cir2']),
                '%.2f' % me1[3], '%.2f' % lat, '%.2f' % adv, '%.2f' % (me1[3] - me2[3]), '%.0f' % wall, '%.0f' % ewall,
                b.t0 - lastrev.get(b.t0 - 1, 0), tend - b.t0, revs, '%.2f' % (stopped / max(1, n)),
                '%.1f' % me1[4], '%.1f' % en1[4], inair, ours, '%.1f' % en1[3], endt, '%.1f' % oerr, '%.1f' % ticks[i1][2][4], '%.1f' % dist((ticks[i1][1][0],ticks[i1][1][1]),(ticks[i1][2][0],ticks[i1][2][1])), '%.3f' % gfw)) + '\n')

HDR = 'arm opp seed round t0 why pow dist gf gfme miss cls ehot elin ecir vel lat adv acc wall ewall sincerev flight revs stopfrac myE enE inair ours envel endt oerr enEend distend gfw'.split()

def main():
    work, outp = sys.argv[1], sys.argv[2]
    bd = os.path.join(work, 'battles')
    donef = outp + '.done'
    done = set(open(donef).read().split('\n')) if os.path.exists(donef) else set()
    new = not os.path.exists(outp)
    with open(outp, 'a') as out, open(donef, 'a') as df:
        if new: out.write('\t'.join(HDR) + '\n')
        for name in sorted(os.listdir(bd)):
            if name in done: continue
            p = os.path.join(bd, name, 'truth.log.gz')
            if not os.path.exists(os.path.join(bd, name, 'result.csv')) or not os.path.exists(p): continue
            m = re.match(r'(.*)-(\d+)-(\w+)$', name)
            try:
                run(p, m.group(3), m.group(1), m.group(2), out)
            except Exception as e:
                sys.stderr.write('%s: %r\n' % (name, e)); continue
            df.write(name + '\n')

if __name__ == '__main__': main()
