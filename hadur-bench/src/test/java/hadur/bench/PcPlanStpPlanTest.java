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

/** BENCH-383: a short plan-surf run whose logs carry the stop ticks (plans/pc-plan-stp.queue): master, its A/A copy, the plan surf and the plan surf without the stop on the 24 learners, truth logs on. */
class PcPlanStpPlanTest {

    @Test
    @Tag("BENCH-383")
    @DisplayName("pc-plan-stp: four arms on the 24 learners with the trace on, truth logs on, plan_read and cps_stage3_read, a results PR")
    void planStpCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-plan-stp.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-plan-stp.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "pla", "pls"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(queue.contains("k=\"mov.plan-trace=1\"") && queue.contains("mov.plan=$m,mov.plan-margin=0.1,mov.plan-trace=1"), "every arm writes the trace");
        assertTrue(queue.contains("pls:1") && queue.contains("skips 60 over 100 arms c"), "the no-stop plan arm, and a skip window shorter than c's 144 scan battles");
        assertTrue(queue.contains("--set panel-planscreen-learn.txt --seeds 6 --seed-base 711000") && !queue.contains("--no-truth-log --set panel-planscreen-learn.txt"), "truth logs stay on");
        assertTrue(queue.contains("tools/plan_read.py ${W}-scan/arms.tsv") && queue.contains("tools/cps_stage3_read.py ${W}-scan pla"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-plan-stp.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-plan-stp-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
