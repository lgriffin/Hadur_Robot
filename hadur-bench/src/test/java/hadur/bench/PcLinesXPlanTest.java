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

/** BENCH-527: the aim pair with the ported bullet power on an eighth set of thirteen robots (plans/pc-lines-x.queue): c, its A/A copy and the line arm. */
class PcLinesXPlanTest {

    @Test
    @Tag("BENCH-527")
    @DisplayName("pc-lines-x: three arms, thirteen robots x 24 seeds from 3790000, live-match first, per-robot reads v c and v A/A, a results PR")
    void linesXCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-x.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-x.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-x.txt --seeds 24 --seed-base 3790000 --arms plans/pc-lines-x.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/linesx-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-x.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-x-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines-x-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines-x-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines-x.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(13, robots, "thirteen robots");
        List<String> lines = Files.readAllLines(Path.of("plans/linesx-ln-lines.txt"));
        assertEquals(13, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1,mov.ref-pow=1 ")).count(), "thirteen lines");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 39"), "the read needs 22 of 24 battles in each arm and robot cell");
        assertTrue(queue.contains("pc-lines-x-skips.txt") && queue.contains("(limit 60: %s)") && pr.contains("pc-lines-x-skips.txt"), "the read prints skips by arm against the limit of 60 into the results PR");
        String panel = Files.readString(Path.of("panel-lines-x.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
