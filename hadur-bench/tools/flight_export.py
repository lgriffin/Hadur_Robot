#!/usr/bin/env python3
"""Flight export: one row per enemy bullet of a plan-trace run, for the offline danger scorer (no battles).

  python3 tools/flight_export.py WORK PLAN_ARM OUT.tsv.gz [SUMMARY.md]

WORK is a bench out dir whose PLAN_ARM ran with mov.plan-trace=1 and truth logs (e.g. work/pc-plan-stp-scan, arm pla).
Per flight it joins tools/bullet_rows.py (what the bullet did and where we stood) with the plan trace (what price the surf
put on its chosen path), the same join tools/cps_stage3_read.py makes, and writes the columns a scorer needs:
  opp seed round wave   the bullet's id (wave = the tick it was fired)
  n                     the flight's index in its battle (enemy bullets seen so far: the data support proxy)
  price steady          the chosen plan's price at the last record before the bullet passed; and its steady flag
  hit                   1 if the bullet hit us
  dist power            enemy distance at fire, bullet power
  lat adv vel           our lateral and advancing velocity and speed at fire
  wall                  our distance to the nearest wall at fire
  sincerev              ticks since our last reversal at fire
  flight                bullet flight time
  stopfrac              the share of the flight we stood still
  endstop moves stops   no plan record in the flight's last 4 ticks (the surf took the stop); plan records; stop ticks
Flights with no chosen-plan price (the stop won every traced tick) keep an empty price and endstop 1.
"""
import collections, csv, glob, gzip, os, subprocess, sys, tempfile

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import cps_stage3_read as c

COLS = "opp seed round wave n price steady hit dist power lat adv vel wall sincerev flight stopfrac endstop moves stops".split()


def bullet_table(work):
    here = os.path.dirname(os.path.abspath(__file__))
    with tempfile.TemporaryDirectory() as tmp:
        out = os.path.join(tmp, "b.tsv")
        subprocess.run([sys.executable, os.path.join(here, "bullet_rows.py"), work, out], check=True, stdout=subprocess.DEVNULL)
        rows = {}
        for r in csv.DictReader(open(out), delimiter="\t"):
            rows[(r["arm"], r["opp"], r["seed"], int(r["round"]), int(r["t0"]))] = r
        return rows


def export(work, arm, bl=None):
    """Yield one dict per flight, battle by battle, flights in firing order."""
    ok = c.load_ok(work)
    bl = bullet_table(work) if bl is None else bl
    for d in sorted(glob.glob(os.path.join(work, "battles", "*-%s" % arm))):
        name, seed, _ = os.path.basename(d).rsplit("-", 2)
        if ok is not None and (name, seed, arm) not in ok:
            continue
        log = os.path.join(d, "hadur.log")
        if not os.path.exists(log):
            continue
        recs = c.plan_records(log)
        stops = c.stop_records(log)
        battle = []
        for (rnd, wave) in sorted(set(recs) | set(stops)):
            rs = recs.get((rnd, wave)) or []
            if not rs and not stops.get((rnd, wave)):
                continue
            b = next((bl[(arm, name, seed, rnd, wave + k)] for k in (0, -1, 1) if (arm, name, seed, rnd, wave + k) in bl), None)
            if not b:
                continue
            flight = int(b["flight"])
            arrive = wave + flight
            last = rs[-1] if rs else None
            battle.append(dict(
                opp=name, seed=seed, round=rnd, wave=wave,
                price="" if last is None else "%.5f" % last[2], steady="" if last is None else "%.3f" % last[3],
                hit=1 if b["why"] == "hit" else 0, dist=b["dist"], power=b["pow"], lat=b["lat"], adv=b["adv"], vel=b["vel"],
                wall=b["wall"], sincerev=b["sincerev"], flight=flight, stopfrac=b["stopfrac"],
                endstop=1 if (last is None or arrive - last[0] > 4) else 0, moves=len(rs), stops=len(stops.get((rnd, wave), ()))))
        battle.sort(key=lambda f: (f["round"], f["wave"]))
        for i, f in enumerate(battle):
            f["n"] = i
            yield f


def main():
    if len(sys.argv) < 4:
        sys.exit(__doc__)
    work, arm, out = sys.argv[1:4]
    summary = sys.argv[4] if len(sys.argv) > 4 else None
    n = priced = hits = 0
    opps = collections.Counter()
    op = gzip.open if out.endswith(".gz") else open
    with op(out, "wt", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(COLS)
        for fl in export(work, arm):
            w.writerow([fl[k] for k in COLS])
            n += 1; hits += fl["hit"]; priced += fl["price"] != ""; opps[fl["opp"]] += 1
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
