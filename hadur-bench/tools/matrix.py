#!/usr/bin/env python3
"""Feature matrix for the bench: cells of switches crossed on one panel, read as main effects and pairs.

    python3 tools/matrix.py gen  --factors plans/matrix/factors.json --set PANEL.txt --out plans/matrix/NAME
    python3 tools/matrix.py read RUN/arms.tsv --factors plans/matrix/factors.json [--lines plans/matrix/NAME] [--control c] [--copy aa]

gen writes OUT.arms (control c, A/A copy aa, one arm a cell (ids m*)), one config file a cell that has line factors
(a line per panel robot, matched on name only) and OUT.build.sh, which builds every cell jar with
build-ablation.sh (run it from hadur-bench after `mvn -DskipTests package`). read prints, per cell, the mean
paired difference in score share against the control and the copy with a 90% low end, then each factor's main
effect (mean of the cells that carry it less the mean of the cells that carry neither) and each pair's
combined-factor contrast (cells that carry both less cells that carry neither). The design is a seven-cell
fraction, so every contrast is aliased with the others and a pair contrast cannot show synergy: it is a
summary of where the pair's cells sit. A lead is read from the cell itself and confirmed by running that cell
alone; a true interaction needs the cells that separate it (add them to factors.json).
With --max-skips N (default 40) read also refuses when an arm's mean skipped turns a battle in the run's own rows is above N (--allow-skips overrides): a read taken that loaded has not carried to the PC (BENCH-611).
With --lines PREFIX (the gen --out of the cells) read first checks every opponent of the run against each line
cell's config file PREFIX-CELL.cfg and refuses to print when a robot has no line there: a cell built for one
panel and run on another otherwise plays the line on the robots it lists and the bare switches elsewhere, and the
reading is then not the cell's (BENCH-598).
Standard library only.
"""
import argparse
import collections
import csv
import itertools
import json
import math
import os
import statistics as st


def panel_names(path):
    names = []
    for line in open(path, encoding="utf8"):
        if line.startswith("#") or "|" not in line:
            continue
        names.append(line.split("|")[0].strip().rsplit(" ", 1)[0])
    return names


def suffix(cell):
    return cell


def gen(args):
    spec = json.load(open(args.factors, encoding="utf8"))
    ver = spec["version"]
    names = panel_names(args.set)
    out = args.out
    os.makedirs(os.path.dirname(out) or ".", exist_ok=True)
    arms = ["# matrix arms: c master, aa its A/A copy, one arm a cell (ids m*) (factors.json)",
            f"c | hadur117.Hadur {ver} | bisect/hadur117.Hadur_{ver}.jar",
            f"aa | hadur117.Hadur {ver}aa | bisect/hadur117.Hadur_{ver}aa.jar"]
    build = ["#!/usr/bin/env bash", "set -e", "mkdir -p bisect",
             f"cp ../hadur-robot/target/hadur117.Hadur_{ver}.jar bisect/", "bash ./build-ablation.sh aa"]
    for cell, fs in spec["cells"].items():
        lines = [spec["factors"][f]["line"] for f in fs if "line" in spec["factors"][f]]
        abl = [spec["factors"][f]["ablation"] for f in fs if "ablation" in spec["factors"][f]]
        ablations = abl + (["cfglist"] if lines else [])
        suf = (("".join(spec_suffix(a) for a in abl)) if abl else "") + (suffix(cell) if lines else "")
        if lines:
            cfg = f"{out}-{cell}.cfg"
            with open(cfg, "w", encoding="utf8") as f:
                f.write("".join(f"{','.join(lines)} {n}\n" for n in names))
            build.append(f"CONFIG={cfg} CONFIG_SUFFIX={suffix(cell)} bash ./build-ablation.sh {','.join(ablations)}")
        else:
            build.append(f"bash ./build-ablation.sh {','.join(ablations)}")
        arms.append(f"{cell} | hadur117.Hadur {ver}{suf} | bisect/hadur117.Hadur_{ver}{suf}.jar")
    open(out + ".arms", "w", encoding="utf8").write("\n".join(arms) + "\n")
    open(out + ".build.sh", "w", encoding="utf8").write("\n".join(build) + "\n")


# the version suffix each ablation arm appends (build-ablation.sh header); extend when a factor uses another
ABLATION_SUFFIX = {"raceauto": "rg", "grecallaim": "ra"}


def spec_suffix(a):
    return ABLATION_SUFFIX[a]


def load(path):
    d = collections.defaultdict(lambda: collections.defaultdict(dict))
    with open(path, newline="", encoding="utf8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["ok"] == "true":
                d[(r["opponent"], r["seed"])][r["arm"]] = 100 * float(r["score_share"])
    return d


def low90(xs):
    if not xs:
        return float("nan"), float("nan")
    m = st.mean(xs)
    if len(xs) < 2:
        return m, float("nan")
    return m, m - 1.645 * st.stdev(xs) / math.sqrt(len(xs))


def diffs(d, arm, base):
    return [v[arm] - v[base] for v in d.values() if arm in v and base in v]


def uncovered(spec, prefix, opponents):
    """Per line cell, the opponents (bare names) with no line in its config file PREFIX-CELL.cfg."""
    bare = sorted({o.rsplit(" ", 1)[0] for o in opponents})
    out = {}
    for cell, fs in spec["cells"].items():
        if not any("line" in spec["factors"][f] for f in fs):
            continue
        have = {l.split()[-1] for l in open(f"{prefix}-{cell}.cfg", encoding="utf8") if l.strip()}
        miss = [b for b in bare if b not in have]
        if miss:
            out[cell] = miss
    return out


def skip_means(path):
    """Mean skipped turns a battle per arm, from the run's own battle rows (the measured skips, not the pin)."""
    n, tot = collections.Counter(), collections.Counter()
    with open(path, newline="", encoding="utf8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r.get("ok") == "true" and r.get("skippedTurns", "") != "":
                n[r["arm"]] += 1
                tot[r["arm"]] += float(r["skippedTurns"])
    return {a: tot[a] / n[a] for a in n}


def read(args):
    spec = json.load(open(args.factors, encoding="utf8"))
    d = load(args.run)
    heavy = {a: m for a, m in skip_means(args.run).items() if m > args.max_skips}
    if heavy and not args.allow_skips:
        raise SystemExit("matrix read refused: skipped turns a battle over the ceiling of %g (arm: mean) %s; a read taken this loaded "
                         "has not carried to the PC (ledger C9). Rerun at the live turn time, one battle at a time, or pass --allow-skips"
                         % (args.max_skips, ", ".join(f"{a}: {m:.1f}" for a, m in sorted(heavy.items()))))
    if args.lines:
        with open(args.run, newline="", encoding="utf-8") as fh:
            opps = {row["opponent"] for row in csv.DictReader(fh, delimiter="\t")}
        bad = uncovered(spec, args.lines, opps)
        if bad:
            raise SystemExit("matrix read refused: robots with no line in a line cell's config file: "
                             + "; ".join(f"{c}: {', '.join(m)}" for c, m in bad.items()))
    print("cell\tfactors\tpairs\tv_control\tlow90\tv_copy\tlow90")
    mean_c = {}
    for cell, fs in spec["cells"].items():
        a, b = diffs(d, cell, args.control), diffs(d, cell, args.copy)
        ma, la = low90(a)
        mb, lb = low90(b)
        mean_c[cell] = ma
        print(f"{cell}\t{'+'.join(fs)}\t{len(a)}\t{ma:+.2f}\t{la:+.2f}\t{mb:+.2f}\t{lb:+.2f}")
    aa = diffs(d, args.copy, args.control)
    print(f"copy v control\t\t{len(aa)}\t{st.mean(aa):+.2f}" if aa else "copy v control: no pairs")
    cells = spec["cells"]
    cells_all = dict(cells, **{"0": []})
    mean_c["0"] = 0.0
    facs = list(spec["factors"])

    def effect(sel):
        on = [mean_c[c] for c, fs in cells_all.items() if all(f in fs for f in sel) and c in mean_c]
        off = [mean_c[c] for c, fs in cells_all.items() if not any(f in fs for f in sel) and c in mean_c]
        return (st.mean(on) - st.mean(off)) if on and off else float("nan")

    print("\neffect\taliased contrast, points of share (not an interaction test)")
    for f in facs:
        print(f"{f}\t{effect([f]):+.2f}")
    for a, b in itertools.combinations(facs, 2):
        print(f"{a}x{b}\t{effect([a, b]):+.2f}")


if __name__ == "__main__":
    p = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    sub = p.add_subparsers(dest="cmd", required=True)
    g = sub.add_parser("gen")
    g.add_argument("--factors", required=True)
    g.add_argument("--set", required=True)
    g.add_argument("--out", required=True)
    r = sub.add_parser("read")
    r.add_argument("run")
    r.add_argument("--factors", required=True)
    r.add_argument("--control", default="c")
    r.add_argument("--copy", default="aa")
    r.add_argument("--max-skips", type=float, default=40.0, help="refuse when an arm's mean skipped turns a battle is above this (PC about 10 to 17, pinned cloud 9 to 27, unpinned about 50)")
    r.add_argument("--allow-skips", action="store_true", help="print anyway, for a run known to be loaded")
    r.add_argument("--lines", help="gen --out prefix: refuse to read when a robot of the run has no line in a line cell")
    a = p.parse_args()
    gen(a) if a.cmd == "gen" else read(a)
