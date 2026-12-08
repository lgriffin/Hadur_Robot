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

/** BENCH-334: the round 55 pc-locks card (Audace mtky, Snow pl, MatchupMicro and LightningBug cx) (plans/pc-locks55.queue), its own files beside earlier rounds. */
class PcLocks55PlanTest {

    private static final String[] LEVERS = {"mtky", "pl", "cx"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-334")
    @DisplayName("pc-locks55: own panel, picks and arms; c/aa and one lever arm on 48 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-locks55.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-locks55.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        List<String> picks = Files.readAllLines(Path.of("plans/locks55-pick.tsv")).stream().filter(l -> !l.isBlank())
            .map(l -> l.split("\t")[0]).toList();
        assertEquals(panel, picks, "one pick per panel robot");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-locks55.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\nmtky | hadur117.Hadur " + version + "mtky |") && arms.contains("\npl | hadur117.Hadur " + version + "pl |")
            && arms.contains("\ncx | hadur117.Hadur " + version + "mtcx |"), "arms");
        assertTrue(queue.contains("lock_prep.py plans/locks55-pick.tsv panel-locks55.txt plans/pc-locks55.arms ${W}-prep"), "its own files");
        assertTrue(!queue.contains("panel-locks.txt") && !queue.contains("plans/locks-pick.tsv") && !queue.contains("plans/pc-locks.arms"),
            "earlier rounds' files untouched");
        assertTrue(queue.contains("--set panel-locks55.txt --seeds 48 --seed-base 141000 --arms ${W}-prep/ctl.arms --out ${W}-ctl "));
        String prev = "stage";
        for (String a : LEVERS) {
            int at = queue.indexOf("\nlock-" + a + " | ");
            assertTrue(at >= 0, a);
            String step = queue.substring(at, queue.indexOf("\n\n", at + 1));
            assertTrue(step.contains("--set ${W}-prep/" + a + ".panel --seeds 48 --seed-base 141000 --arms ${W}-prep/" + a + "-c.arms --out ${W}-" + a + " "), a);
            assertTrue(step.contains("  after: " + prev + "\n"), a + " after " + prev);
            prev = "lock-" + a;
        }
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: lock-cx\n"), "the gate waits for the last lever arm");
        assertTrue(queue.contains("mode_table.py ${W}/arms-picked.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-locks55.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-locks55") && queue.contains("open_results_pr.sh claude/pc-locks55-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        List<String> pickRows = Files.readAllLines(Path.of("plans/locks55-pick.tsv"));
        assertTrue(pickRows.contains("mcb.Audace 1.3\tmtky\t0\t0"), "Audace on mtky");
        assertTrue(pickRows.contains("nova.Snow 1.0\tpl\tmov.plan=257,mov.plan-margin=0.1"), "Snow on pl");
        assertTrue(pickRows.contains("stelo.MatchupMicro 1.2\tcx\tshd.cross=1") && pickRows.contains("ry.LightningBug 1.0\tcx\tshd.cross=1") && pickRows.contains("bvh.mini.Mjolnir 0.3\tcx\tshd.cross=1"), "the crossing shield on three robots");
    }
}
