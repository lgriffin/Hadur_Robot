package hadur117.core.move;

import hadur117.core.move.SurfMover.SurfOption;
import hadur117.core.physics.SimpleAims;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@Tag("MOVE-83")
class FlightEndTieTest {

    private static double[] aims(double linear, double circular) {
        double[] a = new double[SimpleAims.COUNT];
        Arrays.fill(a, Double.NaN);
        a[SimpleAims.LINEAR] = linear;
        a[SimpleAims.CIRCULAR] = circular;
        return a;
    }

    @Test
    @DisplayName("clearance is the angle from the nearest linear or circular aim to the leg's nearer edge")
    void clearance() {
        PlanInterval leg = new PlanInterval(null, 0.9, 1.1, 0.1);
        assertEquals(0.3, SurfMover.aimClearance(leg, aims(1.4, 0.5)), 1e-9);
        assertEquals(-0.05, SurfMover.aimClearance(leg, aims(1.05, 3.0)), 1e-9, "an aim inside the leg");
        assertTrue(Double.isNaN(SurfMover.aimClearance(leg, null)));
        assertTrue(Double.isNaN(SurfMover.aimClearance(null, aims(1, 1))));
        assertTrue(Double.isNaN(SurfMover.aimClearance(leg, aims(Double.NaN, Double.NaN))), "no aim known");
    }

    @Test
    @DisplayName("among the options within the margin of the best, the one furthest from the aims is taken")
    void tieBreak() {
        double[] dangers = {1.0, 1.08, 1.5};
        double[] clear = {0.01, 0.2, 0.5};
        assertEquals(SurfOption.STOP, SurfMover.flightEndTie(dangers, clear, SurfOption.COUNTER_CLOCKWISE, 0.1));
        assertEquals(SurfOption.CLOCKWISE, SurfMover.flightEndTie(dangers, clear, SurfOption.COUNTER_CLOCKWISE, 0.6));
        assertEquals(SurfOption.COUNTER_CLOCKWISE,
            SurfMover.flightEndTie(dangers, clear, SurfOption.COUNTER_CLOCKWISE, 0.05), "nothing else close");
        assertEquals(SurfOption.COUNTER_CLOCKWISE, SurfMover.flightEndTie(dangers,
            new double[] {0.01, Double.NaN, 0.5}, SurfOption.COUNTER_CLOCKWISE, 0.1), "an unknown clearance keeps the pick");
        assertEquals(SurfOption.STOP, SurfMover.flightEndTie(new double[] {0, 0, Double.POSITIVE_INFINITY},
            new double[] {0.1, 0.3, 0.9}, SurfOption.COUNTER_CLOCKWISE, 0.1), "an excluded option is never taken");
    }
}
