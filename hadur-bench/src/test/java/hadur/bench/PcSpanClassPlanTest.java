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

class PcSpanClassPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-688")
    @DisplayName("pc-span-class: the span gun alone on 171 older-gun robots, the day's lines checked, 8 seeds v c and v A/A, one group read")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-span-class.queue"));
        String arms = Files.readString(Path.of("plans/pc-span-class.arms"));
        for (String a : List.of("c | hadur117.Hadur 3.27.4 | bisect/hadur117.Hadur_3.27.4.jar", "aa | hadur117.Hadur 3.27.4aa | bisect/hadur117.Hadur_3.27.4aa.jar", "sg | hadur117.Hadur 3.27.4sg | bisect/hadur117.Hadur_3.27.4sg.jar")) assertTrue(arms.contains("\n" + a), a);
        assertTrue(queue.contains("python3 tools/span_class.py panel-span-class.txt --out-panel ${W}/panel.txt --out-lines ${W}/lines.txt && "), "the day's panel and lines come before any build");
        assertTrue(queue.contains("CONFIG=${W}/lines.txt CONFIG_SUFFIX=sg bash ./build-ablation.sh cfglist > ${W}/build-sg.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-sg.log"), "sg is built from the day's lines");
        assertTrue(queue.contains("--set ${W}/panel.txt --seeds 8 --seed-base 5750000 --arms plans/pc-span-class.arms --out ${W}-scan "), "the scan");
        assertTrue(queue.contains("  stop: skips 60 over 100 arms sg\n"), "skip stop on the gun arm");
        assertTrue(queue.contains("if (n[a] < 7) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("fault_check.py ${W}-scan && "), "7 of 8 battles in each cell and no fault");
        assertTrue(queue.contains("wall_group.py read ${W}-scan/arms.tsv --arm sg --seeds 8 --host ${OUT}/pc-span-class-host.md"), "the group read with this card's seeds");
        assertTrue(queue.contains("# The reading, fixed before the run") && queue.contains("Why this is not a closed lever"), "the header states the rule and the reason");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-span-class.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after + "\n"), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-span-class-results") && queue.contains("set ALERT = lgriffin"));

        List<String> panel = rows("panel-span-class.txt");
        assertEquals(171, panel.size(), "robots");
        assertEquals(171, new HashSet<>(panel).size(), "no robot twice");
        assertTrue(queue.contains("watch: field=171\n"), "the scan watches the panel's size");
        for (String r : panel) assertTrue(!r.startsWith("jk.mega.DrussGT") && !r.contains("Ascendant"), "the span gun lost there: " + r);
        try (var plans = Files.list(Path.of("plans"))) {
            for (Path other : plans.filter(p -> p.toString().endsWith(".queue") && !p.endsWith("pc-span-class.queue")).collect(Collectors.toList())) {
                var m = Pattern.compile("--seed-base (\\d+)").matcher(Files.readString(other));
                while (m.find()) assertTrue(Math.abs(Long.parseLong(m.group(1)) - 5750000L) > 1000, "seeds shared with " + other);
            }
        }
        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-third-leg-wide") >= 0 && list.indexOf("pc-third-leg-wide") < list.indexOf("pc-span-class"), "after the third-leg cards");
    }
}
