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

/** BENCH-532: the aim pair with the ported bullet power on an twelfth set of seven robots (plans/pc-lines2-a.queue): c, its A/A copy and the line arm. */
class PcLines2APlanTest {

    @Test
    @Tag("BENCH-532")
    @DisplayName("pc-lines2-a: three arms, seven robots x 24 seeds from 3799000, live-match first, per-robot reads v c and v A/A, a results PR")
    void linesZaCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines2-a.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines2-a.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines2a.txt --seeds 24 --seed-base 3799000 --arms plans/pc-lines2-a.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/lines2a-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines2-a.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines2-a-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines2-a-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines2-a-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines2a.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(7, robots, "seven robots");
        List<String> lines = Files.readAllLines(Path.of("plans/lines2a-ln-lines.txt"));
        assertEquals(7, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1,mov.ref-pow=1 ")).count(), "seven lines");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 21"), "the read needs 22 of 24 battles in each arm and robot cell");
        assertTrue(queue.contains("pc-lines2-a-skips.txt") && queue.contains("(limit 60: %s)") && pr.contains("pc-lines2-a-skips.txt"), "the read prints skips by arm against the limit of 60 into the results PR");
        String panel = Files.readString(Path.of("panel-lines2a.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
