package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.physics.Angles;
import hadur117.core.world.EnemyShot;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TIME-17, TIME-18: the melee speed cuts give the same doubles, bit for bit, as the arithmetic they replace. */
@Tag("TIME-17")
class MeleeExactCutsTest {

    @Test
    @DisplayName("TIME-17: the density's angle test folds exactly as normalRelativeAngle")
    void relativeMatchesNormalRelativeAngle() {
        Random r = new Random(16);
        double[] edges = {0.0, -0.0, Math.PI, -Math.PI, Angles.TWO_PI, -Angles.TWO_PI,
            Math.nextDown(Angles.TWO_PI), Math.nextUp(-Angles.TWO_PI), 3 * Math.PI, -7 * Math.PI,
            Double.NaN, Double.POSITIVE_INFINITY};
        for (double d : edges) same(Angles.normalRelativeAngle(d), FieldGun.relative(d));
        for (int i = 0; i < 1_000_000; i++) {
            double d = (r.nextDouble() * 4 - 2) * Angles.TWO_PI;
            same(Angles.normalRelativeAngle(d), FieldGun.relative(d));
        }
    }

    @Test
    @DisplayName("TIME-17: a virtual bullet's closest approach matches the point-built form")
    void closestApproachMatchesPointForm() {
        Random r = new Random(1600);
        for (int i = 0; i < 200_000; i++) {
            EnemyShot shot = new EnemyShot("e", new Point2D.Double(r.nextDouble() * 1000, r.nextDouble() * 1000),
                r.nextInt(200), 0.1 + r.nextDouble() * 2.9, r.nextInt(3));
            VirtualBullet b = new VirtualBullet(shot, VirtualBullet.Aim.LINEAR, (r.nextDouble() * 2 - 1) * 7);
            Point2D.Double p = new Point2D.Double(r.nextDouble() * 1000, r.nextDouble() * 1000);
            double from = r.nextInt(300) + r.nextDouble();
            double to = i % 50 == 0 ? from : from + r.nextDouble() * 20;
            same(pointForm(b, p, from, to), b.closestApproach(p, from, to));
        }
    }

    @Test
    @Tag("TIME-18")
    @DisplayName("TIME-18: the bullets' danger with the shares too small to count left out matches the full sum")
    void bulletRiskMatchesTheFullSum() {
        Random r = new Random(1800);
        for (int i = 0; i < 20_000; i++) {
            long now = 60 + r.nextInt(60);
            List<VirtualBullet> bullets = new ArrayList<>();
            int n = r.nextInt(40);
            EnemyShot shot = null;
            for (int k = 0; k < n; k++) {
                // A shot has several aims, one after the other.
                if (shot == null || r.nextInt(3) == 0) shot = new EnemyShot("e", new Point2D.Double(r.nextDouble() * 1000, r.nextDouble() * 1000),
                    now - r.nextInt(60), 0.1 + r.nextDouble() * 2.9, r.nextInt(5));
                // Weights from none to a direct hit, over many powers of two.
                double weight = r.nextInt(10) == 0 ? 0 : Math.pow(2, -r.nextInt(60)) * r.nextDouble();
                bullets.add(new VirtualBullet(shot, VirtualBullet.Aim.LINEAR, (r.nextDouble() * 2 - 1) * 7,
                    r.nextBoolean() ? 1 : weight));
            }
            Point2D.Double me = new Point2D.Double(r.nextDouble() * 1000, r.nextDouble() * 1000);
            ShotTerm term = new ShotTerm(bullets);
            for (int c = 0; c < 20; c++) {
                Point2D.Double p = new Point2D.Double(me.x + (r.nextDouble() - 0.5) * 600, me.y + (r.nextDouble() - 0.5) * 600);
                double full = fullSum(p, me, bullets, now);
                same(full, term.at(p, me, now));
                same(full, MinimumRiskMovement.bulletRisk(p, me, bullets, now));
            }
        }
    }

    /** The bullets' danger before TIME-18. */
    private static double fullSum(Point2D.Double p, Point2D.Double me, List<VirtualBullet> bullets, long now) {
        double travel = p.distance(me) / MinimumRiskMovement.TRAVEL_SPEED;
        double r = 0;
        for (VirtualBullet b : bullets) {
            double window = MinimumRiskMovement.HIT_WINDOW + b.shot.window;
            double arrive = now + travel;
            double d = b.closestApproach(p, Math.max(now, arrive - window), arrive + window);
            double damage = 4 * b.shot.power + Math.max(0, 2 * (b.shot.power - 1));
            double x = d / MinimumRiskMovement.HIT_RADIUS;
            r += b.weight * MinimumRiskMovement.BULLET_K * damage / 4.0 * Math.exp(-x * x);
        }
        return r;
    }

    /** The form before TIME-17. */
    private static double pointForm(VirtualBullet v, Point2D.Double p, double from, double to) {
        Point2D.Double a = v.position(from);
        Point2D.Double b = v.position(to);
        double dx = b.x - a.x, dy = b.y - a.y;
        double len2 = dx * dx + dy * dy;
        if (len2 == 0) return a.distance(p);
        double t = ((p.x - a.x) * dx + (p.y - a.y) * dy) / len2;
        t = Math.max(0, Math.min(1, t));
        return p.distance(a.x + t * dx, a.y + t * dy);
    }

    private static void same(double expected, double actual) {
        assertEquals(Double.doubleToRawLongBits(expected), Double.doubleToRawLongBits(actual),
            () -> expected + " v " + actual);
    }
}
