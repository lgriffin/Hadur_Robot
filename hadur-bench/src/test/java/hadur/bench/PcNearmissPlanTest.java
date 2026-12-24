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

/** BENCH-446: the pc-nearmiss card (plans/pc-nearmiss.queue). */
class PcNearmissPlanTest {

    @Test
    @Tag("BENCH-446")
    @DisplayName("pc-nearmiss: own panel and arms; 7 robots x 96 seeds from 1950000 after the live-match check; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nearmiss.queue"));
        String arms = Files.readString(Path.of("plans/pc-nearmiss.arms"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        for (String a : List.of("c", "aa", "cp", "tp", "v3", "v15")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-nearmiss.txt --seeds 96 --seed-base 1950000 --arms plans/pc-nearmiss.arms"));
        long robots = Files.readString(Path.of("panel-nearmiss.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(7, robots, "robot count");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nearmiss.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-nearmiss-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("set W = work/pc-nearmiss"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        for (String a : List.of("cp", "tp", "v3", "v15")) {
            assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1n" + a + ".jar"), "jar " + a);
            assertTrue(Files.exists(Path.of("plans/nearmiss-" + a + "-lines.txt")), "lines " + a);
        }
        assertTrue(queue.contains("CONFIG_SUFFIX=n$a") && queue.contains("test -f bisect/hadur117.Hadur_${V}n$a.jar"));
    }
}
