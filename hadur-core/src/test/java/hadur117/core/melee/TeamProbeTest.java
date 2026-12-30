package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-75: the profile log is off in the shipped build and a fresh dodge has nothing to drain. */
class TeamProbeTest {

    @Test
    @Tag("TMODE-75")
    @DisplayName("TMODE-75: the shipped build writes no profile records, so the team plays bit for bit as before")
    void probeIsOffAndEmpty() {
        assertFalse(TeamModes.LOG_PROFILES, "tmprof turns the knob on in a bench build only");
        assertTrue(new TeamDodge(new BattleField(1200, 1200)).drainProbe().isEmpty());
    }
}
