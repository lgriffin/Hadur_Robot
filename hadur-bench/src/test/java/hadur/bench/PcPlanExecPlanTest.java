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

/** BENCH-337: the plan-surf execution gap (plans/pc-plan-exec.queue): master and the plan surf with its per-tick record on, 24 learners, truth logs on. */
class PcPlanExecPlanTest {

    @Test
    @Tag("BENCH-337")
    @DisplayName("pc-plan-exec: two arms on the 24 learners, truth logs on, a plan_exec read, a results PR")
    void planExecCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-plan-exec.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-plan-exec.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "plt"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertTrue(queue.contains("mov.plan=257,mov.plan-margin=0.1,mov.plan-trace=1"), "the arm carries the plan and its trace");
        assertTrue(queue.contains("--set panel-planscreen-learn.txt --seeds 12 --seed-base 548000") && !queue.contains("--no-truth-log --set panel-planscreen-learn.txt --seeds 12"), "truth logs stay on");
        assertTrue(queue.contains("tools/plan_exec.py ${W}-scan plt") && queue.contains("  after: scan"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-plan-exec.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-plan-exec-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Umbra"), "the removed rival is not named");
    }
}
