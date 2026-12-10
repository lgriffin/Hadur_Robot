package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-100: the wall band priced down while the enemy is far (mov.rail) and the stop option priced up (mov.cruise). */
class PostureKnobsTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 520);

    private static double danger(Point2D.Double me, SurfMover.SurfOption option, double rail, double cruise, double desired) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setRail(rail);
        surf.setCruise(cruise);
        surf.setDesiredDistance(desired);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, me));
        RobotState now = PlanPublishTest.at(me, 40);
        return surf.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
    }

    @Test
    @Tag("MOVE-100")
    @DisplayName("cruise multiplies a stop's danger and leaves an orbit's alone")
    void cruiseScalesStopOnly() {
        Point2D.Double me = new Point2D.Double(400, 100);
        double stop1 = danger(me, SurfMover.SurfOption.STOP, 0, 1, 400);
        assertTrue(stop1 > 0, "the stop carries a danger to scale");
        assertEquals(2 * stop1, danger(me, SurfMover.SurfOption.STOP, 0, 2, 400), 1e-9);
        assertEquals(danger(me, SurfMover.SurfOption.CLOCKWISE, 0, 1, 400),
            danger(me, SurfMover.SurfOption.CLOCKWISE, 0, 2, 400), 1e-9);
    }

    @Test
    @Tag("MOVE-100")
    @DisplayName("rail prices a stop at the wall down while the enemy is at the target distance or further, and only then")
    void railPricesWallBand() {
        Point2D.Double atWall = new Point2D.Double(400, 20);
        double plain = danger(atWall, SurfMover.SurfOption.STOP, 0, 1, 300);
        assertTrue(plain > 0);
        assertEquals(0.4 * plain, danger(atWall, SurfMover.SurfOption.STOP, 0.6, 1, 300), 1e-9);
        // The enemy is nearer than the target distance: no change.
        assertEquals(plain, danger(atWall, SurfMover.SurfOption.STOP, 0.6, 1, 600), 1e-9);
        // Off the wall band: no change.
        Point2D.Double inside = new Point2D.Double(400, 100);
        assertEquals(danger(inside, SurfMover.SurfOption.STOP, 0, 1, 300), danger(inside, SurfMover.SurfOption.STOP, 0.6, 1, 300), 1e-9);
    }
}
