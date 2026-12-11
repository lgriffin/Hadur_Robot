#!/usr/bin/env python3
"""Flight export: one row per enemy bullet of a plan-trace run, for the offline danger scorer (no battles).

  python3 tools/flight_export.py WORK PLAN_ARM OUT.tsv.gz [SUMMARY.md]

WORK is a bench out dir whose PLAN_ARM ran with mov.plan-trace=1 and truth logs (e.g. work/pc-plan-stp-scan, arm pla).
Per flight it joins tools/bullet_rows.py (what the bullet did and where we stood) with the plan trace (what price the surf
put on its chosen path), the same join tools/cps_stage3_read.py makes, and writes the columns a scorer needs:
  opp seed round wave   the bullet's id (wave = the tick it was fired)
  n npriced             the bullet's index in its battle (enemy bullets seen so far), and how many priced flights came before it
                        (the baseline read's support count: it counts priced flights only)
  price steady          the chosen plan's price at the last record before the bullet passed; and the plan record's steady
                        figure (the lowest danger among plans with no reversal, not a flag for the chosen plan)
  hit                   1 if the bullet hit us
  dist power            enemy distance at fire, bullet power
  lat adv vel           our lateral and advancing velocity and speed at fire
  wall                  our distance to the nearest wall at fire
  sincerev              ticks since our last reversal at fire
  flight                bullet flight time
  stopfrac              the share of the flight we stood still
  traced                1 if the surf traced the wave (a plan or stop record exists), 0 if it never priced it
  endstop moves stops   no plan record in the flight's last 4 ticks (the surf took the stop); plan records; stop ticks
A flight with no chosen-plan price keeps an empty price (endstop 1 if the stop won every traced tick, 0 if untraced).
"""
import collections, csv, glob, gzip, os, subprocess, sys, tempfile

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import cps_stage3_read as c

COLS = "opp seed round wave n npriced price steady hit dist power lat adv vel wall sincerev flight stopfrac traced endstop moves stops".split()


def bullet_table(work, arm):
    """Truth-log bullet rows of ONE arm, keyed (arm, opp, seed, round, t0)."""
    here = os.path.dirname(os.path.abspath(__file__))
    with tempfile.TemporaryDirectory() as tmp:
        out = os.path.join(tmp, "b.tsv")
        subprocess.run([sys.executable, os.path.join(here, "bullet_rows.py"), work, out], check=True, stdout=subprocess.DEVNULL)
        rows = {}
        for r in csv.DictReader(open(out), delimiter="\t"):
            if r["arm"] == arm:
                rows[(r["arm"], r["opp"], r["seed"], int(r["round"]), int(r["t0"]))] = r
        return rows


def export(work, arm, bl=None, missing=None):
    """Yield one dict per enemy bullet of every successful battle of the arm, battle by battle in firing order.

    The join runs from the truth bullets, so a shot the surf never priced stays in with an empty price and traced 0 (its hit
    still counts in a hit rate). A plan wave matches the bullet whose t0 is the wave's tick or one tick either side, and a
    wave matches at most one bullet. `missing` collects a battle that has no hadur.log or no bullet rows at all."""
    ok = c.load_ok(work)
    bl = bullet_table(work, arm) if bl is None else bl
    by_battle = collections.defaultdict(list)
    for (a, name, seed, rnd, t0), r in bl.items():
        if a == arm:
            by_battle[(name, seed)].append((rnd, t0, r))
    for d in sorted(glob.glob(os.path.join(work, "battles", "*-%s" % arm))):
        name, seed, _ = os.path.basename(d).rsplit("-", 2)
        if ok is not None and (name, seed, arm) not in ok:
            continue
        log = os.path.join(d, "hadur.log")
        if not os.path.exists(log) or not by_battle.get((name, seed)):
            if missing is not None:
                missing.append(os.path.basename(d))
            continue
        recs = c.plan_records(log)
        stops = c.stop_records(log)
        used = set()
        traced = set(recs) | set(stops)
        npriced = 0
        for i, (rnd, t0, b) in enumerate(sorted(by_battle[(name, seed)], key=lambda x: (x[0], x[1]))):
            wave = next((t0 + k for k in (0, 1, -1) if (rnd, t0 + k) in traced and (rnd, t0 + k) not in used), None)
            rs, ss = ([], [])
            if wave is not None:
                used.add((rnd, wave))
                rs = recs.get((rnd, wave)) or []
                ss = stops.get((rnd, wave)) or []
            flight = int(b["flight"])
            last = rs[-1] if rs else None
            priced = last is not None
            yield dict(
                opp=name, seed=seed, round=rnd, wave=t0, n=i, npriced=npriced,
                price="%.5f" % last[2] if priced else "", steady="%.3f" % last[3] if priced else "",
                hit=1 if b["why"] == "hit" else 0, dist=b["dist"], power=b["pow"], lat=b["lat"], adv=b["adv"], vel=b["vel"],
                wall=b["wall"], sincerev=b["sincerev"], flight=flight, stopfrac=b["stopfrac"],
                traced=1 if wave is not None else 0,
                endstop=1 if (wave is not None and (not priced or wave + flight - last[0] > 4)) else 0,
                moves=len(rs), stops=len(ss))
            if priced:
                npriced += 1


def main():
    if len(sys.argv) < 4:
        sys.exit(__doc__)
    work, arm, out = sys.argv[1:4]
    summary = sys.argv[4] if len(sys.argv) > 4 else None
    n = priced = hits = 0
    missing = []
    opps = collections.Counter()
    op = gzip.open if out.endswith(".gz") else open
    with op(out, "wt", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(COLS)
        for fl in export(work, arm, None, missing):
            w.writerow([fl[k] for k in COLS])
            n += 1; hits += fl["hit"]; priced += fl["price"] != ""; opps[fl["opp"]] += 1
    if missing:
        sys.exit("flight_export: %d successful battle(s) of %s have no hadur.log or no truth bullets, so the table would be partial: %s"
                 % (len(missing), arm, ", ".join(missing[:5])))
    if not n:
        sys.exit("flight_export: no flight: check mov.plan-trace=1 and the truth logs on %s" % arm)
    if summary:
        with open(summary, "w") as s:
            s.write("# Flight export (%s, arm %s)\n\n%d flights from %d opponents; %d priced; %d hits (%.1f%%).\n\n"
                    "The table is `%s` (gzip, tab separated; columns: %s).\n" % (
                        os.path.basename(work.rstrip("/")), arm, n, len(opps), priced, hits, 100.0 * hits / n,
                        os.path.basename(out), ", ".join(COLS)))
    print("flight_export: %d flights, %d priced, %d hits, %d opponents -> %s" % (n, priced, hits, len(opps), out))


if __name__ == "__main__":
    main()
