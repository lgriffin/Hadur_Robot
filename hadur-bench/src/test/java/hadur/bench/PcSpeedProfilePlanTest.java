package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-356: how the references drive while an enemy bullet is in the air (plans/pc-speed-profile.queue): a read of truth logs the PC already holds, no battles. */
class PcSpeedProfilePlanTest {

    @Test
    @Tag("BENCH-356")
    @DisplayName("pc-speed-profile: two reads of existing truth logs, no battle step, a results PR")
    void speedProfileCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-speed-profile.queue"));
        assertTrue(queue.contains("tools/speed_profile.py work/pc-leader-trace-scan c ")
            && queue.contains("tools/speed_profile.py work/pc-sixref-top c "), "the two reads");
        assertTrue(!queue.contains("bench-top20.sh"), "no battle runs");
        assertTrue(queue.contains("  after: leaders") && queue.contains("  after: sixref"), "the steps run in order");
        assertTrue(queue.contains("if test -d work/pc-leader-trace-scan/battles; then") && queue.contains("; fi"), "a failed read is not swallowed");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-speed-profile-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
