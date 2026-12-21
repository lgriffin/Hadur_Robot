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

/** BENCH-509: the pc-aps-check6 card (plans/pc-aps-check6.queue), master against live v3.26 over the live field. */
class PcApsCheck6PlanTest {

    @Test
    @Tag("BENCH-509")
    @DisplayName("pc-aps-check6: v3.26 twice (c, aa) and master (m) on the live field, 2 fresh seeds, after the live-match check; stop rules; a gate; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-aps-check6.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current master");
        String arms = Files.readString(Path.of("plans/pc-aps-check6.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur 3.26aa | bisect/hadur117.Hadur_3.26aa.jar\n"));
        assertTrue(arms.contains("\naa | hadur117.Hadur 3.26bb | bisect/hadur117.Hadur_3.26bb.jar\n"));
        assertTrue(arms.contains("\nm | hadur117.Hadur " + version + " | bisect/hadur117.Hadur_" + version + ".jar\n"));
        assertTrue(queue.contains("bash ./build-ablation.sh --ref v3.26 aa &&") && queue.contains("bash ./build-ablation.sh --ref v3.26 bb &&"));
        assertTrue(queue.contains("--set census-live.txt --seeds 2 --seed-base 3900000 --arms plans/pc-aps-check6.arms --out ${W} "));
        assertTrue(queue.contains("--shuffle-jobs\n  after: livematch\n"), "the field waits for the live-match check");
        for (String r : List.of("stop: fails 30", "stop: dead 8", "stop: stall 30m", "stop: aa after 20%")) {
            assertTrue(queue.contains("  " + r + "\n"), r);
        }
        assertTrue(queue.contains("--arm m --panel census-live.txt --field 1217 --bar 0.0"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-aps-check6.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-aps-check6-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
