#!/usr/bin/env python3
"""Per enemy bullet: three-option surf price (SRF trace) + shadow cover of us at wave pass, from truth logs.

  python3 s3_flights.py WORK OUT.tsv [ARMS]

Needs arms run with mov.plan-trace=1 (SRF lines) and truth logs. Columns:
 arm opp seed round t0 power dist why hit shotdown price pricemin pick cover ours_air pass
price = danger of the option the surf picked at the last SRF record for the bullet's wave at or before it passed us
pricemin = lowest of the three options there; cover = share of our angular width (18 px half-width at the pass tick)
inside the union of our bullets' shadows on that wave (ray from the enemy origin crossing one of our bullet's
per-tick segments between the wave's radius before and after that tick).
"""
import gzip, math, os, sys, glob, collections
W, H = 800.0, 600.0
ORDER = os.environ.get("ORDER", "0") == "1"
PAIRS = {tuple(x) for x in os.environ.get("PAIRS", "cc,cp,pc").split(",")}
def nrel(a):
    while a > math.pi: a -= 2*math.pi
    while a < -math.pi: a += 2*math.pi
    return a
def brg(a, b): return math.atan2(b[0]-a[0], b[1]-a[1])
def dist(a, b): return math.hypot(a[0]-b[0], a[1]-b[1])
def seg_box(p, q, c, half):
    x0, y0 = p; x1, y1 = q; dx, dy = x1-x0, y1-y0; t0, t1 = 0.0, 1.0
    for d, lo, hi, s in ((dx, c[0]-half, c[0]+half, x0), (dy, c[1]-half, c[1]+half, y0)):
        if abs(d) < 1e-12:
            if s < lo or s > hi: return False
        else:
            a, b = (lo-s)/d, (hi-s)/d
            if a > b: a, b = b, a
            t0, t1 = max(t0, a), min(t1, b)
            if t0 > t1: return False
    return True

def srf(log):
    """(round, fireTime) -> list of (tick, ccw, stop, cw, pick)."""
    d = collections.defaultdict(list)
    with open(log, errors='ignore') as f:
        for l in f:
            if ',SRF,' not in l: continue
            p = l.rstrip('\n').split(',')
            try:
                i = p.index('SRF'); r = int(p[0]); t = int(p[i+1]); ft = int(p[i+2])
                d[(r, ft)].append((t, float(p[i+3]), float(p[i+4]), float(p[i+5]), p[i+6]))
            except Exception: pass
    return d

def merge(iv):
    iv.sort(); out = []
    for a, b in iv:
        if out and a <= out[-1][1]: out[-1][1] = max(out[-1][1], b)
        else: out.append([a, b])
    return out

def battle(path, log, arm, opp, seed, out):
    S = srf(log) if os.path.exists(log) else {}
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
                    q = b.split(':'); bl.append((q[0], float(q[1]), float(q[2]), float(q[3]), float(q[4])))
            rounds.setdefault(r, []).append((t, me, en, bl))
    for r, ticks in rounds.items():
        idx = {tk[0]: i for i, tk in enumerate(ticks)}
        birth = []  # per tick: list of birth ticks aligned with that tick's H bullets
        prevH = []; prevB = []
        for (t, me, en, bl) in ticks:
            hs = [x for x in bl if x[0] == 'H']; bs = []
            for x in hs:
                vh = 20-3*x[4]; q0 = (x[1]-math.sin(x[3])*vh, x[2]-math.cos(x[3])*vh); bt = t
                for y, yb in zip(prevH, prevB):
                    if abs(y[1]-q0[0]) < 1.5 and abs(y[2]-q0[1]) < 1.5: bt = yb; break
                bs.append(bt)
            birth.append(dict(zip([(x[1], x[2]) for x in hs], bs)))
            prevH, prevB = hs, bs
        live = []; done = []; endt = ticks[-1][0]
        for i, (t, me, en, bl) in enumerate(ticks):
            eb = [b for b in bl if b[0] == 'E']; used = [False]*len(eb); nxt = []
            for b in live:
                v = 20-3*b[1]; px, py = b[3][0]+math.sin(b[4])*v, b[3][1]+math.cos(b[4])*v
                best = -1; bd = 1.5
                for j, e in enumerate(eb):
                    if used[j] or abs(e[4]-b[1]) > 0.006: continue
                    dd = math.hypot(e[1]-px, e[2]-py)
                    if dd < bd: bd = dd; best = j
                if best >= 0:
                    used[best] = True; e = eb[best]; b[3] = (e[1], e[2]); nxt.append(b)
                else:
                    pme = ticks[i-1][1]
                    if seg_box(b[3], (px, py), (pme[0], pme[1]), 18.0): why = 'hit'
                    elif px <= 3 or px >= W-3 or py <= 3 or py >= H-3: why = 'wall'
                    elif t >= endt-1: why = 'end'
                    else: why = 'bhb'
                    done.append((b, why, t))
            for j, e in enumerate(eb):
                if not used[j]: nxt.append([t, e[4], (e[1], e[2]), (e[1], e[2]), e[3]])
            live = nxt
        for b in live: done.append((b, 'end', endt))
        for b, why, tend in done:
            t0, pw, pos0, _, h = b
            if idx.get(t0, 0) < 4: continue
            vb = 20-3*pw
            O = (pos0[0]-math.sin(h)*vb, pos0[1]-math.cos(h)*vb)
            # pass tick: wave radius reaches our centre (or the bullet ended earlier)
            ps = None
            for k in range(idx[t0], len(ticks)):
                tk = ticks[k]; rr = vb*(tk[0]-t0+1)
                if rr >= dist(O, tk[1]) - 9: ps = k; break
            if ps is None: continue
            mt = ticks[ps][1]; dd = dist(O, mt); th = brg(O, mt); w = math.atan(18.0/max(dd, 20))
            # price: SRF record of this wave (fireTime within t0-2..t0+1), last at or before pass
            price = pmin = ''; pick = ''; ptick = None
            for ft in (t0-1, t0, t0-2, t0+1):
                recs = [x for x in S.get((r, ft), []) if x[0] <= ticks[ps][0]]
                if recs:
                    x = recs[-1]; ptick = x[0]; dmap = {'COUNTER_CLOCKWISE': x[1], 'STOP': x[2], 'CLOCKWISE': x[3]}
                    price = '%.5f' % dmap.get(x[4], float('nan')); pmin = '%.5f' % min(x[1], x[2], x[3]); pick = x[4][:2]
                    break
            iv = []; ivc = []; ivk = []; ivck = []
            for k in range(idx[t0], ps+1):
                tk = ticks[k]; r1 = vb*(tk[0]-t0+1)
                ann = {'c': (r1-vb, r1), 'p': (r1-2*vb, r1-vb)}  # enemy bullet's segment this tick / last tick
                prevH = [x for x in ticks[k-1][3] if x[0] == 'H']
                segs = []  # (tag, p0, p1): our bullet's segment this tick ('c') or last tick ('p')
                for x in prevH:
                    vh = 20-3*x[4]; u = (math.sin(x[3])*vh, math.cos(x[3])*vh)
                    hb = birth[k-1].get((x[1], x[2]), -1)
                    segs.append(('c', (x[1], x[2]), (x[1]+u[0], x[2]+u[1]), hb))
                    segs.append(('p', (x[1]-u[0], x[2]-u[1]), (x[1], x[2]), hb))
                for x in tk[3]:
                    if x[0] != 'H': continue
                    vh = 20-3*x[4]; q0 = (x[1]-math.sin(x[3])*vh, x[2]-math.cos(x[3])*vh)
                    if not any(abs(y[1]-q0[0]) < 1.5 and abs(y[2]-q0[1]) < 1.5 for y in prevH):
                        segs.append(('c', q0, (x[1], x[2]), tk[0]))
                for tag, p0, p1, hb in segs:
                    for et in ('c', 'p'):
                        if (tag, et) not in PAIRS: continue
                        if ORDER and (tag, et) == ('c', 'p') and hb < t0: continue   # E older: E moves first, meets H's last segment
                        if ORDER and (tag, et) == ('p', 'c') and hb > t0: continue   # H older: H moves first, meets E's last segment
                        lo_, hi_ = ann[et]; angs = []
                        for s_ in range(21):
                            q = (p0[0]+(p1[0]-p0[0])*s_/20, p0[1]+(p1[1]-p0[1])*s_/20)
                            if lo_ <= dist(O, q) <= hi_: angs.append(nrel(brg(O, q)-th))
                        if angs:
                            iv.append([min(angs), max(angs)])
                            if (tag, et) == ('c', 'c'): ivc.append([min(angs), max(angs)])
                            if ptick is not None and hb <= ptick:
                                ivk.append([min(angs), max(angs)])
                                if (tag, et) == ('c', 'c'): ivck.append([min(angs), max(angs)])
            cov = 0.0; ba = nrel(h-th); ins = 0
            for a, c in merge(iv):
                if a-0.002 <= ba <= c+0.002: ins = 1
                lo, hi = max(a, -w), min(c, w)
                if hi > lo: cov += hi-lo
            cov = min(1.0, cov/(2*w))
            def cv(lst):
                z = 0.0
                for a, c in merge(lst):
                    lo, hi = max(a, -w), min(c, w)
                    if hi > lo: z += hi-lo
                return min(1.0, z/(2*w))
            covc = cv(ivc); covk = cv(ivk); covck = cv(ivck)
            ours = sum(1 for x in ticks[idx[t0]][3] if x[0] == 'H')
            out.write('\t'.join(map(str, (arm, opp, seed, r, t0, '%.2f' % pw, '%.0f' % dist(O, ticks[idx[t0]][1]), why,
                int(why == 'hit'), int(why == 'bhb'), price, pmin, pick, '%.3f' % cov, ours, ticks[ps][0]-t0, ins, '%.3f' % covc, '' if ptick is None else ptick-t0, '%.3f' % covk, '%.3f' % covck))) + '\n')

def main():
    work, outp = sys.argv[1], sys.argv[2]
    arms = set(sys.argv[3].split(',')) if len(sys.argv) > 3 else None
    with open(outp, 'w') as out:
        out.write('arm opp seed round t0 power dist why hit shotdown price pricemin pick cover ours_air pass inshadow cover_sure price_tick cover_known cover_sure_known\n'.replace(' ', '\t'))
        for d in sorted(glob.glob(os.path.join(work, 'battles', '*'))):
            name, seed, arm = os.path.basename(d).rsplit('-', 2)
            if arms and arm not in arms: continue
            tr = os.path.join(d, 'truth.log.gz')
            if not os.path.exists(tr) or not os.path.exists(os.path.join(d, 'result.csv')): continue
            battle(tr, os.path.join(d, 'hadur.log'), arm, name, seed, out)
main()
