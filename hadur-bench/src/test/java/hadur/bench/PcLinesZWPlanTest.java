package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-636: 37 pair lines (plans/pc-lines-zw.queue): c, its A/A copy and the line arm. */
class PcLinesZWPlanTest {

    @Test
    @Tag("BENCH-636")
    @DisplayName("pc-lines-zw: three arms, 37 robots x 24 seeds from 4895000, live-match first, per-robot reads v c and v A/A at 99%, a results PR")
    void linesZwCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-zw.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-zw.arms"));
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-zw.txt --seeds 24 --seed-base 4895000 --arms plans/pc-lines-zw.arms"));
        assertTrue(queue.contains("CONFIG=plans/lineszw-ln-lines.txt CONFIG_SUFFIX=zw bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-zw.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-zw-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-lines-zw-per-robot-ln-vc.tsv") && pr.contains("pc-lines-zw-per-robot-ln-vaa.tsv"), "results PR lists the line arm");
        assertTrue(pr.contains("pc-lines-zw-hold.md") && pr.contains("pc-lines-zw-hold99.md") && pr.contains("pc-lines-zw-skips.txt"), "both hold tables and the skips");
        assertTrue(queue.contains("--conf 0.99 --min-lead 1.0") && queue.contains("# Bank rule, fixed here"), "the 99% bar is written on the card");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}zw.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1zw.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 111"), "the read needs 22 of 24 battles in each of the 111 cells");
        assertTrue(queue.contains("pc-lines-zw-skips.txt") && queue.contains("(limit 60: %s)"), "the read prints skips by arm against the limit of 60");
        List<String> panel = Files.readAllLines(Path.of("panel-lines-zw.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(37, panel.size(), "37 robots");
        List<String> lines = Files.readAllLines(Path.of("plans/lineszw-ln-lines.txt")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(37, lines.size(), "one line a robot");
        assertTrue(lines.stream().allMatch(l -> l.startsWith("mov.ref=1,mov.ref-aim=1 ")), "the pair on every robot");
        for (String l : lines) {
            String name = l.substring(l.indexOf(' ') + 1);
            assertTrue(panel.stream().anyMatch(p -> p.startsWith(name + " | ")), "panel carries " + name);
        }
    }
}
