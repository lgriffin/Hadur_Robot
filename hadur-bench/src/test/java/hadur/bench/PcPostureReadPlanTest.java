package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-369: the posture read (plans/pc-posture-read.queue): master and the two leaders on the robots no committed trace holds, then the join that gives each robot its posture. */
class PcPostureReadPlanTest {

    @Test
    @Tag("BENCH-369")
    @DisplayName("pc-posture-read: c, bb and dg on the untraced robots, truth logs on, a posture table, a results PR")
    void postureReadCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-posture-read.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        assertTrue(queue.contains("--set panel-posture-gap.txt --seeds 4 --seed-base 760000 --arms plans/pc-leader-trace.arms")
            && !queue.contains("--no-truth-log --set panel-posture-gap.txt"), "truth logs stay on");
        long panel = Files.readAllLines(Path.of("panel-posture-gap.txt")).stream().filter(l -> !l.startsWith("#") && l.contains(" | ")).count();
        assertTrue(queue.contains("watch: field=" + panel), "the watch counts the panel's robots");
        assertTrue(queue.contains("tools/leader_trace.py ${W}-scan") && queue.contains("tools/path_compare.py ${W}-scan c")
            && queue.contains("tools/posture_read.py --check"), "the three reads");
        assertEquals(java.util.List.of(), PcLiveMatchPlanTest.violations("pc-posture-read.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-posture-read-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
