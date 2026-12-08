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

/** BENCH-339: the plan-surf price calibration (plans/pc-plan-price.queue): master and the plan surf with its per-tick record on, 24 learners, truth logs on. */
class PcPlanPricePlanTest {

    @Test
    @Tag("BENCH-339")
    @DisplayName("pc-plan-price: two arms on the 24 learners, truth logs on, a plan_price read, a results PR")
    void planPriceCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-plan-price.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-plan-price.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("ctr", "plt"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(queue.contains("mov.plan=257,mov.plan-margin=0.1,mov.plan-trace=1") && queue.contains("\"mov.plan-trace=1 \""), "both arms carry the trace, the plan arm the plan");
        assertTrue(queue.contains("--set panel-planscreen-learn.txt --seeds 12 --seed-base 489700") && !queue.contains("--no-truth-log --set panel-planscreen-learn.txt --seeds 12"), "truth logs stay on");
        assertTrue(queue.contains("tools/plan_price.py ${W}-scan ctr plt") && queue.contains("  after: scan"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-plan-price.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-plan-price-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Umbra"), "the removed rival is not named");
    }
}
