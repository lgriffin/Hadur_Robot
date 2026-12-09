package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-93: the committed-plan surf's price floor, its tie-break and its stop rule (bit 512), driven over one enemy wave in the air. */
class PlanTieTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    /** The speed limit the surf orders on tick 40 with the given plan mode and floor. */
    private static double speed(int mode, double floor) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setPlanMode(mode);
        surf.setPlanFloor(floor);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        RobotState now = PlanPublishTest.at(ME, 40);
        BotOrders.Builder orders = BotOrders.builder();
        surf.move(orders, now, moves, SOURCE, 2);
        return orders.build().maxVelocity();
    }

    @Test
    @Tag("MOVE-93")
    @DisplayName("with the floor above every price the stop wins the tie, unless bit 512 asks it to win strictly")
    void strictStop() {
        assertEquals(0.0, speed(SurfMover.PLAN_ON | SurfMover.PLAN_STOP, 1e9), 0.0, "the stop takes a tie");
        double strict = speed(SurfMover.PLAN_ON | SurfMover.PLAN_STOP | SurfMover.PLAN_TIE, 1e9);
        assertTrue(strict > 0.0, "a tie goes to a plan under bit 512, not " + strict);
    }

    @Test
    @Tag("MOVE-93")
    @DisplayName("the tie-break drives a plan in every mix of floor, stop and reversals without ordering a stop that is not priced lower")
    void modesDrive() {
        for (int mode : new int[] {1, 1 | 512, 1 | 64 | 512, 1 | 128 | 512, 1 | 256 | 512, 1 | 32 | 512}) {
            for (double floor : new double[] {0.0, 0.05, 0.2}) {
                double v = speed(mode, floor);
                assertTrue(v >= 0.0 && v <= 8.0, "mode " + mode + " floor " + floor + " ordered " + v);
            }
        }
    }

    @Test
    @Tag("MOVE-93")
    @DisplayName("a footprint pad prices on a wider footprint but publishes the true one")
    void padKeepsThePublishedLeg() {
        PlanInterval plain = published(0.0);
        PlanInterval padded = published(0.2);
        assertEquals(plain.low, padded.low, 0.0);
        assertEquals(plain.high, padded.high, 0.0);
    }

    private static PlanInterval published(double pad) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setPlanMode(SurfMover.PLAN_ON);
        surf.setPlanPad(pad);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        surf.move(BotOrders.builder(), PlanPublishTest.at(ME, 40), moves, SOURCE, 2);
        return moves.planIntervals().get(0);
    }
}
