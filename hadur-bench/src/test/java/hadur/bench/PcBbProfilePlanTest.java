package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-340: the pc-bb-profile read of the leader-trace truth logs (plans/pc-bb-profile.queue). */
class PcBbProfilePlanTest {

    @Test
    @Tag("BENCH-340")
    @DisplayName("pc-bb-profile: a read of the leader-trace logs, no battle, a results PR")
    void bbProfileCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-bb-profile.queue"));
        assertTrue(queue.contains("python3 tools/bb_profile.py ${W}-scan ${OUT}/pc-bb-profile-per-robot.tsv c bb dg"));
        assertTrue(queue.contains("set W = work/pc-leader-trace\n"), "it reads the leader-trace work directory");
        assertTrue(!queue.contains("./bench-top20.sh"), "no battle runs");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-bb-profile.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-bb-profile-results") && queue.contains("  after: read"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("Umbra"), "the removed rival is not named");
    }
}
