package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-538: the pc-melee-fast card (plans/pc-melee-fast.queue): MGUN-35 + MGUN-34 with the MGUN-40 flat search, fresh on master. */
class PcMeleeFastPlanTest {

    @Test
    @Tag("BENCH-538")
    @DisplayName("pc-melee-fast: master, its A/A copy and mwall,mseq,mflat on 46 fields x 8 fresh seeds, read against master, skips for all three, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-fast.queue"));
        String args = Files.readString(Path.of("plans/melee-fast.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh bb && bash ./build-ablation.sh mwall,mseq,mflat"));
        assertTrue(queue.contains("for a in aa bb wqsqfx;") && queue.contains("plans/melee-fast.args"));
        assertTrue(queue.contains("screen \"$W\"-aa --base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm wqsqfx=\"$W\"-wqsqfx --census melee-census-317.txt --seeds 8 --gain 0.3"));
        assertTrue(queue.contains("melee_skip_read.py --same-battles") && queue.contains("wqsqfx=\"$W\"-wqsqfx && test -s"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-fast-results") && queue.contains("Why it should win"));
        assertTrue(args.contains("--seed-base\n3420\n") && args.contains("--seeds\n8\n") && args.contains("work/melee-fast-@V@-@A@"));
    }
}
