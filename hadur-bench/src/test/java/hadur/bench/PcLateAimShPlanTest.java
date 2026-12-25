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

/** BENCH-555: shd.late-aim=1 on 25 lined shield robots at half the live turn time and at the live one (plans/pc-late-aim-sh.queue): c, its A/A copy and the line arm. */
class PcLateAimShPlanTest {

    @Test
    @Tag("BENCH-555")
    @DisplayName("pc-late-aim-sh: three arms, 25 robots, 16 seeds at the live turn time and 6 at half of it, live-match first, per-robot reads v c and v A/A, a results PR")
    void lateAimShCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-late-aim-sh.queue"));
        String arms = Files.readString(Path.of("plans/pc-late-aim-sh.arms"));
        for (String a : List.of("c", "aa", "sh")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("\nhalf | ./bench-top20.sh ${C} --cpu-constant 1636206 ${P} --set panel-late-aim-sh.txt --seeds 6 --seed-base 4290000 --arms plans/pc-late-aim-sh.arms"), "half the live constant");
        assertTrue(queue.contains("\nlive | ./bench-top20.sh ${C} --cpu-constant live ${P} --set panel-late-aim-sh.txt --seeds 16 --seed-base 4291000 --arms plans/pc-late-aim-sh.arms"), "the live constant");
        assertTrue(!queue.contains("\nquarter |"), "no quarter leg");
        assertTrue(queue.contains("\nlivematch | ./bench-top20.sh ${C} --cpu-constant live") && queue.contains("plans/livematch.arms") && queue.contains("tools/live_match.py"), "live-match check at the live constant");
        assertTrue(queue.contains("plans/lateaim-sh-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a") && queue.contains("for a in sh"));
        assertTrue(queue.contains("for g in half live") && queue.contains("multiarm.py ${W}-$g/arms.tsv --require-aa") && queue.contains("arms-$g-$a-vc.tsv") && queue.contains("arms-$g-$a-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: half") && queue.contains("  after: live") && queue.contains("  after: read"), "prep, livematch, two legs, read, pr in a chain");
        assertTrue(!queue.contains("  stop: skips"), "no skip stop: skipped turns are the variable");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-late-aim-sh-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String g : List.of("half", "live")) assertTrue(pr.contains("pc-late-aim-sh-" + g + "-per-robot-sh-vc.tsv") && pr.contains("pc-late-aim-sh-" + g + "-per-robot-sh-vaa.tsv") && pr.contains("pc-late-aim-sh-" + g + "-multiarm.md"), "results PR lists leg " + g);
        assertTrue(queue.contains("pc-late-aim-sh-levels.txt") && pr.contains("pc-late-aim-sh-levels.txt"), "master's level on each leg goes into the results PR");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1qsh.jar") && queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("Pass rule, fixed before any PC battle") && queue.contains("set ALERT = lgriffin"));
        List<String> panelLines = Files.readAllLines(Path.of("panel-late-aim-sh.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(25, panelLines.size(), "25 robots");
        List<String> lines = Files.readAllLines(Path.of("plans/lateaim-sh-lines.txt"));
        assertEquals(25, lines.stream().filter(l -> l.startsWith("shd.late-aim=1 ")).count(), "one line per robot");
        assertTrue(queue.contains("if (n[a] < (g == \"live\" ? 14 : 5)) exit 1") && queue.contains("c == 75"), "the read needs 14 of 16 (live) or 5 of 6 (half) battles in each of the 75 arm and robot cells");
        String panel = String.join("\n", panelLines) + "\n";
        for (String l : lines) assertTrue(("\n" + panel).contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
