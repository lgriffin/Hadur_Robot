package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-451: the pc-transplant-2 card (plans/pc-transplant-2.queue). */
class PcTransplant2PlanTest {

    @Test
    @Tag("BENCH-451")
    @DisplayName("pc-transplant-2: four arms on its own panel, 12 seeds from 2220000 after a pilot that validates the hybrid; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-transplant-2.queue"));
        String arms = Files.readString(Path.of("plans/pc-transplant-2.arms"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        for (String a : List.of("c", "aa", "bm", "bb")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-transplant-2.txt --seeds 12 --seed-base 2220000 --arms plans/pc-transplant-2.arms"));
        long robots = Files.readString(Path.of("panel-transplant-2.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertTrue(robots >= 250 && robots <= 320, "about 250 to 300 robots, got " + robots);
        assertTrue(queue.contains("watch: field=" + robots), "the scan watch counts the panel");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-transplant-2.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: pilot")
            && queue.contains("  after: scan") && queue.contains("  after: read"), "chain");
        assertTrue(queue.contains("transplant_portfolio.py ${W}-pilot/arms.tsv --validate"), "pilot validates the hybrid");
        assertTrue(queue.contains("transplant_portfolio.py ${W}-scan/arms.tsv --min-seeds 10 --expect-panel " + robots + " --out"), "per-robot and portfolio read refuses a short scan");
        assertTrue(queue.contains("--arms plans/pc-transplant-2-pilot.arms") && queue.contains("--validate --require-hp") && Files.readString(Path.of("plans/pc-transplant-2-pilot.arms")).contains("\nhp | hybrid.HadurPlain 1.0"), "pilot carries the wrapper control");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-transplant-2-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("set W = work/pc-transplant-3\n"));
        assertTrue(arms.contains("opponents/kc.mega.BeepBoop_2.0.jar") && arms.contains("bisect/hybrid.BeepMoveHadurGun_1.0.jar"));
    }

    @Test
    @DisplayName("pc-transplant-2: its work dir is its own (a shared dir reads back another card's battles by seed index)")
    void ownWorkDir() throws Exception {
        try (var files = Files.list(Path.of("plans"))) {
            for (Path f : (Iterable<Path>) files.filter(x -> x.toString().endsWith(".queue"))::iterator) {
                if (f.getFileName().toString().equals("pc-transplant-2.queue")) continue;
                assertFalse(Files.readString(f).contains("set W = work/pc-transplant-3\n"), f + " shares the transplant work dir");
            }
        }
    }
}
