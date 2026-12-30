#!/usr/bin/env python3
"""BENCH-619: writes the files of the pc-room card (plans/pc-room.queue and its arms, line and panel files).

The card tries per-robot switches that are already in the code on ten robots where a rival's lead over us was
shown on fresh seeds. Each robot gets its own arms: master, and every switch of the table below that has not
been read on that robot and can act on it. Stage 1 runs those arms on 16 seeds and credits nothing;
tools/room_select.py then takes the best two arms of each robot to stage 2, which reads them on 48 fresh seeds
against master and its A/A copy. Run: python3 tools/room_card.py (from hadur-bench); the output is committed.
"""
import os
import sys

V = "3.27.1"
ROBOTS = [  # key, name, jar
    ("geomancy", "synapse.Geomancy 15", "synapse.Geomancy_15.jar"),
    ("oldmanxp", "cf.OldMan.OldManXP 0.1", "cf.OldMan.OldManXP_0.1.jar"),
    ("festis", "strider.Festis 1.2.1", "strider.Festis_1.2.1.jar"),
    ("cinnamon", "dans.Cinnamon 1.2", "dans.Cinnamon_1.2.jar"),
    ("nan", "non.mega.NaN 0.1", "non.mega.NaN_0.1.jar"),
    ("mirror", "stelo.Mirror 1.1", "stelo.Mirror_1.1.jar"),
    ("mimic", "mn.micro.perceptual.Mimic 1.0.0", "mn.micro.perceptual.Mimic_1.0.0.jar"),
    ("swim", "ntc.Swim 0.9", "ntc.Swim_0.9.jar"),
    ("samekh", "nat.Samekh 0.4", "nat.Samekh_0.4.jar"),
    ("wavesurferpg", "suh.mega.WaveSurferPG 1.06", "suh.mega.WaveSurferPG_1.06.jar"),
]
# suffix, label, line (None: the shot-dodge planner entry, built by sdplanlist), robots it applies to
ARMS = [
    ("rm1", "peak-k", "gun.peak-k=5", ["geomancy", "oldmanxp", "festis", "cinnamon", "nan", "mirror", "mimic", "swim", "samekh"]),
    ("rm2", "cover", "gun.cover=3,gun.cover-keep=0.5", ["geomancy", "festis", "cinnamon", "nan", "mirror", "mimic", "swim", "wavesurferpg"]),
    ("rm3", "cover+peak-k", "gun.cover=3,gun.cover-keep=0.5,gun.peak-k=5", ["geomancy", "festis", "cinnamon", "nan", "mirror", "mimic", "swim", "wavesurferpg"]),
    ("rm4", "pass", "gun.pass=1", ["geomancy", "festis", "cinnamon", "mirror", "mimic", "samekh"]),
    ("rm5", "stop-go", "mov.stop-go=2,mov.stop-go-adapt=1", ["oldmanxp", "festis", "cinnamon", "mimic", "wavesurferpg"]),
    ("rm6", "dist 450", "mov.dist=450", ["mimic", "samekh"]),
    ("rm7", "dist 600", "mov.dist=600", ["mimic", "samekh"]),
    ("rm8", "cruise", "mov.cruise=1.5", ["geomancy", "festis", "cinnamon", "nan", "mirror", "mimic", "samekh"]),
    ("rm9", "faim", "mov.faim=8,mov.faim-key=2", ["geomancy", "oldmanxp", "festis", "cinnamon", "nan", "mirror", "mimic", "swim", "samekh", "wavesurferpg"]),
    ("rm10", "plan surf", "mov.plan=257,mov.plan-margin=0.1", ["geomancy", "oldmanxp", "festis", "cinnamon", "nan", "mirror", "mimic", "swim", "samekh"]),
    ("rm11", "head-on", "mov.head-on=1", ["geomancy", "oldmanxp", "festis", "cinnamon", "nan", "mirror", "mimic", "swim", "wavesurferpg"]),
    ("sp2", "planner", None, ["geomancy", "oldmanxp", "nan", "mirror", "mimic", "swim", "wavesurferpg"]),
]
S1_SEEDS, S1_BASE = 16, 4620000
S2_SEEDS, S2_BASE = 48, 4630000
NAME = dict((k, n) for k, n, _ in ROBOTS)


def arm_row(sfx):
    return "%s | hadur117.Hadur %s%s | bisect/hadur117.Hadur_%s%s.jar" % ("a" + sfx, V, sfx, V, sfx)


def write(path, text):
    with open(path, "w") as f:
        f.write(text)


def main():
    os.makedirs("plans", exist_ok=True)
    write("panel-room.txt", "# BENCH-619 pc-room: the ten robots, in fetch-opponents set form (name | role | jar).\n" +
          "".join("%s | room | %s\n" % (n, j) for _, n, j in ROBOTS))
    for sfx, label, line, robots in ARMS:
        if line is None:
            write("plans/lineroom-%s-lines.txt" % sfx, "# BENCH-619 pc-room: shot-dodge planner entries (build-ablation.sh sdplanlist), one robot a line.\n" +
                  "".join("-1 %s\n" % NAME[r] for r in robots))
        else:
            write("plans/lineroom-%s-lines.txt" % sfx, "# BENCH-619 pc-room: %s (build-ablation.sh cfglist), one robot a line.\n" % label +
                  "".join("%s %s\n" % (line, NAME[r]) for r in robots))
    head = ["# %s arms: c master %s, aa its A/A copy." % ("pc-room", V),
            "c | hadur117.Hadur %s | bisect/hadur117.Hadur_%s.jar" % (V, V),
            "aa | hadur117.Hadur %saa | bisect/hadur117.Hadur_%saa.jar" % (V, V)]
    for key, name, _ in ROBOTS:
        rows = [head[1]] + [arm_row(s) for s, _, _, rb in ARMS if key in rb]
        write("plans/pc-room-s1-%s.arms" % key, "# pc-room (BENCH-619) stage-1 arms for %s: master and every switch not yet read on it that can act on it.\n" % name + "\n".join(rows) + "\n")
    cells = sum(len(rb) for _, _, _, rb in ARMS)
    s1 = (cells + len(ROBOTS)) * S1_SEEDS
    s2 = len(ROBOTS) * 4 * S2_SEEDS
    q = []
    q.append("# pc-room (BENCH-619): switches already in the code, tried on ten robots where a rival's lead over us held on fresh seeds, in two stages on one card.")
    q.append("# Robots (panel-room.txt): " + ", ".join(n for _, n, _ in ROBOTS) + ".")
    q.append("# Switches (plans/lineroom-*-lines.txt, one arm each): " + "; ".join("%s = %s" % (l, ("`%s`" % ln) if ln else "shot-dodge planner entry") for _, l, ln, _ in ARMS) + ".")
    q.append("# Each robot runs only the switches that have not been read on it (a ledger row naming the robot and the switch) and that can act on it (not already in its shipped line); %d robot-switch cells in all, 1 to 12 a robot." % cells)
    q.append("# Stage 1 (filter, credits nothing): per robot, master and its switches (plans/pc-room-s1-<robot>.arms), %d seeds from %d: %d battles." % (S1_SEEDS, S1_BASE, s1))
    q.append("# Selection rule, fixed here (tools/room_select.py): a robot's two switches with the largest mean lead over master on its paired seeds go to stage 2, each only with a mean lead of 0.5 share points or more and at least 14 of the %d pairs finished; a robot with no such switch drops out." % S1_SEEDS)
    q.append("# Stage 2 (the only stage that counts): the picks and master and its A/A copy, %d fresh seeds from %d: at most %d battles." % (S2_SEEDS, S2_BASE, s2))
    q.append("# Bank rule, fixed here for at most 20 tests (10 robots x 2 switches): a switch holds on a robot when its mean lead is 1.0 share points or more and its one-sided 99.5% low end (a two-sided 99% Student t on the paired differences) is above zero against master and against the A/A copy, with skips under 60 and the opponent's skipped turns per 1,000 not risen with the switch (tools/host_level.py). A switch with no real gain passes one control 0.5% of the time and must pass both, so at most 0.1 false holders over the 20 tests; a holder is expected to be real. tools/hold_read.py --all-arms --conf 0.99 prints both low ends for every stage-2 switch into the results PR.")
    q.append("# Size: 248 live-match + %d stage 1 + up to %d stage 2 = up to %d battles. At the pc-lines-zs rate (4,872 battles in 7 to 8 hours, about 650 an hour) that is %.1f hours; the pair robots (Samekh, WaveSurferPG) are the slowest and the cut is at stage 2, which has at most %d battles, so the card stays near 6 hours." % (s1, s2, 248 + s1 + s2, (248 + s1 + s2) / 650.0, s2))
    q.append("# Runs after pc-lines-zs (its robots, 227 with no config line and nine direct, include none of these ten: checked against panel-lines-zs.txt and panel-lines-zs-direct.txt, and its arm is the reverse prior, which is not in this card).")
    q.append("# Why it should win: ledger rows show a rival ahead on each of these robots (Saguaro v master on fresh seeds: Geomancy +6.9, Festis, Cinnamon, NaN, Mirror, OldManXP, Mimic, Swim, Samekh, WaveSurferPG), and the pair, planner, cover, peak-k and pass switches held on older robots of the same kind (gun.peak-k on PulsarMax and Roborio, cover on Raven, Tomcat and Nene, pass on AdvancedEFD, the planner on Electron) while each of these ten has had only some of them read.")
    q.append("# Stop rules (docs/bench/watch.md): each bench step halts on 30 failed battles, an arm scoring nothing in 8, 60+ skipped turns a battle over the last 24 on the switch arms or no battle in 30 minutes. ALERT opens an issue for the owner on any stop.")
    q.append("# A rerun needs a new work directory and new seeds (the bench resumes finished battles by seed index and jar digest; --fresh resets queue state only).")
    q.append("#")
    q.append("# Steps for the PC session (needs master without these lines yet):")
    q.append("#   git checkout master; git pull")
    q.append("#   cd hadur-bench")
    q.append("#   .\\queue.ps1 run pc-room --fresh")
    q.append("#")
    q.append("set V = %s" % V)
    q.append("set P = --parallel 16 --no-truth-log --failed-ok")
    q.append("set C = --skip-build --skip-fetch --rounds 35 --cpu-constant live --child-heap 2G")
    q.append("set W = work/pc-room")
    q.append("set OUT = ../docs/bench/local")
    q.append("set ALERT = lgriffin")
    q.append("")
    builds = " && ".join(
        ("SHOT_DODGE_PLAN=plans/lineroom-%s-lines.txt bash ./build-ablation.sh sdplanlist" % s) if ln is None
        else ("CONFIG=plans/lineroom-%s-lines.txt CONFIG_SUFFIX=%s bash ./build-ablation.sh cfglist" % (s, s))
        for s, _, ln, _ in ARMS)
    tests = " && ".join("test -f bisect/hadur117.Hadur_${V}%s.jar" % s for s, _, _, _ in ARMS)
    q.append("prep | git checkout -q master && mkdir -p bisect work ${W} && (cd .. && mvn -q -DskipTests package) && cp ../hadur-robot/target/hadur117.Hadur_${V}.jar bisect/ && bash ./build-ablation.sh aa && %s && %s && bash tools/fetch_live_jar.sh && ./fetch-opponents.sh --set panel-r31.txt && ./fetch-opponents.sh --set livematch-bb.txt && test -f opponents/kc.mega.BeepBoop_2.0.jar && ./fetch-opponents.sh --set panel-room.txt" % (builds, tests))
    q.append("")
    q.append("livematch | ./bench-top20.sh ${C} ${P} --set panel-r31.txt --seeds 4 --seed-base 24300 --arms plans/livematch.arms --out ${W}-livematch --label pc-room-livematch --shuffle-jobs && python3 tools/live_match.py ${W}-livematch/arms.tsv --out ${OUT}/pc-room-livematch.md")
    q.append("  after: prep")
    q.append("  watch: field=1217")
    q.append("  stop: fails 30")
    q.append("  stop: dead 8")
    q.append("  stop: stall 30m")
    q.append("")
    prev = "livematch"
    for key, name, _ in ROBOTS:
        n_arms = sum(1 for _, _, _, rb in ARMS if key in rb)
        q.append("s1%s | grep -F -e '%s |' panel-room.txt > ${W}/%s.set && ./bench-top20.sh ${C} ${P} --set ${W}/%s.set --seeds %d --seed-base %d --arms plans/pc-room-s1-%s.arms --out ${W}-s1-%s --label pc-room-s1-%s --shuffle-jobs" % (key, name, key, key, S1_SEEDS, S1_BASE, key, key, key))
        q.append("  after: %s" % prev)
        q.append("  watch: field=1")
        q.append("  stop: fails 30")
        q.append("  stop: dead 8")
        q.append("  stop: skips 60 over 24 arms %s" % " ".join("a" + s for s, _, _, rb in ARMS if key in rb))
        q.append("  stop: stall 30m")
        q.append("")
        prev = "s1" + key
    for key, name, _ in ROBOTS:
        q.append("pick%s | python3 tools/room_select.py ${W}-s1-%s/arms.tsv --arms plans/pc-room-s1-%s.arms --control c --seeds %d --min-pairs 14 --min-lead 0.5 --take 2 --out-arms ${W}/%s-s2.arms --out-tsv ${OUT}/pc-room-%s-stage1.tsv" % (key, key, key, S1_SEEDS, key, key))
        q.append("  after: s1%s" % ROBOTS[-1][0])
        q.append("")
    prev = "pick" + ROBOTS[-1][0]
    for key, name, _ in ROBOTS:
        q.append("s2%s | ([ ! -s ${W}/%s-s2.arms ] || ./bench-top20.sh ${C} ${P} --set ${W}/%s.set --seeds %d --seed-base %d --arms ${W}/%s-s2.arms --out ${W}-s2-%s --label pc-room-s2-%s --shuffle-jobs)" % (key, key, key, S2_SEEDS, S2_BASE, key, key, key))
        q.append("  after: %s" % prev)
        q.append("  watch: field=1")
        q.append("  stop: fails 30")
        q.append("  stop: dead 8")
        q.append("  stop: skips 60 over 24 arms c aa %s" % " ".join("?a" + s for s, _, _, _ in ARMS))
        q.append("  stop: stall 30m")
        q.append("")
        prev = "s2" + key
    each = lambda body: "for r in %s; do [ ! -s ${W}/$r-s2.arms ] || { %s; } || exit 1; done" % (" ".join(k for k, _, _ in ROBOTS), body)
    q.append("read | " + " && ".join([
        "for r in %s; do [ -s ${W}/$r-s2.arms ] || { echo \"no switch went to stage 2 on $r\" > ${OUT}/pc-room-$r-hold.md; echo \"no stage 2 on $r\" > ${OUT}/pc-room-$r-host.md; : | gzip -c > ${OUT}/pc-room-$r-arms.tsv.gz; }; done" % " ".join(k for k, _, _ in ROBOTS),
        each("python3 tools/room_select.py --count ${W}-s2-$r/arms.tsv --arms ${W}/$r-s2.arms --seeds %d --min-ok 44" % S2_SEEDS),
        each("gzip -c ${W}-s2-$r/arms.tsv > ${OUT}/pc-room-$r-arms.tsv.gz"),
        each("python3 tools/hold_read.py ${W}-s2-$r/arms.tsv --all-arms --conf 0.99 --min-lead 1.0 --max-skips 60 --control c --copy aa --out ${OUT}/pc-room-$r-hold.md"),
        each("(python3 tools/host_level.py ${W}-s2-$r --control c --out ${OUT}/pc-room-$r-host.md || test $? -eq 2)"),
        each("python3 tools/verdict.py ${OUT}/pc-room-$r-hold.md ${OUT}/pc-room-$r-host.md"),
        "head -1 ${OUT}/pc-room-geomancy-stage1.tsv > ${OUT}/pc-room-stage1-all.tsv && for r in %s; do tail -n +2 ${OUT}/pc-room-$r-stage1.tsv >> ${OUT}/pc-room-stage1-all.tsv; done" % " ".join(k for k, _, _ in ROBOTS)]))
    q.append("  after: s2%s" % ROBOTS[-1][0])
    q.append("")
    q.append("pr | bash tools/open_results_pr.sh claude/pc-room-results \"Per-robot switches on ten robots with a proven rival lead: stage-1 screen and stage-2 read v master and its A/A copy\" ${OUT}/pc-room-livematch.md ${OUT}/pc-room-stage1-all.tsv " + " ".join("${OUT}/pc-room-%s-hold.md ${OUT}/pc-room-%s-arms.tsv.gz ${OUT}/pc-room-%s-host.md" % (k, k, k) for k, _, _ in ROBOTS))
    q.append("  after: read")
    write("plans/pc-room.queue", "\n".join(q) + "\n")
    print("%d cells, stage 1 %d battles, stage 2 up to %d" % (cells, s1, s2))


if __name__ == "__main__":
    sys.exit(main())
