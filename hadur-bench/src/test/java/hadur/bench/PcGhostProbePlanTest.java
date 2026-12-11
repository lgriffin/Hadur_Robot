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

/** BENCH-394: the field-wide ghost probe (plans/pc-ghost-probe.queue): the drive on for every live-field robot, read by hit rate on its one shot class. */
class PcGhostProbePlanTest {

    @Test
    @Tag("BENCH-394")
    @DisplayName("pc-ghost-probe: c and gall on census-live, one config line a robot, truth logs on, a ledger and probe read, a results PR")
    void probeCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ghost-probe.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-ghost-probe.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\ngall | hadur117.Hadur " + version + "gall |"));
        List<String> census = Files.readAllLines(Path.of("census-live.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        List<String> lines = Files.readAllLines(Path.of("plans/ghost-all.txt"));
        assertEquals(census.size(), lines.size(), "one config line a robot of the live field");
        for (int i = 0; i < lines.size(); i++) assertEquals("mov.ghost=1 " + census.get(i), lines.get(i));
        assertTrue(queue.contains("--set census-live.txt --seeds 1 --seed-base 860000 --arms plans/pc-ghost-probe.arms"));
        assertTrue(!queue.contains("--no-truth-log --set census-live"), "truth logs stay on for the probe");
        assertTrue(queue.contains("tools/ghost_probe.py") && queue.contains("tools/duel_ledger.py"), "the ledger and probe reads");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ghost-probe.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-ghost-probe-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
