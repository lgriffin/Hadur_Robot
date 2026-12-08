package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-343: the crossing-shield screen on the shield-listed robots pc-cross did not read (plans/pc-cross3.queue). */
class PcCross3PlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-343")
    @DisplayName("pc-cross3: c, aa and the crossing shield on the shield-listed robots pc-cross did not read, 6 seeds, after the live-match check and a pilot; a results PR")
    void screenCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cross3.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-cross3.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(panel, names("plans/cross3-names.txt"), "every panel robot joins the shield list");
        assertEquals(panel.stream().map(n -> "shd.cross=1 " + n).toList(), names("plans/cross3-lines.txt"), "and gets the crossing shield, only it");
        List<String> listed = names("panel-shield-listed-321.txt");
        for (String n : panel) assertTrue(listed.contains(n), n + " is on the shield list");
        for (String earlier : List.of("panel-starve.txt", "panel-locks56.txt", "panel-locks57.txt"))
            for (String n : names(earlier)) assertTrue(!panel.contains(n), n + " was read by " + earlier);
        String arms = Files.readString(Path.of("plans/pc-cross3.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\ncx | hadur117.Hadur " + version + "mtcx |"));
        assertTrue(queue.contains("SHIELD_ADD=plans/cross3-names.txt CONFIG=plans/cross3-lines.txt CONFIG_SUFFIX=cx bash ./build-ablation.sh slistadd,cfglist"));
        assertTrue(queue.contains("--set panel-cross3.txt --seeds 6 --seed-base 631000 --arms plans/pc-cross3.arms --out ${W}-screen "));
        assertTrue(queue.substring(queue.indexOf("\nscreen | ")).contains("  after: pilot\n"), "the screen waits for the pilot");
        assertTrue(queue.contains("if m < -5") && queue.contains("v['cx']-v['c']"), "the pilot's stop rule reads the crossing shield");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cross3.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-cross3") && queue.contains("open_results_pr.sh claude/pc-cross3-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
