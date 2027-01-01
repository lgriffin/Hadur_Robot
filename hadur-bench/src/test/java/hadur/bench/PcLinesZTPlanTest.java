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

/** BENCH-623: four per-robot shield lines (plans/pc-lines-zt.queue): c, its A/A copy and the line arm. */
class PcLinesZTPlanTest {

    @Test
    @Tag("BENCH-623")
    @DisplayName("pc-lines-zt: three arms, four robots x 48 seeds from 4534000, live-match first, per-robot reads v c and v A/A, a results PR")
    void linesZmCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-zt.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-zt.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-zt.txt --seeds 48 --seed-base 4534000 --arms plans/pc-lines-zt.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("SHIELD_ADD=plans/lineszt-add.txt SHIELD_EXIT0=plans/lineszt-x0.txt SHIELD_FIRE=plans/lineszt-sf.txt") && queue.contains("CONFIG=plans/lineszt-$a-lines.txt") && queue.contains("build-ablation.sh slistadd,sx0list,sfirelist,cfglist"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-zt.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-zt-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines-zt-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines-zt-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}mtx0sfzt.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4mtx0sfzt.jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines-zt.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(4, robots, "four robots");
        List<String> lines = new java.util.ArrayList<>(Files.readAllLines(Path.of("plans/lineszt-ln-lines.txt")));
        assertEquals(2, lines.stream().filter(l -> l.startsWith("shd.")).count(), "two config lines");
        for (String f : List.of("plans/lineszt-add.txt", "plans/lineszt-x0.txt", "plans/lineszt-sf.txt")) for (String l : Files.readAllLines(Path.of(f))) lines.add("list " + l);
        assertTrue(queue.contains("if (n[a] < 44) exit 1") && queue.contains("c == 12"), "the read needs 44 of 48 battles in each arm and robot cell");
        assertTrue(queue.contains("pc-lines-zt-skips.txt") && queue.contains("(limit 60: %s)") && pr.contains("pc-lines-zt-skips.txt"), "the read prints skips by arm against the limit of 60 into the results PR");
        String panel = Files.readString(Path.of("panel-lines-zt.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
