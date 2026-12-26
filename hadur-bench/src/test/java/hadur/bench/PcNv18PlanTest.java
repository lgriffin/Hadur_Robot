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

/** BENCH-574: the pc-nv18 card (plans/pc-nv18.queue): a PC confirm of the NeuroVortex bait-then-pair line on 1.8 and 1.6. */
class PcNv18PlanTest {

    @Test
    @Tag("BENCH-574")
    @DisplayName("pc-nv18: master with the earlier line twice and master on 24 fresh seeds against 1.8 and 1.6 after the live-match check, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-nv18.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-nv18.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + "oc |") && arms.contains("\naa | hadur117.Hadur " + version + "oa |"));
        assertTrue(arms.contains("\nnt | hadur117.Hadur " + version + " |"), "nt is master");
        assertEquals("gun.bait=1,mov.ref=1,mov.ref-aim=1,mov.ref-pow=3 stelo.NeuroVortex 1.8\n", Files.readString(Path.of("plans/nv18-old.cfg")));
        List<String> panel = Files.readAllLines(Path.of("panel-nv86.txt")).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
        assertEquals(List.of("stelo.NeuroVortex 1.8", "stelo.NeuroVortex 1.6"), panel);
        String urls = Files.readString(Path.of("opponent-urls.txt"));
        assertTrue(urls.contains("\nstelo.NeuroVortex_1.8.jar https://") && urls.contains("\nstelo.NeuroVortex_1.6.jar https://"), "the jars have URLs");
        assertTrue(queue.contains("grep -q \"\\\"gun.bait=1,mov.ref=1,mov.ref-aim=1 stelo.NeuroVortex 1.8\\\"\""), "prep checks master carries the line");
        assertTrue(queue.contains("for s in oc oa; do CONFIG=plans/nv18-old.cfg CONFIG_SUFFIX=$s bash ./build-ablation.sh cfglist"));
        assertTrue(queue.contains("test -f opponents/stelo.NeuroVortex_1.8.jar && test -f opponents/stelo.NeuroVortex_1.6.jar"), "prep fetches both robots");
        assertTrue(queue.contains("--set panel-nv86.txt --seeds 24 --seed-base 2660000 --arms plans/pc-nv18.arms"));
        assertTrue(queue.contains("under 22 of 24 finished battles on an arm") && queue.indexOf("under 22 of 24") < queue.indexOf("multiarm.py"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-nv18.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("set W = work/pc-nv18") && queue.contains("open_results_pr.sh claude/pc-nv18-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
