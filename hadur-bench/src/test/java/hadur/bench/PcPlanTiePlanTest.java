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

/** BENCH-360: the plan-surf tie-break and price floor (plans/pc-plan-tie.queue): master, its A/A copy, the plan surf and tie-break arm and two floors on the 24 learners, truth logs on. */
class PcPlanTiePlanTest {

    @Test
    @Tag("BENCH-360")
    @DisplayName("pc-plan-tie: six arms on the 24 learners, truth logs on, plan_read and plan_price reads, a results PR")
    void planFloorCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-plan-tie.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-plan-tie.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "pla", "pt0", "pt5", "pt10"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(queue.contains("pt0:769:0") && queue.contains("pt5:769:0.05") && queue.contains("pt10:769:0.1") && queue.contains("mov.plan-floor=$f"), "the tie arms and floors");
        assertTrue(queue.contains("mov.plan=$m,mov.plan-margin=0.1,mov.plan-trace=1") && queue.contains("mov.plan=$m,mov.plan-margin=0.1,mov.plan-floor=$f"), "every arm drives its own mode");
        assertTrue(queue.contains("--set panel-planscreen-learn.txt --seeds 12 --seed-base 691000") && !queue.contains("--no-truth-log --set panel-planscreen-learn.txt --seeds 12"), "truth logs stay on");
        assertTrue(queue.contains("tools/plan_read.py ${W}-scan/arms.tsv") && queue.contains("tools/plan_price.py ${W}-scan c $k"));
        assertTrue(queue.contains("pc-plan-tie-share.md --tsv ${OUT}/pc-plan-tie-per-robot.tsv") && queue.contains("pc-plan-tie-share.md ${OUT}/pc-plan-tie-per-robot.tsv ${OUT}/pc-plan-tie-price-pla.md"), "the per-robot table is plan_read's --tsv and goes to the results PR");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-plan-tie.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-plan-tie-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
