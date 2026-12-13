package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-34: the main gun's pick among its strongest separate density peaks. */
class MainGunPeakTest {

    private static final double BANDWIDTH = 0.07;
    /** Two clusters a bandwidth and more apart: 1.00 strongest, 1.02 inside its bandwidth, 1.30 the second peak. */
    private static final double[] ANGLES = {1.00, 1.02, 1.30, 1.31};
    private static final boolean[] VALID = {true, true, true, true};
    private static final double[] DENSITY = {4.0, 3.9, 2.0, 1.9};

    private static MainGun gun(int k) {
        MainGun g = new MainGun(new BattleField(800, 600));
        g.setPeakK(k);
        return g;
    }

    @Test
    @Tag("GUN-34")
    @DisplayName("with K 2 the pick is one of the two separate peaks, never a candidate inside a stronger one's bandwidth")
    void picksOnlySeparatePeaks() {
        MainGun g = gun(2);
        Set<Double> seen = new HashSet<>();
        for (long t = 0; t < 400; t++) {
            double a = g.pickPeak(ANGLES, VALID, DENSITY, BANDWIDTH, t, 1.00);
            assertTrue(a == 1.00 || a == 1.30, "picked " + a);
            seen.add(a);
        }
        assertEquals(2, seen.size(), "both peaks are fired at over many waves");
    }

    @Test
    @Tag("GUN-34")
    @DisplayName("the pick is keyed by the wave's fire time, and the stronger peak is picked more often")
    void keyedAndWeighted() {
        MainGun g = gun(3);
        int strong = 0;
        for (long t = 0; t < 2000; t++) {
            double a = g.pickPeak(ANGLES, VALID, DENSITY, BANDWIDTH, t, 1.00);
            assertEquals(a, g.pickPeak(ANGLES, VALID, DENSITY, BANDWIDTH, t, 1.00), 0.0, "same wave, same pick");
            if (a == 1.00) strong++;
        }
        // Weights 4 and 2: about two thirds of the picks go to the stronger peak.
        assertTrue(strong > 1100 && strong < 1550, "strong peak picked " + strong + " of 2000");
    }

    @Test
    @Tag("GUN-34")
    @DisplayName("with a single separate peak the best angle stands")
    void onePeakKeepsBest() {
        MainGun g = gun(3);
        double[] angles = {1.00, 1.02, 1.03};
        boolean[] valid = {true, true, true};
        double[] density = {3.0, 2.9, 2.8};
        for (long t = 0; t < 50; t++) {
            assertEquals(1.00, g.pickPeak(angles, valid, density, BANDWIDTH, t, 1.00), 0.0);
        }
    }
}
