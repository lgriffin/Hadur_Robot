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

/** BENCH-570: the pc-nv16 card (plans/pc-nv16.queue): a PC confirm of the NeuroVortex ported-power line on 1.6 and 1.4. */
class PcNv16PlanTest {

    @Test
    @Tag("BENCH-570")
    @DisplayName("pc-nv16: master with the earlier line twice and master on 24 fresh seeds against 1.6 and 1.4 after the live-match check, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv16.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv16.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "oc |") && arms.contains("\naa | hadur117.Hadur " + version + "oa |"));
        assertTrue(arms.contains("\nnt | hadur117.Hadur " + version + " |"), "nt is master");
        assertEquals("gun.bait=1,mov.ref=1,mov.ref-aim=1,mov.ref-pow=0 stelo.NeuroVortex 1.6\n", Files.readString(Path.of("plans/nv16-old.cfg")));
        List<String> panel = Files.readAllLines(Path.of("panel-nv46.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 1.6", "stelo.NeuroVortex 1.4"), panel);
        String urls = Files.readString(Path.of("opponent-urls.txt"));
        assertTrue(urls.contains("\nstelo.NeuroVortex_1.6.jar https://") && urls.contains("\nstelo.NeuroVortex_1.4.jar https://"), "the jars have URLs");
        assertTrue(queue.contains("grep -q \"\\\"gun.bait=1,mov.ref=1,mov.ref-aim=1,mov.ref-pow=3 stelo.NeuroVortex 1.6\\\"\""), "prep checks master carries the line");
        assertTrue(queue.contains("for s in oc oa; do CONFIG=plans/nv16-old.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("test -f opponents/stelo.NeuroVortex_1.6.jar && test -f opponents/stelo.NeuroVortex_1.4.jar"), "prep fetches both robots");
        assertTrue(queue.contains("--set panel-nv46.txt --seeds 24 --seed-base 2640000 --arms plans/pc-nv16.arms"));
        assertTrue(queue.contains("under 22 of 24 finished battles on an arm") && queue.indexOf("under 22 of 24") < queue.indexOf("multiarm.py"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv16.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv16") && queue.contains("open_results_pr.sh claude/pc-nv16-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
