package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-511: the pc-melee-crowd card (plans/pc-melee-crowd.queue): MGUN-31 on the melee census. */
class PcMeleeCrowdPlanTest {

    @Test
    @Tag("BENCH-511")
    @DisplayName("pc-melee-crowd: master, its A/A copy and mcrowd on the 46 census fields for 8 fresh seeds, a read against the A/A mean and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-crowd.queue"));
        String args = Files.readString(Path.of("plans/melee-crowd.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh mcrowd") && queue.contains("for a in aa bb mc;"));
        assertTrue(queue.contains("--base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm mc=\"$W\"-mc --census melee-census-317.txt --seeds 8"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-crowd-results") && queue.contains("Why it should win"));
        assertTrue(args.contains("melee-census-317.txt\n--seeds\n8\n--seed-base\n3340\n"), "46 fields x 8 seeds from 3341");
        assertTrue(args.contains("--robot-jar\nbisect/hadur117.Hadur_@V@@A@.jar") && args.contains("work/melee-crowd-@V@-@A@"));
        assertTrue(Files.exists(Path.of("melee-census-317.txt")));
    }
}
