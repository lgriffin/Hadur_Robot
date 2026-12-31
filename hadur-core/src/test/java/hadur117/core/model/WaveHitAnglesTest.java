package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TIME-24: the angles a wave sweeps on us, found without an arctangent for every point. */
@Tag("TIME-24")
class WaveHitAnglesTest {
    private static final BattleField FIELD = new BattleField(800, 600);
    private static final MovementPredictor PREDICTOR = new MovementPredictor(FIELD);

    @Test
    @DisplayName("TIME-24: the swept span is that of every crossing's bearing, bit for bit, the source close by included")
    void spanMatchesEveryBearing() {
        Random r = new Random(24);
        int crossed = 0;
        for (int i = 0; i < 60_000; i++) {
            Point2D.Double source = new Point2D.Double(300 + 200 * r.nextDouble(), 200 + 200 * r.nextDouble());
            // From inside our own body's width to across the field; every eighth due south, where bearings wrap.
            double gap = i % 3 == 0 ? 60 * r.nextDouble() : 30 + 250 * r.nextDouble();
            double way = i % 8 == 0 ? Math.PI + 0.05 * r.nextGaussian() : 2 * Math.PI * r.nextDouble();
            Point2D.Double at = DiaUtils.project(source, way, gap);
            Wave w = new Wave("", source, at, 0, 100, 0.1 + 2.9 * r.nextDouble(), 0, 0, 1, FIELD, PREDICTOR);
            long tick = 100 + Math.max(0, (long) (gap / w.bulletSpeed()) - 2);
            List<RobotState> path = new ArrayList<>();
            for (int t = 0; t < 5; t++) {
                path.add(RobotState.newBuilder().setLocation(new Point2D.Double(at.x + 7 * t * r.nextDouble(), at.y - 6 * t))
                    .setTime(tick + t).build());
            }
            Wave.Intersection quick = w.preciseIntersection(path);
            double[] full = full(w, path);
            if (full == null) {
                assertNull(quick);
                continue;
            }
            crossed++;
            assertEquals((full[0] + full[1]) / 2, quick.angle, 0.0);
            assertEquals(full[1] - (full[0] + full[1]) / 2, quick.bandwidth, 0.0);
            // Gone on from halfway, as a second leg goes on from a first.
            Wave.HitAngles first = new Wave.HitAngles();
            for (RobotState s : path.subList(0, 2)) w.cross(first, s.location.x, s.location.y, s.time);
            Wave.HitAngles both = new Wave.HitAngles();
            both.from(first);
            for (RobotState s : path.subList(2, 5)) w.cross(both, s.location.x, s.location.y, s.time);
            assertEquals(quick.angle, both.span().angle, 0.0);
            assertEquals(quick.bandwidth, both.span().bandwidth, 0.0);
        }
        assertTrue(crossed > 40_000, "crossed " + crossed);
    }

    /** The least and the greatest bearing of every corner in the ring and every place its circles cross a side. */
    private static double[] full(Wave w, List<RobotState> path) {
        double[] span = null;
        double first = 0;
        for (RobotState s : path) {
            double inner = w.bulletSpeed() * (s.time - w.fireTime);
            double outer = w.bulletSpeed() * (s.time - w.fireTime + 1);
            List<Point2D.Double> hits = new ArrayList<>();
            for (Point2D.Double c : s.botCorners()) {
                double far = c.distance(w.sourceLocation);
                if (far <= outer && far >= inner) hits.add(c);
            }
            for (Line2D.Double side : s.botSides()) {
                for (double radius : new double[] {inner, outer}) {
                    double dx = side.x2 - side.x1;
                    double dy = side.y2 - side.y1;
                    double fx = side.x1 - w.sourceLocation.x;
                    double fy = side.y1 - w.sourceLocation.y;
                    double a = dx * dx + dy * dy;
                    double b = 2 * (fx * dx + fy * dy);
                    double c = fx * fx + fy * fy - radius * radius;
                    double under = b * b - 4 * a * c;
                    if (under < 0) continue;
                    double root = Math.sqrt(under);
                    double t1 = (-b - root) / (2 * a);
                    double t2 = (-b + root) / (2 * a);
                    if (t1 >= 0 && t1 <= 1) hits.add(new Point2D.Double(side.x1 + t1 * dx, side.y1 + t1 * dy));
                    if (t2 >= 0 && t2 <= 1 && Math.abs(t2 - t1) > 1e-10) {
                        hits.add(new Point2D.Double(side.x1 + t2 * dx, side.y1 + t2 * dy));
                    }
                }
            }
            for (Point2D.Double p : hits) {
                double angle = Math.atan2(p.x - w.sourceLocation.x, p.y - w.sourceLocation.y);
                if (span == null) {
                    first = angle;
                    span = new double[] {angle, angle};
                }
                angle = DiaUtils.normalizeAngle(angle, first);
                span[0] = Math.min(span[0], angle);
                span[1] = Math.max(span[1], angle);
            }
        }
        return span;
    }
}
