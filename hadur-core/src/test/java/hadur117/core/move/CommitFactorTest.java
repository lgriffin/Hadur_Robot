package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.model.RobotState;
import hadur117.core.move.SurfMover.SurfOption;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-93: what a close-range option gives up multiplies its danger. */
class CommitFactorTest {

    private static RobotState at(double x, double y) {
        return RobotState.newBuilder().setLocation(new Point2D.Double(x, y)).build();
    }

    @Test
    @Tag("MOVE-93")
    void offByDefault() {
        SurfMover m = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        assertEquals(1.0, m.commitFactor(at(100, 100), SurfOption.STOP, new Point2D.Double(150, 100)));
    }

    @Test
    @Tag("MOVE-93")
    void closeStopAndReversalCostMoreOnlyInsideRange() {
        SurfMover m = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        m.setCommit(1.5, 1.0, 150, 1);
        Point2D.Double near = new Point2D.Double(200, 100);
        Point2D.Double far = new Point2D.Double(400, 100);
        assertEquals(2.0, m.commitFactor(at(100, 100), SurfOption.STOP, near));
        assertEquals(1.0, m.commitFactor(at(100, 100), SurfOption.STOP, far));
        assertEquals(1.0, m.commitFactor(at(100, 100), SurfOption.CLOCKWISE, near));
        assertEquals(2.5, m.commitFactor(at(100, 100), SurfOption.COUNTER_CLOCKWISE, near));
    }
}
