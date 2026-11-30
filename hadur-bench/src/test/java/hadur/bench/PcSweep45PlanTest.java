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

/** BENCH-305: the mid-range lever sweep (plans/pc-sweep45.queue): c/aa and ten per-opponent lever arms on 48 robots, 6 fresh seeds. */
class PcSweep45PlanTest {

    private static final String[] LEVERS = {"sp2", "rp", "pm", "pmx", "qw", "hof", "zl", "fq", "vj", "gl"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-305")
    @DisplayName("pc-sweep45: own panel and arms; c/aa and ten lever arms on 6 fresh seeds after the live-match check; a per-robot gate; a results PR")
    void sweepCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-sweep45.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-sweep45.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-sweep45.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        for (String a : LEVERS) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), a + " arm");
            assertTrue(queue.contains("hadur117.Hadur_${V}" + a + ".jar"), a + " jar is checked in prep");
        }
        assertTrue(queue.contains("--set panel-sweep45.txt --seeds 6 --seed-base 135000 --arms plans/pc-sweep45.arms --out ${W}-scr "));
        assertTrue(queue.contains("per_robot.py ${W}/arms-$k.tsv --arms sp2 rp pm pmx qw hof zl fq vj gl") && queue.contains("for k in vc vaa"), "the per-robot gate reads each control apart");
        assertTrue(queue.contains("an arm lost over 10 percent of its battles"), "the gate checks the battles finished");
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: screen\n"), "the gate waits for the screen");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-sweep45.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-sweep45") && queue.contains("open_results_pr.sh claude/pc-sweep45-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
