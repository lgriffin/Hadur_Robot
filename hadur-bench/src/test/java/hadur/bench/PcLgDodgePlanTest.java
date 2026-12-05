package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-321: the learning-gun dodge diagnostic card (plans/pc-lgdodge.queue): master and eight surfers, truth logs. */
class PcLgDodgePlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
    }

    @Test
    @Tag("BENCH-321")
    @DisplayName("pc-lgdodge: 24 learning-gun robots, master and eight surfers on 3 fresh seeds with truth logs after the live-match check, read by lg_dodge.py, a results PR")
    void diagnosticCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lgdodge.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = rows("panel-lgdodge.txt").stream().map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(24, panel.size());
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        List<String> surfers = rows("plans/lgdodge-surfers.txt");
        List<String> arms = rows("plans/pc-lgdodge.arms");
        assertEquals(surfers.size() + 1, arms.size(), "master and one arm a surfer");
        assertTrue(arms.get(0).equals("c | hadur117.Hadur " + version + " | bisect/hadur117.Hadur_" + version + ".jar"));
        for (String s : surfers) {
            String jar = s.split("\\|")[2].trim();
            assertTrue(arms.stream().anyMatch(a -> a.endsWith("| opponents/" + jar)), jar + " is an arm");
        }
        int study = queue.indexOf("\nstudy | ");
        String step = queue.substring(study, queue.indexOf("\n\n", study + 1));
        assertTrue(step.contains("--set panel-lgdodge.txt --seeds 3 --seed-base 139700 --arms plans/pc-lgdodge.arms --out ${W} "));
        assertTrue(!step.contains("--no-truth-log") && !queue.contains("set P = --parallel 16 --no-truth-log"), "the study keeps its truth logs");
        assertTrue(step.contains("  after: livematch\n"));
        assertTrue(queue.contains("--set plans/lgdodge-surfers.txt"), "the surfers' jars are fetched");
        assertTrue(queue.contains("tools/enemy_bullets.py ${W} ${W}/bullets.tsv && python3 tools/lg_dodge.py ${W}/bullets.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lgdodge.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-lgdodge") && queue.contains("open_results_pr.sh claude/pc-lgdodge-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
