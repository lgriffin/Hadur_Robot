package hadur117.ref.wave;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.ref.game.PredictState;
import hadur117.ref.utils.Geom;
import hadur117.ref.utils.MathUtils;
import hadur117.ref.utils.Range;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * The wave's intersection with a bot makes no object on the way (it ran for every simulated tick of every
 * search node, and the garbage it made was what the collector's pauses were counting). This holds the earlier
 * version, which built a Point2D for every corner and intercept, and requires the same status and the same
 * range to the last bit on a few hundred thousand random waves and bots.
 */
class WaveFoamTest {

    /** The version before the change, verbatim apart from taking the wave's numbers as arguments. */
    private static Wave.Foam before(Point2D.Double source, long fireTime, double speed, double absoluteBearing,
                                    PredictState state) {
        double radius = (state.gameTime - fireTime) * speed;
        double nextRadius = radius + speed;
        double distance = state.location.distance(source);

        if (radius <= 0) {
            return new Wave.Foam(Wave.MIDAIR, null);
        }
        if (nextRadius < distance - Geom.MAX_BOT_HALF_WIDTH) {
            return new Wave.Foam(Wave.MIDAIR, null);
        }
        if (radius > distance + Geom.MAX_BOT_HALF_WIDTH) {
            return new Wave.Foam(Wave.PASSED, null);
        }

        double[] radiusSq_nextRadiusSq = new double[] {MathUtils.sqr(radius), MathUtils.sqr(nextRadius)};
        double[] yBounds = new double[] {state.location.y - 18, state.location.y + 18};
        double[] xBounds = new double[] {state.location.x - 18, state.location.x + 18};
        ArrayList<Point2D.Double> intercepts = new ArrayList<>();
        double maxCornerDistanceSq = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                Point2D.Double corner = new Point2D.Double(xBounds[i], yBounds[j]);
                double cornerDistance = corner.distanceSq(source);
                if (cornerDistance >= radiusSq_nextRadiusSq[0] && cornerDistance <= radiusSq_nextRadiusSq[1]) {
                    intercepts.add(corner);
                }
                if (cornerDistance > maxCornerDistanceSq) {
                    maxCornerDistanceSq = cornerDistance;
                }
            }
        }

        if (radius > Math.sqrt(maxCornerDistanceSq)) {
            return new Wave.Foam(Wave.PASSED, null);
        }

        for (int beforeTick = 0; beforeTick < 2; beforeTick++) {
            double radiusSq = radiusSq_nextRadiusSq[beforeTick];
            for (double y : yBounds) {
                for (double x : Geom.getXIntercepts(source, radiusSq, y)) {
                    if (MathUtils.inBounds(x, xBounds)) {
                        intercepts.add(new Point2D.Double(x, y));
                    }
                }
            }
            for (double x : xBounds) {
                for (double y : Geom.getYIntercepts(source, radiusSq, x)) {
                    if (MathUtils.inBounds(y, yBounds)) {
                        intercepts.add(new Point2D.Double(x, y));
                    }
                }
            }
        }

        if (intercepts.isEmpty()) {
            return new Wave.Foam(Wave.MIDAIR, null);
        }

        Range range = new Range();
        for (Point2D.Double intercept : intercepts) {
            range.update(Geom.offset(source, intercept, absoluteBearing));
        }
        return new Wave.Foam(nextRadius > Math.sqrt(maxCornerDistanceSq) ? Wave.WILL_PASS_THIS_TICK : Wave.BREAKING,
            range);
    }

    @Test
    void sameStatusAndSameRangeToTheLastBit() {
        Random rnd = new Random(20261228L);
        int ranges = 0;
        int[] statuses = new int[4];
        for (int n = 0; n < 400_000; n++) {
            Point2D.Double source = new Point2D.Double(18 + rnd.nextDouble() * 764, 18 + rnd.nextDouble() * 564);
            long fireTime = rnd.nextInt(2000);
            double power = 0.1 + rnd.nextDouble() * 2.9;
            double speed = 20 - 3 * power;
            double bearing = (rnd.nextDouble() - 0.5) * 2 * Math.PI;
            Point2D.Double at;
            if (rnd.nextInt(3) == 0) {
                // near the wave's own front, so the corner and the edge cases come up often
                double d = (rnd.nextInt(60) * speed) + rnd.nextDouble() * speed;
                double h = rnd.nextDouble() * 2 * Math.PI;
                at = new Point2D.Double(source.x + Math.sin(h) * d, source.y + Math.cos(h) * d);
            } else {
                at = new Point2D.Double(18 + rnd.nextDouble() * 764, 18 + rnd.nextDouble() * 564);
            }
            long time = fireTime + rnd.nextInt(80);
            PredictState state = new PredictState(at, rnd.nextDouble() * 6, rnd.nextInt(17) - 8, time);
            Wave.Foam a = before(source, fireTime, speed, bearing, state);
            Wave.Foam b = Wave.foam(source, fireTime, speed, bearing, state);
            assertEquals(a.status, b.status, "status at " + n);
            statuses[a.status]++;
            if (a.hitOffsetRange == null) {
                assertEquals(null, b.hitOffsetRange);
            } else {
                ranges++;
                assertEquals(Double.doubleToLongBits(a.hitOffsetRange.start), Double.doubleToLongBits(b.hitOffsetRange.start));
                assertEquals(Double.doubleToLongBits(a.hitOffsetRange.end), Double.doubleToLongBits(b.hitOffsetRange.end));
            }
        }
        assertTrue(ranges > 5_000, "too few waves reached the precise path: " + ranges);
        assertTrue(statuses[Wave.BREAKING] > 1_000 && statuses[Wave.WILL_PASS_THIS_TICK] > 500,
            "the test must reach breaking and passing waves: " + java.util.Arrays.toString(statuses));
    }
}
