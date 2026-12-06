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

/** BENCH-329: the A/A baseline card (plans/pc-aabase.queue): master against its A/A copy on the 85-97 lower-half panel. */
class PcAaBasePlanTest {

    @Test
    @Tag("BENCH-329")
    @DisplayName("pc-aabase: c and aa on the 465-robot panel, 6 seeds from 530000, a per-robot read and a results PR")
    void aaBaseCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-aabase.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-aabase.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        long robots = Files.readAllLines(Path.of("panel-aabase.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(465, robots, "the panel holds the 465 robots of the band's lower half");
        assertTrue(queue.contains("--set panel-aabase.txt --seeds 6 --seed-base 530000 --arms plans/pc-aabase.arms"));
        assertTrue(queue.contains("tools/aabase_read.py ${W}-scan/arms.tsv"), "the read reports every robot's A/A spread");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-aabase.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-aabase") && queue.contains("open_results_pr.sh claude/pc-aabase-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
