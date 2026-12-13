package hadur117.core.physics;

import java.awt.geom.Point2D;

/**
 * How much of the open-field escape range a target keeps once the walls are counted (MOVE-108).
 *
 * <p>A bot at distance d from a wave of bullet speed v can swing round the source on a circle of
 * radius (r1 + r2) / 2, where r1 = 8d / (v + 8) and r2 = 8d / (v - 8), through its own position. The
 * range it can reach in each direction ends where that circle leaves the legal-centre rectangle.
 * The share is the sum of the two reaches over twice the open-field maximum escape angle,
 * asin(8 / v), so it is 1 in open space and falls toward 0 as a wall closes one or both sides.</p>
 */
public final class EscapeRange {
    private static final double MARGIN = 18.0;
    private static final double STEP = 0.04;
    private static final double MIN_SHARE = 0.15;

    private EscapeRange() { }

    public static double share(double width, double height, Point2D.Double source, Point2D.Double target,
            double bulletSpeed) {
        if (target.distance(source) < 1.0 || bulletSpeed <= 8.5) return 1.0;
        double[] r = reaches(width, height, source, target, bulletSpeed);
        double share = (r[0] + r[1]) / (2.0 * Math.asin(8.0 / bulletSpeed));
        return Math.max(MIN_SHARE, Math.min(1.0, share));
    }

    /**
     * The in-field escape angles either side of the line from {@code source} to {@code target}.
     *
     * @return {counter-clockwise reach, clockwise reach}, each a positive angle in radians
     */
    public static double[] reaches(double width, double height, Point2D.Double source, Point2D.Double target,
            double bulletSpeed) {
        double dx = target.x - source.x;
        double dy = target.y - source.y;
        double distance = Math.hypot(dx, dy);
        double open = Math.asin(8.0 / Math.max(8.5, bulletSpeed));
        if (distance < 1.0 || bulletSpeed <= 8.5) return new double[] {open, open};
        double r1 = 8.0 * distance / (bulletSpeed + 8.0);
        double r2 = 8.0 * distance / (bulletSpeed - 8.0);
        double radius = (r1 + r2) / 2.0;
        double bearing = Math.atan2(dx, dy);
        // The circle's centre lies on the source-target line, radius - r1 beyond the target.
        double cx = target.x + Math.sin(bearing) * (radius - r1);
        double cy = target.y + Math.cos(bearing) * (radius - r1);
        double base = Math.atan2(target.x - cx, target.y - cy);
        double[] out = {0.001, 0.001};
        walk(width, height, source, cx, cy, radius, base, bearing, +1, out);
        walk(width, height, source, cx, cy, radius, base, bearing, -1, out);
        double cap = 1.5 * Math.asin(8.0 / 11.0);
        return new double[] {Math.min(out[0], cap), Math.min(out[1], cap)};
    }

    private static void walk(double width, double height, Point2D.Double source, double cx, double cy,
            double radius, double base, double bearing, int side, double[] out) {
        double best = 0;
        for (double a = STEP; a < Math.PI; a += STEP) {
            double ang = base + side * a;
            double x = cx + Math.sin(ang) * radius;
            double y = cy + Math.cos(ang) * radius;
            if (x < MARGIN || y < MARGIN || x > width - MARGIN || y > height - MARGIN) break;
            double off = normal(Math.atan2(x - source.x, y - source.y) - bearing);
            double mag = Math.abs(off);
            if (mag > best) best = mag;
            else if (mag < best - 1e-9 && a > 0.5) break;
            if (off < 0) out[0] = Math.max(out[0], mag); else out[1] = Math.max(out[1], mag);
        }
    }

    private static double normal(double a) {
        while (a > Math.PI) a -= 2 * Math.PI;
        while (a < -Math.PI) a += 2 * Math.PI;
        return a;
    }
}
