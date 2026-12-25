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

/** BENCH-552: the aim pair line with mov.ref-yield=1 on one shield-listed robot at two tight turn times and the live one (plans/pc-pair-pr.queue): c, its A/A copy and the line arm. */
class PcPairPrPlanTest {

    @Test
    @Tag("BENCH-552")
    @DisplayName("pc-pair-pr: three arms, one robot x 24 seeds on each of three legs (half, quarter and live turn time), live-match first, per-robot reads v c and v A/A, a results PR")
    void pairPrCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pair-pr.queue"));
        String arms = Files.readString(Path.of("plans/pc-pair-pr.arms"));
        for (String a : List.of("c", "aa", "pa")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("\nhalf | ./bench-top20.sh ${C} --cpu-constant 1636206 ${P} --set panel-pair-pr.txt --seeds 24 --seed-base 4250000 --arms plans/pc-pair-pr.arms"), "half the live constant");
        assertTrue(queue.contains("\nquarter | ./bench-top20.sh ${C} --cpu-constant 818103 ${P} --set panel-pair-pr.txt --seeds 24 --seed-base 4251000 --arms plans/pc-pair-pr.arms"), "a quarter of the live constant");
        assertTrue(queue.contains("\nlive | ./bench-top20.sh ${C} --cpu-constant live ${P} --set panel-pair-pr.txt --seeds 24 --seed-base 4252000 --arms plans/pc-pair-pr.arms"), "the live constant");
        assertTrue(queue.contains("\nlivematch | ./bench-top20.sh ${C} --cpu-constant live") && queue.contains("plans/livematch.arms") && queue.contains("tools/live_match.py"), "live-match check at the live constant");
        assertTrue(queue.contains("for a in pa") && queue.contains("plans/pairpr-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("for g in half quarter live") && queue.contains("multiarm.py ${W}-$g/arms.tsv --require-aa") && queue.contains("arms-$g-$a-vc.tsv") && queue.contains("arms-$g-$a-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: half") && queue.contains("  after: quarter") && queue.contains("  after: live") && queue.contains("  after: read"), "prep, livematch, three legs, read, pr in a chain");
        assertTrue(!queue.contains("  stop: skips"), "no skip stop: skipped turns are the variable");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-pair-pr-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String g : List.of("half", "quarter", "live")) assertTrue(pr.contains("pc-pair-pr-" + g + "-per-robot-pa-vc.tsv") && pr.contains("pc-pair-pr-" + g + "-per-robot-pa-vaa.tsv") && pr.contains("pc-pair-pr-" + g + "-multiarm.md"), "results PR lists leg " + g);
        assertTrue(queue.contains("pc-pair-pr-levels.txt") && pr.contains("pc-pair-pr-levels.txt"), "master's level on each leg goes into the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1qpa.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("Pass rule, fixed before any PC battle") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-pair-pr.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        List<String> lines = Files.readAllLines(Path.of("plans/pairpr-pa-lines.txt"));
        assertEquals(robots, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1,mov.ref-yield=1 ")).count(), "one line per robot");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 3"), "the read needs 22 of 24 battles in each arm and robot cell of each leg");
        String panel = Files.readString(Path.of("panel-pair-pr.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
