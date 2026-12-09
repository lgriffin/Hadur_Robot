#!/usr/bin/env python3
"""Read of the pc-melee-silence probe (BENCH-366): a melee's final duels by survivor and build.

Each arm's melee report (the MeleeRunner markdown, one section a field) lists the rounds that ended
as a duel with how many Hadur won, by last opponent, beside the field's APS and score share. This
joins the arms on the survivors named with --survivors (name prefixes, so a version need not be
given) and writes one row a survivor and arm: the field that holds it, the battles that field
finished, its final duels, the share Hadur won, and that field's APS and score share. A last table
pools each arm over the named survivors. It reads the reports only, so it needs no battle folder.

The arms are pooled, not paired: each arm's duels are counted over the rounds its report holds. A
report says how many battles a field was asked and how many failed, so where an arm or the first arm
finished fewer than asked on a named survivor's field, or the two finished different numbers, the
arm's difference is marked and a note names the field. A failed battle's rounds that were saved
before it failed are still in its report's duel table, which is one more reason a marked difference
is not battle for battle. The paired screen (melee_s0.py) names the seeds dropped.

The reports print duels won as a whole percentage, so the pooled wins are rebuilt from it and can
be off by half a point of a survivor's duels.

usage: melee_silence.py --arm aa=REPORT --arm bb=REPORT --arm qh=REPORT --arm qr=REPORT
                        --survivors NAME[,NAME...] --out FILE [--title TITLE]
"""

import argparse
import re
import sys

FIELD = re.compile(r"^## Melee bench: (\S+)")
ASKED = re.compile(r"\b\d+ rounds per battle, (\d+) battles\b")
FAILED = re.compile(r"^\*\*(\d+) battle\(s\) failed\.\*\*")
DUELS = "Rounds that ended as a duel"


def cells(line):
    return [c.strip() for c in line.strip().strip("|").split("|")]


def read_report(path):
    """{field: {"aps", "share", "battles" (asked, or None), "failed", "duels": {opponent: (rounds, won_pct)}}}."""
    with open(path, encoding="utf-8") as f:
        lines = f.read().splitlines()
    fields = {}
    cur = None
    i = 0
    while i < len(lines):
        line = lines[i]
        m = FIELD.match(line)
        if m:
            cur = fields.setdefault(m.group(1), {"aps": float("nan"), "share": float("nan"), "battles": None,
                                                 "failed": 0, "duels": {}})
        elif cur is not None and cur["battles"] is None and ASKED.search(line):
            cur["battles"] = int(ASKED.search(line).group(1))
        elif cur is not None and FAILED.match(line):
            cur["failed"] = int(FAILED.match(line).group(1))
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


def finished(section):
    """(battles finished, battles asked) of one field's section; (None, None) where the report does not say."""
    asked = section["battles"]
    return (None, None) if asked is None else (asked - section["failed"], asked)


def rows(reports, survivors):
    """One row a survivor and arm, in the order given, and the pooled (duels, wins) by arm."""
    out = []
    pooled = {arm: [0, 0.0] for arm in reports}
    for survivor in survivors:
        for arm, fields in reports.items():
            hit = find(fields, survivor)
            if hit is None:
                out.append((survivor, "-", arm, 0, float("nan"), float("nan"), float("nan"), None, None))
                continue
            field, opponent, rounds, won = hit
            out.append((opponent, field, arm, rounds, won, fields[field]["aps"], fields[field]["share"])
                       + finished(fields[field]))
            pooled[arm][0] += rounds
            pooled[arm][1] += rounds * won / 100.0
    return out, pooled


def battles(reports, survivors):
    """{arm: {field: (finished, asked)}} over the fields that hold a named survivor.

    A survivor's field is the one any arm met it in a final duel on, so an arm that never reached a duel with it
    there is still counted on that field, and an arm whose report has no section for the field finished none of the
    battles the others were asked."""
    held = []
    for survivor in survivors:
        for fields in reports.values():
            hit = find(fields, survivor)
            if hit is not None:
                if hit[0] not in held:
                    held.append(hit[0])
                break
    asked = {field: max([finished(r[field])[1] or 0 for r in reports.values() if field in r] or [0]) for field in held}
    out = {arm: {} for arm in reports}
    for arm, fields in reports.items():
        for field in held:
            out[arm][field] = finished(fields[field]) if field in fields else (0, asked[field]) if asked[field] else (None, None)
    return out


def uneven(fought, reference):
    """{arm: [what makes its difference unpaired]}: battles it or the reference lost, or unequal counts."""
    def lost(arm):
        return [(field, "%s finished %d of %d on %s" % (arm, done, asked, field))
                for field, (done, asked) in sorted(fought[arm].items()) if done is not None and done < asked]

    notes = {}
    for arm in fought:
        if arm == reference:
            continue
        found = lost(arm) + lost(reference)
        explained = {field for field, _ in found}
        why = [text for _, text in found]
        for field, (done, _) in sorted(fought[arm].items()):
            ref = fought[reference].get(field, (None, None))[0]
            if field not in explained and done is not None and ref is not None and done != ref:
                why.append("%s finished %d on %s and %s finished %d" % (arm, done, field, reference, ref))
        if why:
            notes[arm] = why
    return notes


def fmt(value, places=1, unit=""):
    return "-" if value != value else ("%." + str(places) + "f%s") % (value, unit)


def fought_cell(done, asked):
    return "-" if done is None else str(done) if done == asked else "%d of %d" % (done, asked)


def render(title, reports, survivors):
    table, pooled = rows(reports, survivors)
    arms = list(reports)
    fought = battles(reports, survivors)
    notes = uneven(fought, arms[0])
    lines = ["# " + title, ""]
    lines.append("Arms: %s. A survivor's row is the census field that holds it; the field's APS and score "
                 "share are Hadur's over all of that field's rounds, not only the rounds that ended in a duel."
                 % ", ".join(arms))
    lines += ["", "| Survivor | Field | Arm | Battles | Final duels | Hadur won | Field APS | Field score share |",
              "|---|---|---|---:|---:|---:|---:|---:|"]
    for name, field, arm, rounds, won, aps, share, done, asked in table:
        lines.append("| %s | %s | %s | %s | %d | %s | %s | %s |"
                     % (name, field, arm, fought_cell(done, asked), rounds, fmt(won, 0, "%"), fmt(aps),
                        fmt(share, 1, "%")))
    lines += ["", "## Pooled over the %d named survivors" % len(survivors), "",
              "| Arm | Battles | Final duels | Hadur won | Against %s |" % arms[0], "|---|---:|---:|---:|---:|"]
    base = pooled[arms[0]]
    base_rate = 100.0 * base[1] / base[0] if base[0] else float("nan")
    for arm in arms:
        n, wins = pooled[arm]
        rate = 100.0 * wins / n if n else float("nan")
        diff = "-" if arm == arms[0] or rate != rate or base_rate != base_rate else "%+.1f" % (rate - base_rate)
        if arm in notes and diff != "-":
            diff += " *"
        done = [d for d, _ in fought[arm].values() if d is not None]
        lines.append("| %s | %s | %d | %s | %s |" % (arm, sum(done) if done else "-", n, fmt(rate, 1, "%"), diff))
    if notes:
        said = []
        for arm in arms:
            said += [why for why in notes.get(arm, []) if why not in said]
        lines += ["", "\\* Not battle for battle: %s. The arms are pooled over the rounds each report holds, so a "
                  "marked difference is over unequal battles, and a failed battle's saved rounds still count in its "
                  "arm's duels; the paired screen names the seeds dropped." % "; ".join(said)]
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
