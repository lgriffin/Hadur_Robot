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

/** BENCH-253: the round 43 pc-locks card (an X2 shield exit off and a Calypso shield stack) (plans/pc-locks43.queue), its own files beside earlier rounds. */
class PcLocks43PlanTest {

    private static final String[] LEVERS = {"x0", "sfr", "stp", "zl", "ty"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-253")
    @DisplayName("pc-locks43: own panel, picks and arms; c/aa and five lever arms on 48 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-locks43.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-locks43.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> picks = Files.readAllLines(Path.of("plans/locks43-pick.tsv")).stream().filter(l -> !l.isBlank())
            .map(l -> l.split("\t")[0]).toList();
        assertEquals(panel, picks, "one pick per panel robot");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-locks43.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\nx0 | hadur117.Hadur " + version + "x0 |"), "x0");
        assertTrue(arms.contains("\nsfr | hadur117.Hadur " + version + "mtx4rbsfi |"), "sfr: slistadd, sx4list, srblist, sfirelist suffixes");
        assertTrue(queue.contains("lock_prep.py plans/locks43-pick.tsv panel-locks43.txt plans/pc-locks43.arms ${W}-prep"), "its own files");
        assertTrue(!queue.contains("panel-locks.txt") && !queue.contains("plans/locks-pick.tsv") && !queue.contains("plans/pc-locks.arms"),
            "earlier rounds' files untouched");
        assertTrue(queue.contains("--set panel-locks43.txt --seeds 48 --seed-base 133000 --arms ${W}-prep/ctl.arms --out ${W}-ctl "));
        String prev = "stage";
        for (String a : LEVERS) {
            int at = queue.indexOf("\nlock-" + a + " | ");
            assertTrue(at >= 0, a);
            String step = queue.substring(at, queue.indexOf("\n\n", at + 1));
            assertTrue(step.contains("--set ${W}-prep/" + a + ".panel --seeds 48 --seed-base 133000 --arms ${W}-prep/" + a + "-c.arms --out ${W}-" + a + " "), a);
            assertTrue(step.contains("  after: " + prev + "\n"), a + " after " + prev);
            prev = "lock-" + a;
        }
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: lock-ty\n"), "the gate waits for the last lever arm");
        assertTrue(queue.contains("mode_table.py ${W}/arms-picked.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-locks43.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-locks43") && queue.contains("open_results_pr.sh claude/pc-locks43-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("&& python3 tools/lock_prep.py plans/locks43-pick.tsv"), "x0 and sfr take plain names: no line files");
        String steps = Files.readString(Path.of("plans/shield-step-lines.txt"));
        assertTrue(steps.contains("0.05 spinnercat.Robovirus 2.718\n") && steps.contains("0.05 TJ.Exupery 1.39\n"), "stp lines");
        List<String> pickRows = Files.readAllLines(Path.of("plans/locks43-pick.tsv"));
        assertTrue(pickRows.contains("florent.XSeries.X2 0.17\tx0\t0\t0"), "X2 on x0");
        assertTrue(pickRows.contains("tobe.calypso.Calypso 4.1\tsfr\t0\t0"), "Calypso on sfr");
        assertTrue(pickRows.contains("florent.test.Toad 0.14t\tx0\t0\t0") && pickRows.contains("cw.megas.Blade 0.8\tzl\t0\t0")
            && pickRows.contains("kawigi.nano.FunkyChicken 1.1\tty\t0\t0") && pickRows.contains("TJ.Exupery 1.39\tstp\t0\t0"), "cloud leads");
        assertTrue(!Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java")).contains("Calypso"),
            "Calypso is not on master's shield tables, so sfr adds it");
    }
}
