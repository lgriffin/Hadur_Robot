package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-572: the pc-melee-duelgun card (plans/pc-melee-duelgun.queue): MEND-18 final-duel gun switches, fresh on master. */
class PcMeleeDuelgunPlanTest {

    @Test
    @Tag("BENCH-572")
    @DisplayName("pc-melee-duelgun: master, its A/A copy, mendk and mendd on 46 fields x 8 fresh seeds, read against master, skips for all four, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-duelgun.queue"));
        String args = Files.readString(Path.of("plans/melee-duelgun.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh mendk && bash ./build-ablation.sh mendd"));
        assertTrue(queue.contains("for a in aa bb wk wm;") && queue.contains("plans/melee-duelgun.args"));
        assertTrue(queue.contains("--arm wk=\"$W\"-wk --arm wm=\"$W\"-wm --census melee-census-317.txt --seeds 8 --gain 0.1"));
        assertTrue(queue.contains("melee_skip_read.py --same-battles") && queue.contains("wm=\"$W\"-wm && test -s"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-duelgun-results") && queue.contains("Why it should win"));
        assertTrue(args.contains("--seed-base\n3440\n") && args.contains("--seeds\n8\n") && args.contains("work/melee-duelgun-@V@-@A@"));
    }
}
