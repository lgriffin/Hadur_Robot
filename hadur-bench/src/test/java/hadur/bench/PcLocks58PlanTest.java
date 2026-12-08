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

/** BENCH-344: the round 58 pc-locks card (two robots on POISON-3, arm pg) (plans/pc-locks58.queue), its own files beside earlier rounds. */
class PcLocks58PlanTest {

    private static final String[] LEVERS = {"pg"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-344")
    @DisplayName("pc-locks58: own panel, picks and arms; c/aa and one lever arm on 48 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-locks58.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-locks58.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> picks = Files.readAllLines(Path.of("plans/locks58-pick.tsv")).stream().filter(l -> !l.isBlank())
            .map(l -> l.split("\t")[0]).toList();
        assertEquals(panel, picks, "one pick per panel robot");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-locks58.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\npg | hadur117.Hadur " + version + "pg |"), "arms");
        assertTrue(queue.contains("lock_prep.py plans/locks58-pick.tsv panel-locks58.txt plans/pc-locks58.arms ${W}-prep"), "its own files");
        assertTrue(!queue.contains("panel-locks.txt") && !queue.contains("plans/locks-pick.tsv") && !queue.contains("plans/pc-locks.arms"),
            "earlier rounds' files untouched");
        assertTrue(queue.contains("--set panel-locks58.txt --seeds 48 --seed-base 195000 --arms ${W}-prep/ctl.arms --out ${W}-ctl "));
        String prev = "stage";
        for (String a : LEVERS) {
            int at = queue.indexOf("\nlock-" + a + " | ");
            assertTrue(at >= 0, a);
            String step = queue.substring(at, queue.indexOf("\n\n", at + 1));
            assertTrue(step.contains("--set ${W}-prep/" + a + ".panel --seeds 48 --seed-base 195000 --arms ${W}-prep/" + a + "-c.arms --out ${W}-" + a + " "), a);
            assertTrue(step.contains("  after: " + prev + "\n"), a + " after " + prev);
            prev = "lock-" + a;
        }
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: lock-pg\n"), "the gate waits for the last lever arm");
        assertTrue(queue.contains("need={'pg':['barontrozo.BaronTrozo 1.7.6','ary.Crisis 1.0']}"), "the gate counts the card's own robots");
        assertTrue(queue.contains("mode_table.py ${W}/arms-picked.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-locks58.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-locks58") && queue.contains("open_results_pr.sh claude/pc-locks58-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        List<String> pickRows = Files.readAllLines(Path.of("plans/locks58-pick.tsv"));
        for (String n : List.of("barontrozo.BaronTrozo 1.7.6\tpg\tmov.stop-go=2,mov.stop-go-adapt=1", "ary.Crisis 1.0\tpg\tmov.stop-go=1,mov.stop-go-adapt=1"))
            assertTrue(pickRows.contains(n), n + " on pg");
    }
}
