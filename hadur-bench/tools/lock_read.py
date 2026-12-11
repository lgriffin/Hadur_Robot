#!/usr/bin/env python3
"""After-hit excess: does a gun that just landed hits land the next heavy bullets more often than its own average? (read-only, no battles)

Usage: python3 tools/lock_read.py ROWS.tsv[.gz] [--arms c aa] [--min-power 1.5] [--last 6] [--out F] [--per-robot F]

ROWS is tools/bullet_rows.py output (columns arm opp seed round t0 why pow dist wall; a hit is why == hit) or a flight
export (columns opp seed round wave hit power dist wall; arm optional). A battle's bullets are ordered by fire tick within
each round. A heavy bullet (power at least --min-power) is in the AFTER state when at least one of the previous --last heavy
bullets of that round hit us, and in the AFTER2 state when at least two did. The excess of a state is its hit rate minus the
rate of the BASE (the other heavy bullets) of the same opponent, taken inside distance x wall strata and weighted by the
state's count in each stratum, so a corner or a close range that simply goes badly does not read as a lock. Per arm the
read prints the pooled excess in hit-rate points with a 95% interval over opponents (t interval of the per-opponent excess),
the number of opponents with a positive excess, and the share of heavy bullets in each state.
"""
import argparse, collections, csv, gzip, math, sys

T95 = {1: 12.706, 2: 4.303, 3: 3.182, 4: 2.776, 5: 2.571, 6: 2.447, 7: 2.365, 8: 2.306, 9: 2.262, 10: 2.228, 11: 2.201,
       12: 2.179, 13: 2.160, 14: 2.145, 15: 2.131, 16: 2.120, 17: 2.110, 18: 2.101, 19: 2.093, 20: 2.086, 21: 2.080,
       22: 2.074, 23: 2.069, 24: 2.064, 25: 2.060, 26: 2.056, 27: 2.052, 28: 2.048, 29: 2.045, 30: 2.042}
DIST = (300.0, 450.0)
WALL = (60.0, 120.0)


def band(x, cuts):
    return sum(x >= c for c in cuts)


def opener(path):
    return gzip.open(path, "rt") if path.endswith(".gz") else open(path)


def load(path, arms, min_power):
    """{(arm, opp): {(seed, round): [(t, hit, stratum)]}} for heavy bullets."""
    out = collections.defaultdict(lambda: collections.defaultdict(list))
    with opener(path) as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if arms and "arm" not in r:
                sys.exit("lock_read: --arms %s given but the input has no arm column (a flight export is one arm already)" % arms)
            arm = r.get("arm", "all")
            if arms and arm not in arms:
                continue
            power = float(r.get("pow") or r.get("power") or 0)
            if power < min_power:
                continue
            hit = int(r["hit"]) if "hit" in r else int(r["why"] == "hit")
            t = int(r.get("t0") or r["wave"])
            try:
                stratum = (band(float(r["dist"]), DIST), band(float(r["wall"]), WALL))
            except (KeyError, ValueError):
                stratum = (0, 0)
            try:
                flight = int(float(r["flight"])) if hit else 0
            except (KeyError, ValueError):
                flight = 0
            out[(arm, r["opp"])][(r["seed"], int(r["round"]))].append((t, hit, stratum, flight))
    return out


def read_opp(rounds, last):
    """(counts per state, excess per state) for one opponent. State 0 base, 1 after >=1, 2 after >=2 hits."""
    cell = collections.defaultdict(lambda: [[0, 0], [0, 0], [0, 0]])  # stratum -> state -> [n, hits]
    n_all = 0
    for seq in rounds.values():
        seq.sort()
        for i, (t, hit, st, _) in enumerate(seq):
            # A hit only counts once it has landed when this bullet is fired (its fire tick plus flight time);
            # inputs with no flight column treat a hit as landing at its fire tick.
            prev = sum(h for pt, h, _, fl in seq[max(0, i - last):i] if h and pt + fl < t)
            s = 2 if prev >= 2 else 1 if prev >= 1 else 0
            c = cell[st]
            if s == 0:
                c[0][0] += 1; c[0][1] += hit
            if s >= 1:
                c[1][0] += 1; c[1][1] += hit
            if s >= 2:
                c[2][0] += 1; c[2][1] += hit
            n_all += 1
    res = {}
    for k in (1, 2):
        num = den = 0.0
        n_state = 0
        for st, c in cell.items():
            if c[k][0] and c[0][0]:
                num += c[k][0] * (c[k][1] / c[k][0] - c[0][1] / c[0][0])
                den += c[k][0]
            n_state += c[k][0]
        res[k] = (num / den if den else None, n_state, int(den))
    return n_all, res


def interval(xs):
    n = len(xs)
    if n < 2:
        return None
    m = sum(xs) / n
    sd = math.sqrt(sum((x - m) ** 2 for x in xs) / (n - 1))
    t = T95.get(n - 1, 1.96 + 2.4 / (n - 1)) if n - 1 <= 30 else 1.96 + 2.4 / (n - 1)
    h = t * sd / math.sqrt(n)
    return m, m - h, m + h


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("rows")
    ap.add_argument("--arms", nargs="*")
    ap.add_argument("--min-power", type=float, default=1.5)
    ap.add_argument("--last", type=int, default=6)
    ap.add_argument("--out")
    ap.add_argument("--per-robot")
    a = ap.parse_args()
    data = load(a.rows, a.arms, a.min_power)
    lines = []
    per = []
    for arm in sorted({k[0] for k in data}):
        ex = {1: [], 2: []}
        share = {1: 0, 2: 0}
        total = 0
        for (ar, opp), rounds in sorted(data.items()):
            if ar != arm:
                continue
            n_all, res = read_opp(rounds, a.last)
            total += n_all
            for k in (1, 2):
                if res[k][0] is not None and res[k][2] >= 30:
                    ex[k].append(res[k][0] * 100)
                share[k] += res[k][1]
            per.append((arm, opp, n_all, res[1][0], res[1][2], res[2][0], res[2][2]))
        for k in (1, 2):
            iv = interval(ex[k])
            if not iv and len(ex[k]) == 1:
                iv = (ex[k][0], float("nan"), float("nan"))  # one opponent: no interval
            if iv:
                lines.append("%s after>=%d hit in last %d heavy: excess %+.2f points (%+.2f..%+.2f) over %d opponents, %d positive, %.0f%% of %d heavy bullets" % (
                    arm, k, a.last, iv[0], iv[1], iv[2], len(ex[k]), sum(x > 0 for x in ex[k]), 100.0 * share[k] / max(total, 1), total))
    text = "\n".join(lines)
    print(text)
    if a.out:
        open(a.out, "w").write(text + "\n")
    if a.per_robot:
        with open(a.per_robot, "w") as f:
            f.write("arm\topp\theavy\texcess1\tn1\texcess2\tn2\n")
            for p in per:
                f.write("\t".join("" if v is None else ("%.4f" % v if isinstance(v, float) else str(v)) for v in p) + "\n")


if __name__ == "__main__":
    main()
