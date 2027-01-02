#!/usr/bin/env python3
"""Reads the runs of tools/knn_growth.sh (BENCH-692) into a report and the JSON the Hadak page plays back.

    knn_growth_read.py RUNDIR --md OUT.md --json OUT.json

Per setting and size: the median over the runs of each engine's search and add time, with the lowest and highest
run. It also states, by computation, what held in every run: answers matching, and the smallest size from which
each Hadak engine beat the tree in every run. Standard library only.
"""
import argparse
import collections
import csv
import glob
import json
import os
import re
import statistics as st

ENGINES = ("current-kdtree", "index-128", "scan-double")
SHAPES = {"11_100_": ("Gun-like", 11, 100), "9_35_": ("Surf-like", 9, 35)}


def read_host(d):
    h = {}
    p = os.path.join(d, "host.txt")
    if os.path.exists(p):
        for line in open(p, encoding="utf-8"):
            if "=" in line:
                k, v = line.rstrip("\n").split("=", 1)
                h[k] = v
    return h


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("rundir")
    ap.add_argument("--md", required=True)
    ap.add_argument("--json", required=True)
    a = ap.parse_args()
    host = read_host(a.rundir)
    defvec = int(host.get("default_max_vector_size_bytes", "0") or 0)
    groups = collections.defaultdict(list)
    for f in sorted(glob.glob(os.path.join(a.rundir, "*.tsv"))):
        m = re.match(r"(\d+_\d+_\d+)-v(\d+)-r(\d+)-(fwd|rev)\.tsv$", os.path.basename(f))
        if not m:
            continue
        rows = list(csv.DictReader(open(f), delimiter="\t"))
        groups[(m.group(1), int(m.group(2)))].append([
            dict(size=int(r["size"]), engine=r["engine"], add_us=float(r["add_us_each"]),
                 search_us=float(r["search_us"]), match=r["answers_match"] == "true") for r in rows])
    if not groups:
        raise SystemExit("no runs in " + a.rundir)
    configs, md = [], []
    md.append("# Reference tree against Hadak as the store grows, on this machine\n")
    md.append("CPU: %s. %s logical processors. %s. Java: %s. Default MaxVectorSize: %s bytes. Built from commit %s; engines from %s."
              % (host.get("cpu", "?"), host.get("logical_processors", "?"), host.get("os", "?"), host.get("java", "?"),
                 host.get("default_max_vector_size_bytes", "?"), host.get("commit", "?"), host.get("source_commit", "?")))
    md.append("\nEach setting is run in fresh JVMs, one at a time, alternating fill order. A cell is the median of the runs, the lowest and highest in brackets.\n")
    for (shape, vec), runs in sorted(groups.items()):
        kind = [v for k, v in SHAPES.items() if shape.startswith(k)][0]
        bits = vec * 8
        label = "%s: %d axes, k %d, %s" % (kind[0], kind[1], kind[2],
                ("%d-bit vectors (JVM default on this host)" % bits) if vec == defvec else ("vectors limited to %d bits" % bits))
        cid = "%s-%d" % (kind[0].split("-")[0].lower(), bits)
        configs.append(dict(id=cid, label=label, dims=kind[1], k=kind[2], vec=vec, runs=runs))
        by = collections.defaultdict(list)
        for run in runs:
            for r in run:
                by[(r["size"], r["engine"])].append(r)
        sizes = sorted({k[0] for k in by})
        allmatch = all(r["match"] for run in runs for r in run)
        md.append("\n## %s (%d runs)\n" % (label, len(runs)))
        md.append("Answers matched the full scan at every size in every run: **%s**.\n" % ("yes" if allmatch else "NO"))
        md.append("| samples | tree us/search | blocks us/search | scan us/search | blocks / tree | tree us/add | blocks us/add |")
        md.append("|---:|---:|---:|---:|---:|---:|---:|")

        def cell(v):
            return "%.0f [%.0f-%.0f]" % (st.median(v), min(v), max(v))

        def cell2(v):
            return "%.2f [%.2f-%.2f]" % (st.median(v), min(v), max(v))
        worst = {}
        for n in sizes:
            t, b, s = [[r["search_us"] for r in by[(n, e)]] for e in ENGINES]
            ta, ba = [[r["add_us"] for r in by[(n, e)]] for e in (ENGINES[0], ENGINES[1])]
            ratio = [x / y for x, y in zip(b, t)]
            sratio = [x / y for x, y in zip(s, t)]
            worst[n] = (max(ratio), max(sratio))
            md.append("| %d | %s | %s | %s | %.2f [%.2f-%.2f] | %s | %s |" % (n, cell(t), cell(b), cell(s), st.median(ratio), min(ratio), max(ratio), cell2(ta), cell2(ba)))
        for i, name in ((0, "Hadak blocks"), (1, "Hadak scan")):
            from_size = None
            for n in reversed(sizes):
                if worst[n][i] < 1.0:
                    from_size = n
                else:
                    break
            md.append("\n%s beat the tree in every run from %s samples up." % (name, "%d" % from_size if from_size else "no size"))
    md.append("")
    open(a.md, "w", encoding="utf-8").write("\n".join(md))
    meta = dict(host="%s, %s logical processors, %s, %s" % (host.get("cpu", "?"), host.get("logical_processors", "?"), host.get("os", "?"), host.get("java", "?")),
                date=host.get("started", "")[:10], source="master one commit before the KdTree removal (34d1ba54^): hadak-bench baseline KdTreeBackend and Hadak Store, through their public calls",
                method="Same samples added in the same order to each engine, same 40 queries per size, scales random per axis. Search time is the median of 15 rounds after 5 warm-ups inside one run. Each setting was run %s times in fresh JVMs, one at a time, alternating the fill and timing order; cells are the median of the runs with the lowest and highest in brackets. Answers: the k distances of each engine against the scan, tolerance 1e-9." % host.get("runs", "?"),
                engines={"current-kdtree": "Reference tree (Rednaxela's KdTree, as Hadur carried it)", "index-128": "Hadak with a block directory, 128-sample blocks (what the robot ran)", "scan-double": "Hadak column store scanned whole"})
    json.dump(dict(meta=meta, configs=configs), open(a.json, "w"), indent=0)


if __name__ == "__main__":
    main()
