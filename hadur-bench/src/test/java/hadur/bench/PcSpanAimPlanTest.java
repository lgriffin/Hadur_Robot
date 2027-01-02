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

/** BENCH-657: the span gun (GUN-63) on the 129 robots that lose to the removal, a screen and a deciding stage (plans/pc-span-aim.queue). */
class PcSpanAimPlanTest {

    @Test
    @Tag("BENCH-657")
    @DisplayName("pc-span-aim: gun.span=1 screened on the removal panel on 4 seeds, picks decided on 24 fresh seeds v c and v A/A, skip stops on the gun arm, the chance count stated")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-span-aim.queue"));
        for (String file : List.of("plans/pc-span-aim-s1.arms", "plans/pc-span-aim-sp.arms")) {
            String arms = Files.readString(Path.of(file));
            for (String a : List.of("c", "aa", "sp")) assertTrue(arms.contains("\n" + a + " | "), file + " arm " + a);
            assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4sp.jar"), "arms file names the jar prep builds");
        }
        assertTrue(queue.contains("--set panel-removal-sweep.txt --seeds 4 --seed-base 5200000 --arms plans/pc-span-aim-s1.arms --out ${W}-screen"), "stage 1 on 4 seeds");
        assertTrue(queue.contains("sweep_select.py ${W}-screen/arms.tsv --panel panel-removal-sweep.txt --arms sp --control c --copy aa --seeds 4 --min-bar 1.0 --sd-mult 1.5 --min-wins 3 --max 40"), "the pick rule");
        assertTrue(queue.contains("--set ${W}/stage2-sp.txt --seeds 24 --seed-base 5201000 --arms plans/pc-span-aim-sp.arms --out ${W}-scan-sp"), "stage 2 on 24 fresh seeds");
        assertTrue(queue.contains("python3 tools/sweep_cfg.py panel-removal-sweep.txt \"gun.span=1\" ${W}/cfg-sp.txt && CONFIG=${W}/cfg-sp.txt CONFIG_SUFFIX=sp bash ./build-ablation.sh cfglist")
                && queue.contains("test -f bisect/hadur117.Hadur_${V}sp.jar"), "prep lays the switch on every panel robot and checks the jar");
        assertTrue(queue.contains("multiarm.py ${W}-scan-$t/arms.tsv --require-aa") && queue.contains("host_level.py ${W}-scan-$t --control c"));
        assertTrue(queue.contains("hold_read.py ${W}-scan-$t/arms.tsv --arm $t --control c --copy aa --max-skips 60 --out ${OUT}/pc-span-aim-hold-$t.md"), "both low ends are read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-span-aim.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan-sp", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-span-aim-results"));
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms sp", -1).length - 1, "a skip stop on the gun arm in stage 2");
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms sp", -1).length - 1, "a skip stop on the gun arm in stage 1");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("Luck alone:") && queue.contains("about 8 of the 129"), "the chance count is stated");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");
        assertTrue(Files.exists(Path.of("panel-removal-sweep.txt")));
    }
}
