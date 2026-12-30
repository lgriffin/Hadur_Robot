package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PlanSwitchTest {

    private static int roundsToFire(PlanSwitch s, double winRate, long seed, int limit) {
        Random rnd = new Random(seed);
        for (int r = 1; r <= limit; r++) {
            if (s.update(rnd.nextDouble() < winRate)) return r;
        }
        return -1;
    }

    @Test
    @DisplayName("PLAN-1: a plan that keeps losing fires within a few rounds")
    void losingPlanFires() {
        int total = 0;
        int fired = 0;
        for (long seed = 1; seed <= 200; seed++) {
            int r = roundsToFire(new PlanSwitch(2.5, 0.6, 0.3), 0.28, seed, 35);
            if (r > 0) {
                fired++;
                total += r;
            }
        }
        assertTrue(fired >= 200 * 0.90, "fired in " + fired + " of 200 battles");
        assertTrue(total / (double) fired < 14.0, "mean rounds to fire " + total / (double) fired);
    }

    @Test
    @DisplayName("PLAN-1: a plan that wins 69% of its rounds rarely fires")
    void winningPlanStays() {
        int fires = 0;
        for (long seed = 1; seed <= 400; seed++) {
            if (roundsToFire(new PlanSwitch(2.5, 0.6, 0.3), 0.69, seed, 35) > 0) fires++;
        }
        assertTrue(fires < 400 * 0.20, "false switches " + fires + " of 400");
    }

    @Test
    @DisplayName("PLAN-1: fires once, and never flips back")
    void firesOnce() {
        PlanSwitch s = new PlanSwitch(1.5, 0.6, 0.3);
        boolean seen = false;
        for (int i = 0; i < 20; i++) {
            boolean f = s.update(false);
            if (f) {
                assertFalse(seen);
                seen = true;
            }
        }
        assertTrue(seen);
        assertTrue(s.fired());
        assertFalse(s.update(false));
    }

    @Test
    @DisplayName("PLAN-1: wins pull the count down, never below zero")
    void countFloor() {
        PlanSwitch s = new PlanSwitch(2.5, 0.6, 0.3);
        for (int i = 0; i < 10; i++) s.update(true);
        assertEquals(0.0, s.count(), 1e-12);
        s.update(false);
        assertTrue(s.count() > 0);
    }

    @Test
    @DisplayName("PLAN-1: a zero threshold is off, and bad rates are refused")
    void offAndBounds() {
        PlanSwitch off = new PlanSwitch(0, 0.6, 0.3);
        for (int i = 0; i < 50; i++) assertFalse(off.update(false));
        assertThrows(IllegalArgumentException.class, () -> new PlanSwitch(2, 0.3, 0.6));
        assertThrows(IllegalArgumentException.class, () -> new PlanSwitch(2, 1.0, 0.3));
    }
}
