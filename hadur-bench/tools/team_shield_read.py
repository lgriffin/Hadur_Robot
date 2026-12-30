import sys, glob, math, os, collections
# Bullet-crossing read for team shielding: per team, how many enemy bullets could a member meet.
LAT = int(os.environ.get("LAT", "8"))      # ticks from first sight to our shield bullet leaving
VS = 19.7                                  # shield bullet speed (power 0.1)
HEAT = 11                                  # ticks between a member's shots at power 0.1 (heat 1.02, cooling 0.1 a tick)
def mem(s):
    out = []
    for m in s.split(';'):
        p = m.rsplit(':', 4)
        if len(p) == 5:
            out.append((p[0], float(p[1]), float(p[2])))
    return out
def read(path):
    fires, hits = [], set()
    for line in open(path):
        f = line.rstrip('\n').split(',')
        if len(f) < 7: continue
        if f[2] == 'F' and 'hadur' not in f[4]:
            try:
                p = float(f[5]); x = float(f[6]); y = float(f[7]); h = float(f[8])
            except ValueError: continue
            fires.append((int(f[0]), int(f[1]), f[3], p, x, y, h, mem(','.join(f[9:]).split(',')[0] if f[9] != '-' else '')))
        elif f[2] == 'H' and 'hadur' in f[5]:
            hits.add((int(f[0]), f[3]))
    return fires, hits
def meet(S, th, vb, M, dmax):
    """Largest d <= dmax on the line where member M, firing LAT ticks after the bullet left, can meet it, or -1."""
    best = -1
    for d in sorted(set(list(range(20, int(dmax), 10)) + [int(dmax)])):
        t = d / vb
        P = (S[0] + math.sin(th) * d, S[1] + math.cos(th) * d)
        if math.hypot(P[0] - M[0], P[1] - M[1]) <= VS * (t - LAT): best = d
    return best
def team_of(path):
    # '<opponent>_<version>-<seed>[-baseline]' -> '<opponent>'
    name = os.path.basename(os.path.dirname(path))
    name = name[:-9] if name.endswith('-baseline') else name
    return name.rsplit('-', 1)[0].rsplit('_', 1)[0]
res = collections.defaultdict(lambda: collections.Counter())
for path in sorted(sys.argv[1:]):
    t = team_of(path); c = res[t]
    fires, hits = read(path)
    free = {}
    for rnd, tick, bid, p, x, y, h, mems in sorted(fires, key=lambda r: (r[0], r[1])):
        c['bullets'] += 1
        if not mems: continue
        vb = 20 - 3 * p; dmg = 4 * p + (2 * (p - 1) if p > 1 else 0)
        # target: member nearest the line, in front, within 40 px
        tg = None; td = 1e9
        for name, mx, my in mems:
            dx, dy = mx - x, my - y
            along = dx * math.sin(h) + dy * math.cos(h)
            perp = abs(dx * math.cos(h) - dy * math.sin(h))
            if along > 30 and perp < 40 and along < td: tg, td = (name, mx, my), along
        if tg is None: continue
        hit = (rnd, bid) in hits
        c['threat'] += 1; c['threat_hit'] += hit; c['dmg_hit'] += dmg * hit
        # who can meet it before it reaches the target
        mt = meet((x, y), h, vb, tg[1:], td)
        anyc = [(n, mx, my) for n, mx, my in mems if meet((x, y), h, vb, (mx, my), td) > 0]
        if mt > 0: c['meet_target'] += 1; c['meet_target_hit'] += hit
        if anyc:
            c['meet_any'] += 1; c['meet_any_hit'] += hit; c['dmg_meet_any'] += dmg * hit
            # greedy under heat: one shield shot per member per HEAT ticks
            now = rnd * 100000 + tick
            for n, mx, my in anyc:
                if free.get((rnd, n), -1) <= tick:
                    free[(rnd, n)] = tick + HEAT
                    c['shielded'] += 1; c['shielded_hit'] += hit; c['dmg_shielded'] += dmg * hit
                    break
    c['battles'] += 1
print("LAT=%d ticks, shield bullet speed %.1f, a member shoots every %d ticks" % (LAT, VS, HEAT))
print("| team | bullets | at a member | hit | meet by target | meet by any member | shielded under heat | damage taken | damage meetable | damage shieldable | shield shots used |")
print("|---|---|---|---|---|---|---|---|---|---|---|")
for t, c in sorted(res.items()):
    th = max(c['threat'], 1)
    print("| %s | %d | %d | %.1f%% | %.1f%% | %.1f%% | %.1f%% | %.0f | %.0f%% | %.0f%% | %d |" % (
        t, c['bullets'], c['threat'], 100 * c['threat_hit'] / th, 100 * c['meet_target'] / th, 100 * c['meet_any'] / th,
        100 * c['shielded'] / th, c['dmg_hit'], 100 * c['dmg_meet_any'] / max(c['dmg_hit'], 1),
        100 * c['dmg_shielded'] / max(c['dmg_hit'], 1), c['shielded']))
