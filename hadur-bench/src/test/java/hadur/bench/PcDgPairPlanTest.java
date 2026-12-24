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

/** BENCH-471: the reference pair with and without a cap (plans/pc-dg-pair.queue): c, its A/A copy and two line arms on one robot. */
class PcDgPairPlanTest {

    @Test
    @Tag("BENCH-471")
    @DisplayName("pc-dg-pair: four arms, one robot x 24 seeds from 2480000, live-match first, per-robot reads v c and v A/A, a results PR")
    void dgPairCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dg-pair.queue"));
        String arms = Files.readString(Path.of("plans/pc-dg-pair.arms"));
        List<String> lineArms = List.of("dp", "dq");
        for (String a : List.of("c", "aa", "dp", "dq")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-dg-pair.txt --seeds 24 --seed-base 2480000 --arms plans/pc-dg-pair.arms"));
        assertTrue(queue.contains("for a in dp dq") && queue.contains("plans/dgpair-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dg-pair.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-dg-pair-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-dg-pair-per-robot-" + a + "-vc.tsv") && pr.contains("pc-dg-pair-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-dg-pair.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/dgpair-" + a + "-lines.txt"));
            String knobs = a.equals("dp") ? "mov.ref=1,mov.ref-aim=1 " : "mov.ref=1,mov.ref-aim=1,pow.cap=0.1 ";
            assertEquals(robots, lines.stream().filter(l -> l.startsWith(knobs)).count(), "one line per robot in " + a);
        }
    }
}
