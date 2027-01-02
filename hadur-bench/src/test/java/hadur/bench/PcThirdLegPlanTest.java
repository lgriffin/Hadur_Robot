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

/** BENCH-682: the searched third leg on 22 robots that do not play the glide, read on the PC on 32 seeds (plans/pc-third-leg.queue). */
class PcThirdLegPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-682")
    @DisplayName("pc-third-leg: the control line and the third-leg line on 22 robots, 32 seeds v c and v A/A, a skip stop on the tl arm, both 95% low ends read")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-third-leg.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-third-leg.arms"));
        for (String a : List.of("c", "aa", "tl")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4tl.jar") && arms.contains("bisect/hadur117.Hadur_3.27.4la.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("CONFIG=plans/third-leg-control-lines.txt CONFIG_SUFFIX=l bash ./build-ablation.sh cfglist") && queue.contains("CONFIG=plans/third-leg-lines.txt CONFIG_SUFFIX=tl bash ./build-ablation.sh cfglist") && queue.contains("plain_name.py bisect/hadur117.Hadur_${V}l.jar"), "prep builds the control line, its copy and the third-leg line");
        assertTrue(queue.contains("--set panel-third-leg.txt --seeds 32 --seed-base 5710000 --arms plans/pc-third-leg.arms --out ${W}-scan"), "32 seeds outside the cloud locks");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm tl --control c --copy aa --max-skips 60 --out ${OUT}/pc-third-leg-hold.md") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends are read");
        assertTrue(queue.contains("python3 tools/verdict.py ${OUT}/pc-third-leg-hold.md ${OUT}/pc-third-leg-host.md && "), "a HOLD the host check rejected is published as NOT COUNTED");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))") && queue.contains("c == want)}' ${W}-scan/arms.tsv && "), "22 of 24 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-third-leg.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms tl\n", -1).length - 1, "a skip stop on the line arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-third-leg-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));

        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.contains("pc-third-leg"), "on the run list");

        List<String> panel = rows("panel-third-leg.txt");
        assertEquals(22, panel.size(), "22 robots");
        List<String> control = rows("plans/third-leg-control-lines.txt");
        List<String> third = rows("plans/third-leg-lines.txt");
        assertEquals(22, control.size());
        assertEquals(22, third.size());
        assertTrue(queue.contains("watch: field=22\n  stop: fails 30\n  stop: dead 8\n  stop: skips 60"), "the scan step watches the panel's size");
        for (String p : panel) {
            String name = p.substring(0, p.indexOf(" | "));
            assertTrue(control.stream().anyMatch(l -> l.endsWith(",mov.search=1 " + name)), "a control line for " + name);
            assertTrue(third.stream().anyMatch(l -> l.endsWith(",mov.search=3 " + name)), "a third-leg line for " + name);
        }
        String glide = Files.readString(Path.of("plans/glide-wall-lines.txt")) + Files.readString(Path.of("panel-glide-wall.txt"));
        for (String p : panel) assertTrue(!glide.contains(p.substring(0, p.indexOf(" | "))), "already on a glide card: " + p);
    }
}
