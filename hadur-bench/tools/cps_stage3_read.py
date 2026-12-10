#!/usr/bin/env python3
"""CPS stage 3 truth read: cheap plans and price shrinkage, from plan-trace logs already on disk (no battles).

  python3 tools/cps_stage3_read.py WORK PLAN_ARM OUT.md [--ctrl CTRL_ARM]

WORK is a bench out dir whose PLAN_ARM ran with mov.plan-trace=1 and truth logs (e.g. the pc-plan-floor-price work dir,
arm pla). Per flight (one enemy bullet) it keeps every PLN record of the wave:
  price      the chosen plan's price at the last record before the bullet passed (as tools/plan_price.py);
  replaced   whether the plan's origin changed during the flight (an incumbent replaced) or one plan held;
  end stop   no PLN record in the flight's last 4 ticks: the surf took the stop (a stop returns before the trace);
  stopfrac   the truth log's share of the flight we stood still (tools/bullet_rows.py);
  support    proxies for the data behind the density read (n is not traced): the flight's index in its battle
             (enemy bullets seen so far) and the round.
Reads:
  1. flights priced under 0.05 against the rest: hit rate by stop v move, by distance at fire, by incumbent kept v replaced;
  2. price-v-hit by support band, and a shrinkage sweep price' = (n*price + k*prior)/(n + k) with n = flights seen so
     far in the battle and prior = the battle's mean chosen price so far: for each k, the hit rate of the cheapest
     decile by price' and the rank AUC of price' for hits (lower price' should mean fewer hits).
"""
import argparse, bisect, collections, csv, glob, os, subprocess, sys, tempfile

def key_name(o): return o.replace(" ", "_")

def load_ok(work):
    p = os.path.join(work, "arms.tsv")
    if not os.path.exists(p): return None
    ok = set()
    for r in csv.DictReader(open(p), delimiter="\t"):
        if r["ok"].lower() in ("1", "true"): ok.add((key_name(r["opponent"]), r["seed"], r["arm"]))
    return ok

def bullets(work):
    here = os.path.dirname(os.path.abspath(__file__))
    with tempfile.TemporaryDirectory() as tmp:
        out = os.path.join(tmp, "b.tsv")
        subprocess.run([sys.executable, os.path.join(here, "bullet_rows.py"), work, out], check=True, stdout=subprocess.DEVNULL)
        rows = {}
        with open(out) as bf:
            ix = {h: i for i, h in enumerate(bf.readline().rstrip("\n").split("\t"))}
            for line in bf:
                f = line.rstrip("\n").split("\t")
                rows[(f[ix["arm"]], f[ix["opp"]], f[ix["seed"]], int(f[ix["round"]]), int(f[ix["t0"]]))] = dict(
                    hit=f[ix["why"]] == "hit", dist=float(f[ix["dist"]]), stopfrac=float(f[ix["stopfrac"]]),
                    flight=int(f[ix["flight"]]))
        return rows

def stop_records(log):
    """(round, waveFireTime) -> list of (time, stopDanger, bestPlanPrice): the ticks the stop won (STP records, logged since
    the stop trace; older logs have none)."""
    recs = collections.defaultdict(list)
    for line in open(log, errors="replace"):
        p = line.rstrip("\n").split(",")
        if len(p) == 7 and p[2] == "STP":
            try: recs[(int(p[0]), int(p[4]))].append((int(p[3]), float(p[5]), float(p[6])))
            except ValueError: pass
    return recs

def plan_records(log):
    """(round, waveFireTime) -> list of (time, origin, price, steady) in log order."""
    recs = collections.defaultdict(list)
    for line in open(log, errors="replace"):
        p = line.rstrip("\n").split(",")
        if len(p) >= 14 and p[2] == "PLN":
            try: recs[(int(p[0]), int(p[4]))].append((int(p[3]), int(p[5]), float(p[12]), float(p[13])))
            except ValueError: pass
    return recs

def band(v, edges):
    return bisect.bisect_right(edges, v)

def auc(scores, labels):
    """P(score of a hit > score of a miss): above 0.5 means higher price, more hits (as it should)."""
    pairs = sorted(zip(scores, labels))
    npos = sum(labels); nneg = len(labels) - npos
    if not npos or not nneg: return float("nan")
    rank_sum = 0.0; i = 0
    while i < len(pairs):
        j = i
        while j < len(pairs) and pairs[j][0] == pairs[i][0]: j += 1
        r = (i + j + 1) / 2.0
        rank_sum += r * sum(1 for k in range(i, j) if pairs[k][1])
        i = j
    return (rank_sum - npos * (npos + 1) / 2.0) / (npos * nneg)

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("work"); ap.add_argument("plan"); ap.add_argument("out")
    a = ap.parse_args()
    ok = load_ok(a.work); bl = bullets(a.work)
    F = []
    dirs = sorted(glob.glob(os.path.join(a.work, "battles", "*-%s" % a.plan)))
    # one build wrote every log of the arm: if any log holds an STP record, a battle with none simply had no stop win
    stp_build = any(stop_records(os.path.join(d, "hadur.log")) for d in dirs if os.path.exists(os.path.join(d, "hadur.log")))
    for d in sorted(glob.glob(os.path.join(a.work, "battles", "*-%s" % a.plan))):
        name, seed, _ = os.path.basename(d).rsplit("-", 2)
        if ok is not None and (name, seed, a.plan) not in ok: continue
        log = os.path.join(d, "hadur.log")
        if not os.path.exists(log): continue
        recs = plan_records(log); stops = stop_records(log)
        has_stp = bool(stops) or stp_build
        battle = []
        for (rnd, wave) in sorted(set(recs) | set(stops)):
            rs = recs.get((rnd, wave)) or []
            if not rs and not stops.get((rnd, wave)): continue
            b = next((bl[(a.plan, name, seed, rnd, wave + k)] for k in (0, -1, 1) if (a.plan, name, seed, rnd, wave + k) in bl), None)
            if not b: continue
            arrive = wave + b["flight"]
            # a flight the stop won on every traced tick has STP records only: no chosen-plan price, and it ended on the stop
            last = rs[-1] if rs else (max(stops[(rnd, wave)])[0], 0, None, None)
            battle.append(dict(rnd=rnd, wave=wave, price=last[2], steady=last[3], replaced=len({r[1] for r in rs}) > 1,
                               endstop=(not rs) or arrive - last[0] > 4, moves=len(rs), stops=len(stops.get((rnd, wave), ())),
                               laststop=(max(stops[(rnd, wave)])[0] if stops.get((rnd, wave)) else None), has_stp=has_stp,
                               stopgap=sum(x[2] - x[1] for x in stops.get((rnd, wave), ())), hit=b["hit"], dist=b["dist"], stopfrac=b["stopfrac"]))
        battle.sort(key=lambda f: (f["rnd"], f["wave"]))
        tot = 0.0; seen = 0
        for f in battle:
            f["n"] = seen
            if f["price"] is None: f["prior"] = None; continue
            f["prior"] = tot / seen if seen else f["price"]; tot += f["price"]; seen += 1
        F.extend(battle)
    FA = F; F = [f for f in FA if f["price"] is not None]
    if not F: sys.exit("cps_stage3_read: no priced flight: check mov.plan-trace=1 on %s and the truth logs" % a.plan)
    out = ["# CPS stage 3 truth read (%s, %d flights)\n" % (a.plan, len(F))]
    def row(lab, fs):
        if len(fs) < 30: return "| %s | %d | | | |" % (lab, len(fs))
        return "| %s | %d | %.1f%% | %.4f | %.1f%% |" % (lab, len(fs), 100.0 * len(fs) / len(F),
            sum(f["price"] for f in fs) / len(fs), 100.0 * sum(f["hit"] for f in fs) / len(fs))
    cheap = [f for f in F if f["price"] < 0.05]; rest = [f for f in F if f["price"] >= 0.05]
    out.append("## 1. Cheap flights (price < 0.05) against the rest\n")
    out.append("| cut | flights | share of all | mean price | hit rate |\n|---|---:|---:|---:|---:|")
    out.append(row("all cheap", cheap)); out.append(row("all >= 0.05", rest))
    for lab, fn in (("ended on the stop", lambda f: f["endstop"]), ("ended moving", lambda f: not f["endstop"]),
                    ("stood still >= 30% of flight", lambda f: f["stopfrac"] >= 0.3), ("stood still < 30%", lambda f: f["stopfrac"] < 0.3),
                    ("dist < 300", lambda f: f["dist"] < 300), ("dist 300-500", lambda f: 300 <= f["dist"] < 500), ("dist >= 500", lambda f: f["dist"] >= 500),
                    ("incumbent kept all flight", lambda f: not f["replaced"]), ("incumbent replaced", lambda f: f["replaced"])):
        out.append(row("cheap, " + lab, [f for f in cheap if fn(f)]))
        out.append(row(">=0.05, " + lab, [f for f in rest if fn(f)]))
    out.append("\n## 2. Price v hit by data support (proxy: enemy bullets seen so far in the battle)\n")
    out.append("| support | price band | flights | mean price | hit rate |\n|---|---|---:|---:|---:|")
    sedges = [100, 400, 1000]; slab = ["<100", "100-400", "400-1000", ">=1000"]
    pedges = [0.03, 0.05, 0.1, 0.3]; plab = ["<0.03", "0.03-0.05", "0.05-0.1", "0.1-0.3", ">=0.3"]
    for si, sl in enumerate(slab):
        for pi, pl in enumerate(plab):
            fs = [f for f in F if band(f["n"], sedges) == si and band(f["price"], pedges) == pi]
            if len(fs) >= 30:
                out.append("| %s | %s | %d | %.4f | %.1f%% |" % (sl, pl, len(fs), sum(f["price"] for f in fs) / len(fs), 100.0 * sum(f["hit"] for f in fs) / len(fs)))
    out.append("\n## 3. Shrinkage sweep: price' = (n*price + k*prior)/(n + k)\n")
    out.append("| k | AUC of price' for hits | hit rate, cheapest decile by price' | hit rate, dearest decile |\n|---:|---:|---:|---:|")
    labels = [f["hit"] for f in F]
    for k in (0, 1, 2, 4, 8, 12, 24, 50, 100):
        sc = [(f["n"] * f["price"] + k * f["prior"]) / (f["n"] + k) if f["n"] + k > 0 else f["price"] for f in F]
        order = sorted(range(len(F)), key=lambda i: sc[i]); m = len(F) // 10
        lo = [labels[i] for i in order[:m]]; hi = [labels[i] for i in order[-m:]]
        out.append("| %d | %.4f | %.1f%% | %.1f%% |" % (k, auc(sc, labels), 100.0 * sum(lo) / max(1, len(lo)), 100.0 * sum(hi) / max(1, len(hi))))
    if any(f["has_stp"] for f in FA):
        G = [f for f in FA if f["has_stp"]]
        out.append("\n## 4. Stop ticks from the trace (STP records; flights with a plan or stop record)\n")
        out.append("| cut | flights | hit rate | mean price |\n|---|---:|---:|---:|")
        def srow(lab, fs):
            if len(fs) < 30: return "| %s | %d | | |" % (lab, len(fs))
            pr = [f["price"] for f in fs if f["price"] is not None]
            return "| %s | %d | %.1f%% | %s |" % (lab, len(fs), 100.0 * sum(f["hit"] for f in fs) / len(fs), "%.4f" % (sum(pr) / len(pr)) if pr else "n/a")
        for lab, fn in (("no stop tick", lambda f: f["stops"] == 0), ("stop share 0-30%", lambda f: 0 < f["stops"] < 0.3 * (f["stops"] + f["moves"])),
                        ("stop share 30-70%", lambda f: 0.3 * (f["stops"] + f["moves"]) <= f["stops"] <= 0.7 * (f["stops"] + f["moves"])),
                        ("stop share > 70%", lambda f: f["stops"] > 0.7 * (f["stops"] + f["moves"]))):
            out.append(srow(lab, [f for f in G if fn(f)]))
        for lo, hi in ((0, 0.05), (0.05, 0.3), (0.3, 9e9)):
            fs = [f for f in G if f["stops"] and f["price"] is not None and lo <= f["price"] < hi]
            out.append(srow("stopped flights, plan price %.2f-%s" % (lo, "up" if hi > 9e8 else "%.2f" % hi), fs))
        sg = [f for f in G if f["stops"]]
        if sg: out.append("\nMean over stop ticks of (best candidate's raw price minus the stop's raw price; negative when the stop won only through the retained plan or the floor): %.4f" % (sum(f["stopgap"] for f in sg) / sum(f["stops"] for f in sg)))
    open(a.out, "w").write("\n".join(out) + "\n")
    print("flights", len(F))

if __name__ == "__main__":
    main()
