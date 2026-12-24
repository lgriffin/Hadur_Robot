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

/** BENCH-546: shd.aim-bail=2 on two robots at two tight turn times and the live one (plans/pc-bail-tight.queue): c, its A/A copy and the line arm. */
class PcBailTightPlanTest {

    @Test
    @Tag("BENCH-546")
    @DisplayName("pc-bail-tight: three arms, two robots x 24 seeds on each of three legs (half, quarter and live turn time), live-match first, per-robot reads v c and v A/A, a results PR")
    void bailTightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-bail-tight.queue"));
        String arms = Files.readString(Path.of("plans/pc-bail-tight.arms"));
        for (String a : List.of("c", "aa", "ab")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("\nhalf | ./bench-top20.sh ${C} --cpu-constant 1636206 ${P} --set panel-bail-tight.txt --seeds 24 --seed-base 4190000 --arms plans/pc-bail-tight.arms"), "half the live constant");
        assertTrue(queue.contains("\nquarter | ./bench-top20.sh ${C} --cpu-constant 818103 ${P} --set panel-bail-tight.txt --seeds 24 --seed-base 4191000 --arms plans/pc-bail-tight.arms"), "a quarter of the live constant");
        assertTrue(queue.contains("\nlive | ./bench-top20.sh ${C} --cpu-constant live ${P} --set panel-bail-tight.txt --seeds 24 --seed-base 4192000 --arms plans/pc-bail-tight.arms"), "the live constant");
        assertTrue(queue.contains("\nlivematch | ./bench-top20.sh ${C} --cpu-constant live") && queue.contains("plans/livematch.arms") && queue.contains("tools/live_match.py"), "live-match check at the live constant");
        assertTrue(queue.contains("for a in ab") && queue.contains("plans/bailtight-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("for g in half quarter live") && queue.contains("multiarm.py ${W}-$g/arms.tsv --require-aa") && queue.contains("arms-$g-$a-vc.tsv") && queue.contains("arms-$g-$a-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: half") && queue.contains("  after: quarter") && queue.contains("  after: live") && queue.contains("  after: read"), "prep, livematch, three legs, read, pr in a chain");
        assertTrue(!queue.contains("  stop: skips"), "no skip stop: skipped turns are the variable");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-bail-tight-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String g : List.of("half", "quarter", "live")) assertTrue(pr.contains("pc-bail-tight-" + g + "-per-robot-ab-vc.tsv") && pr.contains("pc-bail-tight-" + g + "-per-robot-ab-vaa.tsv") && pr.contains("pc-bail-tight-" + g + "-multiarm.md"), "results PR lists leg " + g);
        assertTrue(queue.contains("pc-bail-tight-levels.txt") && pr.contains("pc-bail-tight-levels.txt"), "master's level on each leg goes into the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1qab.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("Pass rule, fixed before any PC battle") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-bail-tight.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(2, robots, "two robots");
        List<String> lines = Files.readAllLines(Path.of("plans/bailtight-ab-lines.txt"));
        assertEquals(robots, lines.stream().filter(l -> l.startsWith("shd.aim-bail=2 ")).count(), "one line per robot");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 6"), "the read needs 22 of 24 battles in each arm and robot cell of each leg");
        String panel = Files.readString(Path.of("panel-bail-tight.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
