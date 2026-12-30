package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-651: each forced duel gun on the 333 robots that played the copied line, in two stages (plans/pc-gun-force.queue). */
class PcGunForcePlanTest {

    private static final List<String> ARMS = List.of("f1", "f2", "f3");

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-651")
    @DisplayName("pc-gun-force: stage 1 screens 333 robots on 3 seeds against c and A/A, a bar set from the copy picks one arm a robot, stage 2 reads each arm's picks on 24 seeds v c and v A/A")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-gun-force.queue"));
        String s1 = Files.readString(Path.of("plans/pc-gun-force-s1.arms"));
        assertTrue(s1.contains("\nc | ") && s1.contains("\naa | "), "stage 1 runs the control and its copy");
        for (String a : ARMS) {
            String arms = Files.readString(Path.of("plans/pc-gun-force-" + a + ".arms"));
            assertTrue(s1.contains("\n" + a + " | hadur117.Hadur 3.27.3" + a + " | bisect/hadur117.Hadur_3.27.3" + a + ".jar"), "stage 1 arm " + a);
            for (String x : List.of("c", "aa", a)) assertTrue(arms.contains("\n" + x + " | "), "stage-2 arms file " + a + " has " + x);
            assertTrue(queue.contains("scan-" + a + " |") && queue.contains("--set ${W}/stage2-" + a + ".txt --seeds 24 --seed-base 4991000 --arms plans/pc-gun-force-" + a + ".arms"), "stage 2 for " + a);
            assertTrue(queue.contains("  stop: skips 80 over 24 arms " + a), "skip stop on arm " + a);
        }
        assertTrue(queue.contains("--set panel-gun-force.txt --seeds 3 --seed-base 4990000 --arms plans/pc-gun-force-s1.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("sweep_select.py ${W}-screen/arms.tsv --panel panel-gun-force.txt --arms f1,f2,f3 --control c --copy aa --seeds 3 --min-bar 1.0 --sd-mult 1.5 --min-wins 2 --max 60"), "the fixed selection rule");
        assertTrue(queue.contains("Selection rule, fixed here") && queue.contains("False holders to expect") && queue.contains("chance"), "the header states the rule and the chance picks");
        assertTrue(queue.contains("stop: skips 80 over 100 arms c aa"), "stage 1 skip stop");
        for (String k : List.of("gun.force=1", "gun.force=2", "gun.force=3"))
            assertTrue(queue.contains(k), "knob " + k);
        assertTrue(queue.contains("would be dropped"), "prep fails when a knob line would be dropped");
        assertTrue(queue.contains("hold_read.py ${W}-scan-$t/arms.tsv --arm $t --control c --copy aa --max-skips 80") && queue.contains("host_level.py ${W}-scan-$t --control c"), "both low ends and the host level are read");
        assertTrue(queue.contains("verdict.py ${OUT}/pc-gun-force-hold-$t.md ${OUT}/pc-gun-force-host-$t.md"), "a hold the host check rejects is not published as held");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell of every stage-2 run");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-gun-force.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan-f3", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-gun-force-results") && queue.contains("set ALERT = lgriffin") && queue.contains("Why it could win"));

        List<String> panel = rows("panel-gun-force.txt");
        assertEquals(333, panel.size(), "stage-1 robots");
        Set<String> names = panel.stream().map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toSet());
        assertEquals(333, names.size(), "no robot twice");
    }
}
