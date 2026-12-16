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

/** BENCH-455: the pc-pairing card (plans/pc-pairing-2.queue). */
class PcPairing2PlanTest {

    @Test
    @Tag("BENCH-455")
    @DisplayName("pc-pairing-2: six arms on 29 robots, 12 seeds from 2200000 after a validating pilot; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pairing-2.queue"));
        String arms = Files.readString(Path.of("plans/pc-pairing-2.arms"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        for (String a : List.of("c", "aa", "bm", "bp", "bq", "bb")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-pairing.txt --seeds 12 --seed-base 2200000 --arms plans/pc-pairing-2.arms"));
        long robots = Files.readString(Path.of("panel-pairing.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(29, robots);
        assertTrue(queue.contains("watch: field=" + robots), "the scan watch counts the panel");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-pairing-2.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: pilot") && queue.contains("  after: scan") && queue.contains("  after: read"), "chain");
        assertTrue(queue.contains("pairing_read.py ${W}-pilot/arms.tsv --validate"), "pilot validates the hybrids");
        assertTrue(queue.contains("pairing_read.py ${W}-scan/arms.tsv --min-seeds 10 --expect-panel " + robots + " --out"), "read refuses a short scan");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-pairing-2-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("set W = work/pc-pairing-2\n"));
        for (String j : List.of("BeepMoveHadurGun", "BeepMoveBeepPowerHadurAim", "BeepMoveAimHadurPower"))
            assertTrue(arms.contains("bisect/hybrid." + j + "_1.0.jar"), j);
        assertTrue(arms.contains("opponents/kc.mega.BeepBoop_2.0.jar"));
    }
}
