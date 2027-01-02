package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-617: SHIELD-66 on every shield-listed robot, pooled v master and its A/A copy, with a turn-log leg (plans/pc-idle-aim.queue). */
class PcIdleAimPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-617")
    @DisplayName("pc-idle-aim: 316 shield-listed robots on 4 seeds v master and A/A, a pooled pass rule fixed in the header, a turn-log leg on twelve")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-idle-aim.queue"));
        String arms = Files.readString(Path.of("plans/pc-idle-aim.arms"));
        String log = Files.readString(Path.of("plans/pc-idle-aim-log.arms"));
        for (String a : List.of("c", "aa", "si")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4si.jar") && log.contains("\ncl | ") && log.contains("\nsl | ")
            && log.contains("bisect/hadur117.Hadur_3.27.4tl.jar") && log.contains("bisect/hadur117.Hadur_3.27.4sitl.jar"), "arms files name the jars prep builds");
        for (String b : List.of("build-ablation.sh aa", "build-ablation.sh sidle &&", "build-ablation.sh turnlog", "build-ablation.sh sidle,turnlog",
                "test -f bisect/hadur117.Hadur_${V}si.jar", "test -f bisect/hadur117.Hadur_${V}tl.jar", "test -f bisect/hadur117.Hadur_${V}sitl.jar")) {
            assertTrue(queue.contains(b), "prep: " + b);
        }
        assertTrue(queue.contains("--set panel-idle-aim.txt --seeds 4 --seed-base 4560000 --arms plans/pc-idle-aim.arms --out ${W}-scan"), "main leg");
        assertTrue(queue.contains("--set panel-idle-aim-log.txt --seeds 2 --seed-base 4561000 --arms plans/pc-idle-aim-log.arms --out ${W}-log"), "turn-log leg");
        assertTrue(queue.contains("set P = --parallel 16 ") && queue.contains("--cpu-constant live"), "this machine's usual load and the live turn time");
        assertTrue(queue.contains("# Pass rule, fixed here before the run") && queue.contains("above zero against master AND against the A/A copy")
            && queue.contains("# Robots that lose") && queue.contains("shd.idle-aim=0"), "the header states the pass rule and the per-robot opt-out");
        assertTrue(queue.contains("pooled_read.py ${W}-scan/arms.tsv --arm si --control c --copy aa --min-pairs 3 --lose 2.0 --out ${OUT}/pc-idle-aim-pooled.md"), "pooled read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm si --control c --copy aa"), "per-robot low ends");
        assertTrue(queue.contains("turn_log_read.py ${W}-log --out ${OUT}/pc-idle-aim-turns.md"), "turn-log read");
        assertTrue(queue.contains("host_level.py ${W}-scan --control c"), "the opponent's skipped turns are read by arm");
        assertTrue(queue.contains("c == 948") && queue.contains("if (n[a] < 3) exit 1"), "the read needs 3 of 4 battles in each of the 316 x 3 cells");
        assertTrue(!queue.contains("stop: skips"), "no skip stop: skips are what the card measures");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-idle-aim.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "turnlog", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-idle-aim-results") && queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String f : List.of("pc-idle-aim-pooled.md", "pc-idle-aim-hold.md", "pc-idle-aim-turns.md", "pc-idle-aim-host.md", "pc-idle-aim-arms.tsv.gz"))
            assertTrue(pr.contains(f), "results PR lists " + f);

        List<String> panel = rows("panel-idle-aim.txt");
        assertEquals(316, panel.size(), "shield-listed robots of the live field");
        Set<String> names = new HashSet<>();
        for (String l : panel) assertTrue(names.add(l.substring(0, l.indexOf(" | "))), "no robot twice: " + l);
        List<String> logPanel = rows("panel-idle-aim-log.txt");
        assertEquals(12, logPanel.size(), "turn-log robots");
        for (String l : logPanel) assertTrue(names.contains(l.substring(0, l.indexOf(" | "))), "a turn-log robot is on the main panel: " + l);
    }
}
