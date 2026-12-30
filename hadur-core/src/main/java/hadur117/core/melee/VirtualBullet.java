package hadur117.core.melee;

import hadur117.core.world.EnemyShot;
import hadur117.core.physics.DiaUtils;
import java.awt.geom.Point2D;

/**
 * One of the aims an opponent's recorded shot may have taken (MMOVE-3): a bullet from the
 * shot's source along {@link #heading}, flying at the shot's speed from its fire tick.
 */
public final class VirtualBullet {

    /** How the shooter is assumed to have aimed. */
    public enum Aim { HEAD_ON, LINEAR, LEARNED }

    public final EnemyShot shot;
    public final Aim aim;
    public final double heading;
    /** Its share of the shot's danger: 1 for MMOVE-3's two guesses; a learned aim's kernel weight (MMOVE-10). */
    public final double weight;
    /** The sine and cosine of {@link #heading}, worked out once for {@link #closestApproach} (TIME-17). */
    final double sin, cos;

    public VirtualBullet(EnemyShot shot, Aim aim, double heading) {
        this(shot, aim, heading, 1.0);
    }

    public VirtualBullet(EnemyShot shot, Aim aim, double heading, double weight) {
        this.shot = shot;
        this.aim = aim;
        this.heading = heading;
        this.weight = weight;
        this.sin = Math.sin(heading);
        this.cos = Math.cos(heading);
    }

    /** Where the bullet is at tick {@code time} (at the source before it was fired). */
    public Point2D.Double position(double time) {
        double flown = Math.max(0, time - shot.fireTime) * shot.speed();
        return DiaUtils.project(shot.source, heading, flown);
    }

    /** {@link #position(double)} written into {@code into} (TIME-12), with the same arithmetic. */
    public Point2D.Double position(double time, Point2D.Double into) {
        double flown = Math.max(0, time - shot.fireTime) * shot.speed();
        into.x = shot.source.x + Math.sin(heading) * flown;
        into.y = shot.source.y + Math.cos(heading) * flown;
        return into;
    }

    /**
     * Whether the bullet has flown past {@code p}, or left a field no larger than
     * {@code reach}, even if it was fired at the latest tick its shot's window allows.
     */
    public boolean passed(Point2D.Double p, long now, double reach) {
        double flown = Math.max(0, now - (shot.fireTime + shot.window)) * shot.speed();
        return flown > reach || flown > shot.source.distance(p) + 40;
    }

    /**
     * Shortest distance from {@code p} to the bullet's flight between ticks {@code from} and
     * {@code to}; the bullet moves in a straight line, so this is a point-to-segment distance.
     */
    public double closestApproach(Point2D.Double p, double from, double to) {
        // TIME-17: position(from) and position(to) with the heading's sine and cosine kept, and no
        // points built; the same arithmetic, so the same distance to the last bit.
        double speed = shot.speed();
        double fa = Math.max(0, from - shot.fireTime) * speed;
        double fb = Math.max(0, to - shot.fireTime) * speed;
        return closestApproachFlown(p, fa, fb);
    }

    /** As {@link #closestApproach}, between having flown {@code fa} and {@code fb} pixels. */
    double closestApproachFlown(Point2D.Double p, double fa, double fb) {
        double ax = shot.source.x + sin * fa, ay = shot.source.y + cos * fa;
        double bx = shot.source.x + sin * fb, by = shot.source.y + cos * fb;
        double dx = bx - ax, dy = by - ay;
        double len2 = dx * dx + dy * dy;
        if (len2 == 0) {
            double ex = p.x - ax, ey = p.y - ay;
            return Math.sqrt(ex * ex + ey * ey);
        }
        double t = ((p.x - ax) * dx + (p.y - ay) * dy) / len2;
        t = Math.max(0, Math.min(1, t));
        double ex = ax + t * dx - p.x, ey = ay + t * dy - p.y;
        return Math.sqrt(ex * ex + ey * ey);
    }

    /** The heading a linear-aiming shooter at {@code source} fires at a target moving in a straight line. */
    public static double linearHeading(Point2D.Double source, Point2D.Double target,
                                       double targetHeading, double targetVelocity,
                                       double bulletSpeed, double width, double height) {
        double x = target.x, y = target.y;
        for (int t = 1; t < 150; t++) {
            x = DiaUtils.limit(18, x + Math.sin(targetHeading) * targetVelocity, width - 18);
            y = DiaUtils.limit(18, y + Math.cos(targetHeading) * targetVelocity, height - 18);
            if (t * bulletSpeed >= source.distance(x, y)) break;
        }
        return DiaUtils.absoluteBearing(source, new Point2D.Double(x, y));
    }
}
