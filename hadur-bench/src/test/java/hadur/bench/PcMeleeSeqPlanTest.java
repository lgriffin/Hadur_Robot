package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-529: the pc-melee-seq card (plans/pc-melee-seq.queue): MGUN-35 and MGUN-34 over pc-melee-on's battles. */
class PcMeleeSeqPlanTest {

    @Test
    @Tag("BENCH-529")
    @DisplayName("pc-melee-seq: mcrowd,mtdmg,mwall,mseq on pc-melee-on's fields and seeds, read against mcdw and the A/A mean, skips, and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-seq.queue"));
        assertTrue(queue.contains("bash ./build-ablation.sh mcrowd,mtdmg,mwall,mseq") && queue.contains("plans/melee-on.args"));
        assertTrue(queue.contains("run pc-melee-on first") && queue.contains("for a in aa bb mcdw;"));
        assertTrue(queue.contains("screen \"$W\"-mcdw --arm mcdwwqsq=\"$W\"-mcdwwqsq --census melee-census-317.txt --seeds 8"));
        assertTrue(queue.contains("--base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm mcdwwqsq=\"$W\"-mcdwwqsq"));
        assertTrue(queue.contains("melee_skip_read.py --same-battles") && queue.contains("mcdwwqsq=\"$W\"-mcdwwqsq"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-seq-results") && queue.contains("Why it should win"));
    }
}
