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

/** BENCH-418: the timed charger escape inside 150 px at 126 degrees (plans/pc-ram-rule.queue): c, its A/A copy and one RAM-29 arm on nine chargers. */
class PcRamRulePlanTest {

    @Test
    @Tag("BENCH-418")
    @DisplayName("pc-ram-rule: three arms, nine robots x 24 seeds from 950000, live-match first, per-robot reads v c and v A/A, a results PR")
    void ramRuleCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ram-rule.queue"));
        String arms = Files.readString(Path.of("plans/pc-ram-rule.arms"));
        for (String a : List.of("c", "aa", "rb")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-ram-pre.txt --seeds 24 --seed-base 950000 --arms plans/pc-ram-rule.arms"));
        assertTrue(queue.contains("for a in rb") && queue.contains("plans/ram-rule-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ram-rule.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-ram-rule-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-ram-rule-per-robot-rb-vc.tsv") && pr.contains("pc-ram-rule-per-robot-rb-vaa.tsv") && pr.contains("antiram"), "results PR lists the arm and the hit-rate read");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1qrb.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-ram-pre.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(9, robots, "nine robots");
        List<String> lines = Files.readAllLines(Path.of("plans/ram-rule-rb-lines.txt"));
        assertEquals(robots, lines.stream().filter(l -> l.startsWith("mov.ram-rule=4,mov.ram-pre=1,mov.ram-pre-range=150 ")).count(), "one line per robot");
    }
}
