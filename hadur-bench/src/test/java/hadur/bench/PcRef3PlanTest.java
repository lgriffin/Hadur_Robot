package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-467: the pc-ref3 card (the reference mover on the 22 pc-transplant-2 holders), plans/pc-ref3.queue. */
class PcRef3PlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-467")
    @DisplayName("pc-ref3: master-before-2121 twice, master, the shield-on arm and the shield-off arm on 24 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ref3.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-ref3.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(22, panel.size());
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        List<String> off = Files.readAllLines(Path.of("plans/ref3-off.cfg")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(16, off.size());
        for (String l : off) assertTrue(l.startsWith("mov.ref=0 ") && panel.contains(l.substring(10)), "the off arm names a panel robot: " + l);
        List<String> on = Files.readAllLines(Path.of("plans/ref3-shield.cfg")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(6, on.size());
        List<String> drop = Files.readAllLines(Path.of("plans/ref3-drop.txt")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(on.stream().map(l -> l.substring("mov.ref=1 ".length())).toList(), drop, "the shield-off arm drops the same six");
        String arms = Files.readString(Path.of("plans/pc-ref3.arms"));
        for (String suffix : new String[] {"nc", "na", "sm", "mdso"})
            assertTrue(arms.contains("hadur117.Hadur " + version + suffix + " |"), suffix);
        assertTrue(arms.contains("\nrf | hadur117.Hadur " + version + " |"));
        assertTrue(queue.contains("SHIELD_DROP=plans/ref3-drop.txt CONFIG=plans/ref3-shield.cfg CONFIG_SUFFIX=so bash ./build-ablation.sh slistdrop,cfglist"));
        assertTrue(queue.contains("--set panel-ref3.txt --seeds 24 --seed-base 1600000 --arms plans/pc-ref3.arms --out ${W} "));
        assertTrue(queue.contains("mode_table.py ${W}/arms.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ref3.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-ref3") && queue.contains("open_results_pr.sh claude/pc-ref3-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
