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

/** BENCH-447: the pc-gap-read card (plans/pc-gap-read.queue). */
class PcGapReadPlanTest {

    @Test
    @Tag("BENCH-447")
    @DisplayName("pc-gap-read: own panel and arms; 20 robots x 36 seeds from 1960000 after the live-match check; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-gap-read.queue"));
        String arms = Files.readString(Path.of("plans/pc-gap-read.arms"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        for (String a : List.of("c", "aa", "bb")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-gap-read.txt --seeds 36 --seed-base 1960000 --arms plans/pc-gap-read.arms"));
        long robots = Files.readString(Path.of("panel-gap-read.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(20, robots, "robot count");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-gap-read.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-gap-read-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("set W = work/pc-gap-read"));
        assertTrue(queue.contains("range_read.py ${W}-scan ${OUT}/pc-gap-read --jobs 8 --arms c,aa,bb"));
        assertTrue(queue.contains("find ${W}-scan/battles -name truth.log.gz -delete") && queue.contains("--set panel-gap-read.txt"));
        assertTrue(arms.contains("opponents/kc.mega.BeepBoop_2.0.jar"));
    }
}
