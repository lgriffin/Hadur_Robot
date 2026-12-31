package hadur117.core.physics;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import java.awt.geom.Point2D;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** The shared helpers with logic of their own, and the state log's interpolation, against what they must do. */
class DiaUtilsTest {

    @Test
    @DisplayName("an angle is moved by whole turns to within half a turn of the reference")
    void nearTheReference() {
        Random r = new Random(1);
        for (int i = 0; i < 20_000; i++) {
            double angle = r.nextDouble() * 40 - 20;
            double reference = r.nextDouble() * 14 - 7;
            double near = DiaUtils.normalizeAngle(angle, reference);
            assertTrue(Math.abs(near - reference) <= Math.PI + 1e-9);
            double turns = (near - angle) / (2 * Math.PI);
            assertEquals(Math.rint(turns), turns, 1e-9);
        }
    }

    @Test
    @DisplayName("driving takes the shorter turn, in reverse when the back is nearer")
    void shorterTurn() {
        Random r = new Random(2);
        for (int i = 0; i < 20_000; i++) {
            double heading = r.nextDouble() * 2 * Math.PI;
            double go = r.nextDouble() * 12 - 6;
            BotOrders.Builder builder = BotOrders.builder();
            DiaUtils.setBackAsFront(builder, heading, go);
            BotOrders orders = builder.build();
            assertTrue(Math.abs(orders.bodyTurn()) <= Math.PI / 2 + 1e-9);
            double facing = heading + orders.bodyTurn() + (orders.ahead() < 0 ? Math.PI : 0);
            assertEquals(0, Angles.normalRelativeAngle(facing - go), 1e-9);
        }
    }

    @Test
    @DisplayName("acceleration is positive when speeding up, whichever way the robot drives")
    void acceleration() {
        assertEquals(1, DiaUtils.accel(5, 4));
        assertEquals(1, DiaUtils.accel(-5, -4));
        assertEquals(-2, DiaUtils.accel(-4, -6));
        assertEquals(1, DiaUtils.accel(-1, 0));
    }

    @Test
    @DisplayName("the firing angles run evenly from one escape angle to the other")
    void grids() {
        assertArrayEquals(new double[] {-1, -0.5, 0, 0.5, 1}, DiaUtils.generateFiringAngles(5, 1.0), 1e-12);
        assertArrayEquals(new double[] {-0.5, 0, 0.5, 1}, DiaUtils.generateFiringAngles(4, 0.5, 1.0), 1e-12);
    }

    @Test
    @DisplayName("a missed tick is read off the line between the observed states round it, turning the short way")
    void interpolation() {
        RobotStateLog log = new RobotStateLog();
        log.addState(state(10, 100, 200, Math.toRadians(350), 8));
        log.addState(state(14, 140, 180, Math.toRadians(10), 4));
        RobotState made = log.getState(11);
        assertEquals(110, made.location.x, 1e-9);
        assertEquals(195, made.location.y, 1e-9);
        assertEquals(355, Math.toDegrees(made.heading), 1e-9);
        assertEquals(7, made.velocity, 1e-9);
        assertTrue(made.interpolated);
        assertNull(log.getState(11, false), "a made-up state is not an observed one");
        assertNull(log.getState(9), "nothing is made up before the first state");
        assertNull(log.getState(15), "nor after the last");
        assertEquals(100, log.getDisplacementDistance(new Point2D.Double(200, 200), 20, 40), 1e-9);
    }

    private static RobotState state(long time, double x, double y, double heading, double velocity) {
        return RobotState.newBuilder().setLocation(new Point2D.Double(x, y)).setHeading(heading)
            .setVelocity(velocity).setTime(time).build();
    }
}
