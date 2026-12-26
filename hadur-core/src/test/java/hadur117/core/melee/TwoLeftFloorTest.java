package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/** MGUN-50: the two-opponent power floor. */
class TwoLeftFloorTest {
    private static double floor(double p, double own, double target, int others) {
        return MeleeEnergyPolicy.twoLeftFloor(p, own, target, others, true, 1.5, 20.0);
    }

    @Test
    void off_by_default() {
        assertFalse(MeleeEnergyPolicy.TWO_LEFT_FLOOR);
        assertEquals(0.5, MeleeEnergyPolicy.twoLeftFloor(0.5, 60, 60, 2), 1e-9);
    }

    @Test
    void raises_a_light_shot_with_exactly_two_opponents() {
        assertEquals(1.5, floor(0.5, 60, 60, 2), 1e-9);
    }

    @Test
    void leaves_other_counts_a_hold_and_a_finisher_alone() {
        assertEquals(0.5, floor(0.5, 60, 60, 3), 1e-9);
        assertEquals(0.5, floor(0.5, 60, 60, 1), 1e-9);
        assertEquals(0.0, floor(0.0, 60, 60, 2), 1e-9);
        assertEquals(0.5, floor(0.5, 60, 5, 2), 1e-9);
    }

    @Test
    void never_lowers_a_power_and_is_capped_by_a_sixth_of_own_energy() {
        assertEquals(2.5, floor(2.5, 60, 60, 2), 1e-9);
        assertEquals(1.5, floor(0.2, 90, 60, 2), 1e-9);
        assertEquals(20.0 / 6.0 > 1.5 ? 1.5 : 20.0 / 6.0, floor(0.2, 20, 60, 2), 1e-9);
        assertEquals(0.2, floor(0.2, 12, 60, 2), 1e-9);
    }
}
