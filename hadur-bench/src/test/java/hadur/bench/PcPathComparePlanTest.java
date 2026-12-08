package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-341: the path comparison (plans/pc-path-compare.queue): a read of truth logs the PC already holds, no battles. */
class PcPathComparePlanTest {

    @Test
    @Tag("BENCH-341")
    @DisplayName("pc-path-compare: three reads of existing truth logs, no battle step, a results PR")
    void pathCompareCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-path-compare.queue"));
        assertTrue(queue.contains("tools/path_compare.py work/pc-leader-trace-scan c ")
            && queue.contains("tools/path_compare.py work/pc-sixref-top c ")
            && queue.contains("tools/path_compare.py work/pc-plan-price-scan ctr "), "the three reads");
        assertTrue(!queue.contains("bench-top20.sh"), "no battle runs");
        assertTrue(queue.contains("  after: leaders") && queue.contains("  after: sixref") && queue.contains("  after: plan"), "the steps run in order");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-path-compare-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Umbra"), "the removed rival is not named");
    }
}
