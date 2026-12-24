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

/** BENCH-412: firing the main gun at one of its 5 strongest peaks (plans/pc-peak-k-learners.queue): c, its A/A copy and one GUN-34 arm on five learners. */
class PcPeakKLearnersPlanTest {

    @Test
    @Tag("BENCH-412")
    @DisplayName("pc-peak-k-learners: three arms, five robots x 24 seeds from 870000, live-match first, per-robot reads v c and v A/A for each existing mov.dist arm, a results PR")
    void peakKLearnersCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-peak-k-learners.queue"));
        String arms = Files.readString(Path.of("plans/pc-peak-k-learners.arms"));
        List<String> lineArms = List.of("pk5");
        for (String a : List.of("c", "aa", "pk5")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-peak-learners.txt --seeds 24 --seed-base 870000 --arms plans/pc-peak-k-learners.arms"));
        assertTrue(queue.contains("for a in pk5") && queue.contains("plans/peaklearn-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=l$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-peak-k-learners.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-peak-k-learners-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-peak-k-learners-per-robot-" + a + "-vc.tsv") && pr.contains("pc-peak-k-learners-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("k3") && !pr.contains("b20"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}l$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1l" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-peak-learners.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(5, robots, "five learners");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/peaklearn-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("gun.peak-k=")).count(), "one line per robot in " + a);
        }
    }
}
