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

/** BENCH-480: the gun copy's own-run input on ScalarR (plans/pc-copy-own.queue): c, its A/A copy and one copy-line arm on one robot. */
class PcCopyOwnPlanTest {

    @Test
    @Tag("BENCH-480")
    @DisplayName("pc-copy-own: three arms, one robot x 24 seeds from 2520000, live-match first, reads v c and v A/A, a results PR")
    void copyOwnCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-copy-own.queue"));
        String arms = Files.readString(Path.of("plans/pc-copy-own.arms"));
        for (String a : List.of("c", "aa", "ow")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-copy-scalarr.txt --seeds 24 --seed-base 2520000 --arms plans/pc-copy-own.arms"));
        assertTrue(queue.contains("COPY_LIST=plans/copyown-lines.txt COPY_SUFFIX=cow bash ./build-ablation.sh copylist"));
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}cow.jar") && arms.contains("bisect/hadur117.Hadur_3.27.1cow.jar"), "prep checks the jar the arms file names");
        assertTrue(queue.contains("grep -q ownRun"), "prep refuses a master without COPY-5");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertTrue(queue.contains("n[\"c\"]>=23 && n[\"aa\"]>=23 && n[\"ow\"]>=23"), "the read needs 23 good battles an arm");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-copy-own.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("open_results_pr.sh claude/pc-copy-own-results") && pr.contains("pc-copy-own-per-robot-ow-vc.tsv") && pr.contains("pc-copy-own-per-robot-ow-vaa.tsv"));
        assertTrue(queue.contains("  stop: skips 60 over 24") && queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-copy-scalarr.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        assertEquals(1, Files.readAllLines(Path.of("plans/copyown-lines.txt")).stream().filter(l -> l.startsWith("pass;k=100;near=11;lag=1;alt=2;own=1 aaa.r.ScalarR ")).count(), "one own-run line");
    }
}
