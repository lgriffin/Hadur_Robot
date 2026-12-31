#!/usr/bin/env python3
"""BENCH-667: the APS check's read beyond multiarm.py: expected APS and PWIN for every arm, the robots under 50,
and the difference split between the robots whose settings changed since a release and everyone else.

    python3 tools/aps_split.py ARMS.tsv --ref v3.27.3 --prior -0.86 --out REPORT.md [--commit FILE]

The changed set is read from the source, not typed in: a robot is in it when its resolved settings at HEAD
(its own lines in ShieldTableData.configs(), or else the line of the first switched-on group in ShieldGroupData
that names it) differ from those at REF. Robots match by bare name (the text before the first space), the rule
ShieldList and ShieldGroupData use, so a line matches every version of its robot.

Expected APS is the mean over robots of each robot's mean score share (each robot weighs the same, as on
LiteRumble). PWIN is the share of robots whose mean score share is above 50 (exactly 50 counts half).
Differences are against c (the live release) with 95% intervals over robots. Standard library only.
"""
import argparse
import collections
import csv
import math
import re
import statistics
import subprocess
from pathlib import Path

TABLE = "hadur-robot/src/main/java/hadur117/ShieldTableData.java"
GROUPS = "hadur-robot/src/main/java/hadur117/ShieldGroupData.java"
LITERAL = re.compile(r'"((?:[^"\\]|\\.)*)"')


def bare(name):
    return name.split(" ", 1)[0]


def method_literals(src, signature):
    """The string literals of one method's body, comment lines left out, in order."""
    i = src.find(signature)
    if i < 0:
        return []
    body = src[src.index("{", i) + 1:]
    depth, end = 1, 0
    for k, ch in enumerate(body):
        depth += ch == "{"
        depth -= ch == "}"
        if depth == 0:
            end = k
            break
    out = []
    for line in body[:end].splitlines():
        s = line.strip()
        if s.startswith("//") or s.startswith("*") or s.startswith("/*"):
            continue
        m = LITERAL.search(s)
        if m:
            out.append(m.group(1))
    return out


def resolved(table_src, groups_src):
    """{bare name: settings text} as the robot resolves them: own lines joined in order, else its group's line."""
    own = collections.defaultdict(list)
    for lit in method_literals(table_src, "static String[] configs()"):
        parts = lit.split(" ", 1)
        if len(parts) == 2:
            own[bare(parts[1])].append(parts[0])
    out = {b: ",".join(v) for b, v in own.items()}
    if groups_src:
        for m in re.finditer(r'new Group\("([^"]+)",\s*"([^"]*)",\s*(true|false),\s*(\w+)\(\)\)', groups_src):
            _, settings, on, method = m.groups()
            if on != "true":
                continue
            for member in method_literals(groups_src, f"private static String[] {method}()"):
                b = bare(member)
                if b not in out:
                    out[b] = settings
    return out


def git_show(ref, path, root):
    r = subprocess.run(["git", "show", f"{ref}:{path}"], cwd=root, capture_output=True, text=True)
    return r.stdout if r.returncode == 0 else ""


def changed_set(ref, root):
    """{bare name: 'line' or 'lost'}: robots whose resolved settings differ between REF and HEAD; 'line' when the
    robot has an own or group line at HEAD, 'lost' when it had one at REF and has none now."""
    root = Path(root)
    now = resolved((root / TABLE).read_text(), (root / GROUPS).read_text() if (root / GROUPS).exists() else "")
    then = resolved(git_show(ref, TABLE, root), git_show(ref, GROUPS, root))
    return {b: ("line" if b in now else "lost") for b in set(now) | set(then) if now.get(b) != then.get(b)}


def read_shares(path):
    shares = collections.defaultdict(list)
    with open(path, newline="", encoding="utf-8") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok", "true") != "true":
                continue
            shares[(row["opponent"], row["arm"])].append(100 * float(row["score_share"]))
    return shares


def mean_ci(xs):
    if not xs:
        return float("nan"), float("nan")
    if len(xs) < 2:
        return xs[0], float("nan")
    return statistics.mean(xs), 1.96 * statistics.stdev(xs) / math.sqrt(len(xs))


def fmt(m, h):
    if math.isnan(m):
        return "-"
    return f"{m:+.3f} ± {h:.3f}" if not math.isnan(h) else f"{m:+.3f}"


def report(shares, arms, changed, prior, field):
    opponents = sorted({o for o, _ in shares})
    level = {a: {o: statistics.mean(shares[(o, a)]) for o in opponents if shares.get((o, a))} for a in arms}
    both = [o for o in opponents if all(o in level[a] for a in arms)]
    n_field = field or len(both)
    kind = {o: changed.get(bare(o), "rest") for o in both}
    count = collections.Counter(kind.values())
    lines = [f"Robots read in every arm: {len(both)} (field {n_field}). Changed since the release: "
             f"{count['line']} on an own or group line now, {count['lost']} that lost their line and have none; "
             f"{count['rest']} unchanged.", ""]
    lines += ["## Expected APS and PWIN", "",
              "| Arm | APS (mean share) | PWIN | Robots under 50 |", "|---|---:|---:|---:|"]
    for a in arms:
        v = [level[a][o] for o in both]
        pwin = 100 * sum(1.0 if x > 50 else 0.5 if x == 50 else 0.0 for x in v) / len(v)
        lines.append(f"| {a} | {statistics.mean(v):.2f} | {pwin:.2f} | {sum(x < 50 for x in v)} |")
    lines += ["", "## Differences against c, in points a robot (the All robots column is the change in APS)", "",
              "| Arm | All robots | Changed, own or group line now | Changed, line lost | Everyone else |",
              "|---|---:|---:|---:|---:|"]
    for a in arms:
        if a == "c":
            continue
        d_all = [level[a][o] - level["c"][o] for o in both]
        cells = []
        for k in ("line", "lost", "rest"):
            d = [level[a][o] - level["c"][o] for o in both if kind[o] == k]
            cells.append(f"{fmt(*mean_ci(d))} ({len(d)})")
        lines.append(f"| {a} - c | {fmt(*mean_ci(d_all))} ({len(d_all)}) | " + " | ".join(cells) + " |")
    if "m" in arms and "aa" in arms:
        d = [level["m"][o] - level["aa"][o] for o in both]
        lines.append(f"| m - aa | {fmt(*mean_ci(d))} ({len(d)}) | | | |")
    lines += ["", "Each column is points a robot averaged over that column's robots. Its share of the APS change is "
                  "that mean times its robots over all robots."]
    if prior is not None and "m" in arms:
        m, h = mean_ci([level["m"][o] - level["c"][o] for o in both])
        lines += ["", f"Against check 8: m - c now {fmt(m, h)}; check 8 read {prior:+.2f} (master with the reference "
                      f"package removed, against v3.27.3 built twice from its tag and pooled). Change: {m - prior:+.3f}."]
    lines += ["", "## Robots under 50 in any arm (mean share)", "",
              "| Robot | " + " | ".join(arms) + " | Changed |", "|---|" + "---:|" * len(arms) + "---|"]
    low = [o for o in both if any(level[a][o] < 50 for a in arms)]
    for o in sorted(low, key=lambda o: level[arms[-1]][o]):
        lines.append(f"| {o} | " + " | ".join(f"{level[a][o]:.1f}" for a in arms) + f" | {kind[o] if kind[o] != 'rest' else ''} |")
    if not low:
        lines.append("| none | " + " | ".join("" for _ in arms) + " | |")
    return lines


def borrowed_report(main, own, field, arm="o"):
    """BENCH-667: what the borrowed tables are worth: m - the own-tables arm, in APS over the whole field.

    The own-tables arm plays only the robots that use a borrowed table (every other robot is master itself, so it
    adds zero). m's battles on those robots are pooled from the main step and the own step. The error takes each
    arm's within-robot spread pooled over the robots, so a robot with two battles an arm still counts fairly."""
    robots = sorted({o for o, a in own if a == arm})
    per, var_m, var_o, diffs = [], [], [], []
    for r in robots:
        m = main.get((r, "m"), []) + own.get((r, "m"), [])
        o = own.get((r, arm), [])
        if not m or not o:
            continue
        per.append((r, len(m), len(o), statistics.mean(m) - statistics.mean(o)))
        if len(m) > 1:
            var_m.append((statistics.variance(m), len(m) - 1))
        if len(o) > 1:
            var_o.append((statistics.variance(o), len(o) - 1))
    if not per:
        return ["", "## Borrowed tables", "", "No battles of the own-tables arm to read."]
    pool = lambda vs: sum(v * d for v, d in vs) / max(1, sum(d for _, d in vs))  # noqa: E731
    sm, so = pool(var_m), pool(var_o)
    total = sum(d for *_, d in per)
    se = math.sqrt(sum(sm / nm + so / no for _, nm, no, _ in per))
    aps, half = total / field, 1.96 * se / field
    band = f"± {half:.3f} APS" if var_m and var_o else "APS (no interval: one battle an arm per robot)"
    own_only = [statistics.mean(own[(r, "m")]) - statistics.mean(own[(r, arm)]) for r, *_ in per
                if own.get((r, "m")) and own.get((r, arm))]
    lines = ["", "## Borrowed tables: m minus the own-tables arm", "",
             f"The own-tables arm is master with every borrowed table swapped for ours (mov.bank=1 -> 0, gun.span=1 -> 3) "
             f"on the {len(per)} robots that use one (tools/own_tables_cfg.py); on the other {field - len(per)} it is "
             f"master itself and adds nothing.", "",
             f"**Borrowed data = {aps:+.3f} {band}** over the field of {field} (95%; "
             f"{statistics.mean(d for *_, d in per):+.2f} points a robot on the {len(per)}, m pooled over both steps).", ""]
    if own_only:
        m_, h_ = mean_ci(own_only)
        lines.append(f"Own step alone (m and the arm on the same seeds): {m_ * len(own_only) / field:+.3f} ± "
                     f"{h_ * len(own_only) / field:.3f} APS.")
    lines += ["", "Largest per robot (points; battles m / arm):", ""]
    ranked = sorted(per, key=lambda x: x[3])
    for r, nm, no, d in (ranked if len(ranked) <= 10 else ranked[:5] + ranked[-5:]):
        lines.append(f"- {r}: {d:+.1f} ({nm} / {no})")
    return lines


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("arms_tsv")
    ap.add_argument("--arms", nargs="+", default=["c", "aa", "m"])
    ap.add_argument("--ref", default="v3.27.3")
    ap.add_argument("--root", default="..")
    ap.add_argument("--prior", type=float)
    ap.add_argument("--field", type=int)
    ap.add_argument("--commit", help="a file holding the commit m was built from")
    ap.add_argument("--title", default="APS check: expected APS, PWIN and the changed-robot split")
    ap.add_argument("--out", required=True)
    ap.add_argument("--own", help="the own-tables step's arms.tsv (arms m and o): adds the borrowed-tables line")
    ap.add_argument("--out-changed", help="write the changed robots' bare names here, one a line")
    a = ap.parse_args()
    changed = changed_set(a.ref, a.root)
    lines = [f"# {a.title}", ""]
    if a.commit and Path(a.commit).exists():
        lines += [f"m built from commit {Path(a.commit).read_text().strip()}.", ""]
    lines += [f"Changed set: robots whose resolved settings differ between {a.ref} and HEAD ({len(changed)} robot names "
              f"in the source).", ""]
    main_shares = read_shares(a.arms_tsv)
    lines += report(main_shares, a.arms, changed, a.prior, a.field)
    if a.own:
        field = a.field or len({o for o, _ in main_shares})
        lines += borrowed_report(main_shares, read_shares(a.own) if Path(a.own).exists() else {}, field)
    Path(a.out).write_text("\n".join(lines) + "\n", encoding="utf-8")
    if a.out_changed:
        Path(a.out_changed).write_text("".join(f"{b}\t{k}\n" for b, k in sorted(changed.items())), encoding="utf-8")
    print("\n".join(lines))


if __name__ == "__main__":
    main()
