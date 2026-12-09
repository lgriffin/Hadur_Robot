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

/** BENCH-349: the plan-surf price floor (plans/pc-plan-floor.queue): master, its A/A copy, the plan surf and two floors on the 24 learners, truth logs on. */
class PcPlanFloorPlanTest {

    @Test
    @Tag("BENCH-349")
    @DisplayName("pc-plan-floor: five arms on the 24 learners, truth logs on, plan_read and plan_price reads, a results PR")
    void planFloorCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-plan-floor.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-plan-floor.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "pla", "pf5", "pf10"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(queue.contains("pf5:257:0.05") && queue.contains("pf10:257:0.1") && queue.contains("mov.plan-floor=$f"), "the two floors");
        assertTrue(queue.contains("--set panel-planscreen-learn.txt --seeds 12 --seed-base 491000") && !queue.contains("--no-truth-log --set panel-planscreen-learn.txt --seeds 12"), "truth logs stay on");
        assertTrue(queue.contains("tools/plan_read.py ${W}-scan/arms.tsv") && queue.contains("tools/plan_price.py ${W}-scan c $k"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-plan-floor.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-plan-floor-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
