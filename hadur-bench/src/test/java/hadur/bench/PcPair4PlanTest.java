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

/** BENCH-488: the aim pair lock (plans/pc-pair4.queue): c, its A/A copy and the pair arm on Wodan. */
class PcPair4PlanTest {

    @Test
    @Tag("BENCH-488")
    @DisplayName("pc-pair4: three arms, Wodan x 48 seeds from 3210000, live-match first, per-robot reads v c and v A/A, a results PR")
    void pair4CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pair4.queue"));
        String arms = Files.readString(Path.of("plans/pc-pair4.arms"));
        List<String> lineArms = List.of("pa");
        for (String a : List.of("c", "aa", "pa")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-pair4.txt --seeds 48 --seed-base 3210000 --arms plans/pc-pair4.arms"));
        assertTrue(queue.contains("for a in pa") && queue.contains("plans/pair4-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-pair4.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-pair4-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-pair4-per-robot-" + a + "-vc.tsv") && pr.contains("pc-pair4-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("under 44 of 48 finished battles on an arm") && queue.indexOf("under 44 of 48") < queue.indexOf("multiarm.py"), "read checks every robot and arm finished 22 of 24 before any report");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-pair4.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/pair4-" + a + "-lines.txt"));
            String knobs = "mov.ref=1,mov.ref-aim=1 ";
            assertEquals(robots, lines.stream().filter(l -> l.startsWith(knobs)).count(), "one line per robot in " + a);
        }
    }
}
