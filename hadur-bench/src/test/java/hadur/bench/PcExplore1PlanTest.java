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

/** BENCH-406: the exploratory per-robot screen (plans/pc-explore1.queue): c, its A/A copy, mov.escape-mul=2 and pow.hard-cap=1.5 at 40 on the 60-robot panel. */
class PcExplore1PlanTest {

    @Test
    @Tag("BENCH-406")
    @DisplayName("pc-explore1: four arms, 60-robot panel x 12 seeds from 910000, live-match first, per-robot reads v c and v A/A for both levers, a results PR")
    void explore1CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-explore1.queue"));
        String arms = Files.readString(Path.of("plans/pc-explore1.arms"));
        assertTrue(arms.contains("\nc | ") && arms.contains("\naa | ") && arms.contains("\nem | ") && arms.contains("\nhc | "), "c, aa, em and hc");
        assertTrue(queue.contains("--set panel-danger-s3.txt --seeds 12 --seed-base 910000 --arms plans/pc-explore1.arms"));
        assertTrue(queue.contains("CONFIG_SUFFIX=em") && queue.contains("CONFIG_SUFFIX=hc") && queue.contains("plans/explore-em-lines.txt") && queue.contains("plans/explore-hc-lines.txt"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("for a in em hc") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, livematch, scan, read, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-explore1.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-explore1-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        String panel = Files.readString(Path.of("panel-danger-s3.txt"));
        long robots = panel.lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        for (String f : List.of("plans/explore-em-lines.txt", "plans/explore-hc-lines.txt")) {
            assertEquals(robots, Files.readString(Path.of(f)).lines().filter(l -> l.contains(" ") && !l.startsWith("#")).count(), "one line per panel robot in " + f);
        }
        assertTrue(Files.readString(Path.of("plans/explore-em-lines.txt")).startsWith("mov.escape-mul=2 "));
        assertTrue(Files.readString(Path.of("plans/explore-hc-lines.txt")).startsWith("pow.hard-cap=1.5,pow.hard-at=40 "));
    }
}
