package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-517: the pc-melee-skips card (plans/pc-melee-skips.queue): a read of pc-melee-crowd's skipped turns. */
class PcMeleeSkipsPlanTest {

    @Test
    @Tag("BENCH-517")
    @DisplayName("pc-melee-skips: reads pc-melee-crowd's three run folders with melee_skip_read.py and opens a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-skips.queue"));
        assertTrue(queue.contains("run pc-melee-crowd first") && queue.contains("for a in aa bb mc"), "needs pc-melee-crowd's folders");
        assertTrue(queue.contains("python3 tools/melee_skip_read.py --out ${OUT}/melee-skips-read.md aa=\"$W\"-aa bb=\"$W\"-bb mc=\"$W\"-mc"));
        assertTrue(queue.contains("test -s ${OUT}/melee-skips-read.md"), "a read or no PR");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-skips-results") && queue.contains("Why it should win"));
        assertTrue(Files.exists(Path.of("tools/melee_skip_read.py")));
    }
}
