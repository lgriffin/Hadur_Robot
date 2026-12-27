package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-53: the learned recall density. */
class RecallNetTest {

    private static double[] row(int i) {
        return RecallNet.features(i % 8, (i * 3) % 8, (i * 7) % 120, (i % 5) / 2.0, i % 60, (i * 2) % 60, (i * 5) % 80,
            (i % 3) / 2.0, (i % 2), 0.1 + (i % 6) * 0.5, i % 2 == 0);
    }

    private static RecallNet filled(int n) {
        RecallNet net = new RecallNet();
        for (int i = 0; i < n; i++) {
            // every seventh wave carries an empty range: it counts in the softmax but not in the density
            double lo = (i % 7 == 0) ? 0.9 : -0.8 + (i % 10) * 0.1;
            double hi = (i % 7 == 0) ? -0.9 : lo + 0.2;
            net.add(row(i), lo, hi, 20L * i, i, i / 9, i / 40);
        }
        return net;
    }

    @Test
    @Tag("GUN-53")
    @DisplayName("fewer than 30 remembered waves give no density; enough give 61 bins, none negative, summing to 1")
    void densityShape() {
        RecallNet net = new RecallNet();
        assertNull(net.density(row(0), 100, 5, 1, 0));
        net = filled(29);
        assertEquals(29, net.size());
        assertNull(net.density(row(0), 700, 29, 3, 1));
        net = filled(80);
        double[] d = net.density(row(3), 2000, 80, 9, 2);
        assertNotNull(d);
        assertEquals(RecallNet.B, d.length);
        double sum = 0;
        for (double v : d) {
            assertTrue(v >= 0 && !Double.isNaN(v));
            sum += v;
        }
        assertEquals(1.0, sum, 1e-9);
    }

    @Test
    @Tag("GUN-53")
    @DisplayName("the memory is a ring of 1,536; the bins run from -1.2 to 1.2; a feature row has 14 values")
    void ringAndBins() {
        RecallNet net = filled(RecallNet.M + 100);
        assertEquals(RecallNet.M, net.size());
        assertNotNull(net.density(row(5), 40000, 1700, 200, 30));
        assertEquals(-1.2, RecallNet.gfOf(0), 1e-12);
        assertEquals(1.2, RecallNet.gfOf(RecallNet.B - 1), 1e-12);
        assertEquals(RecallNet.F, row(1).length);
    }
}
