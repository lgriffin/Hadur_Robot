package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-98: the in-battle reversal-timing detector. */
class ReversalTimingTest {

    @Test
    @Tag("MOVE-98")
    @DisplayName("a gun that aims by our reversal timing is found once enough bullets are in")
    void findsATimedGun() {
        ReversalTiming t = new ReversalTiming();
        Random r = new Random(1);
        for (int i = 0; i < ReversalTiming.MIN_SAMPLES - 1; i++) {
            int ticks = r.nextInt(60);
            t.observe(ticks, SurfMover.reversalAimFactor(ticks) + 0.1 * r.nextGaussian());
        }
        assertFalse(t.keyed(), "too few bullets");
        t.observe(40, SurfMover.reversalAimFactor(40));
        assertTrue(t.keyed());
    }

    @Test
    @Tag("MOVE-98")
    @DisplayName("a gun whose aim does not follow our reversals is not")
    void ignoresAnUntimedGun() {
        ReversalTiming t = new ReversalTiming();
        Random r = new Random(2);
        for (int i = 0; i < 200; i++) t.observe(r.nextInt(90), 0.4 * r.nextGaussian());
        assertFalse(t.keyed());
    }

    @Test
    @Tag("MOVE-98")
    @DisplayName("off by default: no prior until the knob is set and the gun keys")
    void offByDefault() {
        SurfMover mover = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        assertFalse(mover.reversalTimingOn());
        mover.setReversalAuto(8);
        assertTrue(mover.reversalTimingOn());
        assertEquals(0.0, mover.reversalPrior(), "not keyed yet");
        for (int i = 0; i < 30; i++) mover.reversalTiming().observe(i * 3, SurfMover.reversalAimFactor(i * 3));
        assertEquals(8.0, mover.reversalPrior());
    }

    @Test
    @Tag("MOVE-98")
    @DisplayName("a set mov.rev-prior, 0 included, stands over the detector, which then does not learn")
    void fixedPriorStands() {
        SurfMover off = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        off.setReversalAuto(8);
        off.setReversalPrior(0);
        assertFalse(off.reversalAutoLearning());
        assertFalse(off.reversalTimingOn());
        for (int i = 0; i < 30; i++) off.reversalTiming().observe(i * 3, SurfMover.reversalAimFactor(i * 3));
        assertEquals(0.0, off.reversalPrior(), "explicit 0 keeps it off");

        SurfMover fixed = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        fixed.setReversalPrior(5);
        fixed.setReversalAuto(8);
        assertFalse(fixed.reversalAutoLearning());
        assertTrue(fixed.reversalTimingOn());
        assertEquals(5.0, fixed.reversalPrior());
    }
}
