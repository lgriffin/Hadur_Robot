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

/** BENCH-479: the heavy-first lock (plans/pc-heavy1.queue): c, its A/A copy and the heavy-first arm on 10 robots. */
class PcHeavy1PlanTest {

    @Test
    @Tag("BENCH-479")
    @DisplayName("pc-heavy1: three arms, 10 robots x 24 seeds from 2530000, live-match first, per-robot reads v c and v A/A, a results PR")
    void heavy1CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-heavy1.queue"));
        String arms = Files.readString(Path.of("plans/pc-heavy1.arms"));
        List<String> lineArms = List.of("hf");
        for (String a : List.of("c", "aa", "hf")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-heavy1.txt --seeds 24 --seed-base 2530000 --arms plans/pc-heavy1.arms"));
        assertTrue(queue.contains("for a in hf") && queue.contains("plans/heavy1-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-heavy1.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-heavy1-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-heavy1-per-robot-" + a + "-vc.tsv") && pr.contains("pc-heavy1-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("under 22 of 24 finished battles on an arm") && queue.indexOf("under 22 of 24") < queue.indexOf("multiarm.py"), "read checks every robot and arm finished 22 of 24 before any report");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-heavy1.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(10, robots, "10 robots");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/heavy1-" + a + "-lines.txt"));
            String knobs = "shd.heavy-first=1 ";
            assertEquals(1, lines.stream().filter(l -> l.startsWith(knobs)).count(), "the lock robot carries the line in " + a);
        }
    }
}
