package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.shieldmode.OpponentConfig;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-386: the CigaretBH and Cigaret shield pilot (plans/pc-cigaret.queue): c, aa, shield add and add plus crossing shield. */
class PcCigaretPlanTest {

    private static List<String> lines(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).toList();
    }

    @Test
    @Tag("BENCH-386")
    @DisplayName("pc-cigaret: two robots, four arms (c, aa, shield add, add plus cross) on 16 fresh seeds, paired reads, skips in the table, a results PR")
    void cigaretCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cigaret.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = lines("panel-cigaret.txt").stream().map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("cx.CigaretBH 1.03", "cx.mini.Cigaret 1.31"), panel);
        assertEquals(panel, lines("plans/cigaret-add.txt"), "the shield add names the panel");
        List<String> cx = lines("plans/cigaret-cx.txt");
        assertEquals(panel.size(), cx.size());
        for (String l : cx) {
            assertEquals(1, OpponentConfig.parse(l.substring(0, l.indexOf(' '))).size(), "one knob a line: " + l);
            assertTrue(panel.contains(l.substring(l.indexOf(' ') + 1)), l);
        }
        String arms = Files.readString(Path.of("plans/pc-cigaret.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\nsa | hadur117.Hadur " + version + "mtcga |") && arms.contains("\nsx | hadur117.Hadur " + version + "mtcgx |"));
        assertTrue(queue.contains("SHIELD_ADD=plans/cigaret-add.txt CONFIG=plans/cigaret-sa.txt CONFIG_SUFFIX=cga bash ./build-ablation.sh slistadd,cfglist")
            && queue.contains("CONFIG=plans/cigaret-cx.txt CONFIG_SUFFIX=cgx bash ./build-ablation.sh slistadd,cfglist"));
        assertTrue(queue.contains("--set panel-cigaret.txt --seeds 16 --seed-base 890000 --arms plans/pc-cigaret.arms --out ${W}-scr "));
        assertTrue(queue.contains("--require-aa") && queue.contains("--candidate sx --baseline sa") && queue.contains("for a in sa sx; do for k in c aa; do"));
        assertTrue(queue.contains("stop: skips 60 over 24") && queue.contains("an arm lost over 10 percent of its battles"));
        assertTrue(queue.substring(queue.indexOf("\ngate | ")).contains("  after: screen\n"), "the gate waits for the screen");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cigaret.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-cigaret-run1") && queue.contains("common seeds") && queue.contains("pc-cigaret-skips.md") && queue.contains("open_results_pr.sh claude/pc-cigaret-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
