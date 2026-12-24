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

/** BENCH-487: the aim pair on eight robots scoring 97 to 98 (plans/pc-lines98.queue): c, its A/A copy and the line arm. */
class PcLines98PlanTest {

    @Test
    @Tag("BENCH-487")
    @DisplayName("pc-lines98: three arms, eight robots x 24 seeds from 2590000, live-match first, per-robot reads v c and v A/A, a results PR")
    void lines98CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines98.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines98.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines98.txt --seeds 24 --seed-base 2590000 --arms plans/pc-lines98.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/lines98-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines98.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines98-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines98-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines98-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines98.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(8, robots, "eight robots");
        List<String> lines = Files.readAllLines(Path.of("plans/lines98-ln-lines.txt"));
        assertEquals(8, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1 ")).count(), "eight pair lines");
        String panel = Files.readString(Path.of("panel-lines98.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
