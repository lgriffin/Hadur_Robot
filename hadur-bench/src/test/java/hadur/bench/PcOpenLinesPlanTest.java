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

/** BENCH-681: four settings a robot that nobody has read on it, on 130 robots, in two stages (plans/pc-open-lines.queue). */
class PcOpenLinesPlanTest {

    private static final List<String> ARMS = List.of("k1", "k2", "k3", "k4");

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-681")
    @DisplayName("pc-open-lines: stage 1 screens 130 robots on 3 seeds against c and A/A, a bar set from the copy picks one arm a robot, stage 2 reads each arm's picks on 24 seeds v c and v A/A")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-open-lines.queue"));
        String s1 = Files.readString(Path.of("plans/pc-open-lines-s1.arms"));
        assertTrue(s1.contains("\nc | ") && s1.contains("\naa | "), "stage 1 runs the control and its copy");
        for (String a : ARMS) {
            String arms = Files.readString(Path.of("plans/pc-open-lines-" + a + ".arms"));
            assertTrue(s1.contains("\n" + a + " | hadur117.Hadur 3.27.4" + a + " | bisect/hadur117.Hadur_3.27.4" + a + ".jar"), "stage 1 arm " + a);
            for (String x : List.of("c", "aa", a)) assertTrue(arms.contains("\n" + x + " | "), "stage-2 arms file " + a + " has " + x);
            assertTrue(queue.contains("scan-" + a + " |") && queue.contains("--set ${W}/stage2-" + a + ".txt --seeds 24 --seed-base 5602000 --arms plans/pc-open-lines-" + a + ".arms"), "stage 2 for " + a);
            assertTrue(queue.contains("  stop: skips 80 over 24 arms " + a), "skip stop on arm " + a);
        }
        assertTrue(queue.contains("--set panel-open-lines.txt --seeds 3 --seed-base 5600000 --arms plans/pc-open-lines-s1.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("sweep_select.py ${W}-screen/arms.tsv --panel panel-open-lines.txt --arms k1,k2,k3,k4 --control c --copy aa --seeds 3 --min-bar 1.0 --sd-mult 1.5 --min-wins 2 --max 60"), "the fixed selection rule");
        assertTrue(queue.contains("Selection rule, fixed here") && queue.contains("False holders to expect") && queue.contains("chance"), "the header states the rule and the chance picks");
        assertTrue(queue.contains("stop: skips 80 over 100 arms c aa"), "stage 1 skip stop");
        assertTrue(queue.contains("would be dropped"), "prep fails when a knob line would be dropped");
        assertTrue(queue.contains("hold_read.py ${W}-scan-$t/arms.tsv --arm $t --control c --copy aa --max-skips 60") && queue.contains("host_level.py ${W}-scan-$t --control c"), "both low ends and the host level are read");
        assertTrue(queue.contains("verdict.py ${OUT}/pc-open-lines-hold-$t.md ${OUT}/pc-open-lines-host-$t.md"), "a hold the host check rejects is not published as held");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell of every stage-2 run");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-open-lines.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan-k4", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-open-lines-results") && queue.contains("set ALERT = lgriffin") && queue.contains("Why it could win"));

        List<String> panel = rows("panel-open-lines.txt");
        assertEquals(130, panel.size(), "stage-1 robots");
        Set<String> names = panel.stream().map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toSet());
        assertEquals(130, names.size(), "no robot twice");
        assertTrue(queue.contains("watch: field=130\n"), "the screen watches the panel's size");
        for (String f : List.of("panel-glide.txt", "panel-glide-2.txt")) for (String r : rows(f)) assertTrue(!names.contains(r.substring(0, r.indexOf(" | "))), "already plays the glide: " + r);
        Set<String> lines = new java.util.HashSet<>();
        for (String a : ARMS) {
            List<String> cfg = rows("plans/open-lines-" + a + ".txt");
            assertEquals(names, cfg.stream().map(l -> l.substring(l.indexOf(' ') + 1)).collect(Collectors.toSet()), "a line for each robot in " + a);
            assertEquals(130, cfg.size());
            for (String l : cfg) assertTrue(lines.add(l), "the same setting twice on a robot: " + l);
            assertTrue(queue.contains("for t in k1 k2 k3 k4; do CONFIG=plans/open-lines-$t.txt CONFIG_SUFFIX=$t"), "prep builds " + a);
        }
        String table = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java"));
        String stopGo = table.substring(table.indexOf("static String[] stopGos()"), table.indexOf("static String[] heatJits()"));
        for (String l : lines) if (l.contains("mov.stop-go=1")) assertTrue(!stopGo.contains("\"" + l.substring(l.indexOf(' ') + 1) + "\""), "already plays stop-and-go: " + l);
        assertTrue(queue.contains("fault_check.py ${W}-scan-$t || exit 1"), "a fault in the stage that counts stops the read");
        try (var plans = Files.list(Path.of("plans"))) {
            for (Path other : plans.filter(p -> p.toString().endsWith(".queue") && !p.endsWith("pc-open-lines.queue")).collect(Collectors.toList())) {
                var m = java.util.regex.Pattern.compile("--seed-base (\\d+)").matcher(Files.readString(other));
                while (m.find()) assertTrue(Math.abs(Long.parseLong(m.group(1)) - 5601000L) > 3000, "seeds shared with " + other);
            }
        }
        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-losses-jan2") < list.indexOf("pc-open-lines"), "after pc-losses-jan2");
    }
}
