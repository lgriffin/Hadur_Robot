package hadur117.core.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MEND-8, MEND-9: hold fire in a melee's final duel, the arms of the pc-melee-silence probe. */
class FinalDuelHoldTest {

    @Test
    @Tag("MEND-8")
    @Tag("MEND-9")
    @DisplayName("both switches are off on master, so the final duel fires as before")
    void offOnMaster() {
        assertFalse(PowerPolicy.FINAL_DUEL_HOLD);
        assertFalse(PowerPolicy.FINAL_DUEL_HOLD_FAR);
        assertFalse(PowerPolicy.holdsFinalDuelShot(PowerPolicy.FINAL_DUEL_HOLD, true, 1.95, 60));
        assertEquals(0.5, PowerPolicy.finalDuelHoldPower(PowerPolicy.FINAL_DUEL_HOLD, true, 0.5, 2.0), 1e-9);
    }

    @Test
    @Tag("MEND-8")
    @DisplayName("with the hold on, a shot that does not kill is held in a melee's final duel")
    void holds() {
        assertTrue(PowerPolicy.holdsFinalDuelShot(true, true, 1.95, 60));
        assertTrue(PowerPolicy.holdsFinalDuelShot(true, true, 3.0, 16.1));
        assertTrue(PowerPolicy.holdsFinalDuelShot(true, true, 0.1, 0.5));
    }

    @Test
    @Tag("MEND-8")
    @DisplayName("a shot that kills goes, and a disabled survivor is shot at any power")
    void finisherGoes() {
        assertFalse(PowerPolicy.holdsFinalDuelShot(true, true, 3.0, 16.0));
        assertFalse(PowerPolicy.holdsFinalDuelShot(true, true, 1.0, 4.0));
        assertFalse(PowerPolicy.holdsFinalDuelShot(true, true, 0.1, 0.0));
    }

    @Test
    @Tag("MEND-8")
    @DisplayName("outside a melee's final duel nothing is held: a 1v1 battle, the crowd and a team fire as before")
    void finalDuelOnly() {
        assertFalse(PowerPolicy.holdsFinalDuelShot(true, false, 1.95, 60));
        assertEquals(0.5, PowerPolicy.finalDuelHoldPower(true, false, 0.5, 2.0), 1e-9);
    }

    @Test
    @Tag("MEND-8")
    @DisplayName("the held duel aims its finisher at the least power that kills, also where the race chose less")
    void finisherPower() {
        double kill = PowerPolicy.leastPowerThatKills(10.0);
        assertEquals(2.0, kill, 1e-9);
        assertEquals(kill, PowerPolicy.finalDuelHoldPower(true, true, 0.5, kill), 1e-9);
        assertFalse(PowerPolicy.holdsFinalDuelShot(true, true, kill, 10.0));
        // No single shot kills at 40 energy: the power is left as chosen, and the shot is held.
        double none = PowerPolicy.leastPowerThatKills(40.0);
        assertTrue(Double.isNaN(none));
        assertEquals(0.5, PowerPolicy.finalDuelHoldPower(true, true, 0.5, none), 1e-9);
        assertTrue(PowerPolicy.holdsFinalDuelShot(true, true, 0.5, 40.0));
    }

    @Test
    @Tag("MEND-8")
    @DisplayName("a melee's final duel is the melee charter, a battle of more than one opponent, and one left")
    void whichDuel() {
        assertTrue(PowerPolicy.finalDuel(true, 9, 1));
        assertFalse(PowerPolicy.finalDuel(false, 9, 1));
        assertFalse(PowerPolicy.finalDuel(true, 1, 1));
        assertFalse(PowerPolicy.finalDuel(true, 9, 2));
        assertFalse(PowerPolicy.finalDuel(true, 9, 0));
    }

    @Test
    @Tag("MEND-9")
    @DisplayName("the far hold pins the duel at 750 px, outside the 393 px the 1v1 probe let DrussGT close to")
    void range() {
        assertEquals(750.0, PowerPolicy.FINAL_DUEL_HOLD_RANGE, 1e-9);
        assertEquals(750.0, PowerPolicy.finalDuelHoldDistance(true, 500.0), 1e-9);
        assertEquals(500.0, PowerPolicy.finalDuelHoldDistance(false, 500.0), 1e-9);
    }

    @Test
    @Tag("MEND-9")
    @DisplayName("the far hold stands while the duel is held and lets go while END-1 finishes")
    void heldFar() {
        assertTrue(PowerPolicy.finalDuelHeldFar(true, Endgame.State.NONE));
        assertFalse(PowerPolicy.finalDuelHeldFar(true, Endgame.State.FINISH));
        assertFalse(PowerPolicy.finalDuelHeldFar(false, Endgame.State.NONE));
        assertFalse(PowerPolicy.finalDuelHeldFar(false, Endgame.State.FINISH));
    }
}
