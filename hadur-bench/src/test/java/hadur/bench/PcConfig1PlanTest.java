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

/** BENCH-314: the config-line knob sweep (plans/pc-config1.queue): c/aa and ten per-opponent knob arms on 100 robots, 8 fresh seeds. */
class PcConfig1PlanTest {

    private static final String[] LEVERS = {"kdt", "kc10", "kc15", "kf15", "kf25", "kd30", "kd45", "kgt", "kgu", "kr15"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-314")
    @DisplayName("pc-config1: own panel and arms; c/aa and ten knob arms on 8 fresh seeds after the live-match check; a per-robot gate; a results PR")
    void sweepCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-config1.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-config1.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-config1.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        for (String a : LEVERS) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), a + " arm");
            assertTrue(queue.contains("hadur117.Hadur_${V}" + a + ".jar"), a + " jar is checked in prep");
        }
        assertTrue(queue.contains("--set panel-config1.txt --seeds 8 --seed-base 307000 --arms plans/pc-config1.arms --out ${W}-scr "));
        assertTrue(queue.contains("per_robot.py ${W}/arms-$k.tsv --arms kdt kc10 kc15 kf15 kf25 kd30 kd45 kgt kgu kr15") && queue.contains("for k in vc vaa"), "the per-robot gate reads each control apart");
        assertTrue(queue.contains("an arm lost over 10 percent of its battles"), "the gate checks the battles finished");
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: screen\n"), "the gate waits for the screen");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-config1.queue", queue), "BENCH-245 timing rule");
        Set<String> settings = new HashSet<>();
        for (String a : LEVERS) {
            // A knob list holds one config line a panel robot: the arm's settings, then the name.
            List<String> lines = names("plans/config1-" + a + ".txt");
            assertEquals(panel.size(), lines.size(), a + " list has a line for every panel robot");
            String setting = lines.get(0).substring(0, lines.get(0).indexOf(' '));
            assertTrue(OpponentConfig.parse(setting) != null, a + " settings parse: " + setting);
            assertTrue(settings.add(setting), a + " tests settings no other arm does");
            ShieldList list = ShieldList.parse(lines.stream().map(l -> ShieldList.CONFIG_PREFIX + " " + l).toList());
            for (String n : panel) {
                assertEquals(OpponentConfig.parse(setting).size(), list.configFor(n).size(), a + " reaches " + n);
            }
            assertTrue(queue.contains("CONFIG=plans/config1-" + a + ".txt CONFIG_SUFFIX=" + a + " bash ./build-ablation.sh cfglist"),
                a + " builds from its own list under its own suffix");
        }
        assertTrue(queue.contains("set W = work/pc-config1") && queue.contains("open_results_pr.sh claude/pc-config1-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
