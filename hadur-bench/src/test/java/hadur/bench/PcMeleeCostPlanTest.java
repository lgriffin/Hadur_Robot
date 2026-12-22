package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-520: the pc-melee-cost card (plans/pc-melee-cost.queue): crowd aim's skipped turns after MGUN-33. */
class PcMeleeCostPlanTest {

    @Test
    @Tag("BENCH-520")
    @DisplayName("pc-melee-cost: master and mcrowd on pc-melee-crowd's fields and first 2 seeds, skips read now v before, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-cost.queue"));
        String args = Files.readString(Path.of("plans/melee-cost.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh aa && bash ./build-ablation.sh mcrowd"));
        assertTrue(queue.contains("plans/melee-cost.args > work/melee-cost-$a.args"));
        assertTrue(args.contains("melee-census-317.txt") && args.contains("--seeds\n2\n--seed-base\n3340\n--rounds\n35"),
            "pc-melee-crowd's fields, first 2 seeds, 35 rounds");
        assertTrue(queue.contains("melee_skip_read.py --max-slot 2 --same-battles"), "the before arms read only the same first 2 seeds");
        assertTrue(queue.contains("aa-now=\"$W\"-aa mc-now=\"$W\"-mc aa-before=\"$O\"-aa mc-before=\"$O\"-mc"));
        assertTrue(queue.contains("run pc-melee-crowd first") && queue.contains("test -s ${OUT}/melee-cost-read.md"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-cost-results") && queue.contains("Why it should win"));
    }
}
