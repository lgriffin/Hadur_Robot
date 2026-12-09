#!/usr/bin/env python3
"""The team CPU-constant read (BENCH-363): one subject team played at several robocode.cpu.constant values.

Every arm is a team bench report of the same subject against the same teams and seeds; only the constant differs.
For each team the tool prints the score share, the rounds won and the skipped turns a battle in each arm, then,
against the reference arm, the paired difference in share and in skips, and the mean over teams of that difference
with its 95% interval (Student's t x the spread of the team differences over the square root of the teams: the
teams are the sample, so a single team's seed noise is inside it). A team enters only where every arm played all of
its scheduled battles (--battles N, default 12) so no average rests on a different set of seeds, and the teams left
out are listed. --effect SUBJECT=REF,TEST (twice) adds each subject's TEST-minus-REF change on the teams both
subjects played, and the mean of the difference between the two subjects' changes.

    python3 tools/team_cpu.py --arm pc=a.md --arm live=b.md --arm client=c.md --ref pc --out-md team-cpu.md

Standard library only.
"""
import argparse
import math
import re
import sys

from team_modes import t95

ROW = re.compile(r"^\|\s*(?P<team>[^|]+?)\s*\|\s*(?P<n>\d+)\s*\|\s*(?P<share>[\d.]+)%\s*\|\s*(?P<won>\d+)/(?P<rounds>\d+)\s*\|"
                 r"\s*(?P<surv>[\d.]+)%\s*\|\s*(?P<faults>\d+)\s*\|\s*(?P<skipped>\d+)\s*\|")


def read(path):
    """Team -> (battles, share, rounds won, rounds, skipped turns), from the first table of a team bench report."""
    out = {}
    with open(path, encoding="utf-8") as f:
        for line in f:
            if line.startswith("## Paired"):
                break
            m = ROW.match(line)
            if m and m["team"] != "**All**":
                out[m["team"]] = (int(m["n"]), float(m["share"]), int(m["won"]), int(m["rounds"]), int(m["skipped"]))
    return out


def pooled(diffs):
    """Mean and 95% half-width of the team differences."""
    n = len(diffs)
    if n == 0:
        return 0.0, 0.0
    mean = sum(diffs) / n
    if n < 2:
        return mean, float("inf")
    sd = math.sqrt(sum((d - mean) ** 2 for d in diffs) / (n - 1))
    return mean, t95(n) * sd / math.sqrt(n)


def complete(arms, battles):
    """The teams every arm played all scheduled battles against, and the teams left out with the reason."""
    names = list(arms)
    first = arms[names[0]]
    keep, out = [], []
    for t in first:
        if not all(t in arms[a] for a in names):
            out.append((t, "missing from an arm"))
        elif any(arms[a][t][0] != battles for a in names):
            out.append((t, "an arm finished " + "/".join(str(arms[a][t][0]) for a in names) + f" of {battles} battles"))
        else:
            keep.append(t)
    return keep, out


def effects(arms, specs, teams):
    """Each subject's TEST - REF change per team, and the mean over teams of the difference between subjects."""
    out = ["", "## Effect on each subject, same teams", "",
           "| Subject | Test - ref | Mean share (points) | 95% | Mean skips a battle | 95% |", "|---|---|---|---|---|---|"]
    per = {}
    for spec in specs:
        label, pair = spec.split("=", 1)
        ref, test = pair.split(",")
        ds = [arms[test][t][1] - arms[ref][t][1] for t in teams]
        dk = [arms[test][t][4] / arms[test][t][0] - arms[ref][t][4] / arms[ref][t][0] for t in teams]
        per[label] = (ds, dk)
        m, h = pooled(ds)
        mk, hk = pooled(dk)
        out.append(f"| {label} | {test} - {ref} | {m:+.2f} | ± {h:.2f} | {mk:+.1f} | ± {hk:.1f} |")
    labels = list(per)
    if len(labels) == 2:
        a, b = labels
        ds = [x - y for x, y in zip(per[a][0], per[b][0])]
        dk = [x - y for x, y in zip(per[a][1], per[b][1])]
        m, h = pooled(ds)
        mk, hk = pooled(dk)
        out += ["", f"{a} minus {b}: share {m:+.2f} ± {h:.2f} points, skips {mk:+.1f} ± {hk:.1f} a battle, over {len(teams)} teams. "
                "A negative share difference means the second subject loses less from the change."]
    return out


def report(arms, ref, battles=12, effect=()):
    names = list(arms)
    teams, left = complete(arms, battles)
    teams = [t for t in arms[ref] if t in teams]
    out = ["# Team CPU-constant read", "",
           f"Reference arm `{ref}`. Share in points of score, skips are turns skipped a battle. "
           f"{len(teams)} teams in every arm, each with all {battles} battles in every arm.", ""]
    if left:
        out += ["Left out: " + "; ".join(f"{t} ({why})" for t, why in left) + ".", ""]
    head = "| Team | " + " | ".join(f"{a} share | {a} skips" for a in names) + " | " + \
        " | ".join(f"{a} - {ref} share | {a} - {ref} skips" for a in names if a != ref) + " |"
    out += [head, "|" + "---|" * (1 + 2 * len(names) + 2 * (len(names) - 1))]
    diffs = {a: ([], []) for a in names if a != ref}
    for t in teams:
        cells = [t]
        for a in names:
            n, share, _, _, sk = arms[a][t]
            cells += [f"{share:.1f}", f"{sk / n:.1f}"]
        rn, rs, _, _, rk = arms[ref][t]
        for a in names:
            if a == ref:
                continue
            n, share, _, _, sk = arms[a][t]
            ds, dk = share - rs, sk / n - rk / rn
            diffs[a][0].append(ds)
            diffs[a][1].append(dk)
            cells += [f"{ds:+.1f}", f"{dk:+.1f}"]
        out.append("| " + " | ".join(cells) + " |")
    out += ["", "## Over teams", "", "| Arm | Mean share vs ref (points) | 95% | Mean skips vs ref | 95% | Teams above ref |", "|---|---|---|---|---|---|"]
    for a, (ds, dk) in diffs.items():
        m, h = pooled(ds)
        mk, hk = pooled(dk)
        out.append(f"| {a} | {m:+.2f} | ± {h:.2f} | {mk:+.1f} | ± {hk:.1f} | {sum(1 for d in ds if d > 0)}/{len(ds)} |")
    if effect:
        out += effects(arms, effect, teams)
    out += ["", "A share that moves with the constant by more than its interval means the bench's constant decides the "
            "answer; one point of share on one team is 1/47 of the ladder score, 0.021 APS."]
    return "\n".join(out) + "\n"


def main(argv=None):
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument("--arm", action="append", required=True, help="LABEL=report.md, one per constant")
    p.add_argument("--ref", required=True)
    p.add_argument("--battles", type=int, default=12, help="battles every arm must have played against a team")
    p.add_argument("--effect", action="append", default=[], help="SUBJECT=REF,TEST, twice, to compare two subjects")
    p.add_argument("--out-md")
    a = p.parse_args(argv)
    arms = {}
    for spec in a.arm:
        label, path = spec.split("=", 1)
        arms[label] = read(path)
    if a.ref not in arms or any(not v for v in arms.values()):
        sys.exit("every arm needs a report with a team table, and the reference arm must be one of them")
    text = report(arms, a.ref, a.battles, a.effect)
    if a.out_md:
        with open(a.out_md, "w", encoding="utf-8") as f:
            f.write(text)
    else:
        sys.stdout.write(text)


if __name__ == "__main__":
    main()
