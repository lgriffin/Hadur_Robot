package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-573: the member-agreement read of a team run's bullets.log. */
class TeamStylesToolTest {

    @Test
    @Tag("BENCH-573")
    @DisplayName("team_styles.py bins each enemy shot by how many of our members share a side of the shooter's line, with a unit test")
    void toolBinsShotsByAgreement() throws IOException {
        String tool = Files.readString(Path.of("tools/team_styles.py"));
        assertTrue(tool.contains("def agreement(") && tool.contains("unanimous") && tool.contains("majority-1") && tool.contains("split"));
        assertTrue(Files.readString(Path.of("tools/test_team_styles.py")).contains("test_agreement_bins"));
    }
}
