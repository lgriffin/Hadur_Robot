#!/usr/bin/env python3
"""The pc-ghost gate (BENCH-391): every arm of a run has at least 90% of its planned seeds finished ok against every named opponent,
and every candidate shares at least 90% of the planned seeds with each baseline, so a paired report reads the pairs the card planned.

    python3 tools/ghost_gate.py RUN_DIR SEEDS ARM[,ARM...] OPPONENT[,OPPONENT...]

The first arm is the baseline (c); a missing arm or opponent counts as zero seeds. Exits non-zero, naming the shortfalls. Standard library only.
"""
import collections
import csv
import sys


def main(argv):
    run, seeds, arms, opponents = argv[1], int(argv[2]), argv[3].split(","), argv[4].split(",")
    ok = collections.defaultdict(set)
    with open(run + "/arms.tsv", newline="", encoding="utf8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") == "true":
                for o in opponents:
                    if o in r["opponent"]:
                        ok[(r["arm"], o)].add(r["seed"])
    need = 0.9 * seeds
    bad = []
    for o in opponents:
        for a in arms:
            if len(ok[(a, o)]) < need:
                bad.append("%s %s finished %d of %d" % (o, a, len(ok[(a, o)]), seeds))
        for a in arms:
            for b in arms:
                if a < b and len(ok[(a, o)] & ok[(b, o)]) < need:
                    bad.append("%s %s and %s share %d of %d seeds" % (o, a, b, len(ok[(a, o)] & ok[(b, o)]), seeds))
    print("ghost gate %s: %s" % (run, "short: " + "; ".join(bad) if bad else "every arm and pair has its seeds"))
    return 1 if bad else 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
