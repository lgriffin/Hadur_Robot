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

/** BENCH-493: the aim pair on six robots scoring 85 to 97 that held on cloud over their own lines (plans/pc-lines-e.queue): c, its A/A copy and the line arm. */
class PcLinesEPlanTest {

    @Test
    @Tag("BENCH-493")
    @DisplayName("pc-lines-e: three arms, six robots x 24 seeds from 2630000, live-match first, per-robot reads v c and v A/A, a results PR")
    void linesECardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-e.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-e.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-e.txt --seeds 24 --seed-base 2630000 --arms plans/pc-lines-e.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/linese-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-e.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-e-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines-e-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines-e-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines-e.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(6, robots, "six robots");
        List<String> lines = Files.readAllLines(Path.of("plans/linese-ln-lines.txt"));
        assertEquals(6, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1 ")).count(), "six pair lines");
        String panel = Files.readString(Path.of("panel-lines-e.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
