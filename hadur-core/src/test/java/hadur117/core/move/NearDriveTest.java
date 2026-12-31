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
        r.start(us);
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
        moves.readAhead(shot, r.states(), air);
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
            moves.readAhead(s, r.states(), air);
            moves.crowd().distribution(s);
            moves.crowd().forget(s);
        }
        assertTrue(real == moves.crowd().distribution(air.get(0)));
        moves.crowd().forget(shot);
        assertNull(moves.crowd().raw(shot));
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("a bullet that has not caught us by the plan's end is still priced, one that has gone by is not")
    void runningIsNotFree() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        NearDrive near = drive();
        NearDrive.Run r = run(robot(400, 320, 0, 8, 10), robot(400, 200, 0, 0, 10));
        Wave shot = moves.shotAhead(r.last(), new Point2D.Double(400, 200), 3);
        moves.readAhead(shot, r.states(), List.of());
        for (int t = 0; t < NearDrive.SECOND_CAP; t++) near.step(r, new NearDrive.Order(0, 1, false));
        assertEquals(Wave.WavePosition.MIDAIR, shot.checkWavePosition(r.last()));
        assertTrue(NearDrive.mass(moves.crowd(), shot, r.ours) > 0);
        NearDrive.Run late = run(robot(400, 320, 0, 0, 200), robot(400, 200, 0, 0, 200));
        assertEquals(0, NearDrive.mass(moves.crowd(), shot, late.ours), 0);
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("a shot leaving now is read from this tick's wave, one leaving soon from what was seen before the path")
    void shotNow() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        Point2D.Double source = new Point2D.Double(400, 200);
        RobotState was = robot(392, 300, Math.PI / 2, 8, 9);
        RobotState now = robot(400, 300, Math.PI / 2, 8, 10);
        double[][] seen = {{400, 300, Math.PI / 2, 8, 0, 8, 400, 200, 0}, {392, 300, Math.PI / 2, 8, 0, 8, 400, 200, 0}, null};
        Wave first = moves.shotAhead(was, source, 2);
        first.setWallDistances();
        moves.tagCrowd(first, 9, was.location, 8, 1);
        Wave made = moves.shotAhead(now, source, 2);
        made.setWallDistances();
        moves.tagCrowd(made, 10, now.location, 8, 0);
        made.aimStates = seen;
        Wave shot = moves.shotAhead(now, source, 2);
        moves.readAhead(shot, List.of(now), List.of());
        assertTrue(shot.aimStates == seen && shot.supposed);
        assertTrue(moves.crowd().state(shot) == first, "the gun saw us a tick ago");
        Wave next = moves.shotAhead(robot(408, 300, Math.PI / 2, 8, 11), source, 2);
        moves.readAhead(next, List.of(now, robot(408, 300, Math.PI / 2, 8, 11)), List.of());
        assertEquals(408, next.aimStates[0][0], 0);
        assertTrue(next.aimStates[1] == seen[0] && next.aimStates[2] == seen[1]);
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("a charger that meets a wall is stopped there, as the engine stops it")
    void chargerAtWall() {
        NearDrive near = drive();
        NearDrive.Run r = run(robot(300, 19, Math.PI / 2, 8, 10), robot(200, 21, 2.2, 8, 10));
        double[] s = {200, 21, 2.2, 8, 0, 0};
        near.step(r, STOP);
        PlanPublishTest.PREDICTOR.nextLocation(s, 8, r.eh, false);
        assertEquals(0, r.ev, 0);
        assertEquals(18, r.ey, 1e-9);
        assertEquals(s[0], r.ex, 1e-9);
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("a gun hot past the longest first leg has no shot pictured")
    void gunHotForLong() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        NearDrive near = drive();
        RobotState us = robot(400, 300, Math.PI / 2, 0, 31);
        RobotState foe = robot(400, 200, 0, 8, 31);
        assertTrue(near.move(BotOrders.builder(), us, moves, foe, 30, 3));
        double hot = near.lastPrice();
        near.reset();
        assertTrue(near.move(BotOrders.builder(), us, moves, foe, NearDrive.FIRST_CAP, 3));
        assertTrue(hot < near.lastPrice(), hot + " v " + near.lastPrice());
    }

    @Test
    @Tag("RAM-41")
    @DisplayName("a charger not scanned this tick is put where it has driven on to, backwards too")
    void missedScan() {
        NearDrive near = drive();
        NearDrive.Run r = new NearDrive.Run();
        near.place(r, robot(400, 200, 0, 8, 10), 2);
        assertEquals(216, r.ey, 1e-9);
        assertEquals(8, r.ev, 0);
        near.place(r, robot(400, 200, 0, -6, 10), 1);
        assertEquals(194, r.ey, 1e-9);
        near.place(r, robot(400, 200, 0, 8, 10), 0);
        assertEquals(200, r.ey, 0);
        near.place(r, robot(400, 200, 0, 8, 10), 60);
        assertEquals(240, r.ey, 1e-9);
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
