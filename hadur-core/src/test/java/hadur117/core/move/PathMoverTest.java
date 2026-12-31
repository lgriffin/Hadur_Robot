package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PathMoverTest {
    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static final RobotState ENEMY = RobotState.newBuilder().setLocation(SOURCE).setTime(31).build();

    @Test
    @Tag("CROWD-17")
    @DisplayName("the speed rule along a line is the engine's: up by 1, down by 2, and through 0 in one tick")
    void speedRule() {
        assertEquals(8.0, PathMover.speedAfter(7.5, 1), 0.0);
        assertEquals(4.0, PathMover.speedAfter(6.0, 0), 0.0);
        assertEquals(0.0, PathMover.speedAfter(-1.0, 0), 0.0);
        assertEquals(6.0, PathMover.speedAfter(8.0, -1), 0.0);
        assertEquals(-0.5, PathMover.speedAfter(1.0, -1), 1e-12);
        assertEquals(-3.0, PathMover.speedAfter(-2.0, -1), 0.0);
    }

    private static MoveController world() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(700, 450), ME));
        return moves;
    }

    /** Drives the mover for {@code n} ticks by the engine's rules and returns the orders' speeds and kinds. */
    private static List<String> run(long seed, boolean spots, int n) {
        MoveController moves = world();
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        mover.setSeed(seed);
        mover.setSpots(spots);
        List<String> out = new ArrayList<>();
        RobotState at = PlanPublishTest.at(ME, 31);
        for (int t = 0; t < n; t++) {
            BotOrders.Builder orders = BotOrders.builder();
            mover.move(orders, at, moves, ENEMY);
            out.add(mover.lastKind() + " " + mover.lastPrice());
            assertTrue(mover.lastPrice() > 0 && mover.priced() >= 3, "paths were priced at tick " + t);
            at = PlanPublishTest.PREDICTOR.nextLocation(at, 8.0, mover.heading(at, 1), false);
        }
        assertTrue(mover.stillShare() >= 0 && mover.stillShare() <= 1);
        return out;
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the path mover prices paths every tick, with waves in the air and with none, and the same seed repeats the same choices")
    void repeatable() {
        List<String> a = run(7, true, 60);
        assertEquals(a, run(7, true, 60), "the same seed gives the same choices");
        assertTrue(a.stream().anyMatch(s -> s.startsWith("KEPT")), "the kept plan is driven on some ticks: " + a);
        run(0, false, 60);
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the path mover lists every wave that can still touch us, nearest first, and publishes its plan on them")
    void wavesAndPlan() {
        MoveController moves = world();
        RobotState now = PlanPublishTest.at(ME, 40);
        List<Wave> air = moves.wavesInAir(now);
        assertEquals(2, air.size());
        assertEquals(SOURCE, air.get(0).sourceLocation, "the nearer wave first");
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        mover.setWallStick(160);
        mover.setWantedDistance(650);
        mover.move(BotOrders.builder(), now, moves, ENEMY);
        assertTrue(moves.lastPlanFor(air.get(0)) != null, "the plan covers the nearest wave");
        mover.reset();
        assertTrue(moves.wavesInAir(PlanPublishTest.at(ME, 200)).isEmpty(), "none once both have passed");
    }
}
