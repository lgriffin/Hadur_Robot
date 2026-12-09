package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-97: the reversal-timed aim prior. */
class ReversalPriorTest {

    @Test
    @Tag("MOVE-97")
    @DisplayName("the expected aim is behind us just after a reversal and ahead after a long run")
    void aimFollowsTicksSinceReversal() {
        assertEquals(-0.3, SurfMover.reversalAimFactor(0), 1e-9);
        assertTrue(SurfMover.reversalAimFactor(5) < 0, "fresh reversal: behind");
        assertTrue(SurfMover.reversalAimFactor(30) > 0.4, "long run: ahead");
        assertTrue(SurfMover.reversalAimFactor(200) < 0.6 + 1e-9, "never past +0.6");
        for (int t = 1; t < 100; t++) {
            assertTrue(SurfMover.reversalAimFactor(t) > SurfMover.reversalAimFactor(t - 1), "rises with the run");
        }
    }

    @Test
    @Tag("MOVE-97")
    @DisplayName("off by default")
    void offByDefault() {
        SurfMover mover = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        assertEquals(0.0, mover.reversalPrior());
    }
}
