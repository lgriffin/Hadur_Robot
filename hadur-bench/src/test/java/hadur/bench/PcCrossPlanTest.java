package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-332: the crossing-shield screen (plans/pc-cross.queue) on pc-starve's 53 robots. */
class PcCrossPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-332")
    @DisplayName("pc-cross: pc-starve's 53 robots, c/aa, its two shield policy arms, the crossing shield and the removed rival on 12 seeds whose first 6 are pc-starve's, after the live-match check and a pilot; a results PR")
    void crossCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cross.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-starve.txt");
        assertEquals(53, panel.size());
        List<String> lines = names("plans/cross-lines.txt");
        assertEquals(panel.stream().map(n -> "shd.cross=1 " + n).toList(), lines, "every panel robot gets the crossing shield, and only it");
        assertEquals(panel, names("plans/starve-names.txt"), "and joins the shield list");
        String arms = Files.readString(Path.of("plans/pc-cross.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\nsv | hadur117.Hadur " + version + "mtrbx0 |"));
        assertTrue(arms.contains("\nsvk | hadur117.Hadur " + version + "mtkyrbx0 |"));
        assertTrue(arms.contains("\ncx | hadur117.Hadur " + version + "mtcx |"), "the shield list and the config lines");
        assertEquals(5, names("plans/pc-cross.arms").size(), "prep adds the sixth arm from the jar placed by hand");
        assertTrue(queue.contains("SHIELD_ADD=plans/starve-names.txt CONFIG=plans/cross-lines.txt CONFIG_SUFFIX=cx bash ./build-ablation.sh slistadd,cfglist"));
        assertTrue(queue.contains("--set panel-starve.txt --seeds 12 --seed-base 576000 --arms work/pc-cross.arms --out ${W}-screen "),
            "seeds 576001 to 576006 are pc-starve's");
        assertTrue(Files.readString(Path.of("plans/pc-starve.queue")).contains("--seeds 6 --seed-base 576000 "));
        assertTrue(queue.contains("\npilot | ") && queue.substring(queue.indexOf("\nscreen | ")).contains("  after: pilot\n"),
            "the screen waits for the pilot");
        assertTrue(queue.contains("if m['cx'] < m['c']-5"), "the pilot's stop rule reads the crossing shield");
        assertTrue(queue.contains("per_robot.py ${W}-screen/arms.tsv --arms cx sv svk ru"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cross.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-cross") && queue.contains("open_results_pr.sh claude/pc-cross-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
