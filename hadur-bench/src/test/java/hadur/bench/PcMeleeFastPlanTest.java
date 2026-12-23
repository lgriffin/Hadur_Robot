package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-538: the pc-melee-fast card (plans/pc-melee-fast.queue): MGUN-40 over pc-melee-seq's arm, on its battles. */
class PcMeleeFastPlanTest {

    @Test
    @Tag("BENCH-538")
    @DisplayName("pc-melee-fast: mcrowd,mtdmg,mwall,mseq,mflat on pc-melee-on's fields and seeds, read against mcdw and mcdwwqsq, skips for all five, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-fast.queue"));
        assertTrue(queue.contains("bash ./build-ablation.sh mcrowd,mtdmg,mwall,mseq,mflat") && queue.contains("plans/melee-on.args"));
        assertTrue(queue.contains("run pc-melee-on and pc-melee-seq first") && queue.contains("for a in aa bb mcdw mcdwwqsq;"));
        assertTrue(queue.contains("screen \"$W\"-mcdw --arm mcdwwqsqfx=\"$W\"-mcdwwqsqfx --census melee-census-317.txt --seeds 8"));
        assertTrue(queue.contains("screen \"$W\"-mcdwwqsq --arm mcdwwqsqfx=\"$W\"-mcdwwqsqfx"));
        assertTrue(queue.contains("melee_skip_read.py --same-battles") && queue.contains("mcdwwqsqfx=\"$W\"-mcdwwqsqfx"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-fast-results") && queue.contains("Why it should win"));
    }
}
