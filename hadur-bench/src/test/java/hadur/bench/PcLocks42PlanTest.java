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

/** BENCH-253: the round 42 pc-locks card (hard pins, a still shot, a line drop, a shield step and a hold-flat) (plans/pc-locks42.queue), its own files beside earlier rounds. */
class PcLocks42PlanTest {

    private static final String[] LEVERS = {"hp", "zl", "td", "stp", "hfl"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-253")
    @DisplayName("pc-locks42: own panel, picks and arms; c/aa and five lever arms on 48 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-locks42.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-locks42.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> picks = Files.readAllLines(Path.of("plans/locks42-pick.tsv")).stream().filter(l -> !l.isBlank())
            .map(l -> l.split("\t")[0]).toList();
        assertEquals(panel, picks, "one pick per panel robot");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-locks42.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        for (String a : LEVERS) assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), a);
        assertTrue(queue.contains("lock_prep.py plans/locks42-pick.tsv panel-locks42.txt plans/pc-locks42.arms ${W}-prep"), "its own files");
        assertTrue(!queue.contains("panel-locks.txt") && !queue.contains("plans/locks-pick.tsv") && !queue.contains("plans/pc-locks.arms"),
            "earlier rounds' files untouched");
        assertTrue(queue.contains("--set panel-locks42.txt --seeds 48 --seed-base 132000 --arms ${W}-prep/ctl.arms --out ${W}-ctl "));
        String prev = "stage";
        for (String a : LEVERS) {
            int at = queue.indexOf("\nlock-" + a + " | ");
            assertTrue(at >= 0, a);
            String step = queue.substring(at, queue.indexOf("\n\n", at + 1));
            assertTrue(step.contains("--set ${W}-prep/" + a + ".panel --seeds 48 --seed-base 132000 --arms ${W}-prep/" + a + "-c.arms --out ${W}-" + a + " "), a);
            assertTrue(step.contains("  after: " + prev + "\n"), a + " after " + prev);
            prev = "lock-" + a;
        }
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: lock-hfl\n"), "the gate waits for the last lever arm");
        assertTrue(queue.contains("mode_table.py ${W}/arms-picked.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-locks42.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-locks42") && queue.contains("open_results_pr.sh claude/pc-locks42-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        // The card's hard pins and its line drop live in its own files.
        assertTrue(queue.contains("LOCK_DP_LINES=plans/locks42-hard-pin.txt LOCK_TD_LINES=plans/locks42-line-drop.txt python3 tools/lock_prep.py"),
            "prep reads the card's own hard-pin and line-drop lines");
        String pins = Files.readString(Path.of("plans/locks42-hard-pin.txt"));
        assertTrue(pins.contains("\n700 dummy.mini.Parakeet 2.40\n") && pins.contains("\n595 ms.Ares 0.19\n"), "the hp picks carry their pins");
        assertTrue(Files.readString(Path.of("plans/locks42-line-drop.txt")).contains("\nstopGoShifts\tserenity.serenityFire 1.29\n"),
            "serenityFire's td pick drops its stopGoShifts line");
        assertTrue(Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java")).contains("\"serenity.serenityFire 1.29\","),
            "the dropped line is still shipped on master");
        assertTrue(Files.readString(Path.of("plans/shield-step-lines.txt")).contains("\n0.05 jbot.Rabbit2 1.1\n"),
            "Rabbit2's stp pick carries its 0.05 px step");
        assertTrue(Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java")).contains("\"100 kc.mega.BeepBoop 2.0\""),
            "BeepBoop's hfl pick rides on its shipped fire-gap line");
    }
}
