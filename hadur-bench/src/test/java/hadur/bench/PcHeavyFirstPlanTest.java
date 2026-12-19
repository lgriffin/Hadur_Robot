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

/** BENCH-478: the shd.heavy-first=1 screen on the shield list (plans/pc-heavy-first.queue). */
class PcHeavyFirstPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-478")
    @DisplayName("pc-heavy-first: c, aa and shd.heavy-first=1 on the whole shield-list panel, 6 seeds, after the live-match check and a pilot; a results PR")
    void screenCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-heavy-first.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-heavy-first.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(panel.stream().map(n -> "shd.heavy-first=1 " + n).toList(), names("plans/heavy-first-lines.txt"), "every panel robot gets the rule, only it");
        assertEquals(names("panel-shield-listed-321.txt"), panel, "the whole shield-list panel, in order");
        String arms = Files.readString(Path.of("plans/pc-heavy-first.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\nhf | hadur117.Hadur " + version + "hf |"));
        assertTrue(queue.contains("CONFIG=plans/heavy-first-lines.txt CONFIG_SUFFIX=hf bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("--set panel-heavy-first.txt --seeds 6 --seed-base 2540000 --arms plans/pc-heavy-first.arms --out ${W}-screen "));
        assertTrue(queue.substring(queue.indexOf("\nscreen | ")).contains("  after: pilot\n"), "the screen waits for the pilot");
        assertTrue(queue.contains("if m < -5") && queue.contains("v['hf']-v['c']"), "the pilot's stop rule reads heaviest-first");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-heavy-first.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-heavy-first") && queue.contains("open_results_pr.sh claude/pc-heavy-first-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
