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

/** BENCH-407: the rammer escape without close-range reversals (plans/pc-ram25.queue): c, its A/A copy and three RAM-25 arms on the 14 chargers. */
class PcRam25PlanTest {

    @Test
    @Tag("BENCH-407")
    @DisplayName("pc-ram25: five arms, 14 chargers x 24 seeds from 790000, live-match first, per-robot reads v c and v A/A for each RAM-25 arm, a results PR")
    void ram25CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ram25.queue"));
        String arms = Files.readString(Path.of("plans/pc-ram25.arms"));
        for (String a : List.of("c", "aa", "n1", "n2", "n3")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-ram25-ch14.txt --seeds 24 --seed-base 790000 --arms plans/pc-ram25.arms"));
        assertTrue(queue.contains("for a in n1 n2 n3") && queue.contains("plans/ram25-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, livematch, scan, read, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ram25.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-ram25-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-ram25-ch14.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(14, robots, "the 14 chargers");
        for (String a : List.of("n1", "n2", "n3")) {
            String lines = Files.readString(Path.of("plans/ram25-" + a + "-lines.txt"));
            assertEquals(robots, lines.lines().filter(l -> l.startsWith("mov.ram-norev=200")).count(), "one norev line per charger in " + a);
        }
    }
}
