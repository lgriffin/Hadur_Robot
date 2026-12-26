package hadur117.core.melee;

import java.awt.geom.Point2D;
import java.util.List;

/**
 * TIME-18: the virtual bullets' danger (MMOVE-3) at many points on one tick. It returns the sum
 * {@link MinimumRiskMovement#bulletRisk} always has, to the last bit, but leaves out a bullet
 * whose share is too small to move that sum: a double keeps 53 bits, so adding less than half
 * of a sum's last place gives the same sum back.
 */
final class ShotTerm {

    private static final double LN2 = Math.log(2);
    private static final double RADIUS2 = MinimumRiskMovement.HIT_RADIUS * MinimumRiskMovement.HIT_RADIUS;

    private final int n;
    private final VirtualBullet[] bullet;
    /** Per bullet: its source, its heading's sine and cosine, its speed and fire tick. */
    private final double[] sx, sy, sin, cos, speed, fired;
    /** Per bullet: the ticks either side of arriving that count, what a direct hit adds, and that number's exponent. */
    private final double[] window, full;
    private final int[] exponent;

    ShotTerm(List<VirtualBullet> bullets) {
        n = bullets.size();
        bullet = new VirtualBullet[n];
        sx = new double[n];
        sy = new double[n];
        sin = new double[n];
        cos = new double[n];
        speed = new double[n];
        fired = new double[n];
        window = new double[n];
        full = new double[n];
        exponent = new int[n];
        for (int i = 0; i < n; i++) {
            VirtualBullet b = bullets.get(i);
            bullet[i] = b;
            sx[i] = b.shot.source.x;
            sy[i] = b.shot.source.y;
            sin[i] = b.sin;
            cos[i] = b.cos;
            speed[i] = b.shot.speed();
            fired[i] = b.shot.fireTime;
            window[i] = MinimumRiskMovement.HIT_WINDOW + b.shot.window;
            double damage = 4 * b.shot.power + Math.max(0, 2 * (b.shot.power - 1));
            full[i] = b.weight * MinimumRiskMovement.BULLET_K * damage / 4.0;
            exponent[i] = Math.getExponent(full[i]);
        }
    }

    /** The danger at {@code p}, driving there from {@code me} at tick {@code now}. */
    double at(Point2D.Double p, Point2D.Double me, long now) {
        if (n == 0) return 0;
        double arrive = now + p.distance(me) / MinimumRiskMovement.TRAVEL_SPEED;
        double r = 0;
        int re = Math.getExponent(r);
        double fa = 0, fb = 0;
        for (int i = 0; i < n; i++) {
            // How far the shot has flown when the window opens and closes; the same for all of a shot's aims.
            if (i == 0 || bullet[i].shot != bullet[i - 1].shot) {
                fa = Math.max(0, Math.max(now, arrive - window[i]) - fired[i]) * speed[i];
                fb = Math.max(0, arrive + window[i] - fired[i]) * speed[i];
            }
            // The squared distance from p to the stretch flown, across the heading and along it.
            // It carries a rounding error, so it only decides what to skip, with a bit in hand.
            double dx = p.x - sx[i], dy = p.y - sy[i];
            double across = dx * cos[i] - dy * sin[i];
            double along = dx * sin[i] + dy * cos[i];
            double miss = Math.max(0, Math.max(fa - along, along - fb));
            // full < 2^(e+1) and half the last place of r is 2^(re-53): past this distance the
            // share is under half of that again, and r + share == r.
            if (across * across + miss * miss > (exponent[i] - re + 55) * LN2 * RADIUS2) continue;
            double x = bullet[i].closestApproachFlown(p, fa, fb) / MinimumRiskMovement.HIT_RADIUS;
            r += full[i] * Math.exp(-x * x);
            re = Math.getExponent(r);
        }
        return r;
    }
}
