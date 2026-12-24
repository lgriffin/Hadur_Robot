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

/** BENCH-411: holding ScalarR at a fixed range (plans/pc-scalarr-range.queue): c, its A/A copy and three mov.dist arms on ScalarR. */
class PcScalarrRangePlanTest {

    @Test
    @Tag("BENCH-411")
    @DisplayName("pc-scalarr-range: five arms, one robot x 24 seeds from 860000, live-match first, per-robot reads v c and v A/A for each existing mov.dist arm, a results PR")
    void scalarrRangeCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-scalarr-range.queue"));
        String arms = Files.readString(Path.of("plans/pc-scalarr-range.arms"));
        List<String> lineArms = List.of("d260", "d300", "d350");
        for (String a : List.of("c", "aa", "d260", "d300", "d350")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-scalarr-range.txt --seeds 24 --seed-base 860000 --arms plans/pc-scalarr-range.arms"));
        assertTrue(queue.contains("for a in d260 d300 d350") && queue.contains("plans/scalarr-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=r$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-scalarr-range.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-scalarr-range-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-scalarr-range-per-robot-" + a + "-vc.tsv") && pr.contains("pc-scalarr-range-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("k3") && !pr.contains("b20"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}r$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1r" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-scalarr-range.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "ScalarR");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/scalarr-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("mov.dist=")).count(), "one line per robot in " + a);
        }
    }
}
