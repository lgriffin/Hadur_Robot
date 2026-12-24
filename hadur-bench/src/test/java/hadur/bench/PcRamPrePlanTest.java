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

/** BENCH-415: the charger escape swerving a set number of ticks before the charger's gun is cool (plans/pc-ram-pre.queue): c, its A/A copy and two GUN-34 arms (K 5 and 7) on DrussGT, ScalarR, Incognito and Dookious. */
class PcRamPrePlanTest {

    @Test
    @Tag("BENCH-415")
    @DisplayName("pc-ram-pre: six arms, nine robots x 24 seeds from 930000, live-match first, per-robot reads v c and v A/A for each existing mov.dist arm, a results PR")
    void peakKLearnersCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ram-pre.queue"));
        String arms = Files.readString(Path.of("plans/pc-ram-pre.arms"));
        List<String> lineArms = List.of("p1a", "p1b", "p2a", "p0a");
        for (String a : List.of("c", "aa", "p1a", "p1b", "p2a", "p0a")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-ram-pre.txt --seeds 24 --seed-base 930000 --arms plans/pc-ram-pre.arms"));
        assertTrue(queue.contains("for a in p1a p1b p2a p0a") && queue.contains("plans/ram-pre-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ram-pre.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-ram-pre-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-ram-pre-per-robot-" + a + "-vc.tsv") && pr.contains("pc-ram-pre-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("k3") && !pr.contains("b20") && pr.contains("antiram"), "the hit-rate read is in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-ram-pre.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(9, robots, "nine robots");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/ram-pre-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("mov.ram-pre=")).count(), "one line per robot in " + a);
        }
    }
}
