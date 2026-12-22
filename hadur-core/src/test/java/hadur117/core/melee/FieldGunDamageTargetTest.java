package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MGUN-32: the damage-and-range target weight of the melee gun. */
class FieldGunDamageTargetTest {

    @Test
    @Tag("MGUN-32")
    @DisplayName("the weight is the bullet's damage times the square root of 100/distance")
    void weightIsDamageTimesRootRange() {
        assertEquals(16.0 * Math.sqrt(0.5), FieldGun.damageWeight(3.0, 200), 1e-9);
        assertEquals(4.0 * Math.sqrt(0.25), FieldGun.damageWeight(1.0, 400), 1e-9);
        assertEquals(2.0 * Math.sqrt(2.0), FieldGun.damageWeight(0.5, 25), 1e-9, "distance floored at 50");
    }

    @Test
    @Tag("MGUN-32")
    @DisplayName("a close power-3 target outweighs a far light one, but less than 1/distance would have it")
    void closeHeavyTargetLeadsGently() {
        double close = FieldGun.damageWeight(3.0, 150);
        double far = FieldGun.damageWeight(1.92, 600);
        assertTrue(close > far);
        assertTrue(close / far < (600.0 / 150.0) * (16.0 / (4 * 1.92 + 2 * 0.92)));
    }

    @Test
    @Tag("MGUN-32")
    @DisplayName("off on master")
    void offOnMaster() {
        assertFalse(FieldGun.DAMAGE_TARGETS);
    }
}
