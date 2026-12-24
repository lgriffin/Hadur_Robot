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

/** BENCH-482: the power cap lifted at an energy lead (plans/pc-inc-lead.queue): c, its A/A copy and two line arms on one robot. */
class PcIncLeadPlanTest {

    @Test
    @Tag("BENCH-482")
    @DisplayName("pc-inc-lead: four arms, one robot x 24 seeds from 2530000, live-match first, per-robot reads v c and v A/A, a results PR")
    void incLeadCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-inc-lead.queue"));
        String arms = Files.readString(Path.of("plans/pc-inc-lead.arms"));
        List<String> lineArms = List.of("lf", "lg");
        for (String a : List.of("c", "aa", "lf", "lg")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-inc-lead.txt --seeds 24 --seed-base 2530000 --arms plans/pc-inc-lead.arms"));
        assertTrue(queue.contains("for a in lf lg") && queue.contains("plans/inclead-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-inc-lead.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-inc-lead-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-inc-lead-per-robot-" + a + "-vc.tsv") && pr.contains("pc-inc-lead-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-inc-lead.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/inclead-" + a + "-lines.txt"));
            String knobs = a.equals("lf") ? "pow.cap-lead=50,pow.lead-slope=0.03,pow.lead-base=0.1 " : "pow.cap-lead=30,pow.lead-slope=0.03,pow.lead-base=0.1 ";
            assertEquals(robots, lines.stream().filter(l -> l.startsWith(knobs)).count(), "one line per robot in " + a);
        }
    }
}
