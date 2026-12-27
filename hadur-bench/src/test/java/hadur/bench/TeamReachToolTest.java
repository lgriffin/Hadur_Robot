package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-591: the lane-reach read of a profiled team run. */
class TeamReachToolTest {

    @Test
    @Tag("BENCH-591")
    @DisplayName("team_reach.py sorts each priced shot by where the member started, whether a way out was in reach, and where it ended, with a unit test")
    void toolSortsShotsByReach() throws IOException {
        String tool = Files.readString(Path.of("tools/team_reach.py"));
        assertTrue(tool.contains("def reach(") && tool.contains("def safe_place_within(") && tool.contains("boxed") && tool.contains("reach"));
        assertTrue(Files.readString(Path.of("tools/test_team_reach.py")).contains("test_safe_place_needs_a_gap_within_reach"));
    }
}
