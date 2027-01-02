#!/usr/bin/env python3
"""BENCH-683: the start rule and the day's panel of pc-third-leg-wide.

Usage: third_leg_wide.py PANEL --prior ARMS_TSV --out-panel FILE --out-lines FILE [--root ROOT] [--min 60].

1. Start rule. ARMS_TSV is the finished scan of pc-third-leg on this machine (arms c, aa, tl). Per robot the mean paired share
   gap of tl over c and over aa; over the robots its mean and 95% interval. Both high ends below zero means the searched third
   leg is clearly worse, and the tool exits 1 so the card stops before its first battle. No file, or under 10 robots in it, is no
   evidence either way and the card plays.
2. Panel. A robot is dropped when the line it has on master today no longer plays the path mover (`mov.engine=2`), or plays the
   wall glide, the standing drive or stop-and-go instead: the third leg would do nothing there. Under --min robots left the
   tool exits 1. The rest get their whole line plus `mov.third=1` (third_leg_lines.py).
Standard library only.
"""
import argparse
import csv
import sys
from collections import defaultdict
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402
import own_tables_cfg  # noqa: E402
from third_leg_lines import lines  # noqa: E402
from third_leg_read import interval  # noqa: E402


def gaps(path, arm, base):
    cell = defaultdict(dict)
    with open(path, newline="") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") == "true":
                cell[r["opponent"]][(r["arm"], r["seed"])] = 100.0 * float(r["score_share"])
    out = []
    for d in cell.values():
        v = [d[(arm, s)] - d[(base, s)] for (x, s) in d if x == arm and (base, s) in d]
        if v:
            out.append(sum(v) / len(v))
    return out


def clearly_worse(path):
    """(verdict, text) of the start rule."""
    if not Path(path).is_file():
        return False, "no pc-third-leg scan on this machine: the card plays"
    highs, text = [], []
    for base in ("c", "aa"):
        v = gaps(path, "tl", base)
        if len(v) < 10:
            return False, "pc-third-leg has %d robots against %s: no evidence, the card plays" % (len(v), base)
        m, lo, hi = interval(v)
        highs.append(hi)
        text.append("tl less %s over %d robots %+.2f (%+.2f..%+.2f)" % (base, len(v), m, lo, hi))
    worse = max(highs) < 0
    return worse, "; ".join(text) + (": clearly worse, the card stops" if worse else ": not clearly worse, the card plays")


def plays_third_leg(d):
    return d.get("mov.engine") == "2" and d.get("mov.glide", "0") != "1" and d.get("mov.ghost", "0") == "0" and d.get("mov.stop-go", "0") == "0"


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("panel")
    ap.add_argument("--prior", required=True)
    ap.add_argument("--out-panel", required=True)
    ap.add_argument("--out-lines", required=True)
    ap.add_argument("--root", default=str(Path(__file__).resolve().parent.parent.parent))
    ap.add_argument("--min", type=int, default=60)
    a = ap.parse_args()
    worse, text = clearly_worse(a.prior)
    print(text)
    if worse:
        return 1
    root = Path(a.root)
    _, resolved = own_tables_cfg.table((root / aps_split.TABLE).read_text(), (root / aps_split.GROUPS).read_text())
    rows = [l.rstrip("\n") for l in open(a.panel) if l.strip() and not l.startswith("#")]
    keep = [l for l in rows if plays_third_leg(resolved.get(aps_split.bare(l.split(" | ")[0]), {}))]
    for l in rows:
        if l not in keep:
            print("dropped, no longer on the path mover: " + l.split(" | ")[0])
    print("%d of %d robots play" % (len(keep), len(rows)))
    if len(keep) < a.min:
        print("under %d robots left: the card stops" % a.min)
        return 1
    Path(a.out_panel).write_text("\n".join(keep) + "\n")
    Path(a.out_lines).write_text("\n".join(lines([l.split(" | ")[0].strip() for l in keep], root)) + "\n")
    return 0


if __name__ == "__main__":
    sys.exit(main())
