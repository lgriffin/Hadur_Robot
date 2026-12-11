package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-398: the stack-timing read card (plans/pc-stack-timing.queue): a read-only pass over the rows pc-dodge-shuffle wrote. */
class PcStackTimingPlanTest {

    @Test
    @Tag("BENCH-398")
    @DisplayName("pc-stack-timing: no battles, a rows and truth-log check, the stack timing read with the classes file, a results PR")
    void stackTimingCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-stack-timing.queue"));
        assertFalse(queue.contains("bench-top20.sh") || queue.contains("exec:java"), "no battle is fought");
        assertTrue(queue.contains("set ROWS = work/pc-dodge-shuffle-rows.tsv") && queue.contains("set W = work/pc-leader-trace-scan"));
        assertTrue(queue.contains("test -s ${ROWS}") && queue.contains("pc-dodge-shuffle.txt") && queue.contains("truth.log.gz"), "the check step needs rows, the finished shuffle report and the truth logs");
        assertTrue(queue.contains("tools/stack_timing.py ${ROWS} ${W}/battles --groups danger-classes-11dec.tsv"));
        assertTrue(queue.contains("  after: check") && queue.contains("  after: stack"), "check, stack, pr in a chain");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-stack-timing.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-stack-timing-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(Files.exists(Path.of("danger-classes-11dec.tsv")) && Files.exists(Path.of("tools/stack_timing.py")));
    }
}
