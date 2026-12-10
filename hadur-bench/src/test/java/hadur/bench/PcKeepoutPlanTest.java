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

/** BENCH-376: the KEEP-OUT joint search (plans/pc-keepout.queue): master, its A/A copy, the ram flee and six flee lines on the close-fighter robots, truth logs on. */
class PcKeepoutPlanTest {

    @Test
    @Tag("BENCH-376")
    @DisplayName("pc-keepout: nine arms on the KEEP-OUT and charger robots, truth logs on, a plan_read read, a results PR")
    void keepoutCardIsComplete() throws IOException {
        String queue = String.join("\n", Files.readAllLines(Path.of("plans/pc-keepout.queue"))) + "\n";
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-keepout.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "rf", "k1", "k2", "k3", "k4", "k5", "k6"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        List<String> lines = Files.readAllLines(Path.of("plans/pc-keepout-lines.txt")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(6, lines.size(), "six lines");
        for (String l : lines) {
            for (String knob : List.of("mov.flee-start=", "mov.flee-rate=", "mov.flee-release=", "mov.close-cost=", "pow.close-range=", "pow.close-power=", "rad.reacquire=")) {
                assertTrue(l.contains(knob), l + " carries " + knob);
            }
        }
        assertTrue(queue.contains("--set panel-keepout.txt --seeds 8 --seed-base 770000") && !queue.contains("--no-truth-log --set panel-keepout.txt"), "truth logs stay on");
        assertTrue(queue.contains("tools/plan_read.py ${W}-scan/arms.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-keepout.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-keepout-results") && queue.contains("${OUT}/pc-keepout-per-robot.tsv\n") , "the results PR carries the per-robot table");
        assertTrue(queue.contains("tr -d '\\r'") && queue.contains("kft.jar"), "CRLF-safe lines, traced flee arm");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
