#!/usr/bin/env python3
"""Pooled gate for the surfed-learner benchmark pool (panel-surfed-pool.txt / panel-surfed-screen.txt).

    python3 tools/pool_gate.py ARMS.tsv --panel PANEL.txt --seeds N --arm x [--arm y] [--out REPORT.md]

ARMS.tsv is a multi-arm bench table with arms c (master), aa (its A/A copy) and the tweak. Per robot the
tweak's mean score share minus c's, and minus aa's, in points. The gate passes only when, over the robots
of the panel (every one must have N successful seeds on c, aa and the tweak, else exit 2):
  1. the mean over robots of (arm - c) and of (arm - aa) both have a 95% bootstrap low end above 0;
  2. the share of robots with a positive difference is at least 60% against both controls;
  3. the worst tenth (mean of the lowest tenth of robots) is not below the A/A copy's own worst tenth
     (aa - c) by more than 0.5 points: noise alone puts that tenth below zero, so it is judged against A/A.
Exit 0 on pass, 1 on a failed gate, 2 when the table is too thin to judge. Standard library only.
"""
import argparse
import collections
import csv
import random
import statistics
import sys


def read(path, seeds=1):
    """Mean share per robot and arm over seeds 1..seeds; a cell lacking any of them is left out."""
    cells = collections.defaultdict(dict)
    with open(path, newline="", encoding="utf-8") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok", "true") != "true":
                continue
            cells[(row["opponent"], row["arm"])][int(row["seed"])] = 100 * float(row["score_share"])
    means = collections.defaultdict(dict)
    for (o, a), by_seed in cells.items():
        if all(k in by_seed for k in range(1, seeds + 1)):
            means[o][a] = statistics.mean(by_seed[k] for k in range(1, seeds + 1))
    return dict(means)


def panel_robots(path):
    out = []
    with open(path, encoding="utf-8") as f:
        for line in f:
            if line.startswith("#") or "|" not in line:
                continue
            out.append(line.split("|")[0].strip())
    return out


def boot_low(vals, n=2000, seed=7):
    rng = random.Random(seed)
    k = len(vals)
    means = sorted(statistics.mean(rng.choices(vals, k=k)) for _ in range(n))
    return means[int(0.025 * n)]


def worst_tenth(vals):
    s = sorted(vals)
    m = max(1, len(s) // 10)
    return statistics.mean(s[:m])


def gate(means, arm, min_robots=20):
    robots = [o for o, d in means.items() if all(a in d for a in ("c", "aa", arm))]
    if len(robots) < min_robots:
        return None, "only %d robots have c, aa and %s (need %d)" % (len(robots), arm, min_robots)
    dc = [means[o][arm] - means[o]["c"] for o in robots]
    da = [means[o][arm] - means[o]["aa"] for o in robots]
    aa = [means[o]["aa"] - means[o]["c"] for o in robots]
    r = {
        "n": len(robots),
        "mean_c": statistics.mean(dc), "low_c": boot_low(dc),
        "mean_aa": statistics.mean(da), "low_aa": boot_low(da),
        "pos_c": sum(1 for x in dc if x > 0) / len(dc), "pos_aa": sum(1 for x in da if x > 0) / len(da),
        "w_c": worst_tenth(dc), "w_aa": worst_tenth(da), "w_ctl": worst_tenth(aa),
        "aa_mean": statistics.mean(aa),
    }
    r["pass_mean"] = r["low_c"] > 0 and r["low_aa"] > 0
    r["pass_pos"] = r["pos_c"] >= 0.6 and r["pos_aa"] >= 0.6
    r["pass_worst"] = r["w_c"] >= r["w_ctl"] - 0.5
    r["pass"] = r["pass_mean"] and r["pass_pos"] and r["pass_worst"]
    return r, ""


def report(arm, r):
    f = lambda b: "pass" if b else "FAIL"
    return "\n".join([
        "## %s over %d robots" % (arm, r["n"]),
        "",
        "| Check | Value | Result |",
        "|---|---|---|",
        "| mean v c (95%% low end) | %+.2f (%+.2f) | %s |" % (r["mean_c"], r["low_c"], f(r["low_c"] > 0)),
        "| mean v aa (95%% low end) | %+.2f (%+.2f) | %s |" % (r["mean_aa"], r["low_aa"], f(r["low_aa"] > 0)),
        "| robots positive v c / v aa | %.0f%% / %.0f%% | %s |" % (100 * r["pos_c"], 100 * r["pos_aa"], f(r["pass_pos"])),
        "| worst tenth v c / v aa (A/A's own, aa - c) | %+.2f / %+.2f (%+.2f) | %s |" % (r["w_c"], r["w_aa"], r["w_ctl"], f(r["pass_worst"])),
        "| A/A mean (aa - c) | %+.2f | |" % r["aa_mean"],
        "| **gate** | | **%s** |" % f(r["pass"]),
        "",
    ])


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("arms")
    ap.add_argument("--arm", action="append", required=True)
    ap.add_argument("--out")
    ap.add_argument("--panel", required=True, help="the panel file the run used (panel-surfed-screen.txt or panel-surfed-pool.txt)")
    ap.add_argument("--seeds", type=int, required=True, help="seeds 1..N every robot must have, successful, on every arm")
    a = ap.parse_args(argv)
    expected = panel_robots(a.panel)
    means = read(a.arms, a.seeds)
    short = [o for o in expected if not all(x in means.get(o, {}) for x in ("c", "aa", *a.arm))]
    if short:
        text = ("# Surfed pool gate\n\nToo thin to judge: %d of %d panel robots lack seeds 1-%d on c, aa and %s, e.g. %s.\n"
                % (len(short), len(expected), a.seeds, "/".join(a.arm), short[0]))
        print(text)
        if a.out:
            with open(a.out, "w", encoding="utf-8") as f:
                f.write(text)
        return 2
    means = {o: means[o] for o in expected}
    text, rc = "# Surfed pool gate\n\n", 0
    for arm in a.arm:
        r, why = gate(means, arm)
        if r is None:
            text += "## %s\n\nToo thin to judge: %s.\n\n" % (arm, why)
            rc = max(rc, 2)
        else:
            text += report(arm, r)
            if not r["pass"]:
                rc = max(rc, 1)
    print(text)
    if a.out:
        with open(a.out, "w", encoding="utf-8") as f:
            f.write(text)
    return rc


if __name__ == "__main__":
    sys.exit(main())
