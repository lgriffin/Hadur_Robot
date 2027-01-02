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

/** BENCH-689: chargers' close shots priced by their plain aims in the near drive, read on the PC (plans/pc-ram-aims.queue). */
class PcRamAimsPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-689")
    @DisplayName("pc-ram-aims: one line a robot from plans/ram-aims-lines.txt on 24 seeds v c and v A/A, read robot by robot")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ram-aims.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-ram-aims.arms"));
        for (String a : List.of("c", "aa", "am")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4am.jar") && arms.contains("bisect/hadur117.Hadur_3.27.4aa.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("CONFIG=plans/ram-aims-lines.txt CONFIG_SUFFIX=am bash ./build-ablation.sh cfglist > ${W}/build-am.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-am.log && test -f bisect/hadur117.Hadur_${V}am.jar"), "prep builds the line jar and stops on a key the code does not know");
        assertTrue(queue.contains("--set panel-ram-aims.txt --seeds 24 --seed-base 5761000 --arms plans/pc-ram-aims.arms --out ${W}-scan"), "24 seeds outside the cloud tests");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm am --control c --copy aa --max-skips 60 --out ${OUT}/pc-ram-aims-hold.md") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends are read");
        assertTrue(queue.contains("python3 tools/verdict.py ${OUT}/pc-ram-aims-hold.md ${OUT}/pc-ram-aims-host.md && "), "a HOLD the host check rejected is published as NOT COUNTED");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("c == want)}' ${W}-scan/arms.tsv && "), "22 of 24 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ram-aims.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms am\n", -1).length - 1, "a skip stop on the line arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-ram-aims-results") && queue.contains("Why this is not a closed lever") && queue.contains("set ALERT = lgriffin"));
        assertTrue(rows("plans/pc-run-list.txt").contains("pc-ram-aims"), "on the run list");

        List<String> panel = rows("panel-ram-aims.txt");
        List<String> lines = rows("plans/ram-aims-lines.txt");
        assertEquals(20, panel.stream().distinct().count(), "robots");
        assertEquals(lines.size(), panel.size(), "one line a robot");
        assertTrue(queue.contains("watch: field=" + panel.size() + "\n  stop: fails 30\n  stop: dead 8\n  stop: skips 60"), "the scan step watches the panel's size");
        for (String p : panel) {
            String name = p.substring(0, p.indexOf(" | "));
            String line = lines.stream().filter(l -> l.endsWith(" " + name)).findFirst().orElse("");
            assertTrue(p.contains("| near |") ? line.equals("mov.ram-aims=1 " + name)
                : line.startsWith("mov.engine=2,") && line.contains(",mov.ram-near=120,mov.ram-aims=1 "), "the line for " + name);
        }
    }
}
