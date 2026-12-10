package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-99: the learned feature-keyed aim. */
class FeatureAimTest {

    private static Wave at(double distance) {
        Wave w = new Wave("e", new java.awt.geom.Point2D.Double(100, 100), new java.awt.geom.Point2D.Double(100, 100 + distance),
            0, 0, 2.0, 0, 8, 1, PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        return w.setDistance(distance);
    }

    @Test
    @Tag("MOVE-99")
    @DisplayName("a band offers its mean aim once it holds enough bullets, and only its own")
    void learnsPerBand() {
        FeatureAim a = new FeatureAim(FeatureAim.DISTANCE);
        Wave near = at(200), far = at(600);
        for (int i = 0; i < FeatureAim.MIN_SAMPLES - 1; i++) a.observe(near, 0.6);
        assertTrue(Double.isNaN(a.aim(near)), "too few bullets");
        a.observe(near, 0.1);
        assertEquals((0.6 * (FeatureAim.MIN_SAMPLES - 1) + 0.1) / FeatureAim.MIN_SAMPLES, a.aim(near), 1e-9);
        assertTrue(Double.isNaN(a.aim(far)), "other band empty");
        a.observe(far, Double.NaN);
        a.observe(far, 3.0);
        assertEquals(0, a.samples(far), "NaN and out-of-range guess factors are dropped");
    }

    @Test
    @Tag("MOVE-99")
    @DisplayName("off by default")
    void offByDefault() {
        SurfMover mover = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        assertNull(mover.featureAim());
        mover.setFeatureAim(8, FeatureAim.WALL_AHEAD);
        assertTrue(mover.featureAim() != null);
        mover.setFeatureAim(0, FeatureAim.WALL_AHEAD);
        assertNull(mover.featureAim());
    }
}
