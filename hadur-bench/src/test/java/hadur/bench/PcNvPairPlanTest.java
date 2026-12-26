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

/** BENCH-553: the pc-nv-pair card (plans/pc-nv-pair.queue): a PC confirm of the reference pair line on NeuroVortex 1.4. */
class PcNvPairPlanTest {

    @Test
    @Tag("BENCH-553")
    @DisplayName("pc-nv-pair: master without the line twice and master on 24 fresh seeds after the live-match check, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv-pair.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv-pair.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "nc |") && arms.contains("\naa | hadur117.Hadur " + version + "na |"));
        assertTrue(arms.contains("\npr | hadur117.Hadur " + version + " |"), "pr is master");
        assertEquals("mov.ref=0,mov.ref-aim=0 stelo.NeuroVortex 1.4\n", Files.readString(Path.of("plans/nv-pair-off.cfg")));
        List<String> panel = Files.readAllLines(Path.of("panel-nv14.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 1.4"), panel);
        assertTrue(Files.readString(Path.of("opponent-urls.txt")).contains("\nstelo.NeuroVortex_1.4.jar https://"), "the jar has a URL");
        assertTrue(queue.contains("grep -q \"mov.ref=1,mov.ref-aim=1 stelo.NeuroVortex 1.4\""), "prep checks master carries the line");
        assertTrue(queue.contains("for s in nc na; do CONFIG=plans/nv-pair-off.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("--set panel-nv14.txt && test -f opponents/stelo.NeuroVortex_1.4.jar"), "prep fetches the robot");
        assertTrue(queue.contains("--set panel-nv14.txt --seeds 24 --seed-base 2613000 --arms plans/pc-nv-pair.arms"));
        assertTrue(queue.contains("under 22 of 24 finished battles on an arm") && queue.indexOf("under 22 of 24") < queue.indexOf("multiarm.py"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv-pair.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv-pair") && queue.contains("open_results_pr.sh claude/pc-nv-pair-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
