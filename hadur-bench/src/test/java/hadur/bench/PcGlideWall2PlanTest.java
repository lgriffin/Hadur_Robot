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

/** BENCH-685: the choice of wall on the 14 glide robots that leaned ahead without holding, read on the PC on 48 seeds (plans/pc-glide-wall-2.queue). */
class PcGlideWall2PlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-685")
    @DisplayName("pc-glide-wall-2: one line a robot from plans/glide-wall-2-lines.txt on 48 seeds v c and v A/A, read robot by robot and as one group")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-glide-wall-2.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-glide-wall-2.arms"));
        for (String a : List.of("c", "aa", "gw")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4gw.jar") && arms.contains("bisect/hadur117.Hadur_3.27.4aa.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("CONFIG=plans/glide-wall-2-lines.txt CONFIG_SUFFIX=gw bash ./build-ablation.sh cfglist > ${W}/build-gw.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-gw.log && test -f bisect/hadur117.Hadur_${V}gw.jar"), "prep builds the line jar and stops on a key the code does not know");
        assertTrue(queue.contains("--set panel-glide-wall-2.txt --seeds 48 --seed-base 5730000 --arms plans/pc-glide-wall-2.arms --out ${W}-scan"), "48 seeds outside the cloud tests");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm gw --control c --copy aa --max-skips 60 --out ${OUT}/pc-glide-wall-2-hold.md") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends are read");
        assertTrue(queue.contains("python3 tools/verdict.py ${OUT}/pc-glide-wall-2-hold.md ${OUT}/pc-glide-wall-2-host.md && "), "a HOLD the host check rejected is published as NOT COUNTED");
        assertTrue(queue.contains("if (n[a] < 44) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("c == want)}' ${W}-scan/arms.tsv && "), "44 of 48 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-glide-wall-2.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms gw\n", -1).length - 1, "a skip stop on the line arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-glide-wall-2-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));

        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-third-leg-wide") < list.indexOf("pc-glide-wall-2"), "at the end of the night's list");

        assertTrue(queue.contains("pooled_read.py ${W}-scan/arms.tsv --arm gw --control c --copy aa --min-pairs 44 --lose 1.0 --out ${OUT}/pc-glide-wall-2-pooled.md && ") && queue.contains("Bank rule, two reads fixed beforehand"), "the group read");

        List<String> panel = rows("panel-glide-wall-2.txt");
        List<String> lines = rows("plans/glide-wall-2-lines.txt");
        assertEquals(lines.size(), panel.size(), "one line a robot");
        assertTrue(queue.contains("watch: field=" + panel.size() + "\n  stop: fails 30\n  stop: dead 8\n  stop: skips 60"), "the scan step watches the panel's size");
        String table = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java"));
        assertEquals(14, panel.stream().distinct().count(), "robots");
        for (String p : panel) {
            String name = p.substring(0, p.indexOf(" | "));
            assertTrue(table.lines().anyMatch(l -> l.contains("mov.glide=1") && l.contains(" " + name + "\"")), "plays the glide on master: " + name);
            assertTrue(lines.stream().anyMatch(l -> l.equals("mov.glide-wall=80 " + name)), "a line for " + name);
        }
    }
}
