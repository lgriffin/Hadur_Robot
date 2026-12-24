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

/** BENCH-448: the pc-gap-cover card (plans/pc-gap-cover.queue). */
class PcGapCoverPlanTest {

    @Test
    @Tag("BENCH-448")
    @DisplayName("pc-gap-cover: own panel and arms; 20 robots x 24 seeds from 1970000 after the live-match check; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-gap-cover.queue"));
        String arms = Files.readString(Path.of("plans/pc-gap-cover.arms"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        for (String a : List.of("c", "aa", "cp", "tp")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-gap-cover.txt --seeds 24 --seed-base 1970000 --arms plans/pc-gap-cover.arms"));
        long robots = Files.readString(Path.of("panel-gap-cover.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(20, robots, "robot count");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-gap-cover.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-gap-cover-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("set W = work/pc-gap-cover"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        for (String a : List.of("cp", "tp")) {
            assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1g" + a + ".jar"), "jar " + a);
            List<String> lines = Files.readAllLines(Path.of("plans/gapcover-" + a + "-lines.txt")).stream().filter(l -> !l.startsWith("#")).toList();
            assertEquals(robots, lines.size(), "one line per robot in " + a);
        }
        assertTrue(queue.contains("CONFIG_SUFFIX=g$a") && queue.contains("test -f bisect/hadur117.Hadur_${V}g$a.jar"));
    }
}
