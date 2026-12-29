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

/** BENCH-633: 24 per-robot lines (plans/pc-lines-zv.queue): c, its A/A copy and the line arm. */
class PcLinesZVPlanTest {

    @Test
    @Tag("BENCH-633")
    @DisplayName("pc-lines-zv: three arms, 24 robots x 24 seeds from 4880000, live-match first, per-robot reads v c and v A/A at 95% and 99%, a results PR")
    void linesZvCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-zv.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-zv.arms"));
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-zv.txt --seeds 24 --seed-base 4880000 --arms plans/pc-lines-zv.arms"));
        assertTrue(queue.contains("CONFIG=plans/lineszv-ln-lines.txt CONFIG_SUFFIX=zv bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-zv.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-zv-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-lines-zv-per-robot-ln-vc.tsv") && pr.contains("pc-lines-zv-per-robot-ln-vaa.tsv"), "results PR lists the line arm");
        assertTrue(pr.contains("pc-lines-zv-hold.md") && pr.contains("pc-lines-zv-hold99.md") && pr.contains("pc-lines-zv-skips.txt"), "both hold tables and the skips");
        assertTrue(queue.contains("--conf 0.99 --min-lead 1.0") && queue.contains("# Bank rule, fixed here"), "the 99% bar for the reverse-prior block is written on the card");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}zv.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.2zv.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 72"), "the read needs 22 of 24 battles in each of the 72 cells");
        assertTrue(queue.contains("pc-lines-zv-skips.txt") && queue.contains("(limit 60: %s)"), "the read prints skips by arm against the limit of 60");
        List<String> panel = Files.readAllLines(Path.of("panel-lines-zv.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(24, panel.size(), "24 robots");
        List<String> lines = Files.readAllLines(Path.of("plans/lineszv-ln-lines.txt")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(24, lines.size(), "one line a robot");
        assertEquals(21, lines.stream().filter(l -> l.startsWith("mov.rev-prior=8 ")).count(), "reverse prior on 21");
        assertEquals(2, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1,mov.ref-pow=1 ")).count(), "pair with ported power on two");
        assertEquals(1, lines.stream().filter(l -> l.startsWith("mov.ref=1,mov.ref-aim=1 ")).count(), "pair on one");
        for (String l : lines) {
            String name = l.substring(l.indexOf(' ') + 1);
            assertTrue(panel.stream().anyMatch(p -> p.startsWith(name + " | ")), "panel carries " + name);
        }
    }
}
