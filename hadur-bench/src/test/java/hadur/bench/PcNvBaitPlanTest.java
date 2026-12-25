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

/** BENCH-558: the pc-nv-bait card (plans/pc-nv-bait.queue): a PC confirm of the GUN-44 bait line on NeuroVortex 1.4 and 1.3. */
class PcNvBaitPlanTest {

    @Test
    @Tag("BENCH-558")
    @DisplayName("pc-nv-bait: master with the bait off twice and master on 24 fresh seeds against 1.4 and 1.3 after the live-match check, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv-bait.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv-bait.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "bc |") && arms.contains("\naa | hadur117.Hadur " + version + "ba |"));
        assertTrue(arms.contains("\nbt | hadur117.Hadur " + version + " |"), "bt is master");
        assertEquals("gun.bait=0 stelo.NeuroVortex 1.4\n", Files.readString(Path.of("plans/nv-bait-off.cfg")));
        List<String> panel = Files.readAllLines(Path.of("panel-nv34.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 1.4", "stelo.NeuroVortex 1.3"), panel);
        String urls = Files.readString(Path.of("opponent-urls.txt"));
        assertTrue(urls.contains("\nstelo.NeuroVortex_1.4.jar https://") && urls.contains("\nstelo.NeuroVortex_1.3.jar https://"), "the jars have URLs");
        assertTrue(queue.contains("grep -q \"gun.bait=1,mov.ref=1,mov.ref-aim=1 stelo.NeuroVortex 1.4\""), "prep checks master carries the line");
        assertTrue(queue.contains("for s in bc ba; do CONFIG=plans/nv-bait-off.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("test -f opponents/stelo.NeuroVortex_1.4.jar && test -f opponents/stelo.NeuroVortex_1.3.jar"), "prep fetches both robots");
        assertTrue(queue.contains("--set panel-nv34.txt --seeds 24 --seed-base 2625000 --arms plans/pc-nv-bait.arms"));
        assertTrue(queue.contains("under 22 of 24 finished battles on an arm") && queue.indexOf("under 22 of 24") < queue.indexOf("multiarm.py"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv-bait.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv-bait") && queue.contains("open_results_pr.sh claude/pc-nv-bait-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
