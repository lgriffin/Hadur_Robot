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

/** BENCH-466: the pc-pair2 card (the aim pair on two chargers and the reference mover on PinkPanther), plans/pc-pair2.queue. */
class PcPair2PlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-466")
    @DisplayName("pc-pair2: a pair line for every panel robot; master, its A/A copy and the pair arm on 24 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-pair2.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-pair2.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(3, panel.size());
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        List<String> lines = Files.readAllLines(Path.of("plans/pair2.cfg")).stream().filter(l -> !l.isBlank()).toList();
        assertEquals(List.of("mov.ref=1,mov.ref-aim=1 kc.micro.rammer.MaxRisk 0.6", "mov.ref=1,mov.ref-aim=1 demetrix.nano.SledgeHammer 0.22", "mov.ref=1 dmh.robocode.robot.PinkPanther 1.1"), lines, "the pair on the two chargers, the mover alone on PinkPanther");
        String arms = Files.readString(Path.of("plans/pc-pair2.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\npa | hadur117.Hadur " + version + "pa |"));
        assertTrue(queue.contains("CONFIG=plans/pair2.cfg CONFIG_SUFFIX=pa bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("--set panel-pair2.txt --seeds 24 --seed-base 1500000 --arms plans/pc-pair2.arms --out ${W} "));
        assertTrue(queue.contains("mode_table.py ${W}/arms.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-pair2.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-pair2") && queue.contains("open_results_pr.sh claude/pc-pair2-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
