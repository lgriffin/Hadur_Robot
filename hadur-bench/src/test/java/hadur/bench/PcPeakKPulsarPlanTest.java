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

/** BENCH-416: firing the main gun at one of its 5 strongest peaks (plans/pc-peak-k-pulsar.queue): c, its A/A copy and one GUN-34 arm on PulsarMax. */
class PcPeakKPulsarPlanTest {

    @Test
    @Tag("BENCH-416")
    @DisplayName("pc-peak-k-pulsar: three arms, one robot x 144 seeds from 965000, live-match first, per-robot reads v c and v A/A a results PR")
    void peakKLearnersCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-peak-k-pulsar.queue"));
        String arms = Files.readString(Path.of("plans/pc-peak-k-pulsar.arms"));
        List<String> lineArms = List.of("pk5");
        for (String a : List.of("c", "aa", "pk5")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-peak-pulsar.txt --seeds 144 --seed-base 965000 --arms plans/pc-peak-k-pulsar.arms"));
        assertTrue(queue.contains("for a in pk5") && queue.contains("plans/peakpulsar-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=p$a"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --battle-sd 11.5 --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-peak-k-pulsar.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-peak-k-pulsar-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-peak-k-pulsar-per-robot-" + a + "-vc.tsv") && pr.contains("pc-peak-k-pulsar-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("k3") && !pr.contains("b20"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}p$a.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1p" + a + ".jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("gzip -c ${W}-scan/arms.tsv > ${OUT}/pc-peak-k-pulsar-arms.tsv.gz &&"), "gzip writes only the arms archive");
        assertTrue(queue.contains("--robots PulsarMax > ${OUT}/pc-peak-k-pulsar-pair-$a-v$b.md"), "pair tables are written fresh, not appended");
        assertTrue(queue.contains("arm_pair.py ${W}-scan/arms.tsv --candidate $a --baseline $b --robots PulsarMax") && queue.contains("pc-peak-k-pulsar-pair-pk5-vc.md") && queue.contains("pc-peak-k-pulsar-pair-pk5-vaa.md"), "paired 95% intervals on PulsarMax v c and v aa");
        assertTrue(!queue.contains("on five learners"), "results title names the one robot");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-peak-pulsar.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "PulsarMax");
        for (String a : lineArms) {
            List<String> lines = Files.readAllLines(Path.of("plans/peakpulsar-" + a + "-lines.txt"));
            assertEquals(robots, lines.stream().filter(l -> l.startsWith("gun.peak-k=")).count(), "one line per robot in " + a);
        }
    }
}
