package hadur117.core.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.geom.Point2D;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * Pins the numbers {@link DiaUtils} and {@link BattleField#wallSmoothing} return for a fixed set of seeded
 * inputs. The expected folds were taken from the code these two classes had before they were rewritten, so
 * a change that moves any result by one bit fails here.
 */
class RewriteSameOutputTest {
    private static final long DIA_FOLD = -6478714079889715085L;
    private static final long WALL_FOLD = 4224364340099917387L;

    static long mix(long h, double v) { return (h * 1000003L) ^ Double.doubleToRawLongBits(v == v ? v : Double.NaN); }

    static long diaFold() {
        Random r = new Random(20261231L);
        long h = 17;
        for (int i = 0; i < 20000; i++) {
            double x = (r.nextDouble() - .5) * 2000, y = (r.nextDouble() - .5) * 2000;
            double z = (r.nextDouble() - .5) * 20, w = (r.nextDouble() - .5) * 2000;
            Point2D.Double p = new Point2D.Double(x, y), q = new Point2D.Double(w, z * 50);
            Point2D.Double a = DiaUtils.project(p, z, w), b = DiaUtils.project(p, Math.sin(z), Math.cos(z), w);
            h = mix(mix(mix(mix(h, a.x), a.y), b.x), b.y);
            h = mix(h, DiaUtils.absoluteBearing(p, q));
            h = mix(h, DiaUtils.limit(x, y, w));
            h = h * 31 + DiaUtils.limit((int) x % 20, (int) y % 20, (int) w % 20);
            h = mix(h, DiaUtils.normalizeAngle(z * 40, w / 100));
            h = mix(h, DiaUtils.marginOfError(r.nextDouble(), 1 + r.nextInt(50)));
            h = mix(h, DiaUtils.round(x, r.nextInt(8)));
        }
        return h;
    }

    static long wallFold() {
        Random r = new Random(20261232L);
        long h = 19;
        for (int i = 0; i < 20000; i++) {
            double w = 100 + r.nextInt(1500), hgt = 100 + r.nextInt(1500);
            Point2D.Double p = new Point2D.Double(r.nextDouble() * w * 1.1 - w * .05, r.nextDouble() * hgt * 1.1 - hgt * .05);
            double ang = (r.nextDouble() - .5) * 14;
            int orient = r.nextBoolean() ? 1 : -1;
            double stick = r.nextInt(5) == 0 ? r.nextDouble() * 600 : r.nextDouble() * 200;
            h = mix(h, new BattleField(w, hgt).wallSmoothing(p, ang, orient, stick));
        }
        return h;
    }

    @Test
    void diaUtilsKeepsItsNumbers() {
        assertEquals(DIA_FOLD, diaFold());
    }

    @Test
    void wallSmoothingKeepsItsNumbers() {
        assertEquals(WALL_FOLD, wallFold());
    }
}
