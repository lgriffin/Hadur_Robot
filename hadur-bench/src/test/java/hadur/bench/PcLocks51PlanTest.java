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

/** BENCH-324: the round 51 pc-locks card (tiny-shot ty) (plans/pc-locks51.queue), its own files beside earlier rounds. */
class PcLocks51PlanTest {

    private static final String[] LEVERS = {"ty", "kb", "ky"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-324")
    @DisplayName("pc-locks51: own panel, picks and arms; c/aa and one lever arm on 48 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-locks51.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-locks51.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> picks = Files.readAllLines(Path.of("plans/locks51-pick.tsv")).stream().filter(l -> !l.isBlank())
            .map(l -> l.split("\t")[0]).toList();
        assertEquals(panel, picks, "one pick per panel robot");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-locks51.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\nty | hadur117.Hadur " + version + "ty |"), "ty");
        assertTrue(arms.contains("\nkb | hadur117.Hadur " + version + "kb |"), "kb");
        assertTrue(arms.contains("\nky | hadur117.Hadur " + version + "ky |"), "ky");
        assertTrue(queue.contains("lock_prep.py plans/locks51-pick.tsv panel-locks51.txt plans/pc-locks51.arms ${W}-prep"), "its own files");
        assertTrue(!queue.contains("panel-locks.txt") && !queue.contains("plans/locks-pick.tsv") && !queue.contains("plans/pc-locks.arms"),
            "earlier rounds' files untouched");
        assertTrue(queue.contains("--set panel-locks51.txt --seeds 48 --seed-base 139800 --arms ${W}-prep/ctl.arms --out ${W}-ctl "));
        String prev = "stage";
        for (String a : LEVERS) {
            int at = queue.indexOf("\nlock-" + a + " | ");
            assertTrue(at >= 0, a);
            String step = queue.substring(at, queue.indexOf("\n\n", at + 1));
            assertTrue(step.contains("--set ${W}-prep/" + a + ".panel --seeds 48 --seed-base 139800 --arms ${W}-prep/" + a + "-c.arms --out ${W}-" + a + " "), a);
            assertTrue(step.contains("  after: " + prev + "\n"), a + " after " + prev);
            prev = "lock-" + a;
        }
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: lock-ky\n"), "the gate waits for the last lever arm");
        assertTrue(queue.contains("mode_table.py ${W}/arms-picked.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-locks51.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-locks51") && queue.contains("open_results_pr.sh claude/pc-locks51-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        List<String> pickRows = Files.readAllLines(Path.of("plans/locks51-pick.tsv"));
        for (String n : List.of("kawigi.f.FhqwhgadsMicro 1.0", "kawigi.sbf.FloodMini 1.4", "rdt199.Warlord 0.73", "simonton.micro.GFMicro 1.0", "jcs.Decepticon 2.5.3", "ph.musketeer.Musketeer 0.6"))
            assertTrue(pickRows.contains(n + "\tty\t0\t0"), n + " on ty");
        assertTrue(pickRows.contains("mnt.AHEB 0.6a\tkb\t0\t0"), "AHEB on kb");
        assertTrue(pickRows.contains("bayen.nut.Squirrel 1.621\tky\t0\t0"), "Squirrel on ky");
    }
}
