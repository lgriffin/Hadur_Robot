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

/** BENCH-501: FlowerBot off the shield list with the aim pair (plans/pc-flower-pair.queue): c, its A/A copy and one drop-and-line arm on one robot. */
class PcFlowerPairPlanTest {

    @Test
    @Tag("BENCH-501")
    @DisplayName("pc-flower-pair: three arms, one robot x 24 seeds from 4300000, live-match first, per-robot reads v c and v A/A, a results PR")
    void flowerPairCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-flower-pair.queue"));
        String arms = Files.readString(Path.of("plans/pc-flower-pair.arms"));
        for (String a : List.of("c", "aa", "pd")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-flower-pair.txt --seeds 24 --seed-base 4300000 --arms plans/pc-flower-pair.arms"));
        assertTrue(queue.contains("for a in pd; do SHIELD_DROP=plans/flowerpair-drop.txt CONFIG=plans/flowerpair-$a-lines.txt CONFIG_SUFFIX=q$a"), "one jar drops FlowerBot and carries the pair (BENCH-500)");
        assertTrue(queue.contains("grep -q 'BENCH-500' build-ablation.sh") && queue.contains("grep -q '\"deo.FlowerBot 1.0\",' ../hadur-robot/src/main/java/hadur117/ShieldListData.java") && queue.contains("! grep -qE 'mov.ref[^ ]* deo.FlowerBot( [^\"]*)?\"'"), "prep checks master can build the arm and has not banked it");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("pc-flower-pair-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-flower-pair.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-flower-pair-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-flower-pair-per-robot-pd-vc.tsv") && pr.contains("pc-flower-pair-per-robot-pd-vaa.tsv"), "results PR lists arm pd");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.26qpd.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("  stop: skips 60 over 24\n") && queue.contains("  stop: skips 60 over 24 arms pd"), "skip limits");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-flower-pair.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        assertEquals(List.of("mov.ref=1,mov.ref-aim=1 deo.FlowerBot 1.0"), Files.readAllLines(Path.of("plans/flowerpair-pd-lines.txt")));
        assertEquals(List.of("deo.FlowerBot 1.0"), Files.readAllLines(Path.of("plans/flowerpair-drop.txt")));
    }
}
