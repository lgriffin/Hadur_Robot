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

/** BENCH-463: the pass rule as our gun (plans/pc-gun-pass.queue): c, its A/A copy and the knob arm on eight robots. */
class PcGunPassPlanTest {

    @Test
    @Tag("BENCH-463")
    @DisplayName("pc-gun-pass: three arms, eight robots x 24 seeds from 2430000, live-match first, per-robot reads v c and v A/A, a results PR")
    void gunPassCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-gun-pass.queue"));
        String arms = Files.readString(Path.of("plans/pc-gun-pass.arms"));
        List<String> lineArms = List.of("gp");
        for (String a : List.of("c", "aa", "gp")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-gun-pass.txt --seeds 24 --seed-base 2430000 --arms plans/pc-gun-pass.arms"));
        assertTrue(queue.contains("for a in gp") && queue.contains("plans/gunpass-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-gun-pass.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-gun-pass-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-gun-pass-per-robot-" + a + "-vc.tsv") && pr.contains("pc-gun-pass-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1q" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-gun-pass.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(8, robots, "eight robots");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/gunpass-" + a + "-lines.txt"));
            String knobs = "gun.pass=1 ";
            assertEquals(robots, lines.stream().filter(l -> l.startsWith(knobs)).count(), "one line per robot in " + a);
        }
    }
}
