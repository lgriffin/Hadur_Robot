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

/** BENCH-408: holding fire after a heavy shot (plans/pc-pow-bait.queue): c, its A/A copy and five POW-28 arms on two robots. */
class PcPowBaitPlanTest {

    @Test
    @Tag("BENCH-408")
    @DisplayName("pc-pow-bait: seven arms, two robots x 24 seeds from 800000, live-match first, per-robot reads v c and v A/A for each POW-28 arm, a results PR")
    void powBaitCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pow-bait.queue"));
        String arms = Files.readString(Path.of("plans/pc-pow-bait.arms"));
        List<String> lineArms = List.of("b20", "b40", "b80", "r2", "r4");
        for (String a : List.of("c", "aa", "b20", "b40", "b80", "r2", "r4")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-pow28.txt --seeds 24 --seed-base 800000 --arms plans/pc-pow-bait.arms"));
        assertTrue(queue.contains("for a in b20 b40 b80 r2 r4") && queue.contains("plans/pow28-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, livematch, scan, read, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-pow-bait.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-pow-bait-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-pow28.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(2, robots, "DrussGT and ScalarR");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/pow28-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("pow.bait=") || l.startsWith("pow.rhythm=")).count(), "one line per robot in " + a);
        }
    }
}
