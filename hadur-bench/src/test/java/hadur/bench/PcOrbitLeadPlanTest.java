package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.shieldmode.OpponentConfig;
import hadur117.core.shieldmode.ShieldList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-318: the orbit-lead card (plans/pc-orbitlead.queue): mov.orbit-lead on eight strong learners. */
class PcOrbitLeadPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-318")
    @DisplayName("pc-orbitlead: own panel and arms; one screen after the live-match check; a per-robot gate; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-orbitlead.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-orbitlead.txt");
        assertEquals(8, panel.size(), "eight robots");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-orbitlead.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        for (String a : new String[] {"kol8", "kol20"}) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), a + " arm");
            assertTrue(queue.contains("hadur117.Hadur_${V}" + a + ".jar"), a + " jar is checked in prep");
            List<String> lines = names("plans/orbitlead-" + a + ".txt");
            assertEquals(panel.size(), lines.size(), a + " has a line for every panel robot");
            ShieldList list = ShieldList.parse(lines.stream().map(l -> ShieldList.CONFIG_PREFIX + " " + l).toList());
            for (String l : lines) {
                String setting = l.substring(0, l.indexOf(' '));
                String name = l.substring(l.indexOf(' ') + 1);
                assertTrue(setting.startsWith("mov.orbit-lead="), a + " sets the orbit lead");
                assertTrue(panel.contains(name), a + " names a panel robot: " + name);
                assertEquals(OpponentConfig.parse(setting).size(), list.configFor(name).size(), a + " reaches " + name);
            }
            assertTrue(queue.contains("CONFIG=plans/orbitlead-" + a + ".txt CONFIG_SUFFIX=" + a + " bash ./build-ablation.sh cfglist"),
                a + " builds from its own list under its own suffix");
        }
        assertTrue(queue.contains("--set panel-orbitlead.txt --seeds 48 --seed-base 345000 --arms plans/pc-orbitlead.arms --out ${W}-screen "));
        assertTrue(queue.contains("per_robot.py ${W}/arms-$k.tsv --arms kol8 kol20") && queue.contains("for k in vc vaa"),
            "the per-robot gate reads each control apart");
        assertTrue(queue.contains("an arm lost over 10 percent of its battles"));
        assertTrue(queue.contains("  after: livematch\n") && queue.substring(queue.indexOf("\ngate | ")).contains("  after: screen\n"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-orbitlead.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-orbitlead") && queue.contains("open_results_pr.sh claude/pc-orbitlead-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
