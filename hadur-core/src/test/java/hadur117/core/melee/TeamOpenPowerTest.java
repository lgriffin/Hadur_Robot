package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-80: the opening power floor. */
class TeamOpenPowerTest {

    private static final Set<TeamModes.Mode> ON = TeamModes.of(TeamModes.Mode.HUNT, TeamModes.Mode.OPENPOW);

    @Test
    @Tag("TMODE-80")
    @DisplayName("TMODE-80: the floor stands in the opening and not after it; the gun applies it before aiming")
    void floorInTheOpening() {
        assertEquals(TeamModes.OPEN_POWER, TeamModes.openingFloor(ON, 100), 1e-9);
        assertEquals(0, TeamModes.openingFloor(ON, TeamModes.OPEN_POWER_TICKS), 1e-9);
    }

    @Test
    @Tag("TMODE-80")
    @DisplayName("TMODE-80: without the mode the power is untouched, and the shipped build does not carry it")
    void offByDefault() {
        assertEquals(0, TeamModes.openingFloor(TeamModes.of(TeamModes.Mode.HUNT), 100), 1e-9);
        assertFalse(TeamModes.OPEN_POWER_ON);
        assertFalse(TeamModes.OPEN_POWER_ALEPH_ON);
        for (String k : new String[] {"mn.Combat", "abc.Shadow", "rz.Aleph"}) {
            assertFalse(TeamModes.TABLE.get(k).contains(TeamModes.Mode.OPENPOW), k);
        }
    }
}
