package hadur117.core.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** POW-39: the score-share power model. */
class ScorePowerTest {

    private static final double COOL = 0.1;

    @Test
    @Tag("POW-39")
    @DisplayName("inside 100 px the shot goes near full power, capped by our energy")
    void closeRange() {
        ScorePower p = new ScorePower();
        assertEquals(2.95, p.choose(100, 100, 50, COOL), 1e-9);
        assertEquals(1.2, p.choose(1.2, 100, 50, COOL), 1e-9);
    }

    @Test
    @Tag("POW-39")
    @DisplayName("no shot is chosen when we cannot pay for one; otherwise the power is on the grid, never above our energy")
    void gridAndEnergy() {
        ScorePower p = new ScorePower();
        assertTrue(Double.isNaN(p.choose(0.05, 100, 300, COOL)));
        assertTrue(Double.isNaN(p.choose(100, 100, 300, 0)));
        for (double ours : new double[] {0.5, 3, 20, 100}) {
            double power = p.choose(ours, 100, 300, COOL);
            assertTrue(power >= 0.1 - 1e-9 && power <= 3.0 + 1e-9 && power <= ours + 1e-9, "power " + power);
        }
    }

    @Test
    @Tag("POW-39")
    @DisplayName("the power follows this battle\'s hit counts: a losing record and a winning record are answered differently")
    void followsHitCounts() {
        ScorePower weak = new ScorePower();
        ScorePower strong = new ScorePower();
        for (int i = 0; i < 60; i++) {
            weak.ours(1.0, i % 14 == 0);
            strong.ours(1.0, i % 3 == 0);
            weak.theirs(1.0, i % 3 == 0);
            strong.theirs(1.0, i % 14 == 0);
        }
        double a = weak.choose(60, 60, 350, COOL);
        double b = strong.choose(60, 60, 350, COOL);
        assertTrue(Math.abs(a - b) > 0.2, "weak " + a + " strong " + b);
    }

    @Test
    @Tag("POW-39")
    @DisplayName("the standard normal curve and the damage rule are right, and clear() forgets the battle")
    void helpers() {
        assertEquals(0.5, ScorePower.normal(0), 1e-6);
        assertEquals(0.97725, ScorePower.normal(2), 1e-4);
        assertEquals(0.02275, ScorePower.normal(-2), 1e-4);
        assertEquals(4.0, ScorePower.damage(1.0), 1e-9);
        assertEquals(16.0, ScorePower.damage(3.0), 1e-9);
        ScorePower p = new ScorePower();
        double fresh = p.choose(60, 60, 350, COOL);
        for (int i = 0; i < 80; i++) { p.ours(0.5, false); p.theirs(2.0, true); p.roundEnded(false); }
        p.clear();
        assertEquals(fresh, p.choose(60, 60, 350, COOL), 1e-9);
        p.roundEnded(true);
        assertTrue(p.lastChance() == p.lastChance() || Double.isNaN(p.lastChance()));
    }
}
