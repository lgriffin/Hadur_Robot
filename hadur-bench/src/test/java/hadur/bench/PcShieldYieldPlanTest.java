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

/** BENCH-618: reference-drive lines with step-aside on two shield robots (plans/pc-shield-yield.queue): c, its A/A copy and the line arm. */
class PcShieldYieldPlanTest {

    @Test
    @Tag("BENCH-618")
    @DisplayName("pc-shield-yield: four arms, three robots x 24 seeds from 4570000, live-match first, per-robot reads v c and v A/A, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-shield-yield.queue"));
        String arms = Files.readString(Path.of("plans/pc-shield-yield.arms"));
        List<String> lineArms = List.of("ln", "lz");
        for (String a : List.of("c", "aa", "ln", "lz")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-shield-yield.txt --seeds 24 --seed-base 4570000 --arms plans/pc-shield-yield.arms"));
        assertTrue(queue.contains("for a in ln lz") && queue.contains("plans/shieldyield-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-shield-yield.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-shield-yield-results"));
        assertTrue(!queue.contains("stop: skips"), "no skip stop: skips are part of the question");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-shield-yield-per-robot-" + a + "-vc.tsv") && pr.contains("pc-shield-yield-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.2q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-shield-yield.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(3, robots, "three robots");
        List<String> lines = Files.readAllLines(Path.of("plans/shieldyield-ln-lines.txt"));
        assertEquals(3, lines.stream().filter(l -> l.contains("mov.ref=1,mov.ref-aim=1") && l.contains("mov.ref-yield=1 ")).count(), "three lines, each with the step-aside");
        List<String> lean = Files.readAllLines(Path.of("plans/shieldyield-lz-lines.txt"));
        assertEquals(3, lean.stream().filter(l -> l.contains("mov.ref-yield=1,mov.ref-lean=1 ")).count(), "three lean lines");
        assertTrue(queue.contains("Pass rule, fixed before the run"), "pass rule in the header");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 12"), "the read needs 22 of 24 battles in each arm and robot cell");
        assertTrue(queue.contains("pc-shield-yield-skips.txt") && queue.contains("(limit 60: %s)") && pr.contains("pc-shield-yield-skips.txt"), "the read prints skips by arm against the limit of 60 into the results PR");
        String panel = Files.readString(Path.of("panel-shield-yield.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
