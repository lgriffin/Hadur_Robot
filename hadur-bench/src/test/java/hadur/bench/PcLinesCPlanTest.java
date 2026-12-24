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

/** BENCH-489: a reference line on eight robots scoring 85 to 98 that held on a second cloud run (plans/pc-lines-c.queue): c, its A/A copy and the line arm. */
class PcLinesCPlanTest {

    @Test
    @Tag("BENCH-489")
    @DisplayName("pc-lines-c: three arms, eight robots x 24 seeds from 2610000, live-match first, per-robot reads v c and v A/A, a results PR")
    void linesCCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-c.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-c.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-c.txt --seeds 24 --seed-base 2610000 --arms plans/pc-lines-c.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/linesc-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-c.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-c-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines-c-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines-c-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines-c.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(8, robots, "eight robots");
        List<String> lines = Files.readAllLines(Path.of("plans/linesc-ln-lines.txt"));
        assertEquals(7, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1 ")).count(), "seven pair lines");
        assertEquals(1, lines.stream().filter(l -> l.startsWith("mov.ref=1 tornyil.Lajcsi2.Lajcsi2sm 1.0")).count(), "one mover line");
        String panel = Files.readString(Path.of("panel-lines-c.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
