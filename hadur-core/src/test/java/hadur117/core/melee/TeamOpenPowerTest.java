package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-79: the opening power floor. */
class TeamOpenPowerTest {

    private static final Set<TeamModes.Mode> ON = TeamModes.of(TeamModes.Mode.HUNT, TeamModes.Mode.OPENPOW);

    @Test
    @Tag("TMODE-79")
    @DisplayName("TMODE-79: in the opening the power is raised to the floor, never above the kill power, and left alone after it")
    void floorInTheOpening() {
        assertEquals(TeamModes.OPEN_POWER, TeamModes.openingPower(ON, 100, 1.4, 3.0), 1e-9);
        assertEquals(2.8, TeamModes.openingPower(ON, 100, 2.8, 3.0), 1e-9);
        assertEquals(1.1, TeamModes.openingPower(ON, 100, 1.4, 1.1), 1e-9);
        assertEquals(1.4, TeamModes.openingPower(ON, TeamModes.OPEN_POWER_TICKS, 1.4, 3.0), 1e-9);
    }

    @Test
    @Tag("TMODE-79")
    @DisplayName("TMODE-79: without the mode the power is untouched, and the shipped build does not carry it")
    void offByDefault() {
        assertEquals(1.4, TeamModes.openingPower(TeamModes.of(TeamModes.Mode.HUNT), 100, 1.4, 3.0), 1e-9);
        assertFalse(TeamModes.OPEN_POWER_ON);
        for (String k : new String[] {"mn.Combat", "abc.Shadow", "rz.Aleph"}) {
            assertFalse(TeamModes.TABLE.get(k).contains(TeamModes.Mode.OPENPOW), k);
        }
    }
}
