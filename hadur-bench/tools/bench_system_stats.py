#!/usr/bin/env python3
"""Bench volume, merged-PR and live-result series for docs/bench-system.md.

Run from the repository root (full history, not a shallow clone):
    python3 hadur-bench/tools/bench_system_stats.py
Writes docs/bench-system/*.tsv and *.png.
"""
import collections, datetime as dt, os, re, subprocess
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
import matplotlib.dates as mdates

OUT = "docs/bench-system"
LOCAL = "docs/bench/local"

def git(*a):
    return subprocess.run(["git", *a], capture_output=True, text=True, check=True).stdout

def d(s):
    return dt.date.fromisoformat(s)

# ---- battles per report (same method as hadur-bench/battle-count.md) ----
added = {}
for blk in git("log", "--diff-filter=A", "--name-only", "--format=@@%ad", "--date=short", "--", LOCAL).split("@@")[1:]:
    ls = blk.strip().split("\n")
    for f in ls[1:]:
        if f:
            added[f] = ls[0]

seen_tables = set()

def report_battles(t):
    lines = t.split("\n")
    for i, l in enumerate(lines):
        if l.startswith("|") and re.search(r"\|\s*Battles\s*\|", l) and re.match(r"\|\s*Arm\s*\|", l):
            hdr = [c.strip() for c in l.strip("|").split("|")]
            j = hdr.index("Battles"); s = 0; k = i + 2
            while k < len(lines) and lines[k].startswith("|"):
                c = [x.strip() for x in lines[k].strip("|").split("|")]
                try: s += int(re.match(r"[\d,]+", c[j]).group(0).replace(",", ""))  # "2424 of 2424" -> 2424
                except (AttributeError, ValueError, IndexError): pass
                k += 1
            key = "\n".join(lines[i:k])
            if key in seen_tables:   # a re-render or screen copy of a run already counted
                return 0
            seen_tables.add(key)
            return s
    # Single-run reports: one line per played run; an identical line repeated in a file is a copy of the full report.
    lines_ = {m.group(0): int(m.group(1).replace(",", "")) for m in re.finditer(r"Skipped turns: \d+ over ([\d,]+) battles", t)}
    return sum(lines_.values())

bat = collections.defaultdict(lambda: collections.Counter())
for fn in sorted(os.listdir(LOCAL), key=lambda f: (added.get(f"{LOCAL}/{f}", ""), f)):
    if not fn.endswith(".md"): continue
    p = f"{LOCAL}/{fn}"
    day = added.get(p)
    if not day or os.path.isdir(p): continue
    DERIVED = re.search(r"pooled|gate|pick|combined|half[12]", fn)  # read battles that are already in another report
    t = open(p, errors="ignore").read()
    cloud = bool(re.search(r"\b4 (?:logical )?cores", t))
    pc = bool(re.search(r"Threadripper|\b(24|32|48|64) logical cores", t))
    host = "cloud" if cloud and not pc else "pc" if pc else "unstated"
    n = report_battles(t)
    if DERIVED and re.search(r"\|\s*Arm\s*\|", t): n = 0
    bat[day][host] += n

# ---- merged PRs per day by what they touched ----
def bucket(files):
    c = set()
    for f in files:
        if "/src/main/" in f and f.startswith(("hadur-core", "hadur-robot")): c.add("hadur")
        elif re.match(r"(deise|eveimear|jaylexi|saor|twinsaor|sepia|sanara|sanaro|kaizen)/", f) and "/src/main/" in f: c.add("other")
        elif f.startswith("hadur-bench/"): c.add("tooling")
        elif f.startswith(("docs/bench/", "data/")): c.add("results")
        else: c.add("docs")
    for k in ("hadur", "other", "tooling", "results", "docs"):
        if k in c: return k
prs = collections.defaultdict(collections.Counter)
for blk in git("log", "--first-parent", "-m", "--name-only", "--format=@@%ad", "--date=short").split("@@")[1:]:
    ls = blk.strip("\n").split("\n")
    prs[ls[0]][bucket([x for x in ls[1:] if x])] += 1

# ---- releases from the README rank-history table ----
rel = []
for l in open("README.md"):
    m = re.match(r"\| (3\.\d+(?:\.\d+)?) \| (\d{4}-\d\d-\d\d) \| \*{0,2}([\d.]+)\*{0,2} \|[^|]*\| \*{0,2}(\d+)(?:st|nd|rd|th)", l)
    if m: rel.append((m.group(1), d(m.group(2)), float(m.group(3)), int(m.group(4))))

days = sorted(set(bat) | set(prs))
with open(f"{OUT}/daily.tsv", "w") as f:
    f.write("day\tbattles_pc\tbattles_cloud\tbattles_unstated\tpr_hadur\tpr_other\tpr_tooling\tpr_results\tpr_docs\n")
    for day in days:
        b, p = bat[day], prs[day]
        f.write("\t".join(str(x) for x in [day, b["pc"], b["cloud"], b["unstated"], p["hadur"], p["other"], p["tooling"], p["results"], p["docs"]]) + "\n")
with open(f"{OUT}/releases.tsv", "w") as f:
    f.write("version\tdate\tlive_aps\tlive_rank\tbattles_since_prev\thadur_prs_since_prev\n")

start = d("2026-10-06")
D = [d(x) for x in days if d(x) >= start]
def series(fn):
    return [fn(x.isoformat()) for x in D]
cum = {h: [] for h in ("pc", "cloud", "unstated")}
acc = collections.Counter()
for x in D:
    for h in cum:
        acc[h] += bat[x.isoformat()][h]; cum[h].append(acc[h])
cumpr = []; a = 0
for x in D:
    a += prs[x.isoformat()]["hadur"]; cumpr.append(a)

# per-release intervals
rel = [r for r in rel if r[1] >= start]
rows = []
for i, r in enumerate(rel):
    prev = rel[i - 1][1] if i else start
    b = sum(sum(bat[x.isoformat()].values()) for x in D if prev < x <= r[1])
    n = sum(prs[x.isoformat()]["hadur"] for x in D if prev < x <= r[1])
    rows.append((r, b, n))
with open(f"{OUT}/releases.tsv", "a") as f:
    for r, b, n in rows:
        f.write(f"{r[0]}\t{r[1]}\t{r[2]}\t{r[3]}\t{b}\t{n}\n")

plt.rcParams.update({"font.size": 9, "axes.spines.top": False})
C = {"pc": "#3b6ea5", "cloud": "#d9822b", "unstated": "#aaaaaa", "aps": "#2a9d5c", "rank": "#a23b72"}

# 1 cumulative battles + PRs
fig, ax = plt.subplots(figsize=(9, 4.5))
ax.stackplot(D, [cum["pc"], cum["cloud"], cum["unstated"]], colors=[C["pc"], C["cloud"], C["unstated"]], labels=["PC", "cloud boxes", "host not stated"], alpha=.9)
ax.set_ylabel("battles in run reports (cumulative)")
ax2 = ax.twinx(); ax2.plot(D, cumpr, color="black", lw=1.6, label="merged PRs touching Hadur's code")
ax2.set_ylabel("merged Hadur-code PRs (cumulative)"); ax2.spines["top"].set_visible(False)
h1, l1 = ax.get_legend_handles_labels(); h2, l2 = ax2.get_legend_handles_labels()
ax.legend(h1 + h2, l1 + l2, loc="upper left", frameon=False)
ax.xaxis.set_major_formatter(mdates.DateFormatter("%d %b")); ax.set_title("Bench volume and Hadur-code PRs since 6 Oct")
fig.tight_layout(); fig.savefig(f"{OUT}/volume.png", dpi=130); plt.close(fig)

# 2 APS + rank by release date with cumulative battles
fig, ax = plt.subplots(figsize=(9, 4.5))
rd = [r[1] for r, _, _ in rows]
ax.plot(rd, [r[2] for r, _, _ in rows], "o-", color=C["aps"])
for r, _, _ in rows: ax.annotate(r[0], (r[1], r[2]), textcoords="offset points", xytext=(0, 6), ha="center", fontsize=7)
ax.set_ylabel("live 1v1 APS (first read)", color=C["aps"])
ax2 = ax.twinx(); ax2.step(rd, [r[3] for r, _, _ in rows], "s--", where="mid", color=C["rank"], ms=4)
ax2.invert_yaxis(); ax2.set_ylabel("live 1v1 rank (1 at top)", color=C["rank"]); ax2.spines["top"].set_visible(False)
ax3 = ax.twinx(); ax3.spines["right"].set_position(("axes", 1.12)); ax3.spines["top"].set_visible(False)
ax3.plot(D, [x / 1000 for x in [cum["pc"][i] + cum["cloud"][i] + cum["unstated"][i] for i in range(len(D))]], color="#888", lw=1)
ax3.set_ylabel("cumulative battles (thousands)", color="#666")
ax.xaxis.set_major_formatter(mdates.DateFormatter("%d %b")); ax.set_title("Live APS and rank per release against bench volume")
fig.tight_layout(); fig.savefig(f"{OUT}/aps-rank-versions.png", dpi=130); plt.close(fig)

# 3 per-release: battles and Hadur PRs vs APS change
import statistics as st
pairs = []
# 3.18 is a first read from a single client (its code is 3.18.1's); same-day releases carry no interval.
# Compare 3.18.1 with 3.17 and skip 3.8/3.8.5 (the start of the window).
use = [r for r in rows if r[0][0] not in ("3.8", "3.8.5", "3.18")]
for i in range(1, len(use)):
    prev = use[i - 1]
    b = use[i][1] + (rows[[x[0][0] for x in rows].index("3.18")][1] if use[i][0][0] == "3.18.1" else 0)
    n = use[i][2] + (rows[[x[0][0] for x in rows].index("3.18")][2] if use[i][0][0] == "3.18.1" else 0)
    pairs.append((use[i][0][0], b, n, use[i][0][2] - prev[0][2]))
fig, axs = plt.subplots(1, 2, figsize=(9, 4))
for ax, k, lab in ((axs[0], 1, "battles reported since previous release"), (axs[1], 2, "Hadur-code PRs merged since previous release")):
    x = [p[k] for p in pairs]; y = [p[3] for p in pairs]
    ax.scatter(x, y, color=C["aps"])
    for p in pairs: ax.annotate(p[0], (p[k], p[3]), textcoords="offset points", xytext=(3, 3), fontsize=7)
    ax.axhline(0, color="#999", lw=.8); ax.set_xlabel(lab); ax.set_ylabel("live APS change vs previous release")
def corr(x, y):
    mx, my = st.mean(x), st.mean(y)
    sx = sum((a - mx) ** 2 for a in x) ** .5; sy = sum((b - my) ** 2 for b in y) ** .5
    return sum((a - mx) * (b - my) for a, b in zip(x, y)) / (sx * sy)
cb = corr([p[1] for p in pairs], [p[3] for p in pairs]); cp = corr([p[2] for p in pairs], [p[3] for p in pairs])
fig.suptitle(f"Per-release effort against live APS change (r = {cb:.2f} battles, {cp:.2f} PRs, n = {len(pairs)})")
fig.tight_layout(); fig.savefig(f"{OUT}/effort-vs-aps.png", dpi=130); plt.close(fig)

# 4 cumulative battles vs APS correlation
cb_at = []
for r, b, n in rows:
    cb_at.append(sum(sum(bat[x.isoformat()].values()) for x in D if x <= r[1]))
ca = corr(cb_at, [r[2] for r, _, _ in rows])
with open(f"{OUT}/summary.txt", "w") as f:
    tot = collections.Counter()
    for x in D:
        tot.update(bat[x.isoformat()])
    f.write(f"battles since {start}: {dict(tot)} total {sum(tot.values())}\n")
    f.write(f"corr(release APS change, battles since prev) = {cb:.2f}; (.., Hadur PRs since prev) = {cp:.2f}; corr(APS, cumulative battles) = {ca:.2f}; n_releases={len(rows)}\n")
    pt = collections.Counter()
    for x in prs.values(): pt.update(x)
    f.write(f"PRs all time: {dict(pt)} total {sum(pt.values())}\n")
print(open(f"{OUT}/summary.txt").read())
