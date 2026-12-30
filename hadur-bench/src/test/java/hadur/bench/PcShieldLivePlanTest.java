package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-609: master and its A/A copy on 24 shield-listed robots at the live and the pinned clock (plans/pc-shield-live.queue). */
class PcShieldLivePlanTest {

    @Test
    @Tag("BENCH-609")
    @DisplayName("pc-shield-live: c and aa, 24 robots, a live-turn-time leg of 10 seeds and a half-turn-time leg of 6, live-match first, one read, a results PR")
    void shieldLiveCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-shield-live.queue"));
        String arms = Files.readString(Path.of("plans/pc-shield-live.arms"));
        for (String a : java.util.List.of("c", "aa")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--cpu-constant live ${P} --set panel-shield-live.txt --seeds 10 --seed-base 4540000 --arms plans/pc-shield-live.arms"));
        assertTrue(queue.contains("--cpu-constant 1636206 ${P} --set panel-shield-live.txt --seeds 6 --seed-base 4541000 --arms plans/pc-shield-live.arms"));
        assertTrue(!queue.contains("--no-truth-log ${W}") && !queue.contains("--set panel-shield-live.txt --no-truth-log"), "the shield log stays on for both legs");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scanlive") && queue.contains("  after: scantight") && queue.contains("  after: read"), "prep, live-match, both legs, read, pr in a chain");
        assertTrue(queue.contains("tools/shield_live_read.py ${W}-live/arms.tsv ${W}-tight/arms.tsv --panel panel-shield-live.txt --expect-base 10 --expect-tight 6"));
        assertTrue(queue.contains("pc-shield-live-hadur-logs-tight.tgz") && queue.contains("pc-shield-live-hadur-logs-live.tgz"), "hadur.log of both legs go into the results PR");
        assertTrue(!queue.contains("3272413 ${P}"), "the two legs differ in turn time: live resolves to 3272413, the tight leg is half of it");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-shield-live-results") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("REAL COLLAPSE") && queue.contains("Rule set before the run"), "the collapse rule is in the header");
        assertEquals(24, Files.readString(Path.of("panel-shield-live.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count(), "24 robots");
        String matrix = Files.readString(Path.of("panel-matrix-shield.txt"));
        for (String l : Files.readAllLines(Path.of("panel-shield-live.txt"))) {
            if (l.isBlank() || l.startsWith("#")) continue;
            assertTrue(!matrix.contains(l.substring(0, l.indexOf(" | "))), "not on pc-matrix-shield: " + l);
        }
    }
}
