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

/** BENCH-568: the shipped movement points on PokerFace 1.9.1, second 24 seeds (plans/pc-lines-zl.queue): c, its A/A copy and the line arm. */
class PcLinesZLPlanTest {

    @Test
    @Tag("BENCH-568")
    @DisplayName("pc-lines-zl: three arms, one robot x 24 seeds from 4370000, live-match first, per-robot reads v c and v A/A, a results PR")
    void linesZlCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-zl.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-zl.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-zl.txt --seeds 24 --seed-base 4370000 --arms plans/pc-lines-zl.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/lineszl-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-zl.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-zl-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines-zl-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines-zl-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines-zl.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        List<String> lines = Files.readAllLines(Path.of("plans/lineszl-ln-lines.txt"));
        assertEquals(1, lines.stream().filter(l -> l.startsWith("mov.ref-seed=1 ")).count(), "one line");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 3"), "the read needs 22 of 24 battles in each arm and robot cell");
        assertTrue(queue.contains("pc-lines-zl-skips.txt") && queue.contains("(limit 60: %s)") && pr.contains("pc-lines-zl-skips.txt"), "the read prints skips by arm against the limit of 60 into the results PR");
        assertTrue(queue.contains("pc-lines-zj-arms.tsv.gz") && queue.contains("if (n[a] < 44) exit 1") && pr.contains("pc-lines-zl-pooled-multiarm.md") && pr.contains("pc-lines-zl-pooled-arms.tsv.gz"), "the read pools the 24 seeds of pc-lines-zj and needs 44 of 48 battles an arm");
        String panel = Files.readString(Path.of("panel-lines-zl.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
