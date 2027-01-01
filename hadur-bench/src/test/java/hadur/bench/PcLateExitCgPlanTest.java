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

/** BENCH-630: SHIELD-55 late exit on Cigaret 1.31 at half the live turn time and the live one (plans/pc-late-exit-cg.queue): c, its A/A copy and the line arm. */
class PcLateExitCgPlanTest {

    @Test
    @Tag("BENCH-630")
    @DisplayName("pc-late-exit-cg: three arms, one robot x 24 seeds on each of two legs (half and live turn time), live-match first, per-robot reads v c and v A/A, a results PR")
    void pairPrCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-late-exit-cg.queue"));
        String arms = Files.readString(Path.of("plans/pc-late-exit-cg.arms"));
        for (String a : List.of("c", "aa", "le")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("\nhalf | ./bench-top20.sh ${C} --cpu-constant 1636206 ${P} --set panel-late-exit-cg.txt --seeds 24 --seed-base 4552000 --arms plans/pc-late-exit-cg.arms"), "half the live constant");
        assertTrue(queue.contains("\nlive | ./bench-top20.sh ${C} --cpu-constant live ${P} --set panel-late-exit-cg.txt --seeds 24 --seed-base 4553000 --arms plans/pc-late-exit-cg.arms"), "the live constant");
        assertTrue(queue.contains("\nlivematch | ./bench-top20.sh ${C} --cpu-constant live") && queue.contains("plans/livematch.arms") && queue.contains("tools/live_match.py"), "live-match check at the live constant");
        assertTrue(queue.contains("for a in le") && queue.contains("plans/lateexitcg-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("for g in half live") && queue.contains("multiarm.py ${W}-$g/arms.tsv --require-aa") && queue.contains("arms-$g-$a-vc.tsv") && queue.contains("arms-$g-$a-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: half") && queue.contains("  after: live") && queue.contains("  after: read"), "prep, livematch, two legs, read, pr in a chain");
        assertTrue(!queue.contains("quarter") && !queue.contains("  stop: skips"), "no skip stop: skipped turns are the variable");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-late-exit-cg-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String g : List.of("half", "live")) assertTrue(pr.contains("pc-late-exit-cg-" + g + "-per-robot-le-vc.tsv") && pr.contains("pc-late-exit-cg-" + g + "-per-robot-le-vaa.tsv") && pr.contains("pc-late-exit-cg-" + g + "-multiarm.md"), "results PR lists leg " + g);
        assertTrue(queue.contains("python3 tools/hold_read.py ${W}-$g/arms.tsv --arm le --control c --copy aa --out ${OUT}/pc-late-exit-cg-$g-hold.md") && pr.contains("pc-late-exit-cg-half-hold.md") && pr.contains("pc-late-exit-cg-live-hold.md"), "the 95% low end against each control, per leg, goes into the results PR");
        assertTrue(queue.contains("pc-late-exit-cg-levels.txt") && pr.contains("pc-late-exit-cg-levels.txt"), "master's level on each leg goes into the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4qle.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("Pass rule, fixed before any PC battle") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-late-exit-cg.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        List<String> lines = Files.readAllLines(Path.of("plans/lateexitcg-le-lines.txt"));
        assertEquals(1, lines.stream().filter(l -> l.startsWith("shd.late-exit=5,shd.late-by=14 ")).count(), "one line, on Cigaret 1.31");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 3"), "the read needs 22 of 24 battles in each arm and robot cell of each leg");
        String panel = Files.readString(Path.of("panel-late-exit-cg.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
