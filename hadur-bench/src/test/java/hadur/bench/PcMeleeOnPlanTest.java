package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-522: the pc-melee-on card (plans/pc-melee-on.queue): MGUN-31 and MGUN-32 together with the neighbour cache. */
class PcMeleeOnPlanTest {

    @Test
    @Tag("BENCH-522")
    @DisplayName("pc-melee-on: master, its A/A copy and mcrowd,mtdmg on the 46 census fields for 8 fresh seeds, a score and skip read and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-on.queue"));
        String args = Files.readString(Path.of("plans/melee-on.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh mcrowd,mtdmg") && queue.contains("for a in aa bb mcdw;"));
        assertTrue(queue.contains("--base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm mcdw=\"$W\"-mcdw --census melee-census-317.txt --seeds 8"));
        assertTrue(queue.contains("melee_skip_read.py --same-battles") && queue.contains("aa=\"$W\"-aa bb=\"$W\"-bb mcdw=\"$W\"-mcdw"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-on-results") && queue.contains("Why it should win"));
        assertTrue(args.contains("melee-census-317.txt\n--seeds\n8\n--seed-base\n3400\n"), "46 fields x 8 seeds from 3401");
        assertTrue(args.contains("--robot-jar\nbisect/hadur117.Hadur_@V@@A@.jar") && args.contains("work/melee-on-@V@-@A@"));
        assertTrue(Files.exists(Path.of("melee-census-317.txt")));
    }
}
