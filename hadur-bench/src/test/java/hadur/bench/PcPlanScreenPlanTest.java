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

/** BENCH-330: the plan-surf screen (plans/pc-plan-screen.queue): MOVE-93 on for every opponent of two panels, against master and its A/A copy. */
class PcPlanScreenPlanTest {

    @Test
    @Tag("BENCH-330")
    @DisplayName("pc-plan-screen: seven arms, a stopping pilot on the 24 learners, a learner step with truth logs, a field step, a results PR")
    void planScreenCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-plan-screen.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> arms = Files.readAllLines(Path.of("plans/pc-plan-screen.arms")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
        assertEquals(List.of("c", "aa", "pla", "plb", "plc", "pld", "ple"), arms.stream().map(l -> l.split(" \\| ")[0]).toList());
        assertEquals(24, Files.readAllLines(Path.of("panel-planscreen-learn.txt")).stream().filter(l -> !l.startsWith("#") && !l.isBlank()).count());
        assertTrue(queue.contains("tools/plan_read.py ${W}-pilot/arms.tsv --pilot --expect-opps 24 --expect-seeds 4"), "the pilot stops the card when no plan arm is worth the hours");
        assertTrue(queue.contains("\nlearner |") && queue.contains("  after: pilot") && queue.contains("\nfield |") && queue.contains("  after: learner"));
        assertTrue(queue.contains("--set panel-planscreen-learn.txt --seeds 24 --seed-base 541000"));
        assertTrue(queue.contains("--set panel-planscreen-field.txt --seeds 6 --seed-base 542000"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-plan-screen.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-plan-screen") && queue.contains("open_results_pr.sh claude/pc-plan-screen-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Umbra"), "the removed rival is not named");
    }
}
