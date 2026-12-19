package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-477: the pc-melee-duel card (plans/pc-melee-duel.queue): MEND-7 at 150 v 80 on the melee census. */
class PcMeleeDuelPlanTest {

    @Test
    @Tag("BENCH-477")
    @DisplayName("pc-melee-duel: master, its A/A copy and mswing on the 46 census fields for 8 fresh seeds, a read against the A/A mean and a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-duel.queue"));
        String args = Files.readString(Path.of("plans/melee-duel.args"));
        assertTrue(queue.contains("bash ./build-ablation.sh mswing") && queue.contains("for a in aa bb mz mtg smp tk tj") && queue.contains("build-ablation.sh msmooth") && queue.contains("build-ablation.sh mtarget") && queue.contains("build-ablation.sh mtwolegp") && queue.contains("build-ablation.sh mtwolegd"));
        assertTrue(queue.contains("--base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm mz=\"$W\"-mz --arm mtg=\"$W\"-mtg --arm smp=\"$W\"-smp --arm tk=\"$W\"-tk --arm tj=\"$W\"-tj --census melee-census-317.txt --seeds 8"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-duel-results") && queue.contains("Why it should win"));
        assertTrue(args.contains("melee-census-317.txt\n--seeds\n8\n--seed-base\n3300\n"), "46 fields x 8 seeds from 3301");
        assertTrue(args.contains("--robot-jar\nbisect/hadur117.Hadur_@V@@A@.jar"));
        assertTrue(Files.exists(Path.of("melee-census-317.txt")));
    }
}
