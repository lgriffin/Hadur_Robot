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

/** BENCH-332: the SHIELD-42 screen (plans/pc-cross.queue) on the 53 robots of panel-starve.txt. */
class PcCrossPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-332")
    @DisplayName("pc-cross: 53 robots, c/aa and the SHIELD-42 arm on 12 seeds after the live-match check and a pilot; a results PR")
    void crossCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cross.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-starve.txt");
        List<String> lines = Files.readAllLines(Path.of("plans/cross-lines.txt")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(panel.size(), lines.size(), "one config line per panel robot");
        for (int i = 0; i < panel.size(); i++) assertEquals("shd.cross=1 " + panel.get(i), lines.get(i));
        String arms = Files.readString(Path.of("plans/pc-cross.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\ncx | hadur117.Hadur " + version + "mtcx |"));
        assertEquals(3, names("plans/pc-cross.arms").size());
        assertTrue(queue.contains("SHIELD_ADD=plans/starve-names.txt CONFIG=plans/cross-lines.txt CONFIG_SUFFIX=cx bash ./build-ablation.sh slistadd,cfglist"));
        assertTrue(queue.contains("--set panel-starve.txt --seeds 12 --seed-base 576000 --arms plans/pc-cross.arms --out ${W}-screen "));
        assertTrue(queue.contains("\npilot | ") && queue.substring(queue.indexOf("\nscreen | ")).contains("  after: pilot\n"),
            "the screen waits for the pilot");
        assertTrue(queue.contains("per_robot.py ${W}-screen/arms.tsv --arms cx"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cross.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-cross") && queue.contains("open_results_pr.sh claude/pc-cross-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
