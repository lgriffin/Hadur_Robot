"""Where Hadur loses its melee rounds, read from a melee run fought with --melee-trace true (BENCH-362).

No robot change: the trace has every robot and live bullet each turn. For each round this tool reads
- the fate: won, died with three or more opponents left (the crowd), with two left (third place) or with one (the duel);
- two left: the angle between the two enemies as Hadur sees them, in three bands, with the ticks spent and the bullet
  damage taken in each band (a hit is inferred as in melee_states.py: the bullet is gone within HIT_PX of Hadur and
  Hadur's energy fell by its damage that turn). The premise for the line-up is damage per tick over 90 degrees at
  least PREMISE times that under 45;
- crowd deaths: who landed the bullet damage in the last WINDOW ticks, by robot, and with --top FILE (one robot name
  a line, the ladder's top 30) whether a top robot landed most of it;
- the duel: the energy of Hadur and of the survivor when two are left, and the rounds Hadur won, by survivor.
The trace carries no scan ages and no gun data, so those reads of the plan stay with the bench's own logs.

Usage: python3 tools/melee_scene.py RUN [RUN...] [--ours hadur117.Hadur] [--top top30.txt] --out report.md
"""
import argparse
import collections
import math
import os
import sys

import melee_states as ms

HIT_PX = ms.HIT_PX
WINDOW = 120
PREMISE = 1.3
BANDS = ((0, 45), (45, 90), (90, 181))
BAND_LABELS = ("under 45", "45-90", "over 90")


def angle_between(me, a, b):
    d = abs(ms.norm(math.atan2(a[1] - me[1], a[2] - me[2]) - math.atan2(b[1] - me[1], b[2] - me[2])))
    return math.degrees(d)


def band_of(deg):
    for i, (lo, hi) in enumerate(BANDS):
        if lo <= deg < hi:
            return i
    return len(BANDS) - 1


def battle(path, ours, top, st):
    live, rnd_now, prev, rounds = {}, None, None, {}
    for rnd, turn, robots, bullets in ms.records(path):
        r = rounds.setdefault(rnd, {"ticks": []})
        r["ticks"].append((turn, robots))
        if rnd != rnd_now:
            live, rnd_now, prev = {}, rnd, None
        me = next((x for x in robots if x[0].startswith(ours)), None)
        if me is None:
            prev = robots
            continue
        then = prev if prev is not None else robots
        energy_then = {x[0]: x[5] for x in then}
        alive_then = {x[0] for x in then if x[6]}
        seen = set()
        fall_left = energy_then.get(me[0], me[5]) - me[5]
        for b in bullets:
            key = (b[0], round(b[3], 3), b[4])
            speed = 20.0 - 3.0 * b[4]
            match = None
            for i, shot in enumerate(live.get(key, [])):
                if (key, i) in seen:
                    continue
                ex, ey = shot[0] + speed * math.sin(b[3]), shot[1] + speed * math.cos(b[3])
                d = math.hypot(b[1] - ex, b[2] - ey)
                if d <= speed and (match is None or d < match[0]):
                    match = (d, i)
            if match:
                live[key][match[1]] = (b[1], b[2])
                seen.add((key, match[1]))
            else:
                live.setdefault(key, []).append((b[1], b[2]))
                seen.add((key, len(live[key]) - 1))
        for key in list(live):
            keep, gone = [], []
            for i, shot in enumerate(live[key]):
                (keep if (key, i) in seen else gone).append(shot)
            if keep:
                live[key] = keep
            else:
                del live[key]
            owner, heading, power = key
            if owner.startswith(ours) or me[0] not in alive_then:
                continue
            speed = 20.0 - 3.0 * power
            for sx, sy in gone:
                nx, ny = sx + speed * math.sin(heading), sy + speed * math.cos(heading)
                # A lethal hit takes only the energy Hadur had left; two bullets ending together share one fall.
                need = min(ms.damage(power), energy_then.get(me[0], me[5]))
                if math.hypot(me[1] - nx, me[2] - ny) <= HIT_PX and fall_left >= need - 0.05:
                    fall_left -= need
                    r.setdefault("hits", []).append((turn, ms.base(owner), need, len(alive_then) - 1))
        prev = robots
    for rnd, r in rounds.items():
        score(r, ours, top, st)


def score(r, ours, top, st):
    ticks = r["ticks"]
    if not any(x[0].startswith(ours) for x in ticks[0][1]):
        return
    hits = r.get("hits", [])
    died = None
    for i, (turn, robots) in enumerate(ticks):
        me = next(x for x in robots if x[0].startswith(ours))
        if not me[6]:
            died = i
            break
    st["rounds"] += 1
    if died is None:
        others = [x for x in ticks[-1][1] if not x[0].startswith(ours) and x[6]]
        if others:
            st["ended_alive"] += 1  # a cut recording or an inactivity ending: the trace cannot tell which
            return
        st["won"] += 1
        fate = None
    else:
        left = sum(1 for x in ticks[max(died - 1, 0)][1] if x[6] and not x[0].startswith(ours)) - 0
        fate = "crowd" if left >= 3 else ("three" if left == 2 else "duel")
        st["lost_" + fate] += 1
        if fate == "crowd":
            t_death = ticks[died][0]
            got = collections.Counter()
            for turn, owner, dmg, _ in hits:
                if t_death - WINDOW <= turn <= t_death:
                    got[owner] += dmg
            if got:
                owner, dmg = got.most_common(1)[0]
                st["crowd_killer_" + owner] += 1
                st["crowd_killed_known"] += 1
                if top is not None:
                    st["crowd_top" if owner in top else "crowd_other"] += 1
    # Two left: the pre-turn state of each turn gives its one tick of exposure and its incoming damage, so a hit on the
    # tick Hadur or another robot dies is counted in the band it was fired into.
    hit_by_tick = collections.defaultdict(float)
    for turn, _o, dmg, nleft in hits:
        if nleft == 2:
            hit_by_tick[turn] += dmg
    for i in range(1, len(ticks)):
        if died is not None and i > died:
            break
        _t, robots = ticks[i - 1]
        me = next(x for x in robots if x[0].startswith(ours))
        en = [x for x in robots if x[6] and not x[0].startswith(ours)]
        if len(en) == 2 and me[6]:
            b = band_of(angle_between(me, en[0], en[1]))
            st["ticks%d" % b] += 1
            st["dmg%d" % b] += hit_by_tick.get(ticks[i][0], 0.0)
    # The duel hand-off: the first tick with one enemy left and Hadur alive.
    for i, (turn, robots) in enumerate(ticks):
        me = next(x for x in robots if x[0].startswith(ours))
        en = [x for x in robots if x[6] and not x[0].startswith(ours)]
        if me[6] and len(en) == 1:
            n = ms.base(en[0][0])
            st["duel_n_" + n] += 1
            st["duel_me_" + n] += me[5]
            st["duel_them_" + n] += en[0][5]
            if died is None:
                st["duel_won_" + n] += 1
            break


def report(st, traces, ours):
    n = st["rounds"] or 1
    md = ["# Where Hadur loses its melee rounds (BENCH-362)", "",
          "%d traces, %d rounds read. Damage is inferred from the trace (a bullet gone within %d px of Hadur while its energy "
          "fell by the bullet's damage). The trace has no scan ages or gun data." % (traces, st["rounds"], HIT_PX), "",
          "## Fate of the round", "", "| Fate | Rounds | Share |", "|---|---:|---:|"]
    for key, label in (("won", "won"), ("lost_crowd", "died with 3+ opponents left"),
                       ("lost_three", "died with 2 left"), ("lost_duel", "lost the final duel"),
                       ("ended_alive", "ended with Hadur and others alive (inactivity limit or a cut recording)")):
        md.append("| %s | %d | %.1f%% |" % (label, st[key], 100.0 * st[key] / n))
    md += ["", "## Two left: the angle between the enemies", "",
           "| Angle between the two enemies | Ticks | Damage taken | Damage a tick |", "|---|---:|---:|---:|"]
    rates = []
    for i, lab in enumerate(BAND_LABELS):
        t, d = st["ticks%d" % i], st["dmg%d" % i]
        rates.append(d / t if t >= 200 else None)
        md.append("| %s | %d | %.0f | %s |" % (lab, t, d, "%.4f" % rates[-1] if rates[-1] is not None else "-"))
    if rates[0] is not None and rates[2] is not None:
        if rates[0] == 0:
            md += ["", "Premise for the line-up: %s (no damage at all under 45 degrees)."
                   % ("**MET**, wide-angle damage with none at narrow angles" if rates[2] > 0 else "no signal, no damage in either band")]
        else:
            ratio = rates[2] / rates[0]
            md += ["", "Premise for the line-up (damage a tick over 90 degrees at least %.1f times under 45): **%s** (ratio %.2f)."
                   % (PREMISE, "MET" if ratio >= PREMISE else "NOT MET", ratio)]
    else:
        md += ["", "Premise for the line-up: not readable (a band holds under 200 ticks)."]
    md += ["", "## Crowd deaths: the robot that landed most of the last %d ticks of damage (a plurality, not necessarily the last hitter)" % WINDOW, "",
           "Crowd deaths with a hit in the window: %d of %d." % (st["crowd_killed_known"], st["lost_crowd"])]
    if st["crowd_top"] + st["crowd_other"]:
        md.append("Top-30 robot was the leading shooter: %d of %d (%.0f%%)."
                  % (st["crowd_top"], st["crowd_top"] + st["crowd_other"],
                     100.0 * st["crowd_top"] / (st["crowd_top"] + st["crowd_other"])))
    killers = sorted(((k[len("crowd_killer_"):], v) for k, v in st.items() if k.startswith("crowd_killer_")),
                     key=lambda kv: -kv[1])[:15]
    md += ["", "| Robot landing most of the last %d ticks | Crowd deaths |" % WINDOW, "|---|---:|"]
    md += ["| %s | %d |" % kv for kv in killers]
    md += ["", "## The final duel, by survivor", "",
           "| Survivor | Duels | Hadur energy at the hand-off | Survivor energy | Hadur wins |", "|---|---:|---:|---:|---:|"]
    names = sorted((k[len("duel_n_"):] for k in st if k.startswith("duel_n_")), key=lambda s: -st["duel_n_" + s])
    for s in names[:25]:
        c = st["duel_n_" + s]
        md.append("| %s | %d | %.1f | %.1f | %.0f%% |" % (s, c, st["duel_me_" + s] / c, st["duel_them_" + s] / c,
                                                         100.0 * st["duel_won_" + s] / c))
    return "\n".join(md) + "\n"


def main(argv=None):
    ap = argparse.ArgumentParser()
    ap.add_argument("runs", nargs="+")
    ap.add_argument("--ours", default="hadur117.Hadur")
    ap.add_argument("--top", default=None, help="file with one top-30 robot name a line (class name, no version)")
    ap.add_argument("--out", required=True)
    a = ap.parse_args(argv)
    top = None
    if a.top:
        with open(a.top, encoding="utf-8") as f:
            top = {ln.strip() for ln in f if ln.strip() and not ln.startswith("#")}
    st, traces, skipped = collections.Counter(), 0, []
    for run in a.runs:
        for root, _d, files in os.walk(run):
            if "trace.log.gz" in files:
                local = collections.Counter()
                try:
                    battle(os.path.join(root, "trace.log.gz"), a.ours, top, local)
                except (EOFError, OSError, ValueError) as e:
                    skipped.append("%s (%s)" % (root, type(e).__name__))
                    continue
                st.update(local)
                traces += 1
    if not traces:
        sys.exit("melee_scene.py: no trace.log.gz under " + ", ".join(a.runs) + " (run the bench with --melee-trace true)")
    with open(a.out, "w", encoding="utf-8") as f:
        f.write(report(st, traces, a.ours))
        if skipped:
            f.write("\n%d traces unreadable (cut short) and left out: %s\n" % (len(skipped), "; ".join(skipped)))
    print("%d traces, %d rounds" % (traces, st["rounds"]))


if __name__ == "__main__":
    main()
