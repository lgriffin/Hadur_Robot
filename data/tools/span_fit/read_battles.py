import sys, glob, os, csv, math, collections
roots = sys.argv[1:]
# two-sided 95% points of Student's t by degrees of freedom
T = {1: 12.71, 2: 4.303, 3: 3.182, 4: 2.776, 5: 2.571, 6: 2.447, 7: 2.365, 8: 2.306, 9: 2.262, 10: 2.228, 11: 2.201}
hit = collections.defaultdict(dict); share = collections.defaultdict(dict); skips = collections.defaultdict(list)
for d in sorted(x for k, root in enumerate(roots) for x in glob.glob(os.path.join(root, "battles", "*"))):
    f = os.path.join(d, "result.csv")
    if not os.path.exists(f): continue
    rob, seed, arm = os.path.basename(d).rsplit("-", 2)
    seed = os.path.dirname(os.path.dirname(d)) + ":" + seed
    r = list(csv.DictReader(open(f)))
    if not r or r[0]["ok"] != "true": continue
    r = r[0]
    hit[rob][(arm, seed)] = 100 * float(r["ourHitRate"])
    s, t = float(r["score"]), float(r["theirScore"])
    share[rob][(arm, seed)] = 100 * s / (s + t)
    skips[arm].append(float(r["skippedTurns"]))
arms = ["own", "plain", "copy", "bb"]
def mean(x): return sum(x) / len(x)
def ci(x):
    m = mean(x); n = len(x)
    if n < 2: return m, float("nan")
    sd = math.sqrt(sum((v - m) ** 2 for v in x) / (n - 1))
    return m, T.get(n - 1, 2.0) * sd / math.sqrt(n)
for label, M in (("our hit rate, points", hit), ("score share", share)):
    print("\n## " + label)
    print("| robot | n | " + " | ".join(arms) + " | own-plain | own-copy | own-bb | plain-copy |")
    print("|---|---|" + "---|" * 8)
    pooled = collections.defaultdict(list)
    for rob in sorted(M):
        seeds = sorted(set(s for a, s in M[rob]))
        row = [rob, str(min(sum((a, s) in M[rob] for s in seeds) for a in arms))]
        for a in arms:
            v = [M[rob][(a, s)] for s in seeds if (a, s) in M[rob]]
            row.append("%.2f" % mean(v) if v else "-")
        for a, b in (("own", "plain"), ("own", "copy"), ("own", "bb"), ("plain", "copy")):
            dd = [M[rob][(a, s)] - M[rob][(b, s)] for s in seeds if (a, s) in M[rob] and (b, s) in M[rob]]
            if dd:
                row.append("%+.2f" % mean(dd)); pooled[(a, b)].append((rob, mean(dd)))
            else: row.append("-")
        print("| " + " | ".join(row) + " |")
    for (a, b), v in pooled.items():
        v = [x for r, x in v]
        m, h = ci(v)
        print("%s - %s over %d robots: %+.2f, 95%% interval %+.2f to %+.2f" % (a, b, len(v), m, m - h, m + h))
    for (a, b), v0 in pooled.items():
        v = [x for r, x in v0 if "PinkPanther" not in r and "NeuralPremier" not in r]
        if len(v) > 1 and len(v) != len(v0):
            m, h = ci(v); print("  unseen only, %s - %s over %d robots: %+.2f, 95%% interval %+.2f to %+.2f" % (a, b, len(v), m, m - h, m + h))
print("\nskipped turns a battle: " + ", ".join("%s %.1f" % (a, mean(skips[a])) for a in arms if skips[a]))
