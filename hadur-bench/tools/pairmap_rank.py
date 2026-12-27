#!/usr/bin/env python3
"""Three rankings of the reference-pair robots from one master run (card pc-pairmap, BENCH-615).

  python3 pairmap_rank.py RUN_DIR OUT.md OUT_BATTLES.tsv OUT_ROBOTS.tsv

RUN_DIR is a bench output folder; battles/<opponent>-<n>/ hold result.csv, rounds.tsv, hadur.log and,
on runs made after BENCH-612, their-skips.txt. The cut-offs below are fixed before any battle runs
and are the only ones the report applies; the ranking order is the number the cut-off tests.

  energy   share of rounds lost (result loss or draw). Cut-off: 9.0% or more (the ledger's rule for where
           the ported power pays). Also shown: lost rounds in which the opponent kept 20 or more energy.
  spread   battle-to-battle spread of the score share with a two-level split: battles sorted by share,
           lower half against upper half. Cut-off: standard deviation 8.0 or more, gap between the half
           means 12.0 or more, and gap / within-half spread 4.0 or more (within floored at 1.0).
  start    win rate in rounds 0 to 4 against rounds 5 on. Cut-off: early rate under 60% and later
           rate at least 12 points higher.

A battle counts when its result.csv says ok and it skipped at most 70 turns (2 a round over 35 rounds).
A round with a blank outcome in rounds.tsv (no R record) is left out of every round count, not counted as lost.
A robot needs 6 counted battles to be ranked. Standard library only.
"""
import csv
import glob
import math
import os
import sys

MIN_BATTLES = 6
MAX_SKIPS = 70
ENERGY_CUT = 9.0
SD_CUT, GAP_CUT, RATIO_CUT = 8.0, 12.0, 4.0
EARLY_CUT, LIFT_CUT = 60.0, 12.0


def mean(v):
    return sum(v) / len(v) if v else 0.0


def sd(v):
    if len(v) < 2:
        return 0.0
    m = mean(v)
    return math.sqrt(sum((x - m) ** 2 for x in v) / (len(v) - 1))


def read_battle(path):
    """One battle dir: dict with robot, n, share, skips, their_skips, early/late wins and lost-round counts."""
    rpath = os.path.join(path, "result.csv")
    if not os.path.exists(rpath):
        return None
    rows = list(csv.DictReader(open(rpath)))
    if not rows or rows[0].get("ok") != "true":
        return None
    r = rows[0]
    score, theirs = float(r["score"]), float(r["theirScore"])
    if score + theirs <= 0:
        return None
    skips = int(float(r.get("skippedTurns") or 0))
    if skips > MAX_SKIPS:
        return None
    robot, early_n, early_w, late_n, late_w = None, 0, 0, 0, 0
    tpath = os.path.join(path, "rounds.tsv")
    if os.path.exists(tpath):
        for x in csv.DictReader(open(tpath), delimiter="\t"):
            robot = robot or x["opponent"]
            if x["won"] == "":
                continue    # no R record reached the bench for this round: unknown, not a loss
            won = 1 if x["won"] in ("1", "1.0") else 0
            if int(x["round"]) < 5:
                early_n += 1
                early_w += won
            else:
                late_n += 1
                late_w += won
    if robot is None:
        return None
    lost, lost_energy = (early_n - early_w) + (late_n - late_w), 0
    hpath = os.path.join(path, "hadur.log")
    if os.path.exists(hpath):
        for line in open(hpath, errors="replace"):
            p = line.rstrip("\n").split(",")
            if len(p) > 7 and p[2] == "R" and p[5] in ("loss", "draw"):
                try:
                    if float(p[7]) >= 20.0:
                        lost_energy += 1
                except ValueError:
                    pass
    ts = os.path.join(path, "their-skips.txt")
    their = open(ts).read().strip() if os.path.exists(ts) else ""
    return {"robot": robot, "dir": os.path.basename(path), "share": 100.0 * score / (score + theirs),
            "skips": skips, "their_skips": their, "rounds": early_n + late_n,
            "early_n": early_n, "early_w": early_w, "late_n": late_n, "late_w": late_w,
            "lost": lost, "lost_energy": lost_energy}


def split_stats(shares):
    s = sorted(shares)
    h = len(s) // 2
    lo, hi = s[:h], s[-h:]
    gap = mean(hi) - mean(lo)
    within = math.sqrt((sd(lo) ** 2 + sd(hi) ** 2) / 2) if h > 1 else 0.0
    return gap, within, gap / max(within, 1.0)


def per_robot(battles):
    by = {}
    for b in battles:
        by.setdefault(b["robot"], []).append(b)
    out = []
    for robot, bs in sorted(by.items()):
        if len(bs) < MIN_BATTLES:
            continue
        shares = [b["share"] for b in bs]
        rounds = sum(b["rounds"] for b in bs)
        lost = sum(b["lost"] for b in bs)
        lost_e = sum(b["lost_energy"] for b in bs)
        en, ew = sum(b["early_n"] for b in bs), sum(b["early_w"] for b in bs)
        ln, lw = sum(b["late_n"] for b in bs), sum(b["late_w"] for b in bs)
        gap, within, ratio = split_stats(shares)
        early = 100.0 * ew / en if en else 0.0
        late = 100.0 * lw / ln if ln else 0.0
        out.append({"robot": robot, "battles": len(bs), "share": mean(shares), "sd": sd(shares),
                    "gap": gap, "within": within, "ratio": ratio,
                    "lost_pct": 100.0 * lost / rounds if rounds else 0.0,
                    "lost_energy_pct": 100.0 * lost_e / rounds if rounds else 0.0,
                    "early": early, "late": late, "lift": late - early,
                    "skips": mean([b["skips"] for b in bs]),
                    "their_skips": mean([float(b["their_skips"]) for b in bs if b["their_skips"] != ""]) if any(b["their_skips"] != "" for b in bs) else None})
    return out


def passes(r):
    return {"energy": r["lost_pct"] >= ENERGY_CUT,
            "spread": r["sd"] >= SD_CUT and r["gap"] >= GAP_CUT and r["ratio"] >= RATIO_CUT,
            "start": r["early"] < EARLY_CUT and r["lift"] >= LIFT_CUT}


def table(rows, cols, head):
    out = ["| " + " | ".join(head) + " |", "|" + "---|" * len(head)]
    for r in rows:
        out.append("| " + " | ".join(c(r) for c in cols) + " |")
    return "\n".join(out)


def report(rs, nbattles):
    f = lambda k, d=1: (lambda r: ("%." + str(d) + "f") % r[k])
    sk = lambda r: "%.1f / %s" % (r["skips"], "n/a" if r["their_skips"] is None else "%.1f" % r["their_skips"])
    lines = ["# pc-pairmap: three rankings of the reference-pair robots (master, one run)", "",
             "%d robots ranked from %d counted battles (at least %d a robot). Cut-offs were fixed in the card before the run." % (len(rs), nbattles, MIN_BATTLES), ""]
    specs = [
        ("energy", "Ported power: share of rounds lost", "lost_pct", True,
         "cut-off: %.1f%% of rounds lost or more" % ENERGY_CUT,
         [lambda r: r["robot"], f("share"), f("lost_pct"), f("lost_energy_pct"), sk],
         ["robot", "share", "rounds lost %", "lost, enemy kept 20+ energy %", "skips ours / theirs"]),
        ("spread", "Hand-back: battle-to-battle spread with a two-level split", "ratio", True,
         "cut-off: sd %.1f or more, gap %.1f or more, gap / within %.1f or more" % (SD_CUT, GAP_CUT, RATIO_CUT),
         [lambda r: r["robot"], f("share"), f("sd"), f("gap"), f("within"), f("ratio"), sk],
         ["robot", "share", "sd", "gap", "within", "gap / within", "skips ours / theirs"]),
        ("start", "Starting set: win rate rounds 0 to 4 against rounds 5 on", "lift", True,
         "cut-off: early rate under %.0f%% and later rate %.0f points higher or more" % (EARLY_CUT, LIFT_CUT),
         [lambda r: r["robot"], f("share"), f("early"), f("late"), f("lift"), sk],
         ["robot", "share", "won rounds 0-4 %", "won rounds 5+ %", "lift", "skips ours / theirs"]),
    ]
    for key, title, sortkey, desc, cut, cols, head in specs:
        order = sorted(rs, key=lambda r: -r[sortkey])
        hit = [r for r in order if passes(r)[key]]
        lines += ["## %s" % title, "", "%s. **%d of %d robots pass.**" % (cut, len(hit), len(rs)), ""]
        lines += [table(hit if hit else order[:10], cols, head), ""]
        if not hit:
            lines += ["(no robot passes; top 10 shown)", ""]
    return "\n".join(lines)


def main(argv):
    run, out_md, out_b, out_r = argv[1:5]
    battles = [b for b in (read_battle(p) for p in sorted(glob.glob(os.path.join(run, "battles", "*")))) if b]
    rs = per_robot(battles)
    open(out_md, "w").write(report(rs, len(battles)) + "\n")
    with open(out_b, "w") as fh:
        w = csv.writer(fh, delimiter="\t")
        keys = ["robot", "dir", "share", "skips", "their_skips", "rounds", "early_n", "early_w", "late_n", "late_w", "lost", "lost_energy"]
        w.writerow(keys)
        for b in battles:
            w.writerow([("%.3f" % b[k]) if k == "share" else b[k] for k in keys])
    with open(out_r, "w") as fh:
        w = csv.writer(fh, delimiter="\t")
        keys = ["robot", "battles", "share", "sd", "gap", "within", "ratio", "lost_pct", "lost_energy_pct", "early", "late", "lift", "skips", "their_skips"]
        w.writerow(keys + ["energy", "spread", "start"])
        for r in rs:
            p = passes(r)
            w.writerow([("%.2f" % r[k]) if isinstance(r[k], float) else r[k] for k in keys] + [int(p["energy"]), int(p["spread"]), int(p["start"])])


if __name__ == "__main__":
    main(sys.argv)
