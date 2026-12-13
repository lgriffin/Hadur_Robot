#!/usr/bin/env python3
"""Per-bullet outcome walker for bench truth logs (BENCH-420). Library: tools/range_read.py calls run().

run(battle_dir, arm, seed, bullet_writer, round_writer, tick_writer) walks one truth.log.gz and writes, through the three
csv-style writers' writerow(), one row per bullet (owner H = Hadur, E = enemy; fire distance d0; outcome hit / bhb
(bullet met a bullet) / wall / hit? / other / end), one row per round and one row per tick."""
import sys, gzip, math, os, glob, csv
def dmg(p): return 4*p + (2*(p-1) if p > 1 else 0)
def run(bdir, arm, seed, bw, rw, tw):
    path = os.path.join(bdir, 'truth.log.gz')
    live = {'H': [], 'E': []}   # bullets: dict
    prev = None; rnd = -1
    rs = None
    def close_round():
        if rs is None: return
        rw.writerow([arm, seed, rs['r'], rs['ticks'], '%.2f'%rs['He'], '%.2f'%rs['Ee'],
                     '%.2f'%rs['Hspend'], '%.2f'%rs['Espend'], rs['Hshots'], rs['Eshots'],
                     rs['Hhits'], rs['Ehits'], '%.2f'%rs['Hdealt'], '%.2f'%rs['Edealt'],
                     '%.2f'%rs['Hret'], '%.2f'%rs['Eret'], '%.2f'%rs['Hmin'], '%.2f'%rs['Emin'],
                     rs['Hdead_t'], rs['Edead_t']])
    waves = []
    def end_bullet(b, out, t, tgt):
        b['out'] = out; b['tend'] = t
        if b['vgf'] is None and out != 'end': return
        emit(b, out, t)
    def emit(b, out, t):
        bw.writerow([arm, seed, rnd, b['o'], b['t0'], '%.2f'%b['p'], '%.0f'%b['d0'], t, out,
                     '%.1f'%b['se'], '%.1f'%b['te'], '%.2f'%b['tlat'], '%.2f'%b['slat'],
                     '%.2f'%b['tv'], '%.0f'%b['twall'], '%.0f'%b['dend'], b['gh'], b['nair'],
                     ('%.3f'%b['vgf']) if b['vgf'] is not None else '', b['nrev'], '%.2f'%(b['slow']/max(1,b['wt'])), '%.4f'%b['hw'], b['wt'], b.get('pt0',''), b.get('pp',''), ('%.0f'%b['cd']) if 'cd' in b else '', '%.1f'%b['ox'], '%.1f'%b['oy'], '%.4f'%b['fh'], '%.4f'%b['ab'], b['sgn'], '%.4f'%b['mea']])
    try:
        fh = gzip.open(path, 'rt')
    except Exception as e:
        return
    try:
      for line in fh:
        if line[0] != 'T': continue
        a = line.rstrip('\n').split(',')
        if len(a) < 13: continue
        r = int(a[1]); t = int(a[2])
        H = tuple(float(x) for x in a[3:8]); E = tuple(float(x) for x in a[8:13])
        bl = a[13].split() if len(a) > 13 and a[13] else []
        if r != rnd:
            for o in 'HE':
                for b in live[o]: end_bullet(b, 'end', b['tl'], None)
            close_round()
            for w in waves:
                if w['out'] not in (None, 'end'): emit(w, w['out'], w['tend'])
            waves = []
            live = {'H': [], 'E': []}; prev = None; rnd = r
            rs = dict(r=r, ticks=0, He=H[4], Ee=E[4], Hspend=0, Espend=0, Hshots=0, Eshots=0, Hhits=0, Ehits=0,
                      Hdealt=0, Edealt=0, Hret=0, Eret=0, Hmin=H[4], Emin=E[4], Hdead_t=-1, Edead_t=-1)
        rs['ticks'] = t; rs['He'] = H[4]; rs['Ee'] = E[4]
        rs['Hmin'] = min(rs['Hmin'], H[4]); rs['Emin'] = min(rs['Emin'], E[4])
        if H[4] <= 0 and rs['Hdead_t'] < 0: rs['Hdead_t'] = t
        if E[4] <= 0 and rs['Edead_t'] < 0: rs['Edead_t'] = t
        cur = {'H': [], 'E': []}
        for s in bl:
            q = s.split(':')
            cur[q[0]].append((float(q[1]), float(q[2]), float(q[3]), float(q[4])))
        dist = math.hypot(H[0]-E[0], H[1]-E[1])
        ended = []
        for o in 'HE':
            me, tg = (H, E) if o == 'H' else (E, H)
            used = [False]*len(cur[o]); nl = []
            for b in live[o]:
                v = 20 - 3*b['p']; px = b['x'] + math.sin(b['h'])*v; py = b['y'] + math.cos(b['h'])*v
                best = -1; bd = 3.0
                for i, c in enumerate(cur[o]):
                    if used[i] or abs(c[3]-b['p']) > 0.006: continue
                    d = abs(c[0]-px) + abs(c[1]-py)
                    if d < bd: bd = d; best = i
                if best >= 0:
                    used[best] = True; c = cur[o][best]
                    b['x'] = c[0]; b['y'] = c[1]; b['tl'] = t; nl.append(b)
                else:
                    b['px'] = px; b['py'] = py; ended.append(b)
            for i, c in enumerate(cur[o]):
                if used[i]: continue
                # new bullet: fired on previous tick from shooter's previous position
                pm, pt = ((prev[0], prev[1]) if prev else (H, E)) if o == 'H' else ((prev[1], prev[0]) if prev else (E, H))
                d0 = math.hypot(pm[0]-pt[0], pm[1]-pt[1])
                ab = math.atan2(pt[0]-pm[0], pt[1]-pm[1])   # bearing shooter->target
                tlat = pt[3]*math.sin(pt[2]-ab); slat = pm[3]*math.sin(pm[2]-(ab+math.pi))
                twall = min(pt[0], pt[1], 800-pt[0], 600-pt[1])
                mea = math.asin(8.0/(20-3*c[3]))
                off = (c[2]-ab + math.pi) % (2*math.pi) - math.pi
                sgn = 1 if tlat >= 0 else -1
                gf = max(-1.5, min(1.5, sgn*off/mea))
                nair = len(live[o])
                nb = dict(o=o, x=c[0], y=c[1], h=c[2], p=c[3], t0=t-1, tl=t, d0=d0, se=pm[4], te=pt[4],
                          tlat=tlat, slat=slat, tv=pt[3], twall=twall, dend=-1, gh='%.2f'%gf, nair=nair, fh=c[2], vgf=None, nrev=0, slow=0, wt=0, hw=0, out=None, tend=-1, ox=pm[0], oy=pm[1], ab=ab, sgn=sgn, mea=mea, lsg=0)
                waves.append(nb)
                nl.append(nb)
                rs[o+'spend'] += c[3]; rs[o+'shots'] += 1
            live[o] = nl
        # classify ended
        for b in ended:
            o = b['o']; tg = E if o == 'H' else H
            ptg = (prev[1] if o == 'H' else prev[0]) if prev else tg
            # distance from target centre to segment
            x1, y1, x2, y2 = b['x'], b['y'], 2*b['px']-b['x'], 2*b['py']-b['y']
            dx, dy = x2-x1, y2-y1; L2 = dx*dx+dy*dy
            u = max(0, min(1, ((tg[0]-x1)*dx + (tg[1]-y1)*dy)/L2))
            dseg = math.hypot(x1+u*dx-tg[0], y1+u*dy-tg[1])
            b['dend'] = dseg
            drop = ptg[4] - tg[4]
            if dseg < 36 and drop > 0.9*dmg(b['p']) - 0.02:
                out = 'hit'
                rs[o+'hits'] += 1; rs[o+'dealt'] += min(dmg(b['p']), ptg[4]); rs[o+'ret'] += 3*b['p']
            else:
                oth = 'E' if o == 'H' else 'H'
                cand = [(min(math.hypot(e['px']-b['px'], e['py']-b['py']), math.hypot(e['x']-b['x'], e['y']-b['y'])), e) for e in ended if e['o'] == oth]
                cand = [c for c in cand if c[0] < 45]
                near = bool(cand)
                if near:
                    out = 'bhb'; pe = min(cand, key=lambda c: c[0])[1]
                    b['pt0'] = pe['t0']; b['pp'] = pe['p']; b['cd'] = math.hypot(b['x']-tg[0], b['y']-tg[1])
                elif min(b['px'], b['py'], 800-b['px'], 600-b['py']) < 22: out = 'wall'
                elif dseg < 26: out = 'hit?'
                else: out = 'other'
            end_bullet(b, out, t, tg)
        # tick row (range occupancy), every tick, compact
        if prev:
            tw.writerow([arm, seed, r, t, '%.0f'%dist, '%.1f'%H[4], '%.1f'%E[4], '%.1f'%H[3], '%.1f'%E[3],
                         '%.0f'%min(H[0],H[1],800-H[0],600-H[1]), '%.0f'%min(E[0],E[1],800-E[0],600-E[1]), len(cur['H']), len(cur['E'])])
        if waves:
            keep = []
            for w in waves:
                tg = E if w['o'] == 'H' else H
                dx = tg[0]-w['ox']; dy = tg[1]-w['oy']; dd = math.hypot(dx, dy)
                bear = math.atan2(dx, dy)
                lat = tg[3]*math.sin(tg[2]-bear)
                w['wt'] += 1
                if abs(tg[3]) < 1.0: w['slow'] += 1
                sg = 1 if lat > 1 else (-1 if lat < -1 else 0)
                if sg and w['lsg'] and sg != w['lsg']: w['nrev'] += 1
                if sg: w['lsg'] = sg
                if (t - w['t0'] - 1)*(20-3*w['p']) >= dd - 18:
                    off = (bear - w['ab'] + math.pi) % (2*math.pi) - math.pi
                    w['vgf'] = w['sgn']*off/w['mea']; w['hw'] = math.atan(18.0/max(dd,1))/w['mea']
                    if w['out'] is not None: emit(w, w['out'], w['tend'])
                else: keep.append(w)
            waves = keep
        prev = (H, E)
    except EOFError:
        pass
    for o in 'HE':
        for b in live[o]: end_bullet(b, 'end', b['tl'], None)
    close_round()
