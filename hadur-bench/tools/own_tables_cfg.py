#!/usr/bin/env python3
"""BENCH-667: the own-tables arm of pc-aps-check9: master with each borrowed table swapped for our own, on the
robots whose settings use one. Everywhere else that arm is the same robot as master, so it plays only them.

    python3 tools/own_tables_cfg.py --census census-live-31dec.txt --out-cfg CFG --out-set SET [--root ..]

The borrowed tables and their switches (both credited in their headers):
  mov.bank=1  the danger crowd's second bank  -> mov.bank=0, our own bank
  gun.span=1  the span gun's shipped settings -> gun.span=3, the bank fitted on our own battles
Read from master's source as it stands when the card starts: ShieldTableData.configs() (a robot's own lines, laid
over each other key by key in order) and ShieldGroupData (the line of the first switched-on group naming a robot
that has no own line). Robots match by bare name, the text before the first space.

CFG is a cfglist file (build-ablation.sh cfglist appends its lines at the end of configs()). A robot with own
lines gets a line of the swapped keys only, which lays over its own. A group robot gets its group's whole line with
the swap: any own line takes a robot out of every group, so a line of the swapped keys alone would drop the rest.
SET is the census rows of those robots. The script then resolves every robot both ways (master, and master with
CFG appended) and stops unless each robot in SET resolves to its master settings with only the swapped keys
changed and carries no borrowed switch, and no robot outside SET changes.
"""
import argparse
import re
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import aps_split  # noqa: E402

SWAP = {("mov.bank", "1"): ("mov.bank", "0"), ("gun.span", "1"): ("gun.span", "3")}


def parse(settings):
    out = {}
    for kv in settings.split(","):
        k, _, v = kv.partition("=")
        if k:
            out[k] = v
    return out


def unparse(d):
    return ",".join(f"{k}={v}" for k, v in d.items())


def table(table_src, groups_src, extra=()):
    """(own: {bare: merged dict}, resolved: {bare: dict}) the way the robot builds its table."""
    own = {}
    for lit in list(aps_split.method_literals(table_src, "static String[] configs()")) + list(extra):
        parts = lit.split(" ", 1)
        if len(parts) == 2:
            own.setdefault(aps_split.bare(parts[1]), {}).update(parse(parts[0]))
    res = {b: dict(v) for b, v in own.items()}
    for m in re.finditer(r'new Group\("([^"]+)",\s*"([^"]*)",\s*(true|false),\s*(\w+)\(\)\)', groups_src):
        _, settings, on, method = m.groups()
        if on != "true":
            continue
        for member in aps_split.method_literals(groups_src, f"private static String[] {method}()"):
            b = aps_split.bare(member)
            if b not in res:
                res[b] = parse(settings)
    return own, res


def swapped(d):
    return {k: SWAP.get((k, v), (k, v))[1] for k, v in d.items()}


def borrowed(d):
    return any((k, v) in SWAP for k, v in d.items())


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--census", required=True)
    ap.add_argument("--root", default="..")
    ap.add_argument("--out-cfg", required=True)
    ap.add_argument("--out-set", required=True)
    a = ap.parse_args()
    root = Path(a.root)
    tsrc = (root / aps_split.TABLE).read_text()
    gsrc = (root / aps_split.GROUPS).read_text()
    own, res = table(tsrc, gsrc)
    rows = [l.rstrip("\n") for l in open(a.census, encoding="utf-8") if l.strip() and not l.startswith("#")]
    lines, keep = [], []
    for row in rows:
        name = row.split(" | ")[0].strip()
        b = aps_split.bare(name)
        d = res.get(b)
        if not d or not borrowed(d):
            continue
        if b in own:
            delta = {k: SWAP[(k, v)][1] for k, v in own[b].items() if (k, v) in SWAP}
            lines.append(f"{unparse(delta)} {name}")
        else:
            lines.append(f"{unparse(swapped(d))} {name}")
        keep.append(row)
    _, after = table(tsrc, gsrc, lines)
    bad = []
    for row in rows:
        b = aps_split.bare(row.split(" | ")[0].strip())
        before, now = res.get(b, {}), after.get(b, {})
        want = swapped(before) if row in keep else before
        if now != want or borrowed(now):
            bad.append(f"{b}: master {unparse(before)} -> arm {unparse(now)}, wanted {unparse(want)}")
    if bad:
        sys.exit("own-tables arm does not resolve as meant:\n  " + "\n  ".join(bad))
    head = ("# BENCH-667 own-tables arm, written by tools/own_tables_cfg.py from master's source: "
            f"{len(lines)} robots, borrowed tables swapped for ours (mov.bank=1 -> 0, gun.span=1 -> 3)\n")
    Path(a.out_cfg).write_text(head + "\n".join(lines) + "\n", encoding="utf-8")
    Path(a.out_set).write_text(head + "\n".join(keep) + "\n", encoding="utf-8")
    n_own = sum(aps_split.bare(r.split(" | ")[0]) in own for r in keep)
    print(f"own-tables arm: {len(keep)} robots ({n_own} with own lines, {len(keep) - n_own} by group); every one "
          f"resolves to master's settings with the borrowed switches swapped, and no other robot changes")


if __name__ == "__main__":
    main()
