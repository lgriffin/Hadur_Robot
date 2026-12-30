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

/** BENCH-648: the pc-aps-check8 card (plans/pc-aps-check8.queue), master without the reference package against live v3.27.3 over the live field. */
class PcApsCheck8PlanTest {

    @Test
    @Tag("BENCH-648")
    @DisplayName("pc-aps-check8: v3.27.3 twice (c, aa) and master (m) on the live field, 2 fresh seeds, after the live-match check; stop rules; a read step with no bar; the jars told apart; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-aps-check8.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current master");
        String arms = Files.readString(Path.of("plans/pc-aps-check8.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur 3.27.3aa | bisect/hadur117.Hadur_3.27.3aa.jar\n"));
        assertTrue(arms.contains("\naa | hadur117.Hadur 3.27.3bb | bisect/hadur117.Hadur_3.27.3bb.jar\n"));
        assertTrue(arms.contains("\nm | hadur117.Hadur " + version + " | bisect/hadur117.Hadur_" + version + ".jar\n"));
        assertTrue(queue.contains("bash ./build-ablation.sh --ref v3.27.3 aa &&") && queue.contains("bash ./build-ablation.sh --ref v3.27.3 bb &&"));
        assertTrue(queue.contains("--set census-live.txt --seeds 2 --seed-base 3920000 --arms plans/pc-aps-check8.arms --out ${W} "));
        assertTrue(queue.contains("--shuffle-jobs\n  after: livematch\n"), "the field waits for the live-match check");
        for (String r : List.of("stop: fails 30", "stop: dead 8", "stop: stall 30m", "stop: aa after 20%")) {
            assertTrue(queue.contains("  " + r + "\n"), r);
        }
        assertFalse(queue.contains("--bar"), "a measurement: no bar");
        assertTrue(queue.contains("multiarm.py") && queue.contains("per_robot.py"));
        assertTrue(queue.contains("jar_package_check.py bisect/hadur117.Hadur_${V}.jar hadur117/ref/ --lacks"), "m holds no reference package");
        assertTrue(queue.contains("jar_package_check.py bisect/hadur117.Hadur_3.27.3aa.jar hadur117/ref/ --has") && queue.contains("jar_package_check.py bisect/hadur117.Hadur_3.27.3bb.jar hadur117/ref/ --has"), "c and aa hold it");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-aps-check8.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-aps-check8-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
