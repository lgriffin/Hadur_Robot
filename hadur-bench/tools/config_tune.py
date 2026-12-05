#!/usr/bin/env python3
"""Per-robot config-line tuner (docs/plan-config-lines.md, stage S4).

Searches values of the config knobs (core/shieldmode/Knob.java) for each robot of a panel,
by successive halving on the bench, and prints the lines that hold. It never ships a line:
its output is a candidate file for a PC lock card.

    python3 hadur-bench/tools/config_tune.py --panel hadur-bench/panel-X.txt --work work/tune-X \
        --seed-base 330000 [--grid grid.txt] [--seeds1 4 --seeds2 8 --seeds3 12]

Run from hadur-bench/. The panel is a bench set file (`name | role | jar`).

Builds are the expensive part, so an arm is one build for the whole panel. Stage 1 builds one jar a
grid row, each holding that row's settings as a config line for every panel robot, and fights
c, aa (both A/A copies of this checkout) and every grid jar on every panel robot. Stage 2 keeps, per robot,
the best third of its rows with a lead of at least LEAD over both controls, builds three jars
holding each robot's first, second and third pick, and fights them on fresh seeds. Stage 3 takes
each robot's best pooled pick whose pooled lead clears LEAD, builds one jar of those lines and
fights it against both controls on fresh seeds. A line is a candidate when its stage 3 read has a 95%
low end above 0 against c and against aa. Each stage resumes from its work folder.

Read a result as a candidate only: pooled leads across robots are a reason to look, never to ship.
"""
import argparse, csv, json, math, os, re, shutil, subprocess, sys
from collections import defaultdict

LEAD = 2.0

DEFAULT_GRID = [
    "pow.cap=0.5", "pow.cap=1.1", "pow.cap=1.7",
    "pow.floor=1.2", "pow.gap=20", "pow.gap=45",
    "mov.dist=350", "mov.dist=450", "mov.dist=550",
    "mov.head-on=0.5",
    "gun.trip=1", "gun.free=1", "gun.undecayed=1", "gun.mix=1", "gun.static=60",
    "shd.stay=400",
    "mov.dist=450,pow.cap=1.7",
]


def sh(cmd, env=None, cwd=None):
    e = dict(os.environ)
    if env:
        e.update(env)
    r = subprocess.run(cmd, shell=True, env=e, cwd=cwd, capture_output=True, text=True)
    return r.returncode, r.stdout + r.stderr


def panel_names(path):
    out = []
    for line in open(path):
        p = [x.strip() for x in line.split("|")]
        if len(p) >= 3 and p[2].endswith(".jar") and not line.startswith("#"):
            out.append(p[0])
    return out


def build(work, tag, ablation, config_lines=None, suffix=None):
    """One jar. Returns (relative jar path, robot name)."""
    env = {}
    if config_lines is not None:
        f = os.path.join(work, "cfg-%s.txt" % tag)
        with open(f, "w") as fh:
            fh.write("".join(config_lines))
        env = {"CONFIG": os.path.abspath(f), "CONFIG_SUFFIX": suffix}
    rc, out = sh("./build-ablation.sh %s" % ablation, env=env)
    m = re.search(r'built (\S+)\s+--robot "([^"]+)"', out)
    if rc != 0 or not m:
        sys.exit("build %s failed:\n%s" % (tag, out[-800:]))
    # The build writes a jar named only by its tag, which another work folder would overwrite; keep this run's copy.
    jars = os.path.join(a_work_abs(work), "jars")
    os.makedirs(jars, exist_ok=True)
    keep = os.path.join(jars, os.path.basename(m.group(1)))
    shutil.copyfile(m.group(1), keep)
    return keep, m.group(2)


def a_work_abs(work):
    return os.path.abspath(work)


def run_bench(work, panel, arms, seeds, seed_base, label):
    af = os.path.join(work, label + ".arms")
    with open(af, "w") as fh:
        for a, (jar, robot) in arms.items():
            fh.write("%s | %s | %s\n" % (a, robot, jar))
    out = os.path.join(work, "bench-" + label)
    cmd = ("bash ./bench-top20.sh --set %s --arms %s --skip-build --skip-fetch --rounds 35 "
           "--cpu-constant 3272413 --parallel 2 --child-cpus 2 --failed-ok --force-memory "
           "--shuffle-jobs --seeds %d --seed-base %d --label %s --out %s"
           % (panel, af, seeds, seed_base - 1, "tune-" + label, out))
    rc, txt = sh(cmd)
    tsv = os.path.join(out, "arms.tsv")
    if rc != 0 or not os.path.exists(tsv):
        sys.exit("bench %s failed (exit %d); rerun to resume it:\n%s" % (label, rc, txt[-800:]))
    return tsv


def read_arms(tsv):
    """{robot: {arm: {seed: share*100}}}"""
    d = defaultdict(lambda: defaultdict(dict))
    for r in csv.DictReader(open(tsv), delimiter="\t"):
        if r.get("ok") != "true":
            continue
        try:
            v = float(r["score_share"]) * 100
        except ValueError:
            continue
        if math.isfinite(v):
            d[r["opponent"]][r["arm"]][r["seed"]] = v
    return d


# two-sided 95% Student-t critical values, df 1..30
T95 = [12.706, 4.303, 3.182, 2.776, 2.571, 2.447, 2.365, 2.306, 2.262, 2.228, 2.201, 2.179, 2.160, 2.145, 2.131,
       2.120, 2.110, 2.101, 2.093, 2.086, 2.080, 2.074, 2.069, 2.064, 2.060, 2.056, 2.052, 2.048, 2.045, 2.042]


def tcrit(n):
    """Critical value for a mean of n paired differences."""
    if n < 2:
        return float("inf")
    if n <= 31:
        return T95[n - 2]
    df = n - 1
    return 1.96 + (1.96 ** 3 + 1.96) / (4 * df)    # Cornish-Fisher, within 0.2% of the exact value from df 30


def lead(d, robot, arm, ctrl):
    """Paired lead over one control arm: (mean, se, n)."""
    a, c = d[robot].get(arm, {}), d[robot].get(ctrl, {})
    x = [a[s] - c[s] for s in a if s in c]
    if len(x) < 2:
        return 0.0, 9.9, len(x)
    m = sum(x) / len(x)
    v = sum((t - m) ** 2 for t in x) / (len(x) - 1)
    return m, math.sqrt(v / len(x)), len(x)


def robot_key(name):
    return name


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--panel", required=True)
    ap.add_argument("--work", required=True)
    ap.add_argument("--seed-base", type=int, required=True)
    ap.add_argument("--grid")
    ap.add_argument("--seeds1", type=int, default=4)
    ap.add_argument("--seeds2", type=int, default=8)
    ap.add_argument("--seeds3", type=int, default=12)
    ap.add_argument("--out", default=None)
    ap.add_argument("--lead", type=float, default=LEAD, help="points over both controls a pick must clear")
    a = ap.parse_args()
    lead_min = a.lead
    os.makedirs(a.work, exist_ok=True)
    grid = [l.strip() for l in open(a.grid) if l.strip() and not l.startswith("#")] if a.grid else DEFAULT_GRID
    names = panel_names(a.panel)
    if not names:
        sys.exit("empty panel")

    state_f = os.path.join(a.work, "state.json")
    st = json.load(open(state_f)) if os.path.exists(state_f) else {}
    save = lambda: json.dump(st, open(state_f, "w"), indent=1)
    fp = {"panel": open(a.panel).read(), "grid": grid, "lead": a.lead, "seeds": [a.seeds1, a.seeds2, a.seeds3],
          "seed_base": a.seed_base}
    if "fp" in st and st["fp"] != fp:
        sys.exit("%s was started with other inputs (panel, grid, lead, seeds or seed base); "
                 "use a new --work folder" % a.work)
    st["fp"] = fp
    save()

    # controls: two A/A copies of this checkout
    if "c" not in st:
        st["c"] = build(a.work, "c", "aa")
        st["aa"] = build(a.work, "aa", "bb")
        save()
    ctrl = {"c": st["c"], "aa": st["aa"]}

    # stage 1
    if "s1" not in st:
        # Arm jars are kept in the state file: a rebuild changes the jar bytes, and the bench then refights
        # every battle it had finished, so a run cut short by a time limit could never get further.
        arms = {k: tuple(v) for k, v in st.get("s1arms", {}).items()}
        if not arms:
            arms = dict(ctrl)
            for i, g in enumerate(grid):
                tag = "ka%02d" % i
                arms[tag] = build(a.work, tag, "cfglist", ["%s %s\n" % (g, n) for n in names], tag)
            st["s1arms"] = {k: list(v) for k, v in arms.items()}
            save()
        tsv = run_bench(a.work, a.panel, arms, a.seeds1, a.seed_base, "s1")
        st["s1"] = tsv
        save()
    d1 = read_arms(st["s1"])

    picks = {}
    for n in names:
        rows = []
        for i, g in enumerate(grid):
            arm = "ka%02d" % i
            m1, _, k1 = lead(d1, n, arm, "c")
            m2, _, k2 = lead(d1, n, arm, "aa")
            rows.append((min(m1, m2), g, min(k1, k2)))
        rows.sort(reverse=True)
        keep = max(1, math.ceil(len(grid) / 3))
        picks[n] = [(v, g, k) for v, g, k in rows[:keep] if v >= lead_min and k >= 2][:3]
    st["picks1"] = {n: p for n, p in picks.items() if p}
    save()
    if not st["picks1"]:
        print("stage 1: no robot clears +%.1f over both controls; nothing to carry on" % lead_min)
        return

    # stage 2: three jars, each holding every robot's j-th pick
    if "s2" not in st:
        arms = {k: tuple(v) for k, v in st.get("s2arms", {}).items()}
        if not arms:
            arms = dict(ctrl)
            for j in range(3):
                lines = ["%s %s\n" % (p[j][1], n) for n, p in st["picks1"].items() if len(p) > j]
                if lines:
                    arms["kr%d" % (j + 1)] = build(a.work, "kr%d" % (j + 1), "cfglist", lines, "kr%d" % (j + 1))
            st["s2arms"] = {k: list(v) for k, v in arms.items()}
            save()
        sub = os.path.join(a.work, "panel-s2.txt")
        with open(sub, "w") as fh:
            for l in open(a.panel):
                if any(l.startswith(n) for n in st["picks1"]):
                    fh.write(l)
        st["s2"] = run_bench(a.work, sub, arms, a.seeds2, a.seed_base + 1000, "s2")
        st["s2panel"] = sub
        save()
    d2 = read_arms(st["s2"])

    best = {}
    for n, p in st["picks1"].items():
        cand = []
        for j, (v1, g, k1) in enumerate(p):
            arm = "kr%d" % (j + 1)
            m1, _, n1 = lead(d2, n, arm, "c")
            m2, _, n2 = lead(d2, n, arm, "aa")
            k2 = min(n1, n2)    # paired seeds that really ran, each weighting its own mean
            if k1 + k2 == 0:
                continue
            pooled = (v1 * k1 + min(m1, m2) * k2) / (k1 + k2)
            cand.append((pooled, g))
        cand.sort(reverse=True)
        if cand and cand[0][0] >= lead_min:
            best[n] = cand[0]
    st["best2"] = {n: list(v) for n, v in best.items()}
    save()
    if not best:
        print("stage 2: no pick holds a pooled +%.1f; nothing to lock" % lead_min)
        return

    # stage 3: one jar of the winners on fresh seeds
    if "s3" not in st:
        arms = {k: tuple(v) for k, v in st.get("s3arms", {}).items()}
        if not arms:
            arms = dict(ctrl)
            arms["kw"] = build(a.work, "kw", "cfglist", ["%s %s\n" % (v[1], n) for n, v in best.items()], "kw")
            st["s3arms"] = {k: list(v) for k, v in arms.items()}
            save()
        sub = os.path.join(a.work, "panel-s3.txt")
        with open(sub, "w") as fh:
            for l in open(a.panel):
                if any(l.startswith(n) for n in best):
                    fh.write(l)
        st["s3"] = run_bench(a.work, sub, arms, a.seeds3, a.seed_base + 2000, "s3")
        save()
    d3 = read_arms(st["s3"])

    out = []
    for n, (pooled, g) in best.items():
        m1, s1, k = lead(d3, n, "kw", "c")
        m2, s2, k2 = lead(d3, n, "kw", "aa")
        low = min(m1 - tcrit(k) * s1, m2 - tcrit(k2) * s2)
        ok = k >= 6 and k2 >= 6 and low > 0
        print("%-40s %-28s lock v c %+.1f+-%.1f v aa %+.1f+-%.1f n%d %s"
              % (n, g, m1, s1, m2, s2, k, "CANDIDATE" if ok else "failed"))
        if ok:
            out.append("%s %s\n" % (g, n))
    fn = a.out or os.path.join(a.work, "config-lines.txt")
    open(fn, "w").write("".join(out))
    print("%d candidate line(s) in %s" % (len(out), fn))


if __name__ == "__main__":
    main()
