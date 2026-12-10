#!/usr/bin/env python3
"""Duel ledger (pc-four-read): for a pairing and each side, what the truth logs say the energy race was made of.

    python3 tools/duel_ledger.py WORK_DIR OUT_PREFIX [--arm c] [--bump-power 1.59]

WORK_DIR is a bench run with truth logs (arms.tsv, battles/*/truth.log.gz). For each (arm, opponent) cell the tool reads the
ledger of both robots, "us" (the arm's subject, bullet owner H) and "them" (owner E):

  * shots a round, mean power, hit rate by power class (under 0.2, 0.2-0.5, 0.5-1.0, 1.0-1.7, 1.7-2.2, over 2.2),
    the share of resolved bullets that met another bullet in the air, energy spent and refunded (3 x power on a hit),
    nominal damage dealt a round (bullet power's damage, overkill on a finishing shot included; the engine's own totals are in the score split), and the round length in ticks;
  * the score split from arms.tsv: survival, bullet damage, damage bonus, last-survivor bonus, for both sides;
  * power by state: mean power and share of shots by the shooter's energy (under 20, 20-50, 50-80, over 80) and its lead
    over the other robot (under -20, -20 to -3, -3 to 3, 3 to 20, over 20), the table a power line is solved against;
  * the bump signature: shots within 0.02 of --bump-power fired with the shooter's speed under 3 and within 4 px of the line a robot's centre reaches against a wall (18 px in),
     their number and hit rate. A robot that plays a wall-bump routine shows it here.

A bullet is resolved as hit (the segment it flew crosses the target's 36 px box), wall, bullet-hit-bullet or end of round;
bullets still in the air at the end of a round are left out of every hit rate. Only battles arms.tsv lists as ok are read.
Writes OUT_PREFIX.cells.tsv (one row per cell and side), OUT_PREFIX.power.tsv (power by state) and OUT_PREFIX.md.
"""
import argparse
import collections
import csv
import gzip
import math
import os
import re
import sys

W, H = 800.0, 600.0
CLASSES = [(0.0, 0.2, "lt0.2"), (0.2, 0.5, "0.2-0.5"), (0.5, 1.0, "0.5-1.0"), (1.0, 1.7, "1.0-1.7"),
           (1.7, 2.2, "1.7-2.2"), (2.2, 9.0, "gt2.2")]
EBINS = [(0, 20, "e<20"), (20, 50, "e20-50"), (50, 80, "e50-80"), (80, 1e9, "e>80")]
LBINS = [(-1e9, -20, "lead<-20"), (-20, -3, "lead-20..-3"), (-3, 3, "lead-3..3"), (3, 20, "lead3..20"), (20, 1e9, "lead>20")]


def pclass(p):
    for lo, hi, name in CLASSES:
        if lo <= p < hi:
            return name
    return CLASSES[-1][2]


def pbin(v, bins):
    for lo, hi, name in bins:
        if lo <= v < hi:
            return name
    return bins[-1][2]


def seg_box(p, q, c, half):
    x0, y0 = p
    x1, y1 = q
    dx, dy = x1 - x0, y1 - y0
    t0, t1 = 0.0, 1.0
    for d, lo, hi, s in ((dx, c[0] - half, c[0] + half, x0), (dy, c[1] - half, c[1] + half, y0)):
        if abs(d) < 1e-12:
            if s < lo or s > hi:
                return False
        else:
            a, b = (lo - s) / d, (hi - s) / d
            if a > b:
                a, b = b, a
            t0, t1 = max(t0, a), min(t1, b)
            if t0 > t1:
                return False
    return True


class Side:
    """Totals for one robot over every battle of a cell."""

    def __init__(self):
        self.shots = 0
        self.power = 0.0
        self.resolved = collections.Counter()
        self.hits = collections.Counter()
        self.bhb = 0
        self.res_all = 0
        self.spent = 0.0
        self.refund = 0.0
        self.dmg = 0.0
        self.state = collections.defaultdict(lambda: [0, 0.0])
        self.bump = [0, 0]


def read_log(path):
    rounds = {}
    with gzip.open(path, "rt") as f:
        for line in f:
            if not line.startswith("T,"):
                continue
            p = line.rstrip("\n").split(",", 13)
            r, t = int(p[1]), int(p[2])
            me = tuple(float(x) for x in p[3:8])
            en = tuple(float(x) for x in p[8:13])
            bl = []
            if len(p) > 13 and p[13]:
                for b in p[13].split(" "):
                    q = b.split(":")
                    bl.append((q[0], float(q[1]), float(q[2]), float(q[3]), float(q[4])))
            rounds.setdefault(r, []).append((t, me, en, bl))
    return rounds


def dmg(p):
    return 4 * p + max(0.0, 2 * (p - 1))


def track(ticks, owner, sides, bump_power):
    """Resolve every bullet of one owner in one round into the owner's Side record."""
    side = sides[owner]
    live = []
    done = []
    for i, (t, me, en, bl) in enumerate(ticks):
        mine = [b for b in bl if b[0] == owner]
        used = [False] * len(mine)
        nxt = []
        for b in live:
            v = 20 - 3 * b["p"]
            px, py = b["pos"][0] + math.sin(b["h"]) * v, b["pos"][1] + math.cos(b["h"]) * v
            best, bd = -1, 1.5
            for j, e in enumerate(mine):
                if used[j] or abs(e[4] - b["p"]) > 0.006:
                    continue
                d = math.hypot(e[1] - px, e[2] - py)
                if d < bd:
                    bd, best = d, j
            if best >= 0:
                used[best] = True
                b["pos"] = (mine[best][1], mine[best][2])
            else:
                tgt_prev = ticks[i - 1][2] if owner == "H" else ticks[i - 1][1]
                why = "bhb"
                if seg_box(b["pos"], (px, py), (tgt_prev[0], tgt_prev[1]), 18.0):
                    why = "hit"
                elif px <= 3 or px >= W - 3 or py <= 3 or py >= H - 3:
                    why = "wall"
                done.append((b, why))
                continue
            nxt.append(b)
        for j, e in enumerate(mine):
            if used[j]:
                continue
            shooter = me if owner == "H" else en
            other = en if owner == "H" else me
            if i > 0:  # energy and speed as they were before the shot (this tick's record is after the fire cost)
                pt, pme, pen = ticks[i - 1][0], ticks[i - 1][1], ticks[i - 1][2]
                shooter, other = (pme, pen) if owner == "H" else (pen, pme)
            nxt.append({"p": e[4], "pos": (e[1], e[2]), "h": e[3], "t": t, "shooter": shooter, "other": other})
        live = nxt
    done.extend((b, "end") for b in live)
    for b, why in done:
        p = b["p"]
        side.shots += 1
        side.power += p
        side.spent += p
        sh, ot = b["shooter"], b["other"]
        cell = side.state[(pbin(sh[4], EBINS), pbin(sh[4] - ot[4], LBINS))]
        cell[0] += 1
        cell[1] += p
        near_wall = min(sh[0], W - sh[0], sh[1], H - sh[1]) <= 18.0 + 4.0
        is_bump = abs(p - bump_power) <= 0.02 and abs(sh[3]) < 3.0 and near_wall
        if why == "end":
            continue
        if is_bump:
            side.bump[0] += 1
        c = pclass(p)
        side.res_all += 1
        side.resolved[c] += 1
        if why == "bhb":
            side.bhb += 1
        if why == "hit":
            side.hits[c] += 1
            side.refund += 3 * p
            side.dmg += dmg(p)
            if is_bump:
                side.bump[1] += 1


def pct(a, b):
    return "%.2f" % (100.0 * a / b) if b else ""


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("work")
    ap.add_argument("out")
    ap.add_argument("--arm", default=None, help="one arm only (default: every arm)")
    ap.add_argument("--bump-power", type=float, default=1.59)
    a = ap.parse_args(argv)
    ok = {}
    for r in csv.DictReader(open(os.path.join(a.work, "arms.tsv"), newline=""), delimiter="\t"):
        if r.get("ok") == "true" and (a.arm is None or r["arm"] == a.arm):
            ok[(r["opponent"].replace(" ", "_").replace("-", "_"), r["arm"], r["seed"])] = r
    seen = set()
    bonus = collections.defaultdict(lambda: collections.defaultdict(list))
    cells = collections.defaultdict(lambda: {"H": Side(), "E": Side(), "rounds": 0, "ticks": 0, "n": 0})
    bd = os.path.join(a.work, "battles")
    for name in sorted(os.listdir(bd)):
        m = re.match(r"(.*)-(\d+)-(\w+)$", name)
        path = os.path.join(bd, name, "truth.log.gz")
        if not m or not os.path.exists(path):
            continue
        key = (m.group(1).replace(" ", "_").replace("-", "_"), m.group(3), m.group(2))
        if key not in ok:
            continue
        cell = cells[(key[1], ok[key]["opponent"])]
        cell["n"] += 1
        seen.add(key)
        try:  # the damage and last-survivor bonuses are in each battle's result.csv, not in arms.tsv
            res = next(csv.DictReader(open(os.path.join(bd, name, "result.csv"), newline="")))
            for k in ("bulletDamageBonus", "theirBulletDamageBonus", "lastSurvivorBonus", "theirLastSurvivorBonus"):
                bonus[(key[1], ok[key]["opponent"])][k].append(float(res[k]))
        except (OSError, StopIteration, KeyError, ValueError):
            pass
        for r, ticks in read_log(path).items():
            if len(ticks) < 5:
                continue
            cell["rounds"] += 1
            cell["ticks"] += len(ticks)
            for owner in ("H", "E"):
                track(ticks, owner, cell, a.bump_power)
    missing = sorted(set(ok) - seen)
    if missing:
        print("duel_ledger: WARNING %d ok battles have no truth log or an unreadable name: %s" % (len(missing), missing[:5]), file=sys.stderr)
    split = collections.defaultdict(lambda: collections.defaultdict(list))
    for (opp, arm, seed), r in ok.items():
        for k in ("survival", "theirSurvival", "bulletDamage", "theirBulletDamage", "score_share", "skippedTurns"):
            try:
                split[(arm, r["opponent"])][k].append(float(r[k]))
            except (KeyError, ValueError):
                pass

    def mean(v):
        return sum(v) / len(v) if v else float("nan")

    cols = ["arm", "opponent", "side", "battles", "rounds", "round_ticks", "shots_a_round", "mean_power", "spent_a_round",
            "refund_a_round", "dmg_a_round", "hit_pct_all", "met_pct"]
    cols += ["hit_pct_" + c[2] for c in CLASSES] + ["shots_" + c[2] for c in CLASSES]
    cols += ["bump_shots", "bump_hit_pct", "survival", "bullet_damage", "damage_bonus", "last_bonus", "score_share", "skips"]
    rows = []
    for (arm, opp), cell in sorted(cells.items()):
        sp = split[(arm, opp)]
        sp.update(bonus[(arm, opp)])
        for owner, label in (("H", "us"), ("E", "them")):
            s = cell[owner]
            n = max(1, cell["rounds"])
            hits = sum(s.hits.values())
            pre = "" if owner == "H" else "their"
            row = [arm, opp, label, cell["n"], cell["rounds"], "%.0f" % (cell["ticks"] / n), "%.1f" % (s.shots / n),
                   "%.3f" % (s.power / s.shots) if s.shots else "", "%.1f" % (s.spent / n), "%.1f" % (s.refund / n),
                   "%.1f" % (s.dmg / n), pct(hits, s.res_all), pct(s.bhb, s.res_all)]
            row += [pct(s.hits[c[2]], s.resolved[c[2]]) for c in CLASSES]
            row += ["%.1f" % (s.resolved[c[2]] / n) for c in CLASSES]
            row += [s.bump[0], pct(s.bump[1], s.bump[0])]
            sv = lambda k: "%.1f" % mean(sp[(pre + k[0].upper() + k[1:]) if pre else k])
            row += [sv("survival"), sv("bulletDamage"), sv("bulletDamageBonus"), sv("lastSurvivorBonus"),
                    "%.1f" % (100 * mean(sp["score_share"]) if label == "us" else 100 - 100 * mean(sp["score_share"])),
                    "%.1f" % mean(sp["skippedTurns"]) if label == "us" else ""]
            rows.append(row)
    with open(a.out + ".cells.tsv", "w", newline="") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow(cols)
        w.writerows(rows)
    with open(a.out + ".power.tsv", "w", newline="") as f:
        w = csv.writer(f, delimiter="\t")
        w.writerow(["arm", "opponent", "side", "energy", "lead", "shots", "mean_power"])
        for (arm, opp), cell in sorted(cells.items()):
            for owner, label in (("H", "us"), ("E", "them")):
                for (eb, lb), (n, tot) in sorted(cell[owner].state.items()):
                    w.writerow([arm, opp, label, eb, lb, n, "%.3f" % (tot / n)])
    with open(a.out + ".md", "w") as f:
        f.write("# Duel ledger\n\n%d cells%s. Per cell and side: shots and mean power a round, hit rate by power class, bullets met,\n"
                "energy spent and refunded, and the score split. Power by state is in the .power.tsv.\n\n" % (len(cells), (" (WARNING: %d finished battles had no truth log and are in the scores only)" % len(missing)) if missing else ""))
        f.write("| arm | opponent | side | shots/rd | mean pow | hit % | met % | spent/rd | refund/rd | dmg/rd | score |\n")
        f.write("|---|---|---|---|---|---|---|---|---|---|---|\n")
        idx = {c: i for i, c in enumerate(cols)}
        for r in rows:
            f.write("| %s |\n" % " | ".join(str(r[idx[k]]) for k in ("arm", "opponent", "side", "shots_a_round", "mean_power",
                    "hit_pct_all", "met_pct", "spent_a_round", "refund_a_round", "dmg_a_round", "score_share")))
        f.write("\nBump signature (power %.2f, speed under 3, within 4 px of a wall line):\n\n" % a.bump_power)
        for r in rows:
            if r[idx["bump_shots"]]:
                f.write("- %s v %s, %s: %s shots, hit rate %s%%\n" % (r[0], r[1], r[2], r[idx["bump_shots"]], r[idx["bump_hit_pct"]]))
    print("duel_ledger: %d cells -> %s.*" % (len(cells), a.out), file=sys.stderr)


if __name__ == "__main__":
    main()
