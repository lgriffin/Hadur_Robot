#!/usr/bin/env python3
"""BENCH-620: writes the files of the pc-surf card (plans/pc-surf.queue and its arms, line and panel files).

The card tries per-robot switches that are already in the code on the four live surfers that read lowest on the PC
(Saguaro 1.1.4, DrussGT 4.0.0, Incognito 1.1, Ogi v1) and reads Pris 0.92 at master and its A/A copy. Each robot gets
its own arms: master, and every switch of the table below that no ledger row names for that robot. Stage 1 runs those
arms on 16 seeds and credits nothing; tools/room_select.py then takes the best two arms of each robot to stage 2,
which reads them on 48 fresh seeds against master and its A/A copy. Run: python3 tools/surf_card.py (from
hadur-bench); the output is committed.
"""
import os
import sys

V = "3.27.1"
ROBOTS = [  # key, name, jar
    ("saguaro", "oog.mega.saguaro.Saguaro 1.1.4", "oog.mega.saguaro.Saguaro_1.1.4.jar"),
    ("drussgt", "jk.mega.DrussGT 4.0.0", "jk.mega.DrussGT_4.0.0.jar"),
    ("incognito", "frst.Incognito 1.1", "frst.Incognito_1.1.jar"),
    ("ogi", "cz.libors.Ogi v1", "cz.libors.Ogi_v1.jar"),
]
PRIS = ("pris", "darkcanuck.Pris 0.92", "darkcanuck.Pris_0.92.jar")
# suffix, label, line (None: the shot-dodge planner entry, built by sdplanlist), robots it applies to
ARMS = [
    ("sf1", "peak-k", "gun.peak-k=5", ["ogi"]),
    ("sf2", "pass", "gun.pass=1", ["ogi"]),
    ("sf3", "stop-go", "mov.stop-go=2,mov.stop-go-adapt=1", ["saguaro", "incognito"]),
    ("sf4", "dist 450", "mov.dist=450", ["incognito"]),
    ("sf5", "cruise", "mov.cruise=1.5", ["saguaro", "incognito", "ogi"]),
    ("sf6", "faim", "mov.faim=8,mov.faim-key=2", ["saguaro", "drussgt", "incognito", "ogi"]),
    ("sf7", "plan surf", "mov.plan=257,mov.plan-margin=0.1", ["saguaro", "drussgt", "incognito", "ogi"]),
    ("sf8", "head-on", "mov.head-on=1", ["drussgt"]),
    ("sf9", "reverse prior", "mov.rev-prior=8", ["saguaro", "drussgt"]),
    ("sf10", "ported power", "mov.ref-pow=1", ["incognito"]),
    ("sp2", "planner", None, ["drussgt"]),
]
S1_SEEDS, S1_BASE = 16, 4640000
S2_SEEDS, S2_BASE = 48, 4650000
PRIS_SEEDS, PRIS_BASE = 12, 4660000
NAME = dict((k, n) for k, n, _ in ROBOTS)


def arm_row(sfx):
    return "%s | hadur117.Hadur %s%s | bisect/hadur117.Hadur_%s%s.jar" % ("a" + sfx, V, sfx, V, sfx)


def write(path, text):
    with open(path, "w") as f:
        f.write(text)


def main():
    os.makedirs("plans", exist_ok=True)
    write("panel-surf.txt", "# BENCH-620 pc-surf: the four robots, in fetch-opponents set form (name | role | jar).\n" +
          "".join("%s | surf | %s\n" % (n, j) for _, n, j in ROBOTS))
    write("panel-surf-pris.txt", "# BENCH-620 pc-surf: Pris 0.92, read at master and its A/A copy only (name | role | jar).\n%s | surf-pris | %s\n" % (PRIS[1], PRIS[2]))
    write("plans/pc-surf-pris.arms", "# pc-surf (BENCH-620) Pris arms: c master %s and aa its A/A copy.\nc | hadur117.Hadur %s | bisect/hadur117.Hadur_%s.jar\naa | hadur117.Hadur %saa | bisect/hadur117.Hadur_%saa.jar\n" % (V, V, V, V, V))
    for sfx, label, line, robots in ARMS:
        if line is None:
            write("plans/linesurf-%s-lines.txt" % sfx, "# BENCH-620 pc-surf: shot-dodge planner entries (build-ablation.sh sdplanlist), one robot a line.\n" +
                  "".join("-1 %s\n" % NAME[r] for r in robots))
        else:
            write("plans/linesurf-%s-lines.txt" % sfx, "# BENCH-620 pc-surf: %s (build-ablation.sh cfglist), one robot a line.\n" % label +
                  "".join("%s %s\n" % (line, NAME[r]) for r in robots))
    head = ["# %s arms: c master %s, aa its A/A copy." % ("pc-surf", V),
            "c | hadur117.Hadur %s | bisect/hadur117.Hadur_%s.jar" % (V, V),
            "aa | hadur117.Hadur %saa | bisect/hadur117.Hadur_%saa.jar" % (V, V)]
    for key, name, _ in ROBOTS:
        rows = [head[1]] + [arm_row(s) for s, _, _, rb in ARMS if key in rb]
        write("plans/pc-surf-s1-%s.arms" % key, "# pc-surf (BENCH-620) stage-1 arms for %s: master and every switch not yet read on it that can act on it.\n" % name + "\n".join(rows) + "\n")
    cells = sum(len(rb) for _, _, _, rb in ARMS)
    s1 = (cells + len(ROBOTS)) * S1_SEEDS
    s2 = len(ROBOTS) * 4 * S2_SEEDS
    q = []
    q.append("# pc-surf (BENCH-620): switches already in the code, tried on the four live surfers that read lowest on the PC (Saguaro 1.1.4, DrussGT 4.0.0, Incognito 1.1, Ogi v1), in two stages on one card, with a master and A/A read of Pris 0.92 added.")
    q.append("# Robots (panel-surf.txt): " + ", ".join(n for _, n, _ in ROBOTS) + "; Pris 0.92 (panel-surf-pris.txt) is read at master and copy only, 12 seeds from %d." % PRIS_BASE)
    q.append("# Switches (plans/linesurf-*-lines.txt, one arm each): " + "; ".join("%s = %s" % (l, ("`%s`" % ln) if ln else "shot-dodge planner entry") for _, l, ln, _ in ARMS) + ".")
    q.append("# Each robot runs only the switches that no ledger row names for that robot and that are not already in its shipped line; %d robot-switch cells in all, 5 to 6 a robot. Left out on purpose: switches read on that robot or on similar surfers (the fq, lock-break, view-learn, cover and peak-k lines, the ported power on Saguaro, the hard distance pins on Saguaro and DrussGT, the shield and race start)." % cells)
    q.append("# Stage 1 (filter, credits nothing): per robot, master and its switches (plans/pc-surf-s1-<robot>.arms), %d seeds from %d: %d battles." % (S1_SEEDS, S1_BASE, s1))
    q.append("# Selection rule, fixed here (tools/room_select.py): a robot's two switches with the largest mean lead over master on its paired seeds go to stage 2, each only with a mean lead of 0.5 share points or more and at least 14 of the %d pairs finished; a robot with no such switch drops out." % S1_SEEDS)
    q.append("# Stage 2 (the only stage that counts): the picks and master and its A/A copy, %d fresh seeds from %d: at most %d battles." % (S2_SEEDS, S2_BASE, s2))
    q.append("# Bank rule, fixed here for at most 8 tests (4 robots x 2 switches): a switch holds on a robot when its mean lead is 1.0 share points or more and its two-sided 99% Student t low end on the paired differences is above zero against master and against the A/A copy, with skips under 60 and the opponent's skipped turns per 1,000 not risen with the switch (tools/host_level.py). A switch with no real gain passes one control 0.5% of the time and must pass both, so at most 0.04 false holders over the 8 tests. tools/hold_read.py --all-arms --conf 0.99 --min-lead 1.0 --max-skips 60 prints both low ends for every stage-2 switch into the results PR. Master and its copy in stage 2 are also the current score of each robot on the PC.")
    q.append("# Size: 248 live-match + %d stage 1 + up to %d stage 2 + %d for Pris = up to %d battles. These robots are learners and slower than the pc-room set, so read the rate at 300 to 650 battles an hour: %.1f to %.1f hours; the cut is stage 2, which has at most %d battles." % (s1, s2, 2 * PRIS_SEEDS, 248 + s1 + s2 + 2 * PRIS_SEEDS, (248 + s1 + s2 + 2 * PRIS_SEEDS) / 650.0, (248 + s1 + s2 + 2 * PRIS_SEEDS) / 300.0, s2))
    q.append("# Runs after pc-room (no robot overlap with it, pc-lines-zs or pc-close-fire).")
    q.append("# Why it should win: these four are the lowest live pairings that carry no line for most of the switches below (live 3.27.1 on the PC: Saguaro 63.6 to 71.8, DrussGT 64.5 to 66.3, Incognito 65.5 to 67.9, Ogi 67.4), and each switch below is in the code, has held on a robot of the same kind (the planner, plan surf, faim, stop-go, head-on, reverse prior, peak-k, pass, ported power) and has not been read on the robot it is tried on.")
    q.append("# Stop rules (docs/bench/watch.md): each bench step halts on 30 failed battles, an arm scoring nothing in 8, 60+ skipped turns a battle over the last 24 on the switch arms or no battle in 30 minutes. ALERT opens an issue for the owner on any stop.")
    q.append("# A rerun needs a new work directory and new seeds (the bench resumes finished battles by seed index and jar digest; --fresh resets queue state only).")
    q.append("#")
    q.append("# Steps for the PC session (needs master without these lines yet):")
    q.append("#   git checkout master; git pull")
    q.append("#   cd hadur-bench")
    q.append("#   .\\queue.ps1 run pc-surf --fresh")
    q.append("#")
    q.append("set V = %s" % V)
    q.append("set P = --parallel 16 --no-truth-log --failed-ok")
    q.append("set C = --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 2G")
    q.append("set W = work/pc-surf")
    q.append("set OUT = ../docs/bench/local")
    q.append("set ALERT = lgriffin")
    q.append("")
    builds = " && ".join(
        ("SHOT_DODGE_PLAN=plans/linesurf-%s-lines.txt bash ./build-ablation.sh sdplanlist" % s) if ln is None
        else ("CONFIG=plans/linesurf-%s-lines.txt CONFIG_SUFFIX=%s bash ./build-ablation.sh cfglist" % (s, s))
        for s, _, ln, _ in ARMS)
    tests = " && ".join("test -f bisect/hadur117.Hadur_${V}%s.jar" % s for s, _, _, _ in ARMS)
    q.append("prep | git checkout -q master && mkdir -p bisect work ${W} && (cd .. && mvn -q -DskipTests package) && cp ../hadur-robot/target/hadur117.Hadur_${V}.jar bisect/ && bash ./build-ablation.sh aa && %s && %s && bash tools/fetch_live_jar.sh && ./fetch-opponents.sh --set panel-r31.txt && ./fetch-opponents.sh --set livematch-bb.txt && test -f opponents/kc.mega.BeepBoop_2.0.jar && ./fetch-opponents.sh --set panel-surf.txt && ./fetch-opponents.sh --set panel-surf-pris.txt" % (builds, tests))
    q.append("")
    q.append("livematch | ./bench-top20.sh ${C} ${P} --set panel-r31.txt --seeds 4 --seed-base 24340 --arms plans/livematch.arms --out ${W}-livematch --label pc-surf-livematch --shuffle-jobs && python3 tools/live_match.py ${W}-livematch/arms.tsv --out ${OUT}/pc-surf-livematch.md")
    q.append("  after: prep")
    q.append("  watch: field=1217")
    q.append("  stop: fails 30")
    q.append("  stop: dead 8")
    q.append("  stop: stall 30m")
    q.append("")
    prev = "livematch"
    for key, name, _ in ROBOTS:
        n_arms = sum(1 for _, _, _, rb in ARMS if key in rb)
        q.append("s1%s | grep -F -e '%s |' panel-surf.txt > ${W}/%s.set && ./bench-top20.sh ${C} ${P} --set ${W}/%s.set --seeds %d --seed-base %d --arms plans/pc-surf-s1-%s.arms --out ${W}-s1-%s --label pc-surf-s1-%s --shuffle-jobs" % (key, name, key, key, S1_SEEDS, S1_BASE, key, key, key))
        q.append("  after: %s" % prev)
        q.append("  watch: field=1")
        q.append("  stop: fails 30")
        q.append("  stop: dead 8")
        q.append("  stop: skips 60 over 24 arms %s" % " ".join("a" + s for s, _, _, rb in ARMS if key in rb))
        q.append("  stop: stall 30m")
        q.append("")
        prev = "s1" + key
    for key, name, _ in ROBOTS:
        q.append("pick%s | python3 tools/room_select.py ${W}-s1-%s/arms.tsv --arms plans/pc-surf-s1-%s.arms --control c --seeds %d --min-pairs 14 --min-lead 0.5 --take 2 --out-arms ${W}/%s-s2.arms --out-tsv ${OUT}/pc-surf-%s-stage1.tsv" % (key, key, key, S1_SEEDS, key, key))
        q.append("  after: s1%s" % ROBOTS[-1][0])
        q.append("")
    prev = "pick" + ROBOTS[-1][0]
    for key, name, _ in ROBOTS:
        q.append("s2%s | ([ ! -s ${W}/%s-s2.arms ] || ./bench-top20.sh ${C} ${P} --set ${W}/%s.set --seeds %d --seed-base %d --arms ${W}/%s-s2.arms --out ${W}-s2-%s --label pc-surf-s2-%s --shuffle-jobs)" % (key, key, key, S2_SEEDS, S2_BASE, key, key, key))
        q.append("  after: %s" % prev)
        q.append("  watch: field=1")
        q.append("  stop: fails 30")
        q.append("  stop: dead 8")
        q.append("  stop: skips 60 over 24 arms c aa %s" % " ".join("?a" + s for s, _, _, _ in ARMS))
        q.append("  stop: stall 30m")
        q.append("")
        prev = "s2" + key
    q.append("pris | ./bench-top20.sh ${C} ${P} --set panel-surf-pris.txt --seeds %d --seed-base %d --arms plans/pc-surf-pris.arms --out ${W}-pris --label pc-surf-pris --shuffle-jobs" % (PRIS_SEEDS, PRIS_BASE))
    q.append("  after: %s" % prev)
    q.append("  watch: field=1")
    q.append("  stop: fails 30")
    q.append("  stop: dead 8")
    q.append("  stop: skips 60 over 24 arms c aa")
    q.append("  stop: stall 30m")
    q.append("")
    prev = "pris"
    each = lambda body: "for r in %s; do [ ! -s ${W}/$r-s2.arms ] || { %s; } || exit 1; done" % (" ".join(k for k, _, _ in ROBOTS), body)
    q.append("read | " + " && ".join([
        "for r in %s; do [ -s ${W}/$r-s2.arms ] || { echo \"no switch went to stage 2 on $r\" > ${OUT}/pc-surf-$r-hold.md; echo \"no stage 2 on $r\" > ${OUT}/pc-surf-$r-host.md; : | gzip -c > ${OUT}/pc-surf-$r-arms.tsv.gz; }; done" % " ".join(k for k, _, _ in ROBOTS),
        each("python3 tools/room_select.py --count ${W}-s2-$r/arms.tsv --arms ${W}/$r-s2.arms --seeds %d --min-ok 44" % S2_SEEDS),
        each("gzip -c ${W}-s2-$r/arms.tsv > ${OUT}/pc-surf-$r-arms.tsv.gz"),
        each("python3 tools/hold_read.py ${W}-s2-$r/arms.tsv --all-arms --conf 0.99 --min-lead 1.0 --max-skips 60 --control c --copy aa --out ${OUT}/pc-surf-$r-hold.md"),
        each("(python3 tools/host_level.py ${W}-s2-$r --control c --out ${OUT}/pc-surf-$r-host.md || test $? -eq 2)"),
        each("python3 tools/verdict.py ${OUT}/pc-surf-$r-hold.md ${OUT}/pc-surf-$r-host.md"),
        "python3 ../data/tools/multiarm.py ${W}-pris/arms.tsv --require-aa --battle-sd 4 --out ${OUT}/pc-surf-pris-multiarm.md",
        "head -1 ${OUT}/pc-surf-saguaro-stage1.tsv > ${OUT}/pc-surf-stage1-all.tsv && for r in %s; do tail -n +2 ${OUT}/pc-surf-$r-stage1.tsv >> ${OUT}/pc-surf-stage1-all.tsv; done" % " ".join(k for k, _, _ in ROBOTS)]))
    q.append("  after: pris")
    q.append("")
    q.append("pr | bash tools/open_results_pr.sh claude/pc-surf-results \"Per-robot switches on Saguaro, DrussGT, Incognito and Ogi, and Pris at master: stage-1 screen and stage-2 read v master and its A/A copy\" ${OUT}/pc-surf-livematch.md ${OUT}/pc-surf-stage1-all.tsv ${OUT}/pc-surf-pris-multiarm.md " + " ".join("${OUT}/pc-surf-%s-hold.md ${OUT}/pc-surf-%s-arms.tsv.gz ${OUT}/pc-surf-%s-host.md" % (k, k, k) for k, _, _ in ROBOTS))
    q.append("  after: read")
    write("plans/pc-surf.queue", "\n".join(q) + "\n")
    print("%d cells, stage 1 %d battles, stage 2 up to %d" % (cells, s1, s2))


if __name__ == "__main__":
    sys.exit(main())
