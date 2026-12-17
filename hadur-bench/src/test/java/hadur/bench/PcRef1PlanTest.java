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

/** BENCH-459: the pc-ref1 card (REF-1's reference drive on the robots whose mov.ref line ships), plans/pc-ref1.queue. */
class PcRef1PlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-459")
    @DisplayName("pc-ref1: panel = the shipped mov.ref robots; master v two pre-REF-1 A/A copies on 24 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ref1.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-ref1.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(names("plans/ref1-shipped.txt"), panel, "the panel is the shipped list");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-ref1.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "aa |"), "c is a pre-REF-1 copy");
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "bb |"), "aa is a second pre-REF-1 copy");
        assertTrue(arms.contains("\nrf | hadur117.Hadur " + version + " |"), "rf is master");
        assertTrue(queue.contains("build-ablation.sh --ref ${PRE} aa") && queue.contains("build-ablation.sh --ref ${PRE} bb"));
        assertTrue(queue.contains("--set panel-ref1.txt --seeds 24 --seed-base 880000 --arms plans/pc-ref1.arms --out ${W} "));
        assertTrue(queue.contains("mode_table.py ${W}/arms.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ref1.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-ref1") && queue.contains("open_results_pr.sh claude/pc-ref1-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
