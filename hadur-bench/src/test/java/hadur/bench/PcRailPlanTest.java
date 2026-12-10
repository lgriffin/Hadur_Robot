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

/** BENCH-379: the RAIL joint search (plans/pc-rail.queue): c/aa and twelve joint-draw arms on 25 robots, 8 fresh seeds. */
class PcRailPlanTest {

    private static final String[] LEVERS = {"r01", "r02", "r03", "r04", "r05", "r06", "r07", "r08", "r09", "r10", "r11", "r12"};

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-379")
    @DisplayName("pc-rail: own panel and arms; c/aa and ten knob arms on 8 fresh seeds after the live-match check; a per-robot gate; a results PR")
    void railCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-rail.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-rail.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertTrue(panel.size() >= 12, "12+ robots for the A/A check");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-rail.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        for (String a : LEVERS) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), a + " arm");
            assertTrue(queue.contains(" " + a + " ") || queue.contains(" " + a + ";"), a + " is built in prep");
        }
        assertTrue(queue.contains("--set panel-rail.txt --seeds 8 --seed-base 810000 --arms plans/pc-rail.arms --out ${W}-scr "));
        assertTrue(!queue.contains("per_robot.py") && queue.contains("-table.md --require-aa") && queue.contains("rm -f ${OUT}/*_pc-rail-table.md ${OUT}/*_pc-rail-paired-*.md ${OUT}/pc-rail-paired.tsv") && queue.contains("--out-tsv ${OUT}/pc-rail-paired.tsv"), "paired per-robot tables only, the aa band checked by multiarm --require-aa, old reports cleared before the gate writes");
        assertTrue(queue.contains("an arm lost over 10 percent of its battles"), "the gate checks the battles finished");
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: screen\n"), "the gate waits for the screen");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-rail.queue", queue), "BENCH-245 timing rule");
        Set<String> settings = new HashSet<>();
        for (String a : LEVERS) {
            // A knob list holds one config line a panel robot: the arm's settings, then the name.
            List<String> lines = names("plans/rail-" + a + ".txt");
            assertEquals(panel.size(), lines.size(), a + " list has a line for every panel robot");
            String setting = lines.get(0).substring(0, lines.get(0).indexOf(' '));
            assertTrue(OpponentConfig.parse(setting) != null, a + " settings parse: " + setting);
            assertTrue(settings.add(setting), a + " tests settings no other arm does");
            ShieldList list = ShieldList.parse(lines.stream().map(l -> ShieldList.CONFIG_PREFIX + " " + l).toList());
            for (String n : panel) {
                assertEquals(OpponentConfig.parse(setting).size(), list.configFor(n).size(), a + " reaches " + n);
            }
            assertTrue(queue.contains("CONFIG=plans/rail-$a.txt CONFIG_SUFFIX=$a bash ./build-ablation.sh cfglist"), "prep builds each arm from its own list");
        }
        assertTrue(!Files.readString(Path.of("plans/rail-r01.txt")).contains("reverse-share") && queue.contains("arm_pair.py ${W}-scr/arms.tsv --candidate $a --baseline $k"), "no reverse-share (steady orbit only) and paired reads of every arm");
        assertTrue(queue.contains("set W = work/pc-rail") && queue.contains("open_results_pr.sh claude/pc-rail-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
