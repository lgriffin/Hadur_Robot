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

/** BENCH-502: the ported bullet power under the pair on two robots (plans/pc-lines-j.queue): c, its A/A copy and the line arm. */
class PcLinesJPlanTest {

    @Test
    @Tag("BENCH-502")
    @DisplayName("pc-lines-j: three arms, two robots x 24 seeds from 3620000, live-match first, per-robot reads v c and v A/A, a results PR")
    void linesJCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-j.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-j.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-j.txt --seeds 24 --seed-base 3620000 --arms plans/pc-lines-j.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/linesj-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa ") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-j.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-j-results"));
        assertTrue(queue.contains("  stop: skips 100 over 16 arms c aa") && queue.contains("  stop: skips 400 over 8 arms ln"), "skip stops sized for long battles: the controls and the line arm apart");
        assertTrue(queue.contains("pc-lines-j-skips.txt") && queue.contains("(limit 60: %s)"), "the read prints skips by arm and robot against the limit of 60");
        assertTrue(queue.contains("--require-aa --battle-sd 5"), "A/A band sized for two noisy robots");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 6"), "the read needs 22 of 24 battles in each arm and robot cell");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines-j-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines-j-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines-j.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(2, robots, "two robots");
        List<String> lines = Files.readAllLines(Path.of("plans/linesj-ln-lines.txt"));
        assertEquals(2, lines.stream().filter(l -> l.startsWith("mov.ref-pow=1 ")).count(), "two lines");
        String panel = Files.readString(Path.of("panel-lines-j.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
