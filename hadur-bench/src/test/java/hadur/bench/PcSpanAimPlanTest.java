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

/** BENCH-657: the span gun (GUN-62) on the 129 robots that lose to the removal, one stage on 6 seeds (plans/pc-span-aim.queue). */
class PcSpanAimPlanTest {

    @Test
    @Tag("BENCH-657")
    @DisplayName("pc-span-aim: gun.span=1 on the removal panel v c and v A/A on 6 fresh seeds, a skip stop on the gun arm, both low ends read")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-span-aim.queue"));
        String arms = Files.readString(Path.of("plans/pc-span-aim.arms"));
        for (String a : List.of("c", "aa", "sp")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3sp.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("--set panel-removal-sweep.txt --seeds 6 --seed-base 5200000 --arms plans/pc-span-aim.arms --out ${W}-scan"), "6 fresh seeds");
        assertTrue(queue.contains("python3 tools/sweep_cfg.py panel-removal-sweep.txt \"gun.span=1\" ${W}/cfg-sp.txt && CONFIG=${W}/cfg-sp.txt CONFIG_SUFFIX=sp bash ./build-ablation.sh cfglist")
                && queue.contains("test -f bisect/hadur117.Hadur_${V}sp.jar"), "prep lays the switch on every panel robot and checks the jar");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("host_level.py ${W}-scan --control c"));
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm sp --control c --copy aa --max-skips 60 --out ${OUT}/pc-span-aim-hold.md"), "both low ends are read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-span-aim.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-span-aim-results"));
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms sp", -1).length - 1, "a skip stop on the gun arm alone");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 5) exit 1") && queue.contains("want=$((3 * N))"), "5 of 6 battles in each cell");
        assertTrue(Files.exists(Path.of("panel-removal-sweep.txt")));
    }
}
