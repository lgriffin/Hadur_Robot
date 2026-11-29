package hadur117.core.move;

import hadur117.core.physics.SimpleAims;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@Tag("MOVE-85")
class LinCirPriceTest {

    private static double[] aims(double linear, double circular) {
        double[] a = new double[SimpleAims.COUNT];
        Arrays.fill(a, Double.NaN);
        a[SimpleAims.LINEAR] = linear;
        a[SimpleAims.CIRCULAR] = circular;
        return a;
    }

    @Test
    @DisplayName("nearness is 1 with an aim inside the range and falls to 0 a range width outside")
    void nearness() {
        assertEquals(1.0, SurfMover.linCirNearness(1.0, 0.1, aims(1.05, 3.0)), 1e-9);
        assertEquals(0.5, SurfMover.linCirNearness(1.0, 0.1, aims(1.2, 3.0)), 1e-9);
        assertEquals(0.0, SurfMover.linCirNearness(1.0, 0.1, aims(1.5, -1.0)), 1e-9);
        assertEquals(0.75, SurfMover.linCirNearness(1.0, 0.1, aims(0.5, 0.85)), 1e-9, "the nearer aim counts");
        assertTrue(Double.isNaN(SurfMover.linCirNearness(1.0, 0.1, null)));
        assertTrue(Double.isNaN(SurfMover.linCirNearness(1.0, 0.1, aims(Double.NaN, Double.NaN))));
    }
}
