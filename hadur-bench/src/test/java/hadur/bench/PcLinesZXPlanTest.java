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

/** BENCH-638: the old-line audit (plans/pc-lines-zx.queue): c, its A/A copy and the line arm. */
class PcLinesZXPlanTest {

    @Test
    @Tag("BENCH-638")
    @DisplayName("pc-lines-zx: three arms, 49 robots x 24 seeds from 4910000, live-match first, per-robot reads v c and v A/A at 99%, a results PR")
    void linesZwCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-zx.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-zx.arms"));
        for (String a : List.of("c", "aa", "rm")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-lines-zx.txt --seeds 24 --seed-base 4910000 --arms plans/pc-lines-zx.arms"));
        assertTrue(queue.contains("CONFIG_DROP=plans/lineszx-drop.txt CONFIG_SUFFIX=zx bash ./build-ablation.sh cfgdrop"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-zx.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-zx-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms rm"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-lines-zx-per-robot-rm-vc.tsv") && pr.contains("pc-lines-zx-per-robot-rm-vaa.tsv"), "results PR lists the line arm");
        assertTrue(pr.contains("pc-lines-zx-hold.md") && pr.contains("pc-lines-zx-hold99.md") && pr.contains("pc-lines-zx-skips.txt"), "both hold tables and the skips");
        assertTrue(queue.contains("--conf 0.99 --min-lead 1.0") && queue.contains("# Bank rule, fixed here"), "the 99% bar is written on the card");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}zx.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1zx.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == 147"), "the read needs 22 of 24 battles in each of the 147 cells");
        assertTrue(queue.contains("pc-lines-zx-skips.txt") && queue.contains("(limit 60: %s)"), "the read prints skips by arm against the limit of 60");
        List<String> panel = Files.readAllLines(Path.of("panel-lines-zx.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(49, panel.size(), "49 robots");
        List<String> drop = Files.readAllLines(Path.of("plans/lineszx-drop.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(49, drop.size(), "one name a robot");
        for (String name : drop) assertTrue(panel.stream().anyMatch(p -> p.startsWith(name + " | ")), "panel carries " + name);
    }
}
