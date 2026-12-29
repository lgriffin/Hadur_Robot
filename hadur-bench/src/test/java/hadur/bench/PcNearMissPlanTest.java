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

/** BENCH-633: nine near-miss robot and switch pairs (plans/pc-near-miss.queue): c, its A/A copy and the line arm. */
class PcNearMissPlanTest {

    @Test
    @Tag("BENCH-633")
    @DisplayName("pc-near-miss: three arms, nine robots x 48 seeds from 4770000, live-match first, per-robot reads v c and v A/A, a results PR")
    void nearMissCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-near-miss.queue"));
        String arms = Files.readString(Path.of("plans/pc-near-miss.arms"));
        List<String> lineArms = List.of("ln");
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-near-miss.txt --seeds 48 --seed-base 4770000 --arms plans/pc-near-miss.arms"));
        assertTrue(queue.contains("for a in ln") && queue.contains("SHIELD_EXIT0=plans/nearmiss-x0.txt SHIELD_FIRE=plans/nearmiss-sf.txt") && queue.contains("CONFIG=plans/nearmiss-$a-lines.txt") && queue.contains("build-ablation.sh sx0list,sfirelist,cfglist"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-near-miss.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-near-miss-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms ln"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-near-miss-per-robot-" + a + "-vc.tsv") && pr.contains("pc-near-miss-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}x0sfnm.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1x0sfnm.jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm ln --conf 0.99 --min-lead 1.0 --max-skips 60") && queue.contains("Bank rule, fixed here before the run for nine tests") && pr.contains("pc-near-miss-hold.md"), "the bank bar for nine tests is in the card and its table in the results PR");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-near-miss.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(9, robots, "nine robots");
        List<String> lines = new java.util.ArrayList<>(Files.readAllLines(Path.of("plans/nearmiss-ln-lines.txt")));
        assertEquals(6, lines.stream().filter(l -> l.startsWith("shd.") || l.startsWith("mov.")).count(), "six config lines");
        for (String f : List.of("plans/nearmiss-x0.txt", "plans/nearmiss-sf.txt")) for (String l : Files.readAllLines(Path.of(f))) lines.add("list " + l);
        assertTrue(queue.contains("if (n[a] < 44) exit 1") && queue.contains("c == 27"), "the read needs 44 of 48 battles in each arm and robot cell");
        assertTrue(queue.contains("pc-near-miss-skips.txt") && queue.contains("(limit 60: %s)") && pr.contains("pc-near-miss-skips.txt"), "the read prints skips by arm against the limit of 60 into the results PR");
        String panel = Files.readString(Path.of("panel-near-miss.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
