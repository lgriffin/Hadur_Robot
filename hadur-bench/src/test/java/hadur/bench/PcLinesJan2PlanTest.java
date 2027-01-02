package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PcLinesJan2PlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-690")
    @DisplayName("pc-lines-jan2: three lines read one by one and the pass gun on 18 robots read as one group, the day's lines checked, 24 seeds v c and v A/A")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-jan2.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-jan2.arms"));
        for (String a : List.of("c | hadur117.Hadur 3.27.4 | bisect/hadur117.Hadur_3.27.4.jar", "aa | hadur117.Hadur 3.27.4aa | bisect/hadur117.Hadur_3.27.4aa.jar", "ln | hadur117.Hadur 3.27.4ln | bisect/hadur117.Hadur_3.27.4ln.jar")) assertTrue(arms.contains("\n" + a), a);
        assertTrue(queue.contains("python3 tools/day_lines.py panel-lines-jan2.txt plans/lines-jan2-keys.txt --out-panel ${W}/panel.txt --out-lines ${W}/lines.txt && "), "the day's panel and lines come before any build");
        assertTrue(queue.contains("CONFIG=${W}/lines.txt CONFIG_SUFFIX=ln bash ./build-ablation.sh cfglist > ${W}/build-ln.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-ln.log"), "ln is built from the day's lines");
        assertTrue(queue.contains("--set ${W}/panel.txt --seeds 24 --seed-base 5770000 --arms plans/pc-lines-jan2.arms --out ${W}-scan "), "the scan");
        assertTrue(queue.contains("  stop: skips 60 over 100 arms ln\n"), "skip stop on the line arm");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("fault_check.py ${W}-scan && "), "22 of 24 battles in each cell and no fault");
        assertTrue(queue.contains("for r in holder pass; do ") && queue.contains("> ${W}/$r.tsv || exit 1; done"), "the two reads see their own robots only");
        assertTrue(queue.contains("hold_read.py ${W}/holder.tsv --arm ln --control c --copy aa --max-skips 60 --out ${OUT}/pc-lines-jan2-hold.md"), "the three robots one by one");
        assertTrue(queue.contains("wall_group.py read ${W}/pass.tsv --arm ln --seeds 24 --host ${OUT}/pc-lines-jan2-host.md"), "the group read with this card's seeds");
        assertTrue(queue.contains("verdict.py ${OUT}/pc-lines-jan2-hold.md ${OUT}/pc-lines-jan2-host.md && "), "a HOLD the host check rejected is published as NOT COUNTED");
        assertTrue(queue.contains("# The reading, fixed before the run") && queue.contains("Why this is not a closed lever"), "the header states the rule and the reason");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-jan2.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after + "\n"), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-jan2-results") && queue.contains("set ALERT = lgriffin"));

        List<String> panel = rows("panel-lines-jan2.txt");
        assertEquals(21, new HashSet<>(panel).size(), "no robot twice");
        assertEquals(3, panel.stream().filter(r -> r.contains(" | holder | ")).count(), "robots read one by one");
        assertEquals(18, panel.stream().filter(r -> r.contains(" | pass | ")).count(), "robots in the group");
        assertTrue(queue.contains("watch: field=" + panel.size() + "\n"), "the scan watches the panel's size");
        List<String> keys = rows("plans/lines-jan2-keys.txt");
        assertEquals(panel.size(), keys.size(), "one settings row a robot");
        for (String r : panel) {
            String name = r.substring(0, r.indexOf(" | "));
            String key = keys.stream().filter(k -> k.endsWith(" " + name)).findFirst().orElse("");
            assertTrue(r.contains(" | pass | ") ? key.equals("gun.span=0,gun.pass=1 " + name) : !key.isEmpty(), "the settings for " + name);
        }
        try (var plans = Files.list(Path.of("plans"))) {
            for (Path other : plans.filter(p -> p.toString().endsWith(".queue") && !p.endsWith("pc-lines-jan2.queue")).collect(Collectors.toList())) {
                var m = Pattern.compile("--seed-base (\\d+)").matcher(Files.readString(other));
                while (m.find()) assertTrue(Math.abs(Long.parseLong(m.group(1)) - 5770000L) > 1000, "seeds shared with " + other);
            }
        }
        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-span-class") >= 0 && list.indexOf("pc-span-class") < list.indexOf("pc-lines-jan2"), "after the card with the span gun on most of the same robots");
    }
}
