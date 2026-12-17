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

/** BENCH-461: the pc-flat1 card (the flattener line v the reference mover on the six learners PR 2041 moved), plans/pc-flat1.queue. */
class PcFlat1PlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-461")
    @DisplayName("pc-flat1: a port and a default line for every panel robot; master, its A/A copy, the port arm and the default arm on 24 fresh seeds after the live-match check; a 0-margin gate; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-flat1.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-flat1.txt");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertEquals(6, panel.size());
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        for (String f : new String[] {"plans/flat1-port.cfg", "plans/flat1-default.cfg"}) {
            String line = f.contains("port") ? "mov.ref=1,mov.flat-at=4.5 " : "mov.flat-at=4.5 ";
            List<String> lines = Files.readAllLines(Path.of(f)).stream().filter(l -> !l.isBlank()).toList();
            assertEquals(panel.stream().map(n -> line + n).toList(), lines, "one line per panel robot in " + f);
        }
        String arms = Files.readString(Path.of("plans/pc-flat1.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |"));
        assertTrue(arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(arms.contains("\npr | hadur117.Hadur " + version + "pr |"));
        assertTrue(arms.contains("\nnm | hadur117.Hadur " + version + "nm |"));
        assertTrue(queue.contains("CONFIG=plans/flat1-port.cfg CONFIG_SUFFIX=pr bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("CONFIG=plans/flat1-default.cfg CONFIG_SUFFIX=nm bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("--set panel-flat1.txt --seeds 24 --seed-base 1400000 --arms plans/pc-flat1.arms --out ${W} "));
        assertTrue(queue.contains("mode_table.py ${W}/arms.tsv --margin 0"), "the gate");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-flat1.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-flat1") && queue.contains("open_results_pr.sh claude/pc-flat1-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
