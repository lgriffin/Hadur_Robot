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

/** BENCH-331: the starving-shield screen (plans/pc-starve.queue) on the 53 robots where the removed rival's shield play led master. */
class PcStarvePlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-331")
    @DisplayName("pc-starve: 53 robots, c/aa, two shield policy arms and the removed rival on 6 fresh seeds after the live-match check and a pilot; a results PR")
    void starveCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-starve.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-starve.txt");
        assertEquals(53, panel.size());
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(panel, names("plans/starve-names.txt"), "every panel robot gets the lines");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-starve.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\nsv | hadur117.Hadur " + version + "mtrbx0 |"), "round bail, no battle exit");
        assertTrue(arms.contains("\nsvk | hadur117.Hadur " + version + "mtkyrbx0 |"), "plus the close-range yield");
        assertEquals(4, names("plans/pc-starve.arms").size(), "prep adds the fifth arm from the jar placed by hand");
        assertTrue(queue.contains("build-ablation.sh slistadd,srblist,sx0list")
            && queue.contains("build-ablation.sh slistadd,syldlist,srblist,sx0list"));
        assertTrue(queue.contains("--set panel-starve.txt --seeds 6 --seed-base 576000 --arms work/pc-starve.arms --out ${W}-screen "));
        assertTrue(queue.contains("\npilot | ") && queue.substring(queue.indexOf("\nscreen | ")).contains("  after: pilot\n"),
            "the screen waits for the pilot");
        assertTrue(queue.contains("per_robot.py ${W}-screen/arms.tsv --arms sv svk ru"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-starve.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-starve") && queue.contains("open_results_pr.sh claude/pc-starve-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
