"""Flag robots on which a hybrid arm skips far more turns than the master arm.

A hybrid arm that loses turns (CPU, a leak) reads low for a reason that is not the thing the card
measures. Such a robot is listed in the report and left out of the pooled numbers and the portfolio;
the card keeps going. Rule: mean skipped turns of any hybrid arm above FACTOR x the c arm's mean plus ADD.
"""
import csv
from collections import defaultdict

FACTOR = 2.0
ADD = 40.0


def flagged(path, hybrid_arms, factor=FACTOR, add=ADD):
    """{opponent: (c mean skips, {arm: mean skips})} for opponents that break the rule."""
    acc = defaultdict(lambda: defaultdict(list))
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") != "true" or not r.get("skippedTurns"):
                continue
            acc[r["opponent"]][r["arm"]].append(float(r["skippedTurns"]))
    out = {}
    for o, arms in acc.items():
        if "c" not in arms:
            continue
        c = sum(arms["c"]) / len(arms["c"])
        bad = {a: sum(arms[a]) / len(arms[a]) for a in hybrid_arms if a in arms and sum(arms[a]) / len(arms[a]) > factor * c + add}
        if bad:
            out[o] = (c, bad)
    return out


def section(flags):
    if not flags:
        return ""
    lines = ["", "## Robots left out: a hybrid arm skipped far more turns than c", "",
             "Rule: hybrid skips above %.0fx c plus %.0f a battle. Not read; their numbers measure lost turns, not the arm." % (FACTOR, ADD), "",
             "| robot | c skips | hybrid arm skips |", "|---|---:|---|"]
    for o, (c, bad) in sorted(flags.items()):
        lines.append("| %s | %.0f | %s |" % (o, c, ", ".join("%s %.0f" % kv for kv in sorted(bad.items()))))
    return "\n".join(lines) + "\n"


def write_filtered(src, dst, flags):
    """Copy the arms table without the flagged opponents, so later steps (multiarm) pool the same robots."""
    with open(src, newline="") as f, open(dst, "w", newline="") as g:
        r = csv.DictReader(f, delimiter="\t")
        w = csv.DictWriter(g, fieldnames=r.fieldnames, delimiter="\t")
        w.writeheader()
        for row in r:
            if row["opponent"] not in flags:
                w.writerow(row)
