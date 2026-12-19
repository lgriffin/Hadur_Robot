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

/** BENCH-464: the shd.fire-late=2 screen on the shield list (plans/pc-fire-late.queue). */
class PcFireLatePlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-464")
    @DisplayName("pc-fire-late: c, aa and shd.fire-late=2 on the shield-list panel less Fenrir 0.36l and Hyperion 0.8, 6 seeds, after the live-match check and a pilot; a results PR")
    void screenCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-fire-late.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-fire-late.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertTrue(!panel.contains("bvh.fnr.Fenrir 0.36l"), "Fenrir 0.36l is left out");
        assertTrue(!panel.contains("mue.Hyperion 0.8"), "Hyperion 0.8 is left out");
        assertEquals(panel.stream().map(n -> "shd.fire-late=2 " + n).toList(), names("plans/fire-late-lines.txt"), "every panel robot gets the rule, only it");
        List<String> listed = names("panel-shield-listed-321.txt");
        for (String n : panel) assertTrue(listed.contains(n), n + " is on the shield list");
        String arms = Files.readString(Path.of("plans/pc-fire-late.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\nfl | hadur117.Hadur " + version + "fl |"));
        assertTrue(queue.contains("CONFIG=plans/fire-late-lines.txt CONFIG_SUFFIX=fl bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("--set panel-fire-late.txt --seeds 6 --seed-base 2440000 --arms plans/pc-fire-late.arms --out ${W}-screen "));
        assertTrue(queue.substring(queue.indexOf("\nscreen | ")).contains("  after: pilot\n"), "the screen waits for the pilot");
        assertTrue(queue.contains("if m < -5") && queue.contains("v['fl']-v['c']"), "the pilot's stop rule reads fire-late");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-fire-late.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-fire-late") && queue.contains("open_results_pr.sh claude/pc-fire-late-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
