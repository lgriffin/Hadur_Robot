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

/** BENCH-328: the transplant card (plans/pc-transplant.queue): a leader's movement inside our body, measured on the live field. */
class PcTransplantPlanTest {

    @Test
    @Tag("BENCH-328")
    @DisplayName("pc-transplant: six arms on the 681-robot panel, a validating pilot before the scan, hybrids built on the PC and never committed, a results PR")
    void transplantCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-transplant.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/transplant.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "hp", "bm", "mb", "bb"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(queue.contains("bash hybrid/build-hybrid.sh"), "the hybrids are built on the machine, from BeepBoop's own jar");
        assertTrue(queue.contains("tools/transplant_read.py ${W}-pilot/arms.tsv --validate"), "the pilot validates the hybrids");
        assertTrue(queue.contains("\nscan |") && queue.contains("  after: pilot"), "the scan waits for the pilot");
        assertTrue(queue.contains("--set panel-sixref.txt --seeds 3 --seed-base 523000 --arms plans/transplant.arms"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-transplant.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-transplant-2") && queue.contains("open_results_pr.sh claude/pc-transplant-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Umbra"), "the removed rival is not named");
    }
}
