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

/** BENCH-687: the wall glide with a choice of wall on robots that had no fair read on it, and JKHydra's shot power limit lifted, read on the PC (plans/pc-glide-3.queue). */
class PcGlide3PlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-687")
    @DisplayName("pc-glide-3: one line a robot from plans/glide-3-lines.txt on 24 seeds v c and v A/A, read robot by robot")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-glide-3.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-glide-3.arms"));
        for (String a : List.of("c", "aa", "gh")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4mdgh.jar") && arms.contains("bisect/hadur117.Hadur_3.27.4aa.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("SHIELD_DROP=plans/glide-3-shield-drop.txt CONFIG=plans/glide-3-lines.txt CONFIG_SUFFIX=gh bash ./build-ablation.sh slistdrop,cfglist > ${W}/build-gh.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-gh.log && test -f bisect/hadur117.Hadur_${V}mdgh.jar"), "prep builds the line jar and stops on a key the code does not know");
        assertTrue(queue.contains("--set panel-glide-3.txt --seeds 24 --seed-base 5740000 --arms plans/pc-glide-3.arms --out ${W}-scan"), "24 seeds outside the cloud tests");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm gh --control c --copy aa --max-skips 60 --out ${OUT}/pc-glide-3-hold.md") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends are read");
        assertTrue(queue.contains("python3 tools/verdict.py ${OUT}/pc-glide-3-hold.md ${OUT}/pc-glide-3-host.md && "), "a HOLD the host check rejected is published as NOT COUNTED");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("c == want)}' ${W}-scan/arms.tsv && "), "22 of 24 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-glide-3.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms gh\n", -1).length - 1, "a skip stop on the line arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-glide-3-results") && queue.contains("Why this is not a closed lever") && queue.contains("set ALERT = lgriffin"));
        assertTrue(rows("plans/pc-run-list.txt").contains("pc-glide-3"), "on the run list");

        List<String> panel = rows("panel-glide-3.txt");
        List<String> lines = rows("plans/glide-3-lines.txt");
        assertEquals(6, panel.stream().distinct().count(), "robots");
        assertEquals(lines.size(), panel.size(), "one line a robot");
        assertTrue(queue.contains("watch: field=" + panel.size() + "\n  stop: fails 30\n  stop: dead 8\n  stop: skips 60"), "the scan step watches the panel's size");
        for (String p : panel) {
            String name = p.substring(0, p.indexOf(" | "));
            String line = lines.stream().filter(l -> l.endsWith(" " + name)).findFirst().orElse("");
            assertTrue(p.contains("| power |") ? line.equals("pow.cap=3.0 " + name)
                : line.contains("mov.glide=1,mov.glide-wall=80") && line.contains("mov.stop-go=0,mov.ghost=0") && line.contains("mov.engine=2"), "the line for " + name);
        }
    }
}
