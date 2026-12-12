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

/** BENCH-410: firing at one of the main gun's K strongest peaks (plans/pc-peak-k-inc.queue): c, its A/A copy and two GUN-34 arms on Incognito. */
class PcPeakKIncPlanTest {

    @Test
    @Tag("BENCH-410")
    @DisplayName("pc-peak-k-inc: four arms, one robot x 24 seeds from 850000, live-match first, per-robot reads v c and v A/A for each GUN-34 arm, a results PR")
    void peakKCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-peak-k-inc.queue"));
        String arms = Files.readString(Path.of("plans/pc-peak-k-inc.arms"));
        List<String> lineArms = List.of("k3", "k5");
        for (String a : List.of("c", "aa", "k3", "k5")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-peak-inc.txt --seeds 24 --seed-base 850000 --arms plans/pc-peak-k-inc.arms"));
        assertTrue(queue.contains("for a in k3 k5") && queue.contains("plans/peakinc-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=i$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-peak-k-inc.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-peak-k-inc-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-peak-k-inc-per-robot-" + a + "-vc.tsv") && pr.contains("pc-peak-k-inc-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("b20") && !pr.contains("r2-"), "no pow-bait files in the results PR");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-peak-inc.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "Incognito");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/peakinc-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("gun.peak-k=")).count(), "one line per robot in " + a);
        }
    }
}
