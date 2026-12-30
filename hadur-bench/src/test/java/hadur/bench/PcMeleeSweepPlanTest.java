package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-534: the pc-melee-sweep card (plans/pc-melee-sweep.queue): MRADAR-4 against master and its A/A copy. */
class PcMeleeSweepPlanTest {

    @Test
    @Tag("BENCH-534")
    @DisplayName("pc-melee-sweep: aa, bb and msweep on the 46 census fields x 8 fresh seeds, read against the A/A mean, skips, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-sweep.queue"));
        String args = Files.readString(Path.of("plans/melee-sweep.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh aa") && queue.contains("bash ./build-ablation.sh bb")
            && queue.contains("bash ./build-ablation.sh msweep") && queue.contains("plans/melee-sweep.args"));
        assertTrue(args.contains("melee-census-317.txt") && args.contains("--seed-base\n3410") && args.contains("--seeds\n8"));
        assertTrue(queue.contains("--base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm rsw=\"$W\"-rsw --census melee-census-317.txt --seeds 8"));
        assertTrue(queue.contains("melee_skip_read.py --same-battles") && queue.contains("rsw=\"$W\"-rsw"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-sweep-results") && queue.contains("Why it should win"));
    }
}
