#!/usr/bin/env python3
"""Read of the pc-melee-silence probe (BENCH-361): a melee's final duels by survivor and build.

Each arm's melee report (the MeleeRunner markdown, one section a field) lists the rounds that ended
as a duel with how many Hadur won, by last opponent, beside the field's APS and score share. This
joins the arms on the survivors named with --survivors (name prefixes, so a version need not be
given) and writes one row a survivor and arm: the field that holds it, its final duels, the share
Hadur won, and that field's APS and score share. A last table pools each arm over the named
survivors. It reads the reports only, so it needs no battle folder.

The reports print duels won as a whole percentage, so the pooled wins are rebuilt from it and can
be off by half a point of a survivor's duels.

usage: melee_silence.py --arm aa=REPORT --arm bb=REPORT --arm qh=REPORT --arm qr=REPORT
                        --survivors NAME[,NAME...] --out FILE [--title TITLE]
"""

import argparse
import re
import sys

FIELD = re.compile(r"^## Melee bench: (\S+)")
DUELS = "Rounds that ended as a duel"


def cells(line):
    return [c.strip() for c in line.strip().strip("|").split("|")]


def read_report(path):
    """{field: {"aps": float, "share": float, "duels": {opponent: (rounds, won_pct)}}} of one report."""
    with open(path, encoding="utf-8") as f:
        lines = f.read().splitlines()
    fields = {}
    cur = None
    i = 0
    while i < len(lines):
        line = lines[i]
        m = FIELD.match(line)
        if m:
            cur = fields.setdefault(m.group(1), {"aps": float("nan"), "share": float("nan"), "duels": {}})
        elif cur is not None and line.startswith("| APS |"):
            head = cells(line)
            row = next_row(lines, i + 1)
            if row is not None and len(row) == len(head):
                got = dict(zip(head, row))
                cur["aps"] = number(got.get("APS"))
                cur["share"] = number(got.get("Score share"))
        elif cur is not None and line.startswith(DUELS):
            j = i + 1
            while j < len(lines) and not lines[j].startswith("|"):
                if lines[j].strip():
                    break
                j += 1
            while j < len(lines) and lines[j].startswith("|"):
                row = cells(lines[j])
                if len(row) == 3 and row[1].isdigit():
                    cur["duels"][row[0]] = (int(row[1]), number(row[2]))
                j += 1
            i = j - 1
        i += 1
    return fields


def next_row(lines, at):
    """The first table row after a header that is not its |---| rule."""
    for j in range(at, min(at + 4, len(lines))):
        if lines[j].startswith("|") and not set(lines[j]) <= set("|-: "):
            return cells(lines[j])
    return None


def number(text):
    try:
        return float(str(text).strip().rstrip("%"))
    except ValueError:
        return float("nan")


def find(fields, survivor):
    """(field, opponent, rounds, won_pct) of the survivor's row in a report, or None.

    A name matches whole, or up to the space before its version."""
    for field in sorted(fields):
        for opponent, (rounds, won) in fields[field]["duels"].items():
            if opponent == survivor or opponent.startswith(survivor + " "):
                return field, opponent, rounds, won
    return None


def rows(reports, survivors):
    """One row a survivor and arm, in the order given, and the pooled (duels, wins) by arm."""
    out = []
    pooled = {arm: [0, 0.0] for arm in reports}
    for survivor in survivors:
        for arm, fields in reports.items():
            hit = find(fields, survivor)
            if hit is None:
                out.append((survivor, "-", arm, 0, float("nan"), float("nan"), float("nan")))
                continue
            field, opponent, rounds, won = hit
            out.append((opponent, field, arm, rounds, won, fields[field]["aps"], fields[field]["share"]))
            pooled[arm][0] += rounds
            pooled[arm][1] += rounds * won / 100.0
    return out, pooled


def fmt(value, places=1, unit=""):
    return "-" if value != value else ("%." + str(places) + "f%s") % (value, unit)


def render(title, reports, survivors):
    table, pooled = rows(reports, survivors)
    arms = list(reports)
    lines = ["# " + title, ""]
    lines.append("Arms: %s. A survivor's row is the census field that holds it; the field's APS and score "
                 "share are Hadur's over all of that field's rounds, not only the rounds that ended in a duel."
                 % ", ".join(arms))
    lines += ["", "| Survivor | Field | Arm | Final duels | Hadur won | Field APS | Field score share |",
              "|---|---|---|---:|---:|---:|---:|"]
    for name, field, arm, rounds, won, aps, share in table:
        lines.append("| %s | %s | %s | %d | %s | %s | %s |"
                     % (name, field, arm, rounds, fmt(won, 0, "%"), fmt(aps), fmt(share, 1, "%")))
    lines += ["", "## Pooled over the %d named survivors" % len(survivors), "",
              "| Arm | Final duels | Hadur won | Against %s |" % arms[0], "|---|---:|---:|---:|"]
    base = pooled[arms[0]]
    base_rate = 100.0 * base[1] / base[0] if base[0] else float("nan")
    for arm in arms:
        n, wins = pooled[arm]
        rate = 100.0 * wins / n if n else float("nan")
        diff = "-" if arm == arms[0] or rate != rate or base_rate != base_rate else "%+.1f" % (rate - base_rate)
        lines.append("| %s | %d | %s | %s |" % (arm, n, fmt(rate, 1, "%"), diff))
    lines += ["", "Duels won are rebuilt from the reports' whole percentages. Holding fire scores no damage in "
              "the duel, so a survivor is worth a survival line only where the field's score share rises "
              "along with the duels won."]
    return "\n".join(lines) + "\n"


def main(argv=None):
    p = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    p.add_argument("--arm", action="append", required=True, help="NAME=REPORT, the first is the reference")
    p.add_argument("--survivors", required=True, help="comma-separated robot names, with or without a version")
    p.add_argument("--out", required=True)
    p.add_argument("--title", default="Melee silence probe: final duels by survivor")
    a = p.parse_args(argv)
    reports = {}
    for spec in a.arm:
        name, _, path = spec.partition("=")
        if not name or not path:
            p.error("--arm takes NAME=REPORT, got %r" % spec)
        reports[name] = read_report(path)
    survivors = [s.strip() for s in a.survivors.split(",") if s.strip()]
    with open(a.out, "w", encoding="utf-8") as f:
        f.write(render(a.title, reports, survivors))
    return 0


if __name__ == "__main__":
    sys.exit(main())
