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

/** BENCH-333: the leader trace (plans/pc-leader-trace.queue): master, BeepBoop and DrussGT on 539 robots, truth logs on. */
class PcLeaderTracePlanTest {

    @Test
    @Tag("BENCH-333")
    @DisplayName("pc-leader-trace: three arms on the 539-robot panel, truth logs on, a per-robot read, a results PR")
    void leaderTraceCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-leader-trace.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-leader-trace.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "bb", "dg"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertEquals(539, Files.readAllLines(Path.of("panel-leadertrace.txt")).stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count());
        assertTrue(Files.readString(Path.of("panel-leadertrace.txt")).contains("dcs.Eater_of_Worlds 1.1.3-A | trace | dcs.Eater_of_Worlds_1.1.3-A.jar"), "the panel keeps the registered name and jar");
        assertTrue(queue.contains("--set panel-leadertrace.txt --seeds 4 --seed-base 484000") && !queue.contains("--no-truth-log --set panel-leadertrace"), "truth logs stay on");
        assertTrue(queue.contains("tools/leader_trace.py ${W}-scan") && queue.contains("  after: scan"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-leader-trace.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-leader-trace-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Umbra"), "the removed rival is not named");
    }
}
