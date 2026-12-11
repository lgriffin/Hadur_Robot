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

/** BENCH-402: the lock-break lead finder (plans/pc-lockbreak.queue): c, its A/A copy and mov.lock-at=1 on the 60-robot panel. */
class PcLockBreakPlanTest {

    @Test
    @Tag("BENCH-402")
    @DisplayName("pc-lockbreak: three arms, 60-robot panel x 12 seeds from 900000, live-match first, per-robot read v c and v A/A, a results PR")
    void lockBreakCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lockbreak.queue"));
        String arms = Files.readString(Path.of("plans/pc-lockbreak.arms"));
        assertTrue(arms.contains("\nc | ") && arms.contains("\naa | ") && arms.contains("\nlk | "), "c, aa and lk");
        assertTrue(queue.contains("--set panel-danger-s3.txt --seeds 12 --seed-base 900000 --arms plans/pc-lockbreak.arms"));
        assertTrue(queue.contains("CONFIG_SUFFIX=lk") && queue.contains("plans/lockbreak-lines.txt"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("--arms lk") && queue.contains("arms-vc.tsv") && queue.contains("arms-vaa.tsv"));
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, livematch, scan, read, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lockbreak.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lockbreak-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        String lines = Files.readString(Path.of("plans/lockbreak-lines.txt"));
        assertEquals(60, lines.lines().filter(l -> l.startsWith("mov.lock-at=1 ")).count(), "one lock-at line per panel robot");
    }
}
