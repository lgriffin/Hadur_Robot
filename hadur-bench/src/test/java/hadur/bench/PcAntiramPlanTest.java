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

/** BENCH-322: the anti-ram diagnostic (plans/pc-antiram.queue): 19 defenders against 21 chargers with truth logs, one summary table. */
class PcAntiramPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-322")
    @DisplayName("pc-antiram: 19 defenders on 21 chargers with truth logs after the live-match check; one summary table; a results PR")
    void diagnosticCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-antiram.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-antiram.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(21, panel.size(), "21 chargers");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        List<String> arms = names("plans/pc-antiram.arms");
        assertEquals(19, arms.size(), "master, its A/A copy and 17 defenders");
        assertEquals(arms.size(), new HashSet<>(arms).size(), "no defender twice");
        String text = Files.readString(Path.of("plans/pc-antiram.arms"));
        assertTrue(text.contains("\nc | hadur117.Hadur " + version + " |") && text.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(queue.contains("--set panel-antiram.txt --seeds 10 --seed-base 170000 --arms plans/pc-antiram.arms --out ${W}-scr "));
        assertTrue(!queue.contains("--no-truth-log --set panel-antiram"), "the screen keeps its truth logs");
        assertTrue(queue.contains("python3 tools/antiram_diag.py ${W}-scr ${OUT}/pc-antiram-diag.tsv"), "the summary table is written on the PC");
        assertTrue(queue.contains("--set defenders-antiram.txt") && queue.contains("the diagnostic table is incomplete"), "the defender jars are fetched and the table is checked whole");
        assertTrue(queue.contains("a defender lost over 10 percent of its battles"), "the gate checks the battles finished");
        assertTrue(queue.substring(queue.indexOf("\ndiag | ")).contains("  after: screen\n"), "the table waits for the screen");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-antiram.queue", queue), "BENCH-245 timing rule");
        assertTrue(Files.exists(Path.of("tools/antiram_diag.py")) && Files.exists(Path.of("tools/bullet_rows.py")));
        assertTrue(queue.contains("set W = work/pc-antiram") && queue.contains("open_results_pr.sh claude/pc-antiram-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
