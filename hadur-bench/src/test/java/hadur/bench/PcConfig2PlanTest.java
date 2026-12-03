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

/** BENCH-317: the overnight config card (plans/pc-config2.queue): a gun-knob screen on 100 robots and the DrussGT-derived lines. */
class PcConfig2PlanTest {

    private static final String[] GUN = {"kgk4", "kgk2", "kgdm"};
    private static final String[] DERIVED = {"kdd", "kdp", "kdb"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    private static void armsAndLists(String armsFile, String panelFile, String queue, String version, String[] levers,
                                     boolean everyRobot) throws IOException {
        List<String> panel = names(panelFile);
        String arms = Files.readString(Path.of(armsFile));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        Set<String> settings = new HashSet<>();
        for (String a : levers) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), a + " arm");
            assertTrue(queue.contains("hadur117.Hadur_${V}" + a + ".jar"), a + " jar is checked in prep");
            // A list holds one config line a robot: the settings, then the name.
            List<String> lines = names("plans/config2-" + a + ".txt");
            if (everyRobot) {
                assertEquals(panel.size(), lines.size(), a + " list has a line for every panel robot");
                String setting = lines.get(0).substring(0, lines.get(0).indexOf(' '));
                assertTrue(settings.add(setting), a + " tests settings no other arm does");
            }
            ShieldList list = ShieldList.parse(lines.stream().map(l -> ShieldList.CONFIG_PREFIX + " " + l).toList());
            for (String l : lines) {
                String setting = l.substring(0, l.indexOf(' '));
                String name = l.substring(l.indexOf(' ') + 1);
                assertTrue(OpponentConfig.parse(setting) != null && OpponentConfig.parse(setting).size() > 0, a + " settings parse: " + setting);
                assertTrue(panel.contains(name), a + " names a panel robot: " + name);
                assertEquals(OpponentConfig.parse(setting).size(), list.configFor(name).size(), a + " reaches " + name);
            }
            assertTrue(queue.contains("CONFIG=plans/config2-" + a + ".txt CONFIG_SUFFIX=" + a + " bash ./build-ablation.sh cfglist"),
                a + " builds from its own list under its own suffix");
        }
    }

    @Test
    @Tag("BENCH-317")
    @DisplayName("pc-config2: own panels and arms; a 100-robot gun screen and a derived-line screen after the live-match check; a per-robot gate; a results PR")
    void overnightCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-config2.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        List<String> gun = names("panel-config2.txt");
        List<String> der = names("panel-config2d.txt");
        assertEquals(100, gun.size(), "100 gun-panel robots");
        for (List<String> panel : List.of(gun, der)) {
            assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
            assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
            for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        }
        // The cloud box's gun-knob panels and the ten robots claimed elsewhere are left to those readings.
        for (String n : gun) {
            for (String left : List.of("abc.Shadow", "aw.Gilgalad", "bvh.mini.Mjolnir", "cb.Domogled", "cb.fire.Firestarter",
                "damij.mega.Boque", "gh.GresSuffurd", "jw.Booring", "pez.rumble.CassiusClay", "rsalesc.roborio.Roborio",
                "SHAM.WOW", "cx.Princess", "darkcanuck.Holden", "oog.micro.MagicD3", "pez.mini.Gouldingi",
                "spinnercat.haiku.Refrigerator", "strider.Festis", "suh.micro.MirrorPM", "supersample.SuperSpinBot",
                "tw.Exterminator", "ScruchiPu", "Reaper", "Archer", "BaronTrozo", "Blade", "DiamondStealer", "CrazyKitten",
                "NeuralPremier", "Helios", "BeoWulf")) {
                assertTrue(!n.startsWith(left + " ") && !n.contains("." + left + " "), n + " is left to the other readings");
            }
        }
        armsAndLists("plans/pc-config2.arms", "panel-config2.txt", queue, version, GUN, true);
        armsAndLists("plans/pc-config2d.arms", "panel-config2d.txt", queue, version, DERIVED, false);
        assertTrue(queue.contains("--set panel-config2.txt --seeds 48 --seed-base 140000 --arms plans/pc-config2.arms --out ${W}-gun "));
        assertTrue(queue.contains("--set panel-config2d.txt --seeds 48 --seed-base 150000 --arms plans/pc-config2d.arms --out ${W}-der "));
        assertTrue(queue.contains("per_robot.py ${W}/arms-gun-$k.tsv --arms kgk4 kgk2 kgdm") && queue.contains("per_robot.py ${W}/arms-der-$k.tsv --arms kdd kdp kdb")
            && queue.contains("for k in vc vaa"), "the per-robot gate reads each control apart");
        assertTrue(queue.contains("an arm lost over 10 percent of its battles"), "the gate checks the battles finished");
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: gun\n"), "the gate waits for the last screen");
        assertTrue(queue.contains("  after: livematch\n") && queue.contains("  after: derived\n"), "screens follow the live-match check");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-config2.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-config2") && queue.contains("open_results_pr.sh claude/pc-config2-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
