package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-514: the pc-melee-target card (plans/pc-melee-target.queue): MGUN-32 over MGUN-31 on the melee census. */
class PcMeleeTargetPlanTest {

    @Test
    @Tag("BENCH-514")
    @DisplayName("pc-melee-target: mcrowd,mtdmg on pc-melee-crowd's fields and seeds, read against mc and against the A/A mean, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-target.queue"));
        assertTrue(queue.contains("bash ./build-ablation.sh mcrowd,mtdmg") && queue.contains("run pc-melee-crowd first"));
        assertTrue(queue.contains("plans/melee-crowd.args > work/melee-target-mcdw.args"), "same fields, seeds and width as pc-melee-crowd");
        assertTrue(queue.contains("screen \"$W\"-mc --arm mcdw=\"$W\"-mcdw --census melee-census-317.txt --seeds 8 --gain 0.3"));
        assertTrue(queue.contains("--base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm mcdw=\"$W\"-mcdw"));
        assertTrue(queue.contains("test -s ${OUT}/melee-target-read.md && test -s ${OUT}/melee-target-master.md"), "both reads or no PR");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-target-results") && queue.contains("Why it should win"));
    }
}
