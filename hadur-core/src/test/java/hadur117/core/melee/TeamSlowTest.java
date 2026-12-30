package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-83: the slow candidate drives. */
class TeamSlowTest {

    @Test
    @Tag("TMODE-83")
    @DisplayName("TMODE-83: a capped drive is simulated slower, brakes at the engine's rate, and the uncapped drive is as before")
    void cappedDrive() {
        double[][] free = Momentum.drive(600, 600, 0, 8, 600, 1100, 12, false, 1200, 1200);
        double[][] same = Momentum.drive(600, 600, 0, 8, 600, 1100, 12, false, Momentum.MAX_VELOCITY, 1200, 1200);
        double[][] slow = Momentum.drive(600, 600, 0, 8, 600, 1100, 12, false, 2.0, 1200, 1200);
        for (int t = 0; t < 12; t++) assertEquals(free[t][1], same[t][1], 1e-9);
        assertTrue(slow[11][1] < free[11][1] - 40, "the capped drive covers less ground");
        // From 8 px a tick the brake sheds 2 a tick, so ticks 1 to 3 run at 6, 4 and 2.
        assertEquals(6, slow[0][1] - 600, 1e-9);
        assertEquals(4, slow[1][1] - slow[0][1], 1e-9);
        assertEquals(2, slow[2][1] - slow[1][1], 1e-9);
        assertEquals(2, slow[11][1] - slow[10][1], 1e-9);
    }

    @Test
    @Tag("TMODE-83")
    @DisplayName("TMODE-83: the shipped build does not carry the slow candidates")
    void offByDefault() {
        assertFalse(TeamModes.SLOW_ON);
        assertFalse(TeamModes.TABLE.get("cz.libors.Ogi").contains(TeamModes.Mode.SLOW));
    }
}
