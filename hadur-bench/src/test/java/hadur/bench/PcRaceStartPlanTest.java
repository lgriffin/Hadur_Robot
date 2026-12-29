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

/** BENCH-600: the energy race started by our own low hit rate (POW-35) on three robots, master v its A/A copy v the arm (plans/pc-race-start.queue). */
class PcRaceStartPlanTest {

    @Test
    @Tag("BENCH-600")
    @DisplayName("pc-race-start: three arms (c, aa, rg), three robots x 24 seeds from 3000000, live-match first, per-robot reads v c and v A/A, a results PR")
    void raceStartCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-race-start.queue"));
        String arms = Files.readString(Path.of("plans/pc-race-start.arms"));
        for (String a : List.of("c", "aa", "rg")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-rs3.txt --seeds 24 --seed-base 3000000 --arms plans/pc-race-start.arms"));
        assertTrue(queue.contains("bash ./build-ablation.sh raceauto") && queue.contains("test -f bisect/hadur117.Hadur_${V}rg.jar"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("pc-race-start-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-race-start.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-race-start-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-race-start-per-robot-rg-vc.tsv") && pr.contains("pc-race-start-per-robot-rg-vaa.tsv"), "results PR lists the arm's reads");
        assertTrue(queue.contains("  stop: skips 250 over 16 arms c aa rg"), "skip limit");
        assertTrue(queue.contains("Why it should be run") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-rs3.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(3, robots, "three robots");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3rg.jar"), "arms file names the jar prep builds for rg");
        assertTrue(Files.readString(Path.of("../hadur-core/src/main/java/hadur117/core/duel/DuelController.java")).contains("AUTO_RACE"), "master carries POW-35");
    }
}
