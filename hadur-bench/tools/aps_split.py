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
    if r.returncode != 0:
        if path == GROUPS and ("does not exist" in r.stderr or "exists on disk, but not in" in r.stderr):
            return ""  # a release from before GROUP-1 has no group class: no groups then
        raise SystemExit(f"aps_split: cannot read {path} at {ref}: {r.stderr.strip()} (fetch the tags?)")
    return r.stdout


def changed_set(ref, root, head="HEAD"):
    """{bare name: 'line' or 'lost'}: robots whose resolved settings differ between REF and HEAD (the commit m was
    built from, when given); 'line' when the robot has an own or group line at HEAD, 'lost' when it had one at REF
    and has none now. Both sides come from git, so a checkout that moved on since the battles does not leak in."""
    now = resolved(git_show(head, TABLE, root), git_show(head, GROUPS, root))
    then = resolved(git_show(ref, TABLE, root), git_show(ref, GROUPS, root))
    return {b: ("line" if b in now else "lost") for b in set(now) | set(then) if now.get(b) != then.get(b)}


def read_shares(path):
    """{(opponent, arm): {seed: share in points}} over the battles that finished."""
    shares = collections.defaultdict(dict)
    with open(path, newline="", encoding="utf-8") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row.get("ok", "true") != "true":
                continue
            shares[(row["opponent"], row["arm"])][row.get("seed", "")] = 100 * float(row["score_share"])
    return shares


def common_levels(shares, arms):
    """{arm: {opponent: mean share}} over the seeds every arm finished for that opponent, so no arm's mean carries
    a seed the others lack; an opponent with no such seed is left out of every arm."""
    level = {a: {} for a in arms}
    for o in sorted({o for o, _ in shares}):
        seeds = None
        for a in arms:
            got = set(shares.get((o, a), {}))
            seeds = got if seeds is None else seeds & got
        if not seeds:
            continue
        for a in arms:
            level[a][o] = statistics.mean(shares[(o, a)][k] for k in seeds)
    return level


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


def report(shares, arms, changed, prior, field, prior_label=None):
    opponents = sorted({o for o, _ in shares})
    level = common_levels(shares, arms)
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
        if prior_label:
            lines += ["", f"Against {prior_label}: m - c now {fmt(m, h)}; {prior_label} read {prior:+.2f}. Change: {m - prior:+.3f}."]
        else:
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


def borrowed_report(main, own, field, arm="o", panel=None):
    """BENCH-667: what the borrowed tables are worth: m - the own-tables arm, in APS over the whole field.

    The own-tables arm plays only the robots that use a borrowed table (PANEL, the set file the prep wrote); every
    other robot is master itself and adds zero. m's battles on the panel are pooled from the main step and the own
    step. The interval keeps the pairing: m and o in the own step share seeds, so the covariance of their shares
    (pooled over robots, about each robot's means) comes off the variance; m's main-step battles are independent.
    A panel robot with no usable comparison is listed, and the field figure is then marked partial."""
    robots = sorted(panel) if panel else sorted({o for o, a in own if a == arm})
    per, missing = [], []
    ss_m = ss_o = sp = 0.0
    df_m = df_o = df_mo = 0
    for r in robots:
        mm = list(main.get((r, "m"), {}).values())
        om = own.get((r, "m"), {})
        oo = own.get((r, arm), {})
        m = mm + list(om.values())
        if not m or not oo:
            missing.append(r)
            continue
        paired = sorted(set(om) & set(oo))
        per.append((r, len(mm), len(om), len(paired), len(oo), statistics.mean(m) - statistics.mean(oo.values())))
        mu_m, mu_o = statistics.mean(m), statistics.mean(oo.values())
        ss_m += sum((x - mu_m) ** 2 for x in m)
        df_m += len(m) - 1
        ss_o += sum((x - mu_o) ** 2 for x in oo.values())
        df_o += len(oo) - 1
        if len(paired) > 1:
            pm, po = statistics.mean(om[k] for k in paired), statistics.mean(oo[k] for k in paired)
            sp += sum((om[k] - pm) * (oo[k] - po) for k in paired)
            df_mo += len(paired) - 1
    lines = ["", "## Borrowed tables: m minus the own-tables arm", ""]
    if not per:
        return lines + ["No battles of the own-tables arm to read."]
    vm = ss_m / df_m if df_m else float("nan")
    vo = ss_o / df_o if df_o else float("nan")
    cov = sp / df_mo if df_mo else 0.0
    var = 0.0
    for _, nmain, nown, npair, no, _ in per:
        n = nmain + nown
        # d = mean(m over n) - mean(o over no); the npair seeds m and o share give the covariance term.
        var += vm / n + vo / no - 2 * cov * npair / (n * no)
    total = sum(x[-1] for x in per)
    aps = total / field
    band = (f"± {1.96 * math.sqrt(max(var, 0.0)) / field:.3f} APS" if df_m and df_o
            else "APS (no interval: one battle an arm per robot)")
    lines += [f"The own-tables arm is master with every borrowed table swapped for ours (mov.bank=1 -> 0, gun.span=1 -> 3) "
              f"on the {len(robots)} robots that use one (tools/own_tables_cfg.py); on the other {field - len(robots)} it is "
              f"master itself and adds nothing.", "",
              f"**Borrowed data = {aps:+.3f} {band}** over the field of {field} (95%; "
              f"{statistics.mean(x[-1] for x in per):+.2f} points a robot on the {len(per)} read, m pooled over both steps, "
              f"m and o paired on the own step's seeds).", ""]
    if missing:
        lines += [f"**Partial:** {len(missing)} of the {len(robots)} robots have no comparison and count as nothing in "
                  f"the figure above: " + ", ".join(missing) + ".", ""]
    ranked = sorted(per, key=lambda x: x[-1])
    lines += ["Largest per robot (points; battles m / arm):", ""]
    for r, nmain, nown, _, no, d in (ranked if len(ranked) <= 10 else ranked[:5] + ranked[-5:]):
        lines.append(f"- {r}: {d:+.1f} ({nmain + nown} / {no})")
    return lines


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("arms_tsv")
    ap.add_argument("--arms", nargs="+", default=["c", "aa", "m"])
    ap.add_argument("--ref", default="v3.27.3")
    ap.add_argument("--root", default="..")
    ap.add_argument("--prior", type=float)
    ap.add_argument("--prior-label", help="what --prior was read on (default: check 8's wording)")
    ap.add_argument("--field", type=int)
    ap.add_argument("--commit", help="a file holding the commit m was built from")
    ap.add_argument("--title", default="APS check: expected APS, PWIN and the changed-robot split")
    ap.add_argument("--out", required=True)
    ap.add_argument("--own-panel", help="the own-tables step's set file: the robots the arm should cover")
    ap.add_argument("--own", help="the own-tables step's arms.tsv (arms m and o): adds the borrowed-tables line")
    ap.add_argument("--out-changed", help="write the changed robots' bare names here, one a line")
    a = ap.parse_args()
    head = Path(a.commit).read_text().strip() if a.commit and Path(a.commit).exists() else "HEAD"
    changed = changed_set(a.ref, a.root, head)
    lines = [f"# {a.title}", ""]
    if a.commit and Path(a.commit).exists():
        lines += [f"m built from commit {Path(a.commit).read_text().strip()}.", ""]
    lines += [f"Changed set: robots whose resolved settings differ between {a.ref} and {head[:12]} ({len(changed)} robot names "
              f"in the source).", ""]
    main_shares = read_shares(a.arms_tsv)
    lines += report(main_shares, a.arms, changed, a.prior, a.field, a.prior_label)
    if a.own:
        field = a.field or len({o for o, _ in main_shares})
        panel = None
        if a.own_panel:
            panel = [l.split(" | ")[0].strip() for l in open(a.own_panel, encoding="utf-8")
                     if l.strip() and not l.startswith("#")]
        lines += borrowed_report(main_shares, read_shares(a.own) if Path(a.own).exists() else {}, field, panel=panel)
    Path(a.out).write_text("\n".join(lines) + "\n", encoding="utf-8")
    if a.out_changed:
        Path(a.out_changed).write_text("".join(f"{b}\t{k}\n" for b, k in sorted(changed.items())), encoding="utf-8")
    print("\n".join(lines))


if __name__ == "__main__":
    main()
