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

/** BENCH-419: the main gun drawing its shot by density temperature 0.35 from round 3 (plans/pc-sample-r3.queue): c, its A/A copy and one GUN-35 arm on DrussGT, ScalarR and Incognito. */
class PcSampleR3PlanTest {

    @Test
    @Tag("BENCH-419")
    @DisplayName("pc-sample-r3: three arms, three robots x 24 seeds from 991000, live-match first, per-robot reads v c and v A/A for the sample arm, a results PR")
    void sampleFromRoundThreeCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-sample-r3.queue"));
        String arms = Files.readString(Path.of("plans/pc-sample-r3.arms"));
        List<String> lineArms = List.of("sr");
        for (String a : List.of("c", "aa", "sr")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-sample3.txt --seeds 24 --seed-base 991000 --arms plans/pc-sample-r3.arms"));
        assertTrue(queue.contains("for a in sr") && queue.contains("plans/sample3-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-sample-r3.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-sample-r3-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-sample-r3-per-robot-" + a + "-vc.tsv") && pr.contains("pc-sample-r3-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-sample3.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(3, robots, "three robots");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/sample3-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("gun.sample-t=0.35,gun.sample-from=3 ")).count(), "one line per robot in " + a);
        }
    }
}
