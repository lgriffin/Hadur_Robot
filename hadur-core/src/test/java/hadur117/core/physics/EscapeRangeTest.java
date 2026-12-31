package hadur117.core.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.geom.Point2D;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-108: the in-field escape share. */
class EscapeRangeTest {

    @Test
    void openFieldKeepsTheWholeRange() {
        double share = EscapeRange.share(2000, 2000, new Point2D.Double(1000, 1400), new Point2D.Double(1000, 1000), 14);
        assertEquals(1.0, share, 0.06);
    }

    @Test
    void aWallBesideUsCutsTheRange() {
        double open = EscapeRange.share(800, 600, new Point2D.Double(400, 550), new Point2D.Double(400, 300), 14);
        double wall = EscapeRange.share(800, 600, new Point2D.Double(400, 550), new Point2D.Double(25, 60), 14);
        assertTrue(wall < open - 0.1, "wall " + wall + " open " + open);
        assertTrue(wall >= 0.15);
    }

    @Test
    @Tag("TIME-24")
    @DisplayName("TIME-24: the reaches are those of the walk that measures every step, bit for bit, walls and corners included")
    void reachesMatchTheFullWalk() {
        Random r = new Random(24);
        for (int i = 0; i < 200_000; i++) {
            Point2D.Double source = new Point2D.Double(18 + r.nextDouble() * 764, 18 + r.nextDouble() * 564);
            // Half the targets are close, as in a charge; some sit on a wall.
            double off = i % 2 == 0 ? 1 + r.nextDouble() * 150 : 800;
            Point2D.Double target = new Point2D.Double(
                Math.max(18, Math.min(782, source.x + (2 * r.nextDouble() - 1) * off)),
                Math.max(18, Math.min(582, source.y + (2 * r.nextDouble() - 1) * off)));
            double speed = i % 7 == 0 ? 8 + r.nextDouble() * 2 : 11 + r.nextDouble() * 8.7;
            double[] full = full(800, 600, source, target, speed);
            double[] quick = EscapeRange.reaches(800, 600, source, target, speed);
            assertEquals(full[0], quick[0], 0.0, () -> source + " " + target + " " + speed);
            assertEquals(full[1], quick[1], 0.0, () -> source + " " + target + " " + speed);
        }
    }

    /** Every step of both walks measured. */
    private static double[] full(double width, double height, Point2D.Double source, Point2D.Double target, double speed) {
        double distance = Math.hypot(target.x - source.x, target.y - source.y);
        double open = Math.asin(8.0 / Math.max(8.5, speed));
        if (distance < 1.0 || speed <= 8.5) return new double[] {open, open};
        double near = 8.0 * distance / (speed + 8.0);
        double radius = (near + 8.0 * distance / (speed - 8.0)) / 2.0;
        double bearing = Math.atan2(target.x - source.x, target.y - source.y);
        double cx = target.x + Math.sin(bearing) * (radius - near);
        double cy = target.y + Math.cos(bearing) * (radius - near);
        double base = Math.atan2(target.x - cx, target.y - cy);
        double[] out = {0.001, 0.001};
        for (int side = 1; side >= -1; side -= 2) {
            double best = 0;
            for (double a = 0.04; a < Math.PI; a += 0.04) {
                double x = cx + Math.sin(base + side * a) * radius;
                double y = cy + Math.cos(base + side * a) * radius;
                if (x < 18 || y < 18 || x > width - 18 || y > height - 18) break;
                double off = Math.atan2(x - source.x, y - source.y) - bearing;
                while (off > Math.PI) off -= 2 * Math.PI;
                while (off < -Math.PI) off += 2 * Math.PI;
                double size = Math.abs(off);
                if (size > best) best = size;
                else if (size < best - 1e-9 && a > 0.5) break;
                int way = off < 0 ? 0 : 1;
                out[way] = Math.max(out[way], size);
            }
        }
        double cap = 1.5 * Math.asin(8.0 / 11.0);
        return new double[] {Math.min(out[0], cap), Math.min(out[1], cap)};
    }
}
