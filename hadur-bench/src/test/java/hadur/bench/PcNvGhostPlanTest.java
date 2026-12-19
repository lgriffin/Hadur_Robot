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

/** BENCH-476: the pc-nv-ghost card (plans/pc-nv-ghost.queue): a PC confirm of the wall-bump line on NeuroVortex 1.0. */
class PcNvGhostPlanTest {

    @Test
    @Tag("BENCH-476")
    @DisplayName("pc-nv-ghost: master without the line twice and master on 24 fresh seeds after the live-match check, the robot rebuilt for the bench's Java, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv-ghost.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv-ghost.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "nc |") && arms.contains("\naa | hadur117.Hadur " + version + "na |"));
        assertTrue(arms.contains("\ngh | hadur117.Hadur " + version + " |"), "gh is master");
        assertEquals("mov.ghost=0 stelo.NeuroVortex 1.0\n", Files.readString(Path.of("plans/nv-off.cfg")));
        List<String> panel = Files.readAllLines(Path.of("panel-nv.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 1.0"), panel);
        assertTrue(Files.readString(Path.of("opponent-urls.txt")).contains("\nstelo.NeuroVortex_1.0.jar https://"), "the jar has a URL");
        assertTrue(queue.contains("grep -q \"mov.ghost=1 stelo.NeuroVortex 1.0\""), "prep checks master carries the line");
        assertTrue(queue.contains("for s in nc na; do CONFIG=plans/nv-off.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("python3 tools/rebuild_for_bench.py opponents/stelo.NeuroVortex_1.0.jar") && Files.exists(Path.of("tools/rebuild_for_bench.py")));
        assertTrue(queue.contains("--set panel-nv.txt --seeds 24 --seed-base 2604000 --arms plans/pc-nv-ghost.arms"));
        assertTrue(queue.contains("under 22 of 24 finished battles on an arm") && queue.indexOf("under 22 of 24") < queue.indexOf("multiarm.py"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv-ghost.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv-ghost") && queue.contains("open_results_pr.sh claude/pc-nv-ghost-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
