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
    private static final double CAP = 1.5 * Math.asin(8.0 / 11.0);
    /** Nearer a wall than this, px, a step's place is worked out in full. */
    private static final double NEAR = 1e-6;
    private static final double STEP_SIN = Math.sin(STEP);
    private static final double STEP_COS = Math.cos(STEP);
    /** Every step's angle round the circle, added up one at a time. */
    private static final double[] STEPS = steps();

    private static double[] steps() {
        double[] at = new double[100];
        int n = 0;
        for (double a = STEP; a < Math.PI; a += STEP) at[n++] = a;
        return java.util.Arrays.copyOf(at, n);
    }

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
        return reaches(width, height, source.x, source.y, target.x, target.y, bulletSpeed);
    }

    /** {@link #reaches(double, double, Point2D.Double, Point2D.Double, double)} on plain numbers. */
    public static double[] reaches(double width, double height, double sx, double sy, double tx, double ty,
            double bulletSpeed) {
        double dx = tx - sx;
        double dy = ty - sy;
        double distance = Math.hypot(dx, dy);
        if (distance < 1.0 || bulletSpeed <= 8.5) {
            double open = Math.asin(8.0 / Math.max(8.5, bulletSpeed));
            return new double[] {open, open};
        }
        double r1 = 8.0 * distance / (bulletSpeed + 8.0);
        double r2 = 8.0 * distance / (bulletSpeed - 8.0);
        double radius = (r1 + r2) / 2.0;
        double bearing = Math.atan2(dx, dy);
        // The circle's centre lies on the source-target line, radius - r1 beyond the target.
        double cx = tx + Math.sin(bearing) * (radius - r1);
        double cy = ty + Math.cos(bearing) * (radius - r1);
        double base = Math.atan2(tx - cx, ty - cy);
        // The line from the source touches the circle this far round it. Up to there every step reaches further.
        double peak = Math.acos(8.0 / bulletSpeed);
        int late = 0;
        while (late < STEPS.length && STEPS[late] < peak - 2 * STEP) late++;
        double[] out = {0.001, 0.001};
        walk(width, height, sx, sy, cx, cy, radius, base, bearing, +1, late, out);
        walk(width, height, sx, sy, cx, cy, radius, base, bearing, -1, late, out);
        out[0] = Math.min(out[0], CAP);
        out[1] = Math.min(out[1], CAP);
        return out;
    }

    /**
     * Steps round the circle on one side until it leaves the field or the angle from the source falls. TIME-24:
     * the angle grows with each step before {@code late}, so only the last of those steps inside the field is
     * measured, and there a step is placed by turning the one before it, exactly only when an edge is close.
     */
    private static void walk(double width, double height, double sx, double sy, double cx, double cy,
            double radius, double base, double bearing, int side, int late, double[] out) {
        int from = late;
        boolean left = false;
        if (cx - radius < MARGIN + NEAR || cy - radius < MARGIN + NEAR || cx + radius > width - MARGIN - NEAR
            || cy + radius > height - MARGIN - NEAR) {
            double sin = Math.sin(base);
            double cos = Math.cos(base);
            for (int i = 0; i < late; i++) {
                double turned = sin * STEP_COS + side * cos * STEP_SIN;
                cos = cos * STEP_COS - side * sin * STEP_SIN;
                sin = turned;
                double x = cx + sin * radius;
                double y = cy + cos * radius;
                double room = Math.min(Math.min(x - MARGIN, y - MARGIN), Math.min(width - MARGIN - x, height - MARGIN - y));
                if (room > NEAR) continue;
                if (room > -NEAR) {
                    double ang = base + side * STEPS[i];
                    x = cx + Math.sin(ang) * radius;
                    y = cy + Math.cos(ang) * radius;
                    if (!(x < MARGIN || y < MARGIN || x > width - MARGIN || y > height - MARGIN)) continue;
                }
                from = i;
                left = true;
                break;
            }
        }
        double best = 0;
        for (int i = from; !left && i < STEPS.length; i++) {
            double a = STEPS[i];
            double ang = base + side * a;
            double x = cx + Math.sin(ang) * radius;
            double y = cy + Math.cos(ang) * radius;
            if (x < MARGIN || y < MARGIN || x > width - MARGIN || y > height - MARGIN) {
                left = i == from;
                break;
            }
            double off = normal(Math.atan2(x - sx, y - sy) - bearing);
            double mag = Math.abs(off);
            if (mag > best) best = mag;
            else if (mag < best - 1e-9 && a > 0.5) break;
            if (off < 0) out[0] = Math.max(out[0], mag); else out[1] = Math.max(out[1], mag);
        }
        if (left && from > 0) {
            // Out of the field with nothing measured: the step before was the furthest.
            double ang = base + side * STEPS[from - 1];
            double off = normal(Math.atan2(cx + Math.sin(ang) * radius - sx, cy + Math.cos(ang) * radius - sy) - bearing);
            double mag = Math.abs(off);
            if (off < 0) out[0] = Math.max(out[0], mag); else out[1] = Math.max(out[1], mag);
        }
    }

    private static double normal(double a) {
        while (a > Math.PI) a -= 2 * Math.PI;
        while (a < -Math.PI) a += 2 * Math.PI;
        return a;
    }
}
