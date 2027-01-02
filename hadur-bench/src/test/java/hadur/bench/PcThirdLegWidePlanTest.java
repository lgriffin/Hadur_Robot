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

/** BENCH-683: the searched third leg, robot by robot, on 120 path-mover robots that never had it, in two stages (plans/pc-third-leg-wide.queue). */
class PcThirdLegWidePlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    private static Set<String> names(String file) throws IOException {
        return rows(file).stream().map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toSet());
    }

    @Test
    @Tag("BENCH-683")
    @DisplayName("pc-third-leg-wide: a start rule on pc-third-leg's scan, 120 robots on 3 seeds, a bar set from the copy, up to 24 picks on 24 fresh seeds v c and v A/A")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-third-leg-wide.queue"));
        String arms = Files.readString(Path.of("plans/pc-third-leg-wide.arms"));
        for (String a : List.of("c | hadur117.Hadur 3.27.4 | bisect/hadur117.Hadur_3.27.4.jar", "aa | hadur117.Hadur 3.27.4aa | bisect/hadur117.Hadur_3.27.4aa.jar", "tw | hadur117.Hadur 3.27.4tw | bisect/hadur117.Hadur_3.27.4tw.jar")) assertTrue(arms.contains("\n" + a), a);
        assertTrue(queue.contains("python3 tools/third_leg_wide.py panel-third-leg-wide.txt --prior work/pc-third-leg-scan/arms.tsv --out-panel ${W}/panel.txt --out-lines ${W}/lines.txt && "), "the start rule runs before any build");
        String first = Files.readString(Path.of("plans/pc-third-leg.queue"));
        assertTrue(first.contains("set W = work/pc-third-leg\n") && first.contains("--out ${W}-scan "), "the start rule reads the file that pc-third-leg writes");
        assertTrue(queue.contains("CONFIG=${W}/lines.txt CONFIG_SUFFIX=tw bash ./build-ablation.sh cfglist > ${W}/build-tw.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-tw.log"), "prep builds tw from the day's lines");
        assertTrue(queue.contains("--set ${W}/panel.txt --seeds 3 --seed-base 5720000 --arms plans/pc-third-leg-wide.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("sweep_select.py ${W}-screen/arms.tsv --panel ${W}/panel.txt --arms tw --control c --copy aa --seeds 3 --min-bar 1.0 --sd-mult 1.5 --min-wins 2 --max 24 --out-prefix ${W}/stage2"), "the fixed selection rule");
        assertTrue(queue.contains("--set ${W}/stage2-tw.txt --seeds 24 --seed-base 5722000 --arms plans/pc-third-leg-wide.arms --out ${W}-scan "), "stage 2");
        assertTrue(queue.contains("  stop: skips 60 over 100 arms tw\n") && queue.contains("  stop: skips 60 over 24 arms tw\n"), "skip stops on the third-leg arm");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm tw --control c --copy aa --max-skips 60") && queue.contains("host_level.py ${W}-scan --control c") && queue.contains("verdict.py ${OUT}/pc-third-leg-wide-hold.md ${OUT}/pc-third-leg-wide-host.md"), "both low ends and the host level are read");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("fault_check.py ${W}-scan && "), "22 of 24 battles in each stage-2 cell and no fault");
        assertTrue(queue.contains("Selection rule, fixed here") && queue.contains("False holders to expect") && queue.contains("chance") && queue.contains("Why it could win"), "the header states the rule and the odds");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-third-leg-wide.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan", "read")) assertTrue(queue.contains("  after: " + after + "\n"), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-third-leg-wide-results") && queue.contains("set ALERT = lgriffin"));

        Set<String> panel = names("panel-third-leg-wide.txt");
        assertEquals(120, rows("panel-third-leg-wide.txt").size(), "stage-1 robots");
        assertEquals(120, panel.size(), "no robot twice");
        assertTrue(queue.contains("watch: field=120\n"), "the screen watches the panel's size");
        for (String other : List.of("panel-third-leg.txt", "panel-glide.txt", "panel-glide-2.txt")) for (String r : names(other)) assertTrue(!panel.contains(r), r + " is on " + other);
        // the third leg is inert where a robot stands and goes or is shielded
        String table = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java"));
        String stopGo = table.substring(table.indexOf("static String[] stopGos()"), table.indexOf("static String[] heatJits()"));
        for (String r : panel) assertTrue(!stopGo.contains("\"" + r + "\""), "plays stop-and-go: " + r);
        try (var plans = Files.list(Path.of("plans"))) {
            for (Path other : plans.filter(p -> p.toString().endsWith(".queue") && !p.endsWith("pc-third-leg-wide.queue")).collect(Collectors.toList())) {
                var m = java.util.regex.Pattern.compile("--seed-base (\\d+)").matcher(Files.readString(other));
                while (m.find()) assertTrue(Math.abs(Long.parseLong(m.group(1)) - 5721000L) > 3000, "seeds shared with " + other);
            }
        }
        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-third-leg") >= 0 && list.indexOf("pc-third-leg") < list.indexOf("pc-third-leg-wide"), "after pc-third-leg");
    }
}
