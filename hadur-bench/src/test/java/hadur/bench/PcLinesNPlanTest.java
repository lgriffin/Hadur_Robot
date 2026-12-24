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

/** BENCH-509: the two lines held for skipped turns on a master that spreads its tree rebuilds, and that change against master before it (plans/pc-lines-n.queue). */
class PcLinesNPlanTest {

    @Test
    @Tag("BENCH-509")
    @DisplayName("pc-lines-n: two held lines x 24 seeds from 3670000, then master before the spread rebuild on twelve pair robots x 8 seeds, skips beside the score")
    void linesNCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-n.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-n.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-n.txt --seeds 24 --seed-base 3670000 --arms plans/pc-lines-n.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("plans/linesn-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa ") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-n.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-n-results"));
        assertTrue(queue.contains("  stop: skips 100 over 16 arms c aa") && queue.contains("  stop: skips 400 over 8 arms ln"), "skip stops sized for long battles: the controls and the line arm apart");
        assertTrue(queue.contains("pc-lines-n-skips.txt") && queue.contains("(limit 60: %s)"), "the read prints skips by arm and robot against the limit of 60");
        assertTrue(queue.contains("--require-aa --battle-sd 5"), "A/A band sized for two noisy robots");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 6"), "the read needs 22 of 24 battles in each arm and robot cell");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-lines-n-per-robot-" + a + "-vc.tsv") && pr.contains("pc-lines-n-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-lines-n.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(2, robots, "two robots");
        List<String> lines = Files.readAllLines(Path.of("plans/linesn-ln-lines.txt"));
        assertEquals(List.of("mov.ref-pow=1 jk.melee.Neuromancer 7.12", "pow.cap=0.1 jk.mega.DrussGT 3.1.20"), lines, "the two held lines");
        String fixArms = Files.readString(Path.of("plans/pc-lines-n-fix.arms"));
        for (String x : List.of("c", "aa", "pf")) assertTrue(fixArms.contains("\n" + x + " | "), "scan 2 arm " + x);
        assertTrue(fixArms.contains("bisect/hadur117.Hadur_3.27.1qpf.jar") && queue.contains("test -f bisect/hadur117.Hadur_${V}qpf.jar"), "prep builds the jar scan 2 names");
        assertTrue(queue.matches("(?s).*CONFIG=plans/linesn-pf-lines.txt CONFIG_SUFFIX=qpf bash ./build-ablation.sh --ref [0-9a-f]{40} cfglist.*"), "master before the change is built from a pinned commit");
        assertTrue(queue.contains("grep -q 'adoptShadow' ../hadur-robot/src/main/java/hadur117/ref/utils/KdTree.java"), "prep checks master has the spread rebuild");
        assertTrue(queue.contains("--set panel-lines-n-fix.txt --seeds 8 --seed-base 3671000 --arms plans/pc-lines-n-fix.arms") && queue.contains("  after: fixscan"), "scan 2 runs before the read");
        assertTrue(queue.contains("if (n[a] < 88) exit 1") && queue.contains("pc-lines-n-fix-skips.txt") && queue.contains("--arms pf "), "scan 2 has its own count gate, skip table and per-robot read");
        assertTrue(queue.contains("fix-pf-vc.tsv") && queue.contains("fix-pf-vaa.tsv") && queue.contains("pc-lines-n-fix-per-robot-pf-vc.tsv") && queue.contains("pc-lines-n-fix-per-robot-pf-vaa.tsv"), "scan 2 reads master before the change against c and against the A/A copy apart");
        assertEquals(12, Files.readString(Path.of("panel-lines-n-fix.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count(), "twelve pair robots");
        String shipped = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java"));
        for (String l : Files.readAllLines(Path.of("plans/linesn-pf-lines.txt"))) assertTrue(shipped.contains("\"" + l + "\""), "the pre-change arm's line is one master carries: " + l);
        String panel = Files.readString(Path.of("panel-lines-n.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
