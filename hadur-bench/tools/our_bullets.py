#!/usr/bin/env python3
"""Our bullets from truth logs: fire state, outcome. python3 tools/our_bullets.py DIR_GLOB... > rows.tsv"""
import gzip, glob, math, sys
def run(path, tag):
    prev = {}      # key -> (x,y,tick,fire_info)
    rows = []
    last = None
    R = 0
    prevE = None
    for line in gzip.open(path, 'rt'):
        f = line.rstrip('\n').split(',')
        if f[0] != 'T': continue
        r, t = int(f[1]), int(f[2])
        if r != R:  prev = {}; R = r
        mx, my = float(f[3]), float(f[4]); ex, ey = float(f[8]), float(f[9])
        ehd, ev = float(f[10]), float(f[11]); eE = float(f[12]) if f[12] else 0
        cur = {}
        edrop = (prevE - eE) if prevE is not None else 0.0
        prevE = eE
        for b in ','.join(f[13:]).split():
            p = b.split(':')
            if p[0] != 'H': continue
            x, y, hd, pw = float(p[1]), float(p[2]), float(p[3]), float(p[4])
            cur[(p[3], p[4])] = (x, y, hd, pw)
        # bullets gone
        for k, (x, y, hd, pw, info) in list(prev.items()):
            if k not in cur:
                v = 20 - 3 * pw
                nx, ny = x + v * math.sin(hd), y + v * math.cos(hd)
                dm = 4 * pw + max(0.0, 2 * (pw - 1))
                hit = abs(edrop - dm) < 0.05
                rows.append((tag, r, info[0], pw, info[1], info[2], info[3], info[4], t - info[0], int(hit)))
        nprev = {}
        for k, (x, y, hd, pw) in cur.items():
            if k in prev: nprev[k] = prev[k][:4] + (prev[k][4],)
            else:
                d = math.hypot(ex - mx, ey - my)
                # lateral velocity of enemy relative to line of sight
                los = math.atan2(ex - mx, ey - my)
                lat = ev * math.sin(ehd - los)
                nprev[k] = (x, y, hd, pw, (t, d, lat, ev, eE))
        prev = {k: v for k, v in nprev.items()}
        prev = {k: (v[0], v[1], v[2], v[3], v[4]) for k, v in prev.items()}
    return rows
if __name__ == '__main__':
    print('arm\tround\tt0\tpow\tdist\tlat\tspeed\tenergy\tflight\thit')
    for pat in sys.argv[1:]:
        tag = pat.rsplit('-', 1)[-1].replace('/truth.log.gz', '')
        for p in glob.glob(pat):
            for r in run(p, tag):
                print('\t'.join(str(round(x, 2)) if isinstance(x, float) else str(x) for x in r))
