package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** ORBIT-1 to ORBIT-3: the shape of the drive round the enemy. */
class OrbitShapeTest {

    private static final BattleField FIELD = new BattleField(800, 600);
    private static final MovementPredictor PREDICTOR = new MovementPredictor(FIELD);
    private static final OrbitShape SHAPE = new OrbitShape(FIELD);

    private static RobotState at(double x, double y, double heading, double velocity) {
        return RobotState.newBuilder().setLocation(new Point2D.Double(x, y)).setHeading(heading)
            .setVelocity(velocity).setTime(0).build();
    }

    @Test
    @Tag("ORBIT-1")
    @DisplayName("in the open the heading is the tangent turned away by (650 - range) / 650, on either side, and plain beyond 650")
    void retreatAngle() {
        Point2D.Double enemy = new Point2D.Double(400, 300);
        // 130 px south of the enemy: away is south, the retreat 0.8 rad.
        RobotState near = at(400, 170, 0, 0);
        assertEquals(Math.PI + (Math.PI / 2 - 0.8), SHAPE.heading(near, 1, enemy, 1.0, false), 1e-9);
        assertEquals(Math.PI - (Math.PI / 2 - 0.8), SHAPE.heading(near, -1, enemy, 1.0, false), 1e-9);
        // The scale steepens it.
        assertEquals(Math.PI + (Math.PI / 2 - 1.2), SHAPE.heading(near, 1, enemy, 1.5, false), 1e-9);
        // Beyond 650 px nothing pulls inward: the plain tangent. A wide field keeps the walls out of it.
        OrbitShape wide = new OrbitShape(new BattleField(5000, 5000));
        Point2D.Double far = new Point2D.Double(2500, 3300);
        assertEquals(3 * Math.PI / 2, wide.heading(at(2500, 2500, 0, 0), 1, far, 1.0, false), 1e-9);
    }

    @Test
    @Tag("ORBIT-2")
    @DisplayName("the long look swings a heading whose point 150 px on is within 25 px of a wall, the orbit's way")
    void longLook() {
        // Driving east 160 px from the east wall: too far for the turning circle to matter, near enough for the look.
        Point2D.Double enemy = new Point2D.Double(640, 500);
        RobotState me = at(640, 300, 0, 0);
        double plain = SHAPE.heading(me, -1, enemy, 0.0, false);
        double looked = SHAPE.heading(me, -1, enemy, 0.0, true);
        assertEquals(Math.PI / 2, plain, 1e-9, "counter-clockwise below the enemy is due east");
        double px = me.location.x + Math.sin(looked) * OrbitShape.STICK;
        assertTrue(px <= 800 - OrbitShape.STICK_ROOM + 1e-9, "the point ahead has its room");
        assertTrue(looked < plain, "swung counter-clockwise, the orbit's way");
    }

    @Test
    @Tag("ORBIT-3")
    @DisplayName("driven from 3,000 random states with reversals and stops, the body meets no wall and is not held in a corner")
    void noWallAndNoCorner() {
        Random r = new Random(11);
        long late = 0;
        long slow = 0;
        long counted = 0;
        for (int n = 0; n < 3000; n++) {
            // Start clear enough of the walls that the state is one the shape could have driven into.
            RobotState s = at(140 + r.nextDouble() * 520, 140 + r.nextDouble() * 320, r.nextDouble() * 2 * Math.PI,
                r.nextDouble() * 16 - 8);
            Point2D.Double enemy = place(r, s.location);
            int direction = r.nextBoolean() ? 1 : -1;
            double lean = r.nextBoolean() ? 1.0 : 1.5;
            boolean stick = false;
            double cap = 8;
            int steady = 0;
            double run = 0;
            for (int t = 0; t < 200; t++) {
                if (r.nextInt(30) == 0) {
                    direction = -direction;
                    steady = 0;
                }
                if (r.nextInt(40) == 0) {
                    cap = cap == 8 ? 0 : 8;
                    steady = 0;
                }
                if (r.nextInt(50) == 0) {
                    enemy = place(r, s.location);
                    steady = 0;
                }
                double go = SHAPE.heading(s, direction, enemy, lean, stick);
                assertTrue(Math.abs(SHAPE.turn(s, go)) <= OrbitShape.turnLimit(s.velocity) + 1e-12);
                RobotState q = PREDICTOR.nextLocation(s, cap, go, true);
                double x = q.location.x;
                double y = q.location.y;
                if (Math.min(Math.min(x, y), Math.min(800 - x, 600 - y)) < 18.0) late++;
                if (cap == 8) {
                    if (steady == 0) run = 0;
                    steady++;
                    run += Math.abs(q.velocity);
                    if (steady == 40) {
                        counted++;
                        if (run < 160) slow++;
                        steady = 0;
                    }
                }
                s = q;
            }
        }
        assertEquals(0, late, "ticks with our centre nearer a wall than the body allows");
        assertTrue(slow * 50 <= counted, "stretches of 40 ticks at under half speed: " + slow + " of " + counted);
    }

    @Test
    @Tag("ORBIT-4")
    @DisplayName("looking a step on, long runs along the walls brake at most half as often, and the body still meets no wall")
    void earlyTurnKeepsSpeed() {
        OrbitShape early = new OrbitShape(FIELD);
        early.setEarly(true);
        int[] now = brakes(SHAPE);
        int[] soon = brakes(early);
        assertEquals(0, soon[1], "ticks with our centre nearer a wall than the body allows");
        assertTrue(soon[0] * 2 <= now[0], "ticks braking " + soon[0] + " v " + now[0]);
    }

    @Test
    @Tag("ORBIT-4")
    @DisplayName("from a corner, standing or at full speed, the look a step on brakes less and comes no nearer the walls")
    void earlyTurnFromCorners() {
        OrbitShape early = new OrbitShape(FIELD);
        early.setEarly(true);
        int[] now = corners(SHAPE);
        int[] soon = corners(early);
        assertTrue(soon[0] < now[0], "ticks braking " + soon[0] + " v " + now[0]);
        assertTrue(soon[1] <= now[1], "ticks too near a wall " + soon[1] + " v " + now[1]);
    }

    @Test
    @Tag("ORBIT-4")
    @DisplayName("switched off again, every heading is the shape's own")
    void earlyOffIsAsShipped() {
        OrbitShape off = new OrbitShape(FIELD);
        off.setEarly(true);
        off.setEarly(false);
        Random r = new Random(7);
        for (int n = 0; n < 5000; n++) {
            RobotState s = at(18 + r.nextDouble() * 764, 18 + r.nextDouble() * 564, r.nextDouble() * 2 * Math.PI,
                r.nextDouble() * 16 - 8);
            Point2D.Double enemy = place(r, s.location);
            int direction = r.nextBoolean() ? 1 : -1;
            boolean stick = r.nextBoolean();
            assertEquals(SHAPE.heading(s, direction, enemy, 1.0, stick), off.heading(s, direction, enemy, 1.0, stick), 0.0);
        }
    }

    /** Runs of 60 ticks from within 100 px of a corner: ticks braking, and ticks too near a wall. */
    private static int[] corners(OrbitShape shape) {
        Random r = new Random(9);
        int braking = 0;
        int late = 0;
        for (int n = 0; n < 600; n++) {
            double x0 = 20 + r.nextDouble() * 80;
            double y0 = 20 + r.nextDouble() * 80;
            RobotState s = at(r.nextBoolean() ? x0 : 800 - x0, r.nextBoolean() ? y0 : 600 - y0,
                r.nextDouble() * 2 * Math.PI, (r.nextInt(3) - 1) * 8);
            Point2D.Double enemy = place(r, s.location);
            int direction = r.nextBoolean() ? 1 : -1;
            for (int t = 0; t < 60; t++) {
                RobotState q = PREDICTOR.nextLocation(s, 8, shape.heading(s, direction, enemy, 1.0, false), true);
                double x = q.location.x;
                double y = q.location.y;
                if (Math.min(Math.min(x, y), Math.min(800 - x, 600 - y)) < 18.0) late++;
                if (Math.abs(q.velocity) < Math.abs(s.velocity) - 1e-9) braking++;
                s = q;
            }
        }
        return new int[] {braking, late};
    }

    /** Runs at full speed round enemies 300 px off or more: ticks braking once under way, and ticks too near a wall. */
    private static int[] brakes(OrbitShape shape) {
        Random r = new Random(5);
        int braking = 0;
        int late = 0;
        for (int n = 0; n < 500; n++) {
            RobotState s = at(140 + r.nextDouble() * 520, 140 + r.nextDouble() * 320, r.nextDouble() * 2 * Math.PI, 0);
            Point2D.Double enemy;
            do {
                enemy = place(r, s.location);
            } while (enemy.distance(s.location) < 300);
            int direction = r.nextBoolean() ? 1 : -1;
            int since = 0;
            for (int t = 0; t < 200; t++, since++) {
                if (r.nextInt(30) == 0) {
                    direction = -direction;
                    since = 0;
                }
                RobotState q = PREDICTOR.nextLocation(s, 8, shape.heading(s, direction, enemy, 1.0, false), true);
                double x = q.location.x;
                double y = q.location.y;
                if (Math.min(Math.min(x, y), Math.min(800 - x, 600 - y)) < 18.0) late++;
                if (since > 8 && Math.abs(q.velocity) < Math.abs(s.velocity) - 1e-9) braking++;
                s = q;
            }
        }
        return new int[] {braking, late};
    }

    private static Point2D.Double place(Random r, Point2D.Double from) {
        Point2D.Double p;
        do {
            p = new Point2D.Double(18 + r.nextDouble() * 764, 18 + r.nextDouble() * 564);
        } while (p.distance(from) < 80);
        return p;
    }
}
