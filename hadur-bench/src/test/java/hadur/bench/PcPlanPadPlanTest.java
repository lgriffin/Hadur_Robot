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

/** BENCH-366: the plan-surf tie-break and price floor (plans/pc-plan-pad.queue): master, its A/A copy, the plan surf and tie-break arm and two floors on the 24 learners, truth logs on. */
class PcPlanPadPlanTest {

    @Test
    @Tag("BENCH-366")
    @DisplayName("pc-plan-pad: six arms on the 24 learners, truth logs on, plan_read and plan_price reads, a results PR")
    void planPadCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-plan-pad.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-plan-pad.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "pla", "pp3", "pp6", "pp12"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(queue.contains("pp3:257:0.03") && queue.contains("pp6:257:0.06") && queue.contains("pp12:257:0.12") && queue.contains("mov.plan-pad=$p"), "the three pads");
        assertTrue(queue.contains("mov.plan=$m,mov.plan-margin=0.1,mov.plan-trace=1") && queue.contains("mov.plan=$m,mov.plan-margin=0.1,mov.plan-pad=$p"), "every arm drives its own mode");
        assertTrue(queue.contains("--set panel-planscreen-learn.txt --seeds 12 --seed-base 701000") && !queue.contains("--no-truth-log --set panel-planscreen-learn.txt --seeds 12"), "truth logs stay on");
        assertTrue(queue.contains("tools/plan_read.py ${W}-scan/arms.tsv") && queue.contains("tools/plan_price.py ${W}-scan c $k"));
        assertTrue(queue.contains("pc-plan-pad-share.md --tsv ${OUT}/pc-plan-pad-per-robot.tsv") && queue.contains("pc-plan-pad-share.md ${OUT}/pc-plan-pad-per-robot.tsv ${OUT}/pc-plan-pad-price-pla.md"), "the per-robot table is plan_read's --tsv and goes to the results PR");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-plan-pad.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-plan-pad-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
