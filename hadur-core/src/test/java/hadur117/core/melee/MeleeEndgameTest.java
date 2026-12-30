package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class MeleeEndgameTest {

    @Test
    @Tag("MEND-3")
    @DisplayName("MEND-3: ships on (BENCH-115); being a survivor's closest robot weighs 4 off a team with two opponents left")
    void far() {
        assertTrue(MeleeEndgame.THREE_FAR);
        assertEquals(2.0, MeleeEndgame.closestFactor(2.0, 2, false, false), 1e-9, "off: MMOVE-2 as before");
        assertEquals(4.0, MeleeEndgame.closestFactor(2.0, 2, false, true), 1e-9);
        assertEquals(2.0, MeleeEndgame.closestFactor(2.0, 2, true, true), 1e-9, "a team is untouched");
        assertEquals(2.0, MeleeEndgame.closestFactor(2.0, 3, false, true), 1e-9);
    }

    @Test
    @Tag("MEND-17")
    @DisplayName("MEND-17: off by default; with a reach set, only a melee's final duel takes it")
    void duelWall() {
        assertEquals(0.0, hadur117.core.duel.DuelController.MEND_WALL_STICK, 0.0, "off as shipped");
        assertEquals(160.0, hadur117.core.duel.DuelController.meleeEndWallStick(0.0, true, 9, 1, 160.0), 0.0);
        assertEquals(220.0, hadur117.core.duel.DuelController.meleeEndWallStick(220.0, true, 9, 1, 160.0), 0.0);
        assertEquals(160.0, hadur117.core.duel.DuelController.meleeEndWallStick(220.0, true, 9, 2, 160.0), 0.0, "two left");
        assertEquals(160.0, hadur117.core.duel.DuelController.meleeEndWallStick(220.0, false, 9, 1, 160.0), 0.0, "a team");
        assertEquals(160.0, hadur117.core.duel.DuelController.meleeEndWallStick(220.0, true, 1, 1, 160.0), 0.0, "a 1v1");
    }

    @Test
    @Tag("MEND-18")
    @DisplayName("MEND-18: the final duel's gun settings are off as shipped")
    void duelGun() {
        assertEquals(0, hadur117.core.duel.DuelController.MEND_GUN_K, "off as shipped");
        assertEquals(0, hadur117.core.duel.DuelController.MEND_GUN_DATA_MIN, "off as shipped");
    }

    @Test
    @Tag("MEND-18")
    @DisplayName("MEND-18: only a melee's final duel takes the switches, once")
    void duelGunGate() {
        assertTrue(hadur117.core.duel.DuelController.meleeEndGunApplies(200, 0, false, true, 9, 1));
        assertTrue(hadur117.core.duel.DuelController.meleeEndGunApplies(0, 20, false, true, 9, 1));
        assertFalse(hadur117.core.duel.DuelController.meleeEndGunApplies(0, 0, false, true, 9, 1), "off");
        assertFalse(hadur117.core.duel.DuelController.meleeEndGunApplies(200, 0, true, true, 9, 1), "once");
        assertFalse(hadur117.core.duel.DuelController.meleeEndGunApplies(200, 0, false, true, 9, 2), "two left");
        assertFalse(hadur117.core.duel.DuelController.meleeEndGunApplies(200, 0, false, false, 9, 1), "a team");
        assertFalse(hadur117.core.duel.DuelController.meleeEndGunApplies(200, 0, false, true, 1, 1), "a 1v1");
        assertEquals(200, hadur117.core.duel.DuelController.meleeEndGunK(200, 100));
        assertEquals(100, hadur117.core.duel.DuelController.meleeEndGunK(0, 100));
    }
}
