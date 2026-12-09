#!/usr/bin/env python3
"""The team CPU-constant read (BENCH-363): one subject team played at several robocode.cpu.constant values.

Every arm is a team bench report of the same subject against the same teams and seeds; only the constant differs.
For each team the tool prints the score share, the rounds won and the skipped turns a battle in each arm, then,
against the reference arm, the paired difference in share and in skips, and the mean over teams of that difference
with its 95% interval (1.96 x the spread of the team differences over the square root of the teams: the teams
are the sample, so a single team's seed noise is inside it).

    python3 tools/team_cpu.py --arm pc=a.md --arm live=b.md --arm client=c.md --ref pc --out-md team-cpu.md

Standard library only.
"""
import argparse
import math
import re
import sys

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
            if m:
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
    return mean, 1.96 * sd / math.sqrt(n)


def report(arms, ref):
    names = list(arms)
    teams = [t for t in arms[ref] if all(t in arms[a] for a in names)]
    out = ["# Team CPU-constant read", "",
           f"Reference arm `{ref}`. Share in points of score, skips are turns skipped a battle. "
           f"{len(teams)} teams in every arm.", ""]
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
    out += ["", "## Over teams", "", "| Arm | Mean share vs ref (points) | 95% | Mean skips vs ref | Teams above ref |", "|---|---|---|---|---|"]
    for a, (ds, dk) in diffs.items():
        m, h = pooled(ds)
        mk, _ = pooled(dk)
        out.append(f"| {a} | {m:+.2f} | ± {h:.2f} | {mk:+.1f} | {sum(1 for d in ds if d > 0)}/{len(ds)} |")
    out += ["", "A share that moves with the constant by more than its interval means the bench's constant decides the "
            "answer; one point of share on one team is 1/47 of the ladder score, 0.021 APS."]
    return "\n".join(out) + "\n"


def main(argv=None):
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument("--arm", action="append", required=True, help="LABEL=report.md, one per constant")
    p.add_argument("--ref", required=True)
    p.add_argument("--out-md")
    a = p.parse_args(argv)
    arms = {}
    for spec in a.arm:
        label, path = spec.split("=", 1)
        arms[label] = read(path)
    if a.ref not in arms or any(not v for v in arms.values()):
        sys.exit("every arm needs a report with a team table, and the reference arm must be one of them")
    text = report(arms, a.ref)
    if a.out_md:
        with open(a.out_md, "w", encoding="utf-8") as f:
            f.write(text)
    else:
        sys.stdout.write(text)


if __name__ == "__main__":
    main()
