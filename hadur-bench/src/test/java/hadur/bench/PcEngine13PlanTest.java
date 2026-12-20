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

/** BENCH-490: the pc-engine13 card (plans/pc-engine13.queue): master and its A/A copy on Robocode 1.12.0 and 1.13.0. */
class PcEngine13PlanTest {

    @Test
    @Tag("BENCH-490")
    @DisplayName("pc-engine13: the same two jars on each engine at the live turn time, 16 robots, the same seeds, a gate, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-engine13.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        for (String f : List.of("plans/pc-engine13-12.arms", "plans/pc-engine13-13.arms")) {
            String arms = Files.readString(Path.of(f));
            assertTrue(arms.contains("| hadur117.Hadur " + version + " | bisect/hadur117.Hadur_" + version + ".jar")
                && arms.contains("| hadur117.Hadur " + version + "aa | bisect/hadur117.Hadur_" + version + "aa.jar"), f);
        }
        long panel = Files.readAllLines(Path.of("panel-engine13.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(16, panel);
        assertTrue(queue.contains("--engine 1.13.0 --set panel-engine13.txt --seeds 12 --seed-base 3100000 --arms plans/pc-engine13-13.arms"));
        assertTrue(queue.contains("--engine 1.12.0 --set panel-engine13.txt --seeds 12 --seed-base 3100000 --arms plans/pc-engine13-12.arms"));
        assertTrue(queue.contains("tools/engine13_gate.py") && Files.exists(Path.of("tools/engine13_gate.py")));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-engine13.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("tools/live_match.py ${W}-livematch/arms.tsv --out ${OUT}/pc-engine13-livematch.md"), "live_match writes the .md the pr step lists");
        assertTrue(queue.contains("set W = work/pc-engine13") && queue.contains("open_results_pr.sh claude/pc-engine13-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
