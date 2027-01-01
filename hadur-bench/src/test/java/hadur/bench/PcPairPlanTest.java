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

/** BENCH-660: the danger crowd with the reference bank and the span gun as one arm, on pc-span-aim's robots and stage sizes (plans/pc-pair.queue). */
class PcPairPlanTest {

    @Test
    @Tag("BENCH-660")
    @DisplayName("pc-pair: one swappable line (mov.engine=1,gun.span=1) with the bank built on the PC, screened on 4 seeds and decided on 24 v c and v A/A, fault checks before the pick and the read")
    void pairCard() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pair.queue"));
        for (String file : List.of("plans/pc-pair-s1.arms", "plans/pc-pair-pr.arms")) {
            String arms = "\n" + Files.readString(Path.of(file));
            for (String a : List.of("c", "aa", "pr")) assertTrue(arms.contains("\n" + a + " | "), file + " arm " + a);
            assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4pr.jar"), "arms file names the jar prep builds");
        }
        assertEquals(1, queue.split("mov.engine=1,gun.span=1", -1).length - 1, "the arm's line is set in one place");
        assertTrue(queue.contains("set LINE = mov.engine=1,gun.span=1\n") && queue.contains("sweep_cfg.py panel-removal-sweep.txt \"${LINE}\" ${W}/cfg-pr.txt"), "prep lays LINE on every panel robot");
        assertTrue(queue.contains("tools/crowd_bank.py reference --jar opponents/kc.mega.BeepBoop_2.0.jar --out ${W}/bank.txt")
                && queue.contains("CONFIG=${W}/cfg-pr.txt CONFIG_SUFFIX=p CROWD_BANK=${W}/bank.txt BANK_SUFFIX=r bash ./build-ablation.sh cfglist,bank")
                && queue.contains("test -f bisect/hadur117.Hadur_${V}pr.jar && python3 tools/bank_in_jar.py bisect/hadur117.Hadur_${V}pr.jar ${W}/bank.txt\n"), "the bank is made on the PC, built into the arm, and prep stops if the jar lacks it");
        assertTrue(queue.indexOf("test -f opponents/kc.mega.BeepBoop_2.0.jar") < queue.indexOf("python3 tools/crowd_bank.py reference") && Files.exists(Path.of("tools/bank_in_jar.py")), "the source jar is checked before the bank is made");
        assertTrue(queue.contains("--set panel-removal-sweep.txt --seeds 4 --seed-base 5220000 --arms plans/pc-pair-s1.arms --out ${W}-screen"), "stage 1 on 4 seeds");
        assertTrue(queue.contains("select | python3 tools/fault_check.py ${W}-screen && python3 tools/sweep_select.py ${W}-screen/arms.tsv --panel panel-removal-sweep.txt --arms pr --control c --copy aa --seeds 4 --min-bar 1.0 --sd-mult 1.5 --min-wins 3 --max 40"), "a fault stops the pick; pc-span-aim's pick rule");
        assertTrue(queue.contains("--set ${W}/stage2-pr.txt --seeds 24 --seed-base 5221000 --arms plans/pc-pair-pr.arms --out ${W}-scan-pr"), "stage 2 on 24 fresh seeds");
        assertTrue(queue.contains("read | (test ! -d ${W}-scan-pr/battles || python3 tools/fault_check.py ${W}-scan-pr) && "), "a fault stops the read");
        assertTrue(queue.contains("multiarm.py ${W}-screen/arms.tsv --require-aa --battle-sd 4 --out ${OUT}/pc-pair-field.md"), "the pooled field read");
        assertTrue(queue.contains("hold_read.py ${W}-scan-$t/arms.tsv --arm $t --control c --copy aa --max-skips 60 --out ${OUT}/pc-pair-hold-$t.md"), "both low ends are read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-pair.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan-pr", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-pair-results"));
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms pr", -1).length - 1, "a skip stop on the pair arm in stage 2");
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms pr", -1).length - 1, "a skip stop on the pair arm in stage 1");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin") && queue.contains("Fault rule:"));
        assertTrue(queue.contains("Luck alone:") && queue.contains("about 8 of the 129"), "the chance count is stated");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");
    }
}
