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

/** BENCH-557: the DrussGT cap-0.1 line against DrussGT 4.0.0, master v its A/A copy v master less the line (plans/pc-dg4-cap.queue): c, its A/A copy and two line arms on one robot. */
class PcDg4CapPlanTest {

    @Test
    @Tag("BENCH-557")
    @DisplayName("pc-dg4-cap: three arms (c, aa, nc), one robot x 24 seeds from 2970000, live-match first, per-robot reads v c and v A/A, a results PR")
    void dgCapCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dg4-cap.queue"));
        String arms = Files.readString(Path.of("plans/pc-dg4-cap.arms"));
        List<String> lineArms = List.of("nc");
        for (String a : List.of("c", "aa", "nc")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-dg4.txt --seeds 24 --seed-base 2970000 --arms plans/pc-dg4-cap.arms"));
        assertTrue(queue.contains("LINE_DROP=plans/dg4-drop.txt bash ./build-ablation.sh tdrop") && queue.contains("test -f bisect/hadur117.Hadur_${V}td.jar"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("pc-dg4-cap-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dg4-cap.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-dg4-cap-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-dg4-cap-per-robot-" + a + "-vc.tsv") && pr.contains("pc-dg4-cap-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1td.jar"), "arms file names the jar prep builds for nc");
        assertTrue(queue.contains("  stop: skips 60 over 16 arms nc") && queue.contains("  stop: skips 250 over 16 arms c aa"), "skip limits by arm");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-dg4.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        String drop = Files.readString(Path.of("plans/dg4-drop.txt"));
        assertTrue(drop.contains("configs\tpow.cap=0.1 jk.mega.DrussGT 3.1.20"), "the one line the nc arm removes");
        assertTrue(Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java")).contains("\"pow.cap=0.1 jk.mega.DrussGT 3.1.20\""), "master still carries that line");
    }
}
