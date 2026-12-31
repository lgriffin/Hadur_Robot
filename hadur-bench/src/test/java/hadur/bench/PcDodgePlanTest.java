package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-661: the danger crowd with the reference bank and the span gun as one arm, on pc-span-aim's robots and stage sizes (plans/pc-dodge.queue). */
class PcDodgePlanTest {

    @Test
    @Tag("BENCH-661")
    @DisplayName("pc-dodge: two arms (the new mover with its own gun and with gun.span=3), the bank built on the PC, screened on 4 seeds and decided on 24 v c and v A/A, fault checks before the pick and the read")
    void pairCard() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dodge.queue"));
        for (String file : List.of("plans/pc-dodge-s1.arms", "plans/pc-dodge-pd.arms", "plans/pc-dodge-pg.arms")) {
            String arms = "\n" + Files.readString(Path.of(file));
            List<String> want = file.endsWith("s1.arms") ? List.of("c", "aa", "pd", "pg") : List.of("c", "aa", file.endsWith("pd.arms") ? "pd" : "pg");
            for (String a : want) assertTrue(arms.contains("\n" + a + " | ") && arms.contains("bisect/hadur117.Hadur_3.27.3" + (a.equals("c") ? "" : a) + ".jar"), file + " arm " + a + " names the jar prep builds");
        }
        assertTrue(queue.contains("mov.shape-far=${FAR}"), "each arm's line takes the retreat range from FAR");
        assertEquals(1, queue.split("set FAR = 560\n", -1).length - 1, "the retreat range is set in one place");
        assertTrue(queue.contains("set LINE = mov.engine=2,mov.heat-wave=4,mov.shape=1,mov.shape-far=${FAR}\nset LINEG = mov.engine=2,gun.span=3,mov.heat-wave=4,mov.shape=1,mov.shape-far=${FAR}\nset BBSHA = 1d70c6aca1bc8021f1878c99d3d75537347dd2e35b120ae7effa9f5dba84e21b\n") && queue.contains("sweep_cfg.py panel-dodge.txt \"${LINE}\" ${W}/cfg-pd.txt") && queue.contains("sweep_cfg.py panel-dodge.txt \"${LINEG}\" ${W}/cfg-pg.txt"), "prep lays LINE on every panel robot");
        assertTrue(queue.contains("tools/crowd_bank.py reference --jar opponents/kc.mega.BeepBoop_2.0.jar --out ${W}/bank.txt")
                && queue.contains("CONFIG=${W}/cfg-pd.txt CONFIG_SUFFIX=p CROWD_BANK=${W}/bank.txt BANK_SUFFIX=d bash ./build-ablation.sh cfglist,bank")
                && queue.contains("test -f bisect/hadur117.Hadur_${V}pd.jar && python3 tools/bank_in_jar.py bisect/hadur117.Hadur_${V}pd.jar ${W}/bank.txt") && queue.contains("python3 tools/bank_in_jar.py bisect/hadur117.Hadur_${V}pg.jar ${W}/bank.txt\n"), "the bank is made on the PC, built into the arm, and prep stops if the jar lacks it");
        assertTrue(queue.indexOf("test -f opponents/kc.mega.BeepBoop_2.0.jar") < queue.indexOf("python3 tools/crowd_bank.py reference") && Files.exists(Path.of("tools/bank_in_jar.py")), "the source jar is checked before the bank is made");
        assertTrue(queue.contains("echo \"${BBSHA}  opponents/kc.mega.BeepBoop_2.0.jar\" | sha256sum -c -") && queue.indexOf("sha256sum -c -") < queue.indexOf("python3 tools/crowd_bank.py reference"), "BeepBoop's jar is pinned by checksum before the bank is made");
        assertTrue(queue.contains("--set panel-dodge.txt --seeds 4 --seed-base 5230000 --arms plans/pc-dodge-s1.arms --out ${W}-screen"), "stage 1 on 4 seeds");
        assertTrue(queue.contains("select | python3 tools/fault_check.py ${W}-screen && python3 tools/sweep_select.py ${W}-screen/arms.tsv --panel panel-dodge.txt --arms pd,pg --control c --copy aa --seeds 4 --min-bar 1.5 --sd-mult 0.75 --min-wins 3 --max 32 --rank-spread"), "a fault stops the pick; pc-span-aim's pick rule");
        assertTrue(queue.contains("--set ${W}/stage2-pd.txt --seeds 24 --seed-base 5231000 --arms plans/pc-dodge-pd.arms --out ${W}-scan-pd") && queue.contains("--set ${W}/stage2-pg.txt --seeds 24 --seed-base 5231000 --arms plans/pc-dodge-pg.arms --out ${W}-scan-pg"), "stage 2 on 24 fresh seeds for each arm");
        assertTrue(queue.contains("read | for t in pd pg; do (test ! -d ${W}-scan-$t/battles || python3 tools/fault_check.py ${W}-scan-$t) || exit 1; done && "), "a fault stops the read");
        assertTrue(queue.contains("multiarm.py ${W}-screen/arms.tsv --require-aa --battle-sd 4 --out ${OUT}/pc-dodge-field.md"), "the pooled field read");
        assertTrue(queue.contains("hold_read.py ${W}-scan-$t/arms.tsv --arm $t --control c --copy aa --max-skips 60 --out ${OUT}/pc-dodge-hold-$t.md"), "both low ends are read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dodge.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan-pd", "scan-pg", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-dodge-results"));
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms pd\n", -1).length - 1, "a skip stop on the first arm in stage 2");
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms pg\n", -1).length - 1, "a skip stop on the span arm in stage 2");
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms pd\n", -1).length - 1, "a skip stop on the first arm in stage 1");
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms pg\n", -1).length - 1, "a skip stop on the span arm in stage 1, apart from the first");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin") && queue.contains("Fault rule:"));
        assertTrue(queue.contains("What the bar does:") && queue.contains("17 to 25 of the 121"), "the chance count is stated");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");
        List<String> panel = Files.readAllLines(Path.of("panel-dodge.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(121, panel.size(), "129 of pc-removal-sweep less the seven banked by PR 3286 and Roborio");
        assertTrue(panel.stream().noneMatch(l -> l.startsWith("rsalesc.roborio.Roborio 1.2.4 |")), "Roborio skips 152 to 206 turns a battle on the new mover");
        for (String banked : List.of("cs.Nene 1.1.0", "jk.precise.Wintermute 0.8", "ags.Midboss 1q.fast", "kc.serpent.WaveSerpent 2.11", "dmh.robocode.robot.PinkPanther 1.1", "pc.Wavelet 1.5", "cs.s2.Seraphim 2.4.0"))
            assertTrue(panel.stream().noneMatch(l -> l.startsWith(banked + " |")), banked + " keeps its own line");
    }
}
