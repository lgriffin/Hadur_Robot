#!/usr/bin/env python3
"""MOVE-93 0c: is the plan surf's danger estimate mispriced?

  python3 tools/plan_price.py WORK CTRL_ARM PLAN_ARM OUT.md

WORK is a bench out dir run with mov.plan-trace=1 on both arms: CTRL_ARM drives the three-option surf, which prints an
SRF record per tick (the three options' dangers and its pick), PLAN_ARM the plan surf, whose PLN record ends in the chosen
plan's price and the cheapest steady plan's price. For each flight (one enemy bullet's wave) the price is that of the
last decision before it arrived (CTRL: the picked option's danger; PLAN: the chosen plan's). The flight is joined to
tools/bullet_rows.py (hit or not, distance at fire, our wall distance), then:
  1. calibration: flights binned by price (the pooled deciles), the realised hit rate and the hit rate over the mean price,
     per arm;
  2. the same by distance band and by wall-distance band;
  3. on the plan arm, flights where a plan with reversals was priced under the best steady plan (by 2% or more) against
     flights where the steady plan stood: how often they were hit, and what each was priced at.
Failed battles (arms.tsv) are left out.
"""
import argparse
import collections
import csv
import glob
import os
import subprocess
import sys
import tempfile


def key_name(o):
    return o.replace(" ", "_")


def load_ok(work):
    path = os.path.join(work, "arms.tsv")
    if not os.path.exists(path):
        print("plan_price: warning, %s is missing, failed battles are not left out" % path, file=sys.stderr)
        return None
    ok = set()
    with open(path) as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["ok"].lower() in ("1", "true"):
                ok.add((key_name(r["opponent"]), r["seed"], r["arm"]))
    return ok


def bullets(work):
    here = os.path.dirname(os.path.abspath(__file__))
    with tempfile.TemporaryDirectory() as tmp:
        out = os.path.join(tmp, "b.tsv")
        subprocess.run([sys.executable, os.path.join(here, "bullet_rows.py"), work, out], check=True,
                       stdout=subprocess.DEVNULL)
        rows = {}
        with open(out) as bf:
            hdr = bf.readline().rstrip("\n").split("\t")
            ix = {h: i for i, h in enumerate(hdr)}
            for line in bf:
                f = line.rstrip("\n").split("\t")
                rows[(f[ix["arm"]], f[ix["opp"]], f[ix["seed"]], int(f[ix["round"]]), int(f[ix["t0"]]))] = {
                    "hit": f[ix["why"]] == "hit", "dist": float(f[ix["dist"]]), "wall": float(f[ix["wall"]]),
                    "pow": float(f[ix["pow"]])}
        return rows


def prices(log, arm_is_plan):
    """(round, wave) -> (price, steady or None) from the last record before the wave passes."""
    last = {}
    with open(log, errors="replace") as f:
        for line in f:
            p = line.rstrip("\n").split(",")
            try:
                if arm_is_plan and len(p) >= 14 and p[2] == "PLN":
                    last[(int(p[0]), int(p[4]))] = (int(p[3]), float(p[12]), float(p[13]))
                elif not arm_is_plan and len(p) >= 9 and p[2] == "SRF":
                    d = {"COUNTER_CLOCKWISE": float(p[5]), "STOP": float(p[6]), "CLOCKWISE": float(p[7])}
                    last[(int(p[0]), int(p[4]))] = (int(p[3]), d.get(p[8], min(d.values())), None)
            except ValueError:
                pass
    return {k: (v[1], v[2]) for k, v in last.items()}


def bands(v, edges):
    for i, e in enumerate(edges):
        if v < e:
            return i
    return len(edges)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work")
    ap.add_argument("ctrl")
    ap.add_argument("plan")
    ap.add_argument("out")
    a = ap.parse_args()
    ok = load_ok(a.work)
    bl = bullets(a.work)
    flights = []  # (arm, price, steady, hit, dist, wall, pow)
    for arm, is_plan in ((a.ctrl, False), (a.plan, True)):
        for d in sorted(glob.glob(os.path.join(a.work, "battles", "*-%s" % arm))):
            name, seed, _ = os.path.basename(d).rsplit("-", 2)
            if ok is not None and (name, seed, arm) not in ok:
                continue
            log = os.path.join(d, "hadur.log")
            if not os.path.exists(log):
                continue
            for (rnd, wave), (price, steady) in prices(log, is_plan).items():
                b = next((bl[(arm, name, seed, rnd, wave + k)] for k in (0, -1, 1)
                          if (arm, name, seed, rnd, wave + k) in bl), None)
                if b:
                    flights.append((arm, price, steady, b["hit"], b["dist"], b["wall"], b["pow"]))
    if not flights:
        sys.exit("plan_price: no flight carried a price: check mov.plan-trace=1 on both arms and the truth logs")
    for arm in (a.ctrl, a.plan):
        if not any(f[0] == arm for f in flights):
            sys.exit("plan_price: arm %s carried no priced flight: check mov.plan-trace=1 and that it finished" % arm)
    allp = sorted(f[1] for f in flights)
    cuts = [allp[int(len(allp) * q / 10)] for q in range(1, 10)]
    out = ["# Plan price calibration (%s v %s)\n" % (a.ctrl, a.plan),
           "Flights: " + ", ".join("%s %d" % (arm, sum(1 for f in flights if f[0] == arm)) for arm in (a.ctrl, a.plan)) + "\n"]

    def table(title, keyf, labels):
        out.append("\n## %s\n\n| bin | arm | flights | mean price | hit rate | hit rate / price |\n|---|---|---:|---:|---:|---:|" % title)
        for i, lab in enumerate(labels):
            for arm in (a.ctrl, a.plan):
                fs = [f for f in flights if f[0] == arm and keyf(f) == i]
                if len(fs) < 30:
                    continue
                mp = sum(f[1] for f in fs) / len(fs)
                hr = sum(1 for f in fs if f[3]) / len(fs)
                out.append("| %s | %s | %d | %.4f | %.4f | %.2f |" % (lab, arm, len(fs), mp, hr, hr / mp if mp > 0 else float("nan")))

    table("By price decile (pooled cuts)", lambda f: bands(f[1], cuts), ["d%d" % (i + 1) for i in range(10)])
    table("By price (fixed bands, the same for every arm)", lambda f: bands(f[1], [0.03, 0.05, 0.1]), ["<0.03", "0.03-0.05", "0.05-0.1", ">=0.1"])
    table("By distance at fire", lambda f: bands(f[4], [300, 500]), ["<300 px", "300-500 px", ">500 px"])
    table("By our wall distance at fire", lambda f: bands(f[5], [100, 200]), ["<100 px", "100-200 px", ">200 px"])
    out.append("\n## Plan arm: reversal plans priced under the best steady plan against flights where the steady plan stood\n")
    out.append("| class | flights | mean price | mean steady price | hit rate | hit rate / price |\n|---|---:|---:|---:|---:|---:|")
    pf = [f for f in flights if f[0] == a.plan and f[2] is not None]
    for lab, fs in (("reversal plan cheaper by 2%+", [f for f in pf if f[1] < f[2] * 0.98]),
                    ("steady plan stood", [f for f in pf if f[1] >= f[2] * 0.98])):
        if fs:
            mp = sum(f[1] for f in fs) / len(fs)
            ms = sum(f[2] for f in fs) / len(fs)
            hr = sum(1 for f in fs if f[3]) / len(fs)
            out.append("| %s | %d | %.4f | %.4f | %.4f | %.2f |" % (lab, len(fs), mp, ms, hr, hr / mp if mp > 0 else float("nan")))
    for lab, band in (("distance <300", lambda f: f[4] < 300), ("distance 300-500", lambda f: 300 <= f[4] < 500),
                      ("distance >500", lambda f: f[4] >= 500), ("wall <100", lambda f: f[5] < 100),
                      ("wall >200", lambda f: f[5] >= 200)):
        fs = [f for f in pf if band(f) and f[1] < f[2] * 0.98]
        ss = [f for f in pf if band(f) and f[1] >= f[2] * 0.98]
        if len(fs) >= 30 and len(ss) >= 30:
            out.append("| %s: reversal / steady hit rate | %d / %d | | | %.4f / %.4f | |" % (
                lab, len(fs), len(ss), sum(1 for f in fs if f[3]) / len(fs), sum(1 for f in ss if f[3]) / len(ss)))
    open(a.out, "w").write("\n".join(out) + "\n")
    print("flights", len(flights))


if __name__ == "__main__":
    main()
