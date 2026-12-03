package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * MOVE-92: the drive-through scoring. An orbit option's wave is scored on the states that keep driving,
 * the same path the next wave's leg starts from, instead of on states that brake where the wave first touches us.
 */
class DriveThroughTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    /** The interval the surf plans on a wave in the air for one option, 350 px from its source. */
    private static PlanInterval plan(SurfMover.SurfOption option, boolean driveThrough) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setDriveThrough(driveThrough);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        RobotState now = PlanPublishTest.at(ME, 40);
        surf.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
        List<PlanInterval> plan = surf.lastPlan();
        assertEquals(1, plan.size());
        return plan.get(0);
    }

    @Test
    @Tag("MOVE-92")
    @DisplayName("it is off unless set, and a stop is scored the same either way")
    void stopIsUnchanged() {
        assertFalse(new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR).driveThrough());
        PlanInterval braking = plan(SurfMover.SurfOption.STOP, false);
        PlanInterval driving = plan(SurfMover.SurfOption.STOP, true);
        assertEquals(braking.low, driving.low, 0.0);
        assertEquals(braking.high, driving.high, 0.0);
    }

    @Test
    @Tag("MOVE-92")
    @DisplayName("an orbit that drives on through the wave sweeps a wider interval than one scored as braking")
    void orbitSweepsWider() {
        for (SurfMover.SurfOption side : new SurfMover.SurfOption[] {
                SurfMover.SurfOption.CLOCKWISE, SurfMover.SurfOption.COUNTER_CLOCKWISE}) {
            PlanInterval braking = plan(side, false);
            PlanInterval driving = plan(side, true);
            assertTrue(driving.width() > braking.width(),
                side + ": " + driving.width() + " against " + braking.width());
            // Full speed for the ticks the wave crosses the box carries us on by more than a pixel at this range.
            assertTrue(driving.width() - braking.width() > 1.0 / 350, side + " by " + (driving.width() - braking.width()));
        }
    }
}
