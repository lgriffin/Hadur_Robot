package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-82: the pause pulse. */
class TeamPauseTest {

    private static final Set<TeamModes.Mode> ON = TeamModes.of(TeamModes.Mode.HUNT, TeamModes.Mode.PAUSE);

    @Test
    @Tag("TMODE-82")
    @DisplayName("TMODE-82: the cap holds for the first ticks of each period and not after")
    void capInThePulse() {
        assertEquals(TeamModes.PAUSE_CAP, TeamModes.speedCap(ON, 0), 1e-9);
        assertEquals(TeamModes.PAUSE_CAP, TeamModes.speedCap(ON, TeamModes.PAUSE_TICKS - 1), 1e-9);
        assertEquals(0, TeamModes.speedCap(ON, TeamModes.PAUSE_TICKS), 1e-9);
        assertEquals(TeamModes.PAUSE_CAP, TeamModes.speedCap(ON, TeamModes.PAUSE_PERIOD), 1e-9);
    }

    @Test
    @Tag("TMODE-82")
    @DisplayName("TMODE-82: without the mode the drive is untouched, and the shipped build does not carry it")
    void offByDefault() {
        assertEquals(0, TeamModes.speedCap(TeamModes.of(TeamModes.Mode.HUNT), 0), 1e-9);
        assertFalse(TeamModes.PAUSE_ON);
        assertFalse(TeamModes.TABLE.get("cz.libors.Ogi").contains(TeamModes.Mode.PAUSE));
    }
}
