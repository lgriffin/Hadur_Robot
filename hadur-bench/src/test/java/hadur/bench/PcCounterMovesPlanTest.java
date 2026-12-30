package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * BENCH-653: the counter-movements (COUNTER-1, COUNTER-3, COUNTER-4, COUNTER-5 and the visit view) and one pair
 * on the 129 robots that lose most to the removal, as a matrix in two stages (plans/pc-counter-moves.queue).
 */
class PcCounterMovesPlanTest {

    /** Arm id to the config line it lays on every robot. */
    private static final Map<String, String> ARMS = new LinkedHashMap<>();

    static {
        ARMS.put("ks", "mov.goto=1");
        ARMS.put("kx", "mov.mix=0.3");
        ARMS.put("kg", "mov.gear=4");
        ARMS.put("kf", "mov.flutter=1");
        ARMS.put("kv", "mov.visit=0.5");
        ARMS.put("kz", "mov.gear=4,mov.visit=0.5");
    }

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-653")
    @DisplayName("pc-counter-moves: stage 1 crosses the designs on 129 robots, 3 seeds, against c and A/A and reads them as a matrix; the sweep's fixed rule picks one arm a robot; stage 2 reads each arm's picks on 24 seeds v c and v A/A")
    void twoStageMatrixCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-counter-moves.queue"));
        String s1 = Files.readString(Path.of("plans/pc-counter-moves-s1.arms"));
        assertTrue(s1.contains("\nc | ") && s1.contains("\naa | "), "stage 1 runs the control and its copy");
        assertEquals(ARMS.size() + 2, rows("plans/pc-counter-moves-s1.arms").size(), "c, aa and one arm a design");
        for (Map.Entry<String, String> e : ARMS.entrySet()) {
            String a = e.getKey();
            String arms = Files.readString(Path.of("plans/pc-counter-moves-" + a + ".arms"));
            assertTrue(s1.contains("\n" + a + " | hadur117.Hadur 3.27.3" + a + " | bisect/hadur117.Hadur_3.27.3" + a + ".jar"), "stage 1 arm " + a);
            for (String x : List.of("c", "aa", a)) assertTrue(arms.contains("\n" + x + " | "), "stage-2 arms file " + a + " has " + x);
            assertTrue(queue.contains(a + ":" + e.getValue() + " ") || queue.contains(a + ":" + e.getValue() + ";"), "prep builds " + a + " from " + e.getValue());
            assertTrue(queue.contains("scan-" + a + " |") && queue.contains("--set ${W}/stage2-" + a + ".txt --seeds 24 --seed-base 4993000 --arms plans/pc-counter-moves-" + a + ".arms"), "stage 2 for " + a);
            assertTrue(queue.contains("  stop: skips 80 over 24 arms " + a), "skip stop on arm " + a);
        }
        assertTrue(queue.contains("--set panel-removal-sweep.txt --seeds 3 --seed-base 4992000 --arms plans/pc-counter-moves-s1.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("sweep_select.py ${W}-screen/arms.tsv --panel panel-removal-sweep.txt --arms " + String.join(",", ARMS.keySet())
            + " --control c --copy aa --seeds 3 --min-bar 1.0 --sd-mult 1.5 --min-wins 2 --max 60"), "the fixed selection rule");
        assertTrue(queue.contains("matrix.py read ${W}-screen/arms.tsv --factors plans/matrix/counter-moves.json"), "stage 1 is also read as a matrix");
        assertTrue(queue.contains("selection rule, fixed here") && queue.contains("False holders to expect") && queue.contains("chance"), "the header states the rule and the chance picks");
        assertTrue(queue.contains("Not run, with the reason") && queue.contains("mov.near"), "the header says which design is left out and why");
        assertTrue(queue.contains("stop: skips 80 over 100 arms c aa"), "stage 1 skip stop");
        assertTrue(queue.contains("would be dropped"), "prep fails when a line would be dropped");
        assertTrue(queue.contains("grep -q \"MOV_FLUTTER\" ../hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java"), "prep needs the switches on master");
        assertTrue(queue.contains("hold_read.py ${W}-scan-$t/arms.tsv --arm $t --control c --copy aa --max-skips 80") && queue.contains("host_level.py ${W}-scan-$t --control c"), "both low ends and the host level are read");
        assertTrue(queue.contains("verdict.py ${OUT}/pc-counter-moves-hold-$t.md ${OUT}/pc-counter-moves-host-$t.md"), "a hold the host check rejects is not published as held");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell of every stage-2 run");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-counter-moves.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan-kz", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-counter-moves-results") && queue.contains("set ALERT = lgriffin") && queue.contains("Why it could win"));

        // The matrix file names the same cells and lines as the card builds.
        String factors = Files.readString(Path.of("plans/matrix/counter-moves.json"));
        for (Map.Entry<String, String> e : ARMS.entrySet()) {
            assertTrue(factors.contains("\"" + e.getKey() + "\": ["), "cell " + e.getKey());
            for (String line : e.getValue().split(",(?=mov\\.)")) assertTrue(factors.contains("\"line\": \"" + line + "\""), "factor line " + line);
        }

        List<String> panel = rows("panel-removal-sweep.txt");
        assertEquals(129, panel.size(), "stage-1 robots");
        Set<String> names = panel.stream().map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toSet());
        assertEquals(129, names.size(), "no robot twice");
    }
}
