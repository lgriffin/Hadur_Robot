package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GLIDE-1: the movement beside a wall. */
class WallGlideTest {

    private static final double W = 800;
    private static final double H = 600;
    private static final Point2D.Double ENEMY = new Point2D.Double(400, 520);

    private static RobotState at(double x, double y, double heading, double velocity, long time) {
        return RobotState.newBuilder().setLocation(new Point2D.Double(x, y)).setHeading(heading)
            .setVelocity(velocity).setTime(time).build();
    }

    /** One tick by the engine's rules; {@code hit} takes the speed the body met a wall at, when it did. */
    private static RobotState tick(RobotState me, BotOrders o, List<Double> hit) {
        double most = Math.toRadians(10 - 0.75 * Math.abs(me.velocity));
        double heading = me.heading + Math.max(-most, Math.min(most, o.bodyTurn()));
        double v = WallGlide.speed(me.velocity, Math.signum(o.ahead()) * o.maxVelocity());
        double x = me.location.x + Math.sin(heading) * v;
        double y = me.location.y + Math.cos(heading) * v;
        double cx = Math.max(18, Math.min(W - 18, x));
        double cy = Math.max(18, Math.min(H - 18, y));
        if (cx != x || cy != y) {
            hit.add(Math.abs(v));
            v = 0;
        }
        return at(cx, cy, heading, v, me.time + 1);
    }

    /** Plays {@code n} ticks with a gun that cools in 16; returns the ticks of the shots, and checks every wall contact. */
    private static List<Integer> play(RobotState me, int n, MoveController moves) {
        WallGlide glide = new WallGlide(W, H);
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        RobotState enemy = at(ENEMY.x, ENEMY.y, 0, 0, me.time);
        List<Integer> shots = new ArrayList<>();
        int cool = 30;
        for (int t = 0; t < n; t++) {
            BotOrders.Builder orders = BotOrders.builder();
            assertTrue(glide.engage(me, 100, ENEMY));
            boolean fire = cool <= 0 && glide.canTouch(me);
            if (fire) {
                glide.touch(orders, me, mover, moves);
                shots.add(t);
                cool = 16;
            } else {
                glide.move(orders, me, Math.max(0, cool), mover, moves, enemy);
            }
            List<Double> hit = new ArrayList<>();
            me = tick(me, orders.build(), hit);
            assertEquals(fire ? 1 : 0, hit.size(), "the wall is met on the ticks of the shots and on no other: tick " + t);
            if (fire) assertTrue(hit.get(0) > 2 && hit.get(0) <= WallGlide.TOUCH_SPEED, "at just over speed 2: " + hit);
            cool--;
        }
        return shots;
    }

    @Test
    @Tag("GLIDE-1")
    @DisplayName("from anywhere the body goes to a wall, and there every slide ends in a touch as the gun cools")
    void everyShotOnATouch() {
        double[][] starts = {{400, 200, 0, 0}, {120, 300, 1, 8}, {700, 260, 4, -8}, {250, 60, 3, 8}, {60, 560, 5, 0}, {740, 40, 2, 6}};
        for (double[] s : starts) {
            List<Integer> shots = play(at(s[0], s[1], s[2], s[3], 31), 300, PlanPublishTest.moveController());
            assertTrue(shots.size() >= 12, "shots: " + shots);
            for (int i = 1; i < shots.size(); i++) {
                assertTrue(shots.get(i) - shots.get(i - 1) <= 18, "a shot each time the gun cools: " + shots);
            }
        }
    }

    @Test
    @Tag("GLIDE-1")
    @DisplayName("on the way to its wall the body does not run into the wall at the end of that one, whatever bullets are in the air")
    void clearOfTheSideWalls() {
        java.util.Random dice = new java.util.Random(5);
        for (int i = 0; i < 60; i++) {
            MoveController moves = PlanPublishTest.moveController();
            moves.setCrowd(true);
            // Starts within 120 px of a corner, where a full-speed leg meets the side wall soonest.
            double x = 18 + dice.nextDouble() * 120;
            double y = 18 + dice.nextDouble() * 120;
            RobotState me = at(dice.nextBoolean() ? x : W - x, y, dice.nextDouble() * 2 * Math.PI, 0, 31);
            moves.addWave(PlanPublishTest.firingWave(ENEMY, me.location));
            moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(W - me.location.x, 400), me.location));
            play(me, 60, moves);
        }
    }

    @Test
    @Tag("GLIDE-1")
    @DisplayName("with bullets in the air the slides are priced and the touches go on")
    void withWaves() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        Point2D.Double me = new Point2D.Double(400, 19);
        moves.addWave(PlanPublishTest.firingWave(ENEMY, me));
        moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(700, 450), me));
        assertTrue(play(at(me.x, me.y, Math.PI / 2, 0, 31), 80, moves).size() >= 3);
    }

    @Test
    @Tag("GLIDE-1")
    @DisplayName("a slide keeps the engine's speeds, ends at speed 2 and touches at just over it, clear of the corners")
    void slidesKeepTheRules() {
        List<double[]> slides = WallGlide.slides(0, 16, 1, 30, W, new double[] {8, -8, 4, -4, 0}, WallGlide.FIRST_CHANGES);
        assertTrue(slides.size() > 10, "slides both near and far: " + slides.size());
        for (double[] v : slides) {
            assertEquals(17, v.length);
            double was = 0;
            double s = 30;
            for (int k = 0; k < 16; k++) {
                assertEquals(v[k], WallGlide.speed(was, v[k]), 1e-9, "a speed the engine gives");
                was = v[k];
                s += v[k];
                assertTrue(s >= 18, "inside the field");
            }
            assertEquals(2.0, Math.abs(was), 1e-9);
            assertEquals(WallGlide.TOUCH_SPEED, Math.abs(v[16]), 1e-9);
        }
    }

    @Test
    @Tag("GLIDE-1")
    @DisplayName("it takes hold only with the enemy far and energy to spend, and lets go when it comes near")
    void takesHoldAndLetsGo() {
        WallGlide glide = new WallGlide(W, H);
        RobotState me = at(400, 100, 0, 0, 1);
        assertFalse(glide.engage(me, 100, new Point2D.Double(400, 300)), "200 px is too near to take hold");
        assertTrue(glide.engage(me, 100, new Point2D.Double(400, 400)));
        assertTrue(glide.engage(me, 100, new Point2D.Double(400, 300)), "but not to stay");
        assertFalse(glide.engage(me, 100, new Point2D.Double(400, 240)));
        assertFalse(glide.engage(me, 4, new Point2D.Double(400, 400)), "too little energy");
        assertFalse(glide.canTouch(me));
    }
}
