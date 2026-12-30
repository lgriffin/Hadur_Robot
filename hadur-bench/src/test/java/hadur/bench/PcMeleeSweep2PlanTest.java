package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-639: the pc-melee-sweep2 card (plans/pc-melee-sweep2.queue): MRADAR-4 against master and its A/A copy. */
class PcMeleeSweep2PlanTest {

    @Test
    @Tag("BENCH-639")
    @DisplayName("pc-melee-sweep2: aa, bb and msweep on the 46 census fields x 8 fresh seeds, read against the A/A mean, skips, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-sweep2.queue"));
        String args = Files.readString(Path.of("plans/melee-sweep2.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh aa") && queue.contains("bash ./build-ablation.sh bb")
            && queue.contains("bash ./build-ablation.sh msweep") && queue.contains("plans/melee-sweep2.args"));
        assertTrue(args.contains("melee-census-317.txt") && args.contains("--seed-base\n3430") && args.contains("--seeds\n8"));
        assertTrue(queue.contains("--base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm rsw=\"$W\"-rsw --census melee-census-317.txt --seeds 8"));
        assertTrue(queue.contains("melee_skip_read.py --same-battles") && queue.contains("rsw=\"$W\"-rsw"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-sweep2-results") && queue.contains("Why again"));
    }
}
