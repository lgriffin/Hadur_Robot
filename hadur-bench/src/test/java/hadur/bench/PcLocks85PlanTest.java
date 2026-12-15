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

/** BENCH-445: the round 85 pc-locks card (shield fire on FloodHT, arm sfi) (plans/pc-locks85.queue), its own files beside earlier rounds. */
class PcLocks85PlanTest {

    private static final String[] LEVERS = {"sfi"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-445")
    @DisplayName("pc-locks85: own panel, picks and arms; c/aa and one lever arm on 48 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-locks85.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-locks85.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> picks = Files.readAllLines(Path.of("plans/locks85-pick.tsv")).stream().filter(l -> !l.isBlank())
            .map(l -> l.split("\t")[0]).toList();
        assertEquals(panel, picks, "one pick per panel robot");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-locks85.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        // sfi gives the robot SHIELD-40 shield fire (sfirelist), so its jar is suffixed sfi
        for (String a : LEVERS) assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + "sfi" + " |"), "arms " + a);
        assertTrue(queue.contains("Hadur_${V}sfi.jar"), "prep checks the built jar");
        assertTrue(queue.contains("&& cp ../hadur-robot/target/hadur117.Hadur_${V}.jar bisect/"), "prep copies the master jar");
        assertTrue(queue.contains("lock_prep.py plans/locks85-pick.tsv panel-locks85.txt plans/pc-locks85.arms ${W}-prep"), "its own files");
        assertTrue(!queue.contains("panel-locks.txt") && !queue.contains("plans/locks-pick.tsv") && !queue.contains("plans/pc-locks.arms"),
            "earlier rounds' files untouched");
        assertTrue(queue.contains("--set panel-locks85.txt --seeds 48 --seed-base 490000 --arms ${W}-prep/ctl.arms --out ${W}-ctl "));
        String prev = "stage";
        for (String a : LEVERS) {
            int at = queue.indexOf("\nlock-" + a + " | ");
            assertTrue(at >= 0, a);
            String step = queue.substring(at, queue.indexOf("\n\n", at + 1));
            assertTrue(step.contains("--set ${W}-prep/" + a + ".panel --seeds 48 --seed-base 490000 --arms ${W}-prep/" + a + "-c.arms --out ${W}-" + a + " "), a);
            assertTrue(step.contains("  after: " + prev + "\n"), a + " after " + prev);
            prev = "lock-" + a;
        }
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: lock-sfi\n"), "the gate waits for the last lever arm");
        assertTrue(queue.contains("mode_table.py ${W}/arms-picked.tsv --margin 0"), "the gate");
        assertTrue(queue.contains("need={'sfi':['kawigi.sbf.FloodHT 0.9.2']}"), "the gate names its target in single quotes inside the double-quoted python -c");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-locks85.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-locks85") && queue.contains("open_results_pr.sh claude/pc-locks85-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        List<String> pickRows = Files.readAllLines(Path.of("plans/locks85-pick.tsv"));
        for (String n : List.of("kawigi.sbf.FloodHT 0.9.2"))
            assertTrue(pickRows.stream().anyMatch(r -> r.startsWith(n + "\tsfi\t")), n + " on sfi");
    }
}
