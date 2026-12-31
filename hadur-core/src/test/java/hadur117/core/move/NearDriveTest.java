package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.shieldmode.Knob;
import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** RAM-41: the drive close to a charger. */
class NearDriveTest {
    private static final NearDrive.Order STOP = new NearDrive.Order(0, 1, true);

    private static RobotState robot(double x, double y, double heading, double velocity, long time) {
        return RobotState.newBuilder().setLocation(new Point2D.Double(x, y)).setHeading(heading)
            .setVelocity(velocity).setTime(time).build();
    }

    private static NearDrive drive() {
        return new NearDrive(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
    }

    private static NearDrive.Run run(RobotState us, RobotState charger) {
        NearDrive.Run r = new NearDrive.Run();
        r.ours.add(us);
        r.ex = charger.location.x;
        r.ey = charger.location.y;
        r.eh = charger.heading;
        r.ev = charger.velocity;
        return r;
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("without the danger crowd the near drive declines the tick and writes nothing")
    void needsTheCrowd() {
        NearDrive near = drive();
        BotOrders.Builder orders = BotOrders.builder();
        assertFalse(near.move(orders, robot(400, 300, 0, 8, 10), PlanPublishTest.moveController(),
            robot(400, 220, 0, 8, 10), 5, 3));
        assertTrue(Double.isNaN(near.lastPrice()));
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("driven against a chaser for 60 ticks, it stays further off than standing still and does not sit in contact")
    void keepsOff() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(400, 200), new Point2D.Double(400, 300)));
        int kept = moves.crowd().keptWaves();
        NearDrive near = drive();
        RobotState us = robot(400, 300, Math.PI / 2, 0, 31);
        NearDrive.Run chase = run(us, robot(400, 200, 0, 8, 31));
        int touching = 0;
        for (int t = 0; t < 60; t++) {
            BotOrders.Builder b = BotOrders.builder();
            int ready = 15 - t % 16;
            RobotState foe = robot(chase.ex, chase.ey, chase.eh, chase.ev, us.time);
            assertTrue(near.move(b, us, moves, foe, ready, 3));
            assertTrue(near.lastPrice() >= 0 && Double.isFinite(near.lastPrice()));
            BotOrders o = b.build();
            NearDrive.Run next = new NearDrive.Run(chase);
            double heading = us.heading + o.bodyTurn() + (o.ahead() < 0 ? Math.PI : 0);
            near.step(next, new NearDrive.Order(heading, 1, o.maxVelocity() == 0));
            touching += next.touching;
            chase = next;
            us = chase.last();
        }
        assertTrue(touching < 20, "ticks touching: " + touching);
        assertEquals(kept, moves.crowd().keptWaves(), "the supposed shots are forgotten");
        near.reset();
        assertTrue(Double.isNaN(near.lastPrice()));
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("two robots that meet stop, and one that drives off is let go")
    void contactStops() {
        NearDrive near = drive();
        NearDrive.Run r = run(robot(400, 300, 0, 0, 10), robot(400, 262, 0, 8, 10));
        near.step(r, STOP);
        assertEquals(1, r.touching);
        assertEquals(0, r.ev, 0);
        assertEquals(262, r.ey, 1e-9);
        // We drive into it: we are the one stopped.
        NearDrive.Run into = run(robot(400, 300, Math.PI, 8, 10), robot(400, 258, 0, 0, 10));
        near.step(into, new NearDrive.Order(Math.PI, 1, false));
        assertEquals(1, into.touching);
        assertEquals(0, into.last().velocity, 0);
        assertEquals(300, into.last().location.y, 1e-9);
        // The charger behind us backs round the short way when we are behind it.
        NearDrive.Run back = run(robot(400, 100, 0, 0, 10), robot(400, 300, 0, 0, 10));
        near.step(back, STOP);
        assertTrue(back.ev < 0 && back.ey < 300, "it reverses towards us");
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("the end of a plan costs more close to the charger and by a wall")
    void endPrice() {
        NearDrive near = drive();
        double close = near.chance(run(robot(400, 300, 0, 0, 10), robot(400, 240, 0, 0, 10)), 3);
        double far = near.chance(run(robot(400, 300, 0, 0, 10), robot(400, 100, 0, 0, 10)), 3);
        double wall = near.chance(run(robot(30, 30, 0, 0, 10), robot(130, 200, 0, 0, 10)), 3);
        assertTrue(close > far && wall > far && close <= 1, close + " " + far + " " + wall);
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("the coming shot's wave leaves from the charger's place then, and reads the state the path leaves us in")
    void shotAhead() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        NearDrive near = drive();
        NearDrive.Run r = run(robot(400, 300, Math.PI / 2, 0, 10), robot(400, 200, 0, 8, 10));
        for (int t = 0; t < 6; t++) near.step(r, new NearDrive.Order(Math.PI / 2, 1, false));
        Point2D.Double from = new Point2D.Double(r.ex, r.ey);
        List<Wave> air = List.of(PlanPublishTest.firingWave(new Point2D.Double(400, 550), new Point2D.Double(400, 300)));
        Wave shot = moves.shotAhead(r.last(), from, 2);
        moves.readAhead(shot, r.ours, air);
        assertEquals(16, shot.fireTime);
        assertEquals(from, shot.sourceLocation);
        assertEquals(r.last().location, shot.targetLocation);
        assertEquals(5.0 / 8, moves.crowd().inputs(shot)[CrowdInputs.SPEED], 1e-9, "the gun sees us a tick before");
        assertTrue(moves.crowd().raw(shot) != null);
        // What the members say of a real wave is still held after a tick's worth of supposed shots.
        for (int i = 0; i < 40; i++) {
            Wave taught = PlanPublishTest.firingWave(new Point2D.Double(400, 550 - i), new Point2D.Double(400, 300));
            moves.crowd().onBullet(taught, taught.absBearing + 0.01 * i);
        }
        double[] real = moves.crowd().distribution(air.get(0));
        for (int i = 0; i < 100; i++) {
            Wave s = moves.shotAhead(r.last(), from, 2);
            moves.readAhead(s, r.ours, air);
            moves.crowd().distribution(s);
            moves.crowd().forget(s);
        }
        assertTrue(real == moves.crowd().distribution(air.get(0)));
        moves.crowd().forget(shot);
        assertNull(moves.crowd().raw(shot));
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("the quick bearing agrees with the exact one all the way round")
    void quickBearing() {
        for (double a = -3.1; a < 3.14; a += 0.05) {
            assertEquals(a, NearDrive.bearing(70 * Math.sin(a), 70 * Math.cos(a)), 0.002);
        }
        assertEquals(0, NearDrive.bearing(0, 0), 0);
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("mov.ram-near takes a range from 60 to 400 px")
    void knob() {
        assertEquals(Knob.MOV_RAM_NEAR, Knob.of("mov.ram-near"));
        assertTrue(Knob.MOV_RAM_NEAR.accepts(120));
        assertFalse(Knob.MOV_RAM_NEAR.accepts(20));
    }
}
