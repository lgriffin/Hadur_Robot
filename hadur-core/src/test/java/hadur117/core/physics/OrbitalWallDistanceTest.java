package hadur117.core.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.geom.Point2D;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TIME-21: the orbital wall distance is the number the 200-step walk gave, found without walking all of it. */
@Tag("TIME-21")
class OrbitalWallDistanceTest {

    /** The walk this release replaced, kept here as the reference. */
    private static double walk(BattleField f, Point2D.Double source, Point2D.Double target, double power, int direction) {
        double absBearing = DiaUtils.absoluteBearing(source, target);
        double distance = source.distance(target);
        double maxEscapeAngle = Math.asin(8.0 / (20.0 - 3.0 * power));
        double wallDistance = 2.0;
        for (int x = 0; x < 200; x++) {
            double testAngle = absBearing + direction * ((double) x / 100.0) * maxEscapeAngle;
            double testX = source.x + Math.sin(testAngle) * distance;
            double testY = source.y + Math.cos(testAngle) * distance;
            if (!f.rectangle.contains(testX, testY)) {
                wallDistance = (double) x / 100.0;
                break;
            }
        }
        return wallDistance;
    }

    private static void check(BattleField f, Point2D.Double s, Point2D.Double t, double power, int dir) {
        assertEquals(walk(f, s, t, power, dir), f.orbitalWallDistance(s, t, power, dir), 0.0,
            () -> "field " + f.width + "x" + f.height + " source " + s + " target " + t + " power " + power + " dir " + dir);
    }

    private static double pick(Random r, double lo, double hi) {
        int k = r.nextInt(10);
        if (k == 0) return lo;
        if (k == 1) return hi;
        if (k == 2) return lo + r.nextInt(3) - 1;
        if (k == 3) return hi + r.nextInt(3) - 1;
        if (k == 4) return lo - r.nextDouble() * 30;
        if (k == 5) return hi + r.nextDouble() * 30;
        return lo + r.nextDouble() * (hi - lo);
    }

    @Test
    @DisplayName("random sources and targets, on and past the walls, in the corners: the same value as the walk, bit for bit")
    void sameAsTheWalk() {
        Random r = new Random(19);
        double[][] sizes = {{800, 600}, {800, 800}, {1000, 1000}, {400, 400}, {1200, 700}, {64, 64}};
        for (double[] size : sizes) {
            BattleField f = new BattleField(size[0], size[1]);
            for (int i = 0; i < Integer.getInteger("wallIters", 60_000); i++) {
                Point2D.Double s = new Point2D.Double(pick(r, 18, size[0] - 18), pick(r, 18, size[1] - 18));
                Point2D.Double t;
                if (r.nextInt(4) == 0) {
                    // a target a round distance away on a chosen bearing, so the circle meets walls at known spots
                    double a = r.nextInt(8) * Math.PI / 4 + (r.nextInt(3) - 1) * 1e-9;
                    double d = 50 + r.nextInt(12) * 50;
                    t = new Point2D.Double(s.x + Math.sin(a) * d, s.y + Math.cos(a) * d);
                } else {
                    t = new Point2D.Double(pick(r, 18, size[0] - 18), pick(r, 18, size[1] - 18));
                }
                double power = r.nextInt(5) == 0 ? new double[] {0.1, 3.0, 1.0, 0.0}[r.nextInt(4)] : 0.1 + r.nextDouble() * 2.9;
                check(f, s, t, power, r.nextBoolean() ? 1 : -1);
            }
        }
    }

    @Test
    @DisplayName("source on the target, no orbit, a zero direction and a wall-grazing circle give the walk's answers")
    void degenerateCases() {
        BattleField f = new BattleField(800, 600);
        Point2D.Double p = new Point2D.Double(400, 300);
        check(f, p, p, 2.0, 1);
        check(f, p, new Point2D.Double(400, 300.0000001), 2.0, -1);
        check(f, p, new Point2D.Double(0, 0), 2.0, 1);
        check(f, new Point2D.Double(18, 18), new Point2D.Double(18, 18), 1.0, 1);
        check(f, new Point2D.Double(782, 582), new Point2D.Double(700, 500), 3.0, -1);
        // tangent circles: the circle just touches the west wall line x = 18
        check(f, new Point2D.Double(118, 300), new Point2D.Double(118, 400), 2.0, 1);
        check(f, new Point2D.Double(118, 300), new Point2D.Double(118, 200), 2.0, -1);
        check(f, new Point2D.Double(118.0000001, 300), new Point2D.Double(118, 400), 2.0, 1);
        check(f, new Point2D.Double(400, 300), new Point2D.Double(400, 400), 2.0, 0);
    }
}
