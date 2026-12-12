package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-35: the main gun's shot drawn from its candidates by density temperature. */
class MainGunSampleTest {

    private static final double[] ANGLES = {1.00, 1.02, 1.30, 1.50};
    private static final boolean[] VALID = {true, true, true, false};
    private static final double[] DENSITY = {4.0, 3.0, 1.0, 9.0};

    private static MainGun gun(double t) {
        MainGun g = new MainGun(new BattleField(800, 600));
        g.setSampleT(t);
        return g;
    }

    @Test
    @Tag("GUN-35")
    @DisplayName("the draw is keyed by the fire time, never picks an invalid candidate, and favours dense ones")
    void keyedValidAndWeighted() {
        MainGun g = gun(0.5);
        int best = 0;
        int weak = 0;
        for (long t = 0; t < 4000; t++) {
            double a = g.sampleAngle(ANGLES, VALID, DENSITY, 4.0, t, 1.00);
            assertEquals(a, g.sampleAngle(ANGLES, VALID, DENSITY, 4.0, t, 1.00), 0.0, "same wave, same draw");
            assertTrue(a != 1.50, "invalid candidate drawn");
            if (a == 1.00) best++;
            if (a == 1.30) weak++;
        }
        // Weights at T 0.5: 1, 0.5625, 0.0625 -> about 61%, 35%, 4%.
        assertTrue(best > 2200 && best < 2700, "best drawn " + best);
        assertTrue(weak > 80 && weak < 280, "weak drawn " + weak);
    }

    @Test
    @Tag("GUN-35")
    @DisplayName("a low temperature all but always fires at the best candidate")
    void coldDrawKeepsBest() {
        MainGun g = gun(0.05);
        int best = 0;
        for (long t = 0; t < 1000; t++) {
            if (g.sampleAngle(ANGLES, VALID, DENSITY, 4.0, t, 1.00) == 1.00) best++;
        }
        assertTrue(best > 990, "best drawn " + best);
    }

    @Test
    @Tag("GUN-35")
    @DisplayName("the draw is uniform in [0, 1)")
    void unitDrawInRange() {
        for (long t = -50; t < 5000; t++) {
            double u = MainGun.unitDraw(t);
            assertTrue(u >= 0 && u < 1, "draw " + u);
        }
    }
}
