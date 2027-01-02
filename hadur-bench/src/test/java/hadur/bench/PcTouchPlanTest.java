package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-684: the wall glide where an older setting had held its shots, read on the PC on 24 seeds (plans/pc-touch.queue). */
class PcTouchPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-684")
    @DisplayName("pc-touch: one line a robot from plans/touch-lines.txt on 24 seeds v c and v A/A, a skip stop on the line arm, both 95% low ends read")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-touch.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-touch.arms"));
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4ln.jar") && arms.contains("bisect/hadur117.Hadur_3.27.4aa.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("CONFIG=plans/touch-lines.txt CONFIG_SUFFIX=ln bash ./build-ablation.sh cfglist > ${W}/build-ln.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-ln.log && test -f bisect/hadur117.Hadur_${V}ln.jar"), "prep builds the line jar and stops on a key the code does not know");
        assertTrue(queue.contains("--set panel-touch.txt --seeds 24 --seed-base 5620000 --arms plans/pc-touch.arms --out ${W}-scan"), "24 seeds outside the cloud locks");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm ln --control c --copy aa --max-skips 60 --out ${OUT}/pc-touch-hold.md") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends are read");
        assertTrue(queue.contains("python3 tools/verdict.py ${OUT}/pc-touch-hold.md ${OUT}/pc-touch-host.md && "), "a HOLD the host check rejected is published as NOT COUNTED");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("c == want)}' ${W}-scan/arms.tsv && "), "22 of 24 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-touch.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms ln\n", -1).length - 1, "a skip stop on the line arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-touch-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));

        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-losses-jan2") < list.indexOf("pc-touch") && list.indexOf("pc-touch") < list.indexOf("pc-open-lines"), "after pc-losses-jan2, before pc-open-lines");

        List<String> panel = rows("panel-touch.txt");
        List<String> lines = rows("plans/touch-lines.txt");
        assertEquals(lines.size(), panel.size(), "one line a robot");
        assertTrue(queue.contains("watch: field=" + panel.size() + "\n  stop: fails 30\n  stop: dead 8\n  stop: skips 60"), "the scan step watches the panel's size");
        for (String p : panel) {
            String name = p.substring(0, p.indexOf(" | "));
            assertTrue(lines.stream().anyMatch(l -> l.endsWith(" " + name)), "a line for " + name);
        }
    }
}
