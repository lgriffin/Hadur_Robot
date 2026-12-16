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

/** BENCH-450: the round 86 pc-locks card (close fire, the edge bound and shield fire on three shield-listed robots, arms cf, ed and sfi) (plans/pc-locks86.queue), its own files beside earlier rounds. */
class PcLocks86PlanTest {

    private static final String[] LEVERS = {"cf", "ed", "sfi"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-450")
    @DisplayName("pc-locks86: own panel, picks and arms; c/aa and one lever arm on 48 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-locks86.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-locks86.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> picks = Files.readAllLines(Path.of("plans/locks86-pick.tsv")).stream().filter(l -> !l.isBlank())
            .map(l -> l.split("\t")[0]).distinct().toList();
        assertEquals(panel, picks, "every panel robot is picked; NeophytePRAL and Mozart stand on two arms");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-locks86.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        // the robots are already shield-listed, so cf and ed are plain config builds (cfglist) and sfi is the shield-fire list
        for (String a : LEVERS) assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), "arms " + a);
        assertTrue(queue.contains("Hadur_${V}cf.jar") && queue.contains("Hadur_${V}ed.jar") && queue.contains("Hadur_${V}sfi.jar"), "prep checks the built jars");
        assertTrue(queue.contains("lock_prep.py plans/locks86-pick.tsv panel-locks86.txt plans/pc-locks86.arms ${W}-prep"), "its own files");
        assertTrue(!queue.contains("panel-locks.txt") && !queue.contains("plans/locks-pick.tsv") && !queue.contains("plans/pc-locks.arms"),
            "earlier rounds' files untouched");
        assertTrue(queue.contains("--set panel-locks86.txt --seeds 48 --seed-base 500000 --arms ${W}-prep/ctl.arms --out ${W}-ctl "));
        String prev = "stage";
        for (String a : LEVERS) {
            int at = queue.indexOf("\nlock-" + a + " | ");
            assertTrue(at >= 0, a);
            String step = queue.substring(at, queue.indexOf("\n\n", at + 1));
            assertTrue(step.contains("--set ${W}-prep/" + a + ".panel --seeds 48 --seed-base 500000 --arms ${W}-prep/" + a + "-c.arms --out ${W}-" + a + " "), a);
            assertTrue(step.contains("  after: " + prev + "\n"), a + " after " + prev);
            prev = "lock-" + a;
        }
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: lock-sfi\n"), "the gate waits for the last lever arm");
        assertTrue(queue.contains("mode_table.py ${W}/arms-picked.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-locks86.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-locks86") && queue.contains("open_results_pr.sh claude/pc-locks86-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        List<String> pickRows = Files.readAllLines(Path.of("plans/locks86-pick.tsv"));
        assertTrue(pickRows.contains("sL300.Mozart life\tcf\tshd.close-fire=150"), "Mozart on cf");
        assertTrue(pickRows.contains("nz.jdc.nano.NeophytePRAL 1.4\tcf\tshd.close-fire=100"), "NeophytePRAL on cf");
        assertTrue(pickRows.contains("nz.jdc.nano.NeophytePRAL 1.4\ted\tshd.edge=0.5,shd.edge-fb=1"), "NeophytePRAL on ed");
        assertTrue(pickRows.contains("apv.NanoLauLectrikTheCannibal 1.1\ted\tshd.edge=0.5,shd.edge-fb=1"), "NanoLauLectrik on ed");
        assertTrue(pickRows.contains("sL300.Mozart life\tsfi"), "Mozart on sfi");
    }
}
