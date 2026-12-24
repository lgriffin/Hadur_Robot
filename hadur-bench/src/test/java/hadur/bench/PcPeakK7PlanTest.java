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

/** BENCH-413: firing the main gun at one of its 5 or 7 strongest peaks (plans/pc-peak-k7.queue): c, its A/A copy and two GUN-34 arms (K 5 and 7) on DrussGT, ScalarR, Incognito and Dookious. */
class PcPeakK7PlanTest {

    @Test
    @Tag("BENCH-413")
    @DisplayName("pc-peak-k7: four arms, four robots x 24 seeds from 910000, live-match first, per-robot reads v c and v A/A for each existing mov.dist arm, a results PR")
    void peakKLearnersCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-peak-k7.queue"));
        String arms = Files.readString(Path.of("plans/pc-peak-k7.arms"));
        List<String> lineArms = List.of("pk5", "pk7");
        for (String a : List.of("c", "aa", "pk5", "pk7")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-peak7.txt --seeds 24 --seed-base 910000 --arms plans/pc-peak-k7.arms"));
        assertTrue(queue.contains("for a in pk5 pk7") && queue.contains("plans/peak7-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-peak-k7.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-peak-k7-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-peak-k7-per-robot-" + a + "-vc.tsv") && pr.contains("pc-peak-k7-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("k3") && !pr.contains("b20"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-peak7.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(4, robots, "four robots");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/peak7-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("gun.peak-k=")).count(), "one line per robot in " + a);
        }
    }
}
