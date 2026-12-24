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

/** BENCH-449: covering angles paired with the peak pick (plans/pc-cover-rob.queue): c, its A/A copy, the paired arm and the peak pick alone on Roborio. */
class PcCoverRobPlanTest {

    @Test
    @Tag("BENCH-449")
    @DisplayName("pc-cover-rob: four arms, one robot x 24 seeds from 1870000, live-match first, per-robot reads v c and v A/A for both line arms, a results PR")
    void coverRobCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cover-rob.queue"));
        String arms = Files.readString(Path.of("plans/pc-cover-rob.arms"));
        List<String> lineArms = List.of("cp", "pk");
        for (String a : List.of("c", "aa", "cp", "pk")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-cover-rob.txt --seeds 24 --seed-base 1870000 --arms plans/pc-cover-rob.arms"));
        assertTrue(queue.contains("for a in cp pk") && queue.contains("plans/coverrob-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cover-rob.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-cover-rob-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-cover-rob-per-robot-" + a + "-vc.tsv") && pr.contains("pc-cover-rob-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-cover-rob.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/coverrob-" + a + "-lines.txt"));
            String knobs = a.equals("cp") ? "gun.cover=3,gun.cover-keep=0.5,gun.peak-k=5 " : "gun.peak-k=5 ";
            assertEquals(robots, lines.stream().filter(l -> l.startsWith(knobs)).count(), "one line per robot in " + a);
        }
    }
}
