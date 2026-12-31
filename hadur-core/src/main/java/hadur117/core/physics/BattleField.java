/*
 * Parts of this file are an altered version of code in Diamond 1.8.22 by Voidious (voidious.utils.BattleField). It is not the
 * original software, and it has been changed from it. The notice of the original follows.
 *
 * Copyright (c) 2009-2012 - Voidious
 *
 * This software is provided 'as-is', without any express or implied
 * warranty. In no event will the authors be held liable for any damages
 * arising from the use of this software.
 *
 * Permission is granted to anyone to use this software for any purpose,
 * including commercial applications, and to alter it and redistribute it
 * freely, subject to the following restrictions:
 *
 *    1. The origin of this software must not be misrepresented; you must not
 *    claim that you wrote the original software.
 *
 *    2. Altered source versions must be plainly marked as such, and must not be
 *    misrepresented as being the original software.
 *
 *    3. This notice may not be removed or altered from any source
 *    distribution.
 */
package hadur117.core.physics;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

/**
 * The battle field's walls, as seen by a robot's centre, and the geometry that depends on
 * them: clamping a point into the field, how far a target can move before a wall stops it
 * (two of the gun's and the surf's KNN features), and wall smoothing.
 *
 * <p>A robot is a 36 × 36 px square, so its centre can never come closer than 18 px to a
 * wall. {@link #rectangle} is the field shrunk by those 18 px on every side: the set of
 * legal centre positions. Every method here works on centres against that rectangle, not
 * on the field's own edges.</p>
 *
 * <p>Coordinates are Robocode's: the origin is the bottom-left corner, +y is north (up),
 * and angles are radians with 0 north and growing clockwise, so a point at angle {@code a}
 * and distance {@code d} from {@code p} is {@code (p.x + sin(a) d, p.y + cos(a) d)}.</p>
 *
 * <p>One instance is made per battle from the field size and shared by the movement
 * predictor, the waves, the guns, the surf and the melee brain. It is immutable.</p>
 */
public class BattleField {
    /**
     * Where a robot's centre can be: the field inset by half a robot (18 px) on every side,
     * in px. Note that {@link Rectangle2D#contains(double, double)} treats the top and right
     * edges as outside.
     */
    public final Rectangle2D.Double rectangle;
    /** The field's full width, in px. */
    public final double width;
    /** The field's full height, in px. */
    public final double height;

    /**
     * A field of the given size, as the engine reports it.
     *
     * @param width the field's width, in px
     * @param height the field's height, in px
     */
    public BattleField(double width, double height) {
        this.rectangle = new Rectangle2D.Double(18.0, 18.0, width - 36.0, height - 36.0);
        this.width = width;
        this.height = height;
    }

    /**
     * Clamps a point into the area a robot's centre can occupy, [18, width - 18] ×
     * [18, height - 18]. Used where a prediction ran through a wall (the precise escape
     * angle's end point, the melee's candidate points) and the answer must be a place a
     * robot could really be.
     *
     * @param p the point, in field coordinates (not modified)
     * @return a new point, {@code p} moved onto the nearest legal position if it was outside
     */
    public Point2D.Double translateToField(Point2D.Double p) {
        return new Point2D.Double(
            DiaUtils.limit(18.0, p.x, width - 18.0),
            DiaUtils.limit(18.0, p.y, height - 18.0));
    }

    /**
     * How far the target can orbit the source, at its current distance, before its centre
     * leaves the field: the gun and the surf read it as a KNN feature (a wave's
     * "wall distance" forward and reverse), so that a target pinned against a wall is not
     * expected to escape the way one in open field would.
     *
     * <p>The answer is in units of the classic maximum escape angle,
     * {@code asin(8 / bulletSpeed)}: the widest angle a target at full speed (8 px/tick) can
     * cover, seen from the source, before a bullet of this power reaches it. So 1.0 means the
     * wall is exactly one escape angle away along the orbit, and the value is directly
     * comparable with a guess factor. The circle is walked in steps of 1% of the escape
     * angle, up to 2 escape angles; 2.0 means no wall within that.</p>
     *
     * @param sourceLocation where the bullet is fired from
     * @param targetLocation the target's centre; its distance from the source is the orbit's radius
     * @param bulletPower the bullet's power, which sets its speed and so the escape angle
     * @param direction +1 to orbit clockwise, -1 counter-clockwise (a wave's orbit direction, or its reverse)
     * @return the wall's distance along the orbit, as a multiple of the escape angle, in [0, 2]
     */
    public double orbitalWallDistance(Point2D.Double sourceLocation,
            Point2D.Double targetLocation, double bulletPower, int direction) {
        double absBearing = DiaUtils.absoluteBearing(sourceLocation, targetLocation);
        double distance = sourceLocation.distance(targetLocation);
        // Classic maximum escape angle: the bullet covers the distance in d / v ticks, the
        // target 8 px a tick sideways at most, so the angle's sine is 8 / v. The bullet's
        // speed is 20 - 3 × power (Rules.getBulletSpeed, without its clamp).
        double maxEscapeAngle = Math.asin(8.0 / (20.0 - 3.0 * bulletPower));
        // Step 0 is the target itself: outside the field, the wall is at 0.
        if (outsideAt(0, sourceLocation, absBearing, distance, maxEscapeAngle, direction)) return 0.0;
        if (direction == 0 || !(distance > 1e-9)) return 2.0;
        // TIME-21: the circle crosses a wall only at the angles that solve the wall's equation, so the walk starts two
        // steps before the first of them instead of at step 1. Every step it skips lies on the inside of all four walls,
        // and the steps it tests use the same arithmetic as before, so the answer is the same one the 200-step walk gave.
        double first = firstCrossing(sourceLocation, absBearing, distance, maxEscapeAngle, direction);
        if (!(first < 203.0)) return 2.0;
        for (int x = Math.max(1, (int) Math.floor(first) - 2); x < 200; x++) {
            if (outsideAt(x, sourceLocation, absBearing, distance, maxEscapeAngle, direction)) return (double) x / 100.0;
        }
        return 2.0;
    }

    /** How far past tangent a circle may be and still count as meeting an edge: it costs a scan, never a wrong answer. */
    private static final double TANGENT = 1e-9;

    /** Whether the orbit's point at step {@code x} (hundredths of the escape angle) is outside the legal centre rectangle. */
    private boolean outsideAt(int x, Point2D.Double source, double absBearing, double distance,
            double maxEscapeAngle, int direction) {
        // A point on the circle round the source through the target, x hundredths of
        // an escape angle along the orbit.
        double testAngle = absBearing + direction * ((double) x / 100.0) * maxEscapeAngle;
        double testX = source.x + Math.sin(testAngle) * distance;
        double testY = source.y + Math.cos(testAngle) * distance;
        return !rectangle.contains(testX, testY);
    }

    /**
     * The smallest distance along the orbit, in hundredths of the escape angle, at which the circle round the source
     * through the target meets one of the rectangle's four edges; infinity when it meets none. The start is inside.
     */
    private double firstCrossing(Point2D.Double source, double absBearing, double distance, double maxEscapeAngle,
            int direction) {
        double best = Double.POSITIVE_INFINITY;
        double[] vertical = {rectangle.x, rectangle.x + rectangle.width};
        double[] horizontal = {rectangle.y, rectangle.y + rectangle.height};
        for (double edge : vertical) {
            double r = (edge - source.x) / distance;
            if (r < -1.0 - TANGENT || r > 1.0 + TANGENT) continue;
            double a = Math.asin(Math.max(-1.0, Math.min(1.0, r)));
            best = Math.min(best, stepsTo(a, absBearing, maxEscapeAngle, direction));
            best = Math.min(best, stepsTo(Math.PI - a, absBearing, maxEscapeAngle, direction));
        }
        for (double edge : horizontal) {
            double r = (edge - source.y) / distance;
            if (r < -1.0 - TANGENT || r > 1.0 + TANGENT) continue;
            double a = Math.acos(Math.max(-1.0, Math.min(1.0, r)));
            best = Math.min(best, stepsTo(a, absBearing, maxEscapeAngle, direction));
            best = Math.min(best, stepsTo(-a, absBearing, maxEscapeAngle, direction));
        }
        return best;
    }

    /** Hundredths of the escape angle from the target to the circle point at angle {@code theta}, going the orbit's way. */
    private static double stepsTo(double theta, double absBearing, double maxEscapeAngle, int direction) {
        double delta = direction * (theta - absBearing);
        double turn = 2.0 * Math.PI;
        double along = delta - turn * Math.floor(delta / turn);
        // A meeting at the start itself, or a hair behind it, is at step 0, not nearly a whole turn away.
        if (along > turn - 1e-6) along -= turn;
        return along / maxEscapeAngle * 100.0;
    }

    /**
     * Wall smoothing: bends a desired heading just enough that a robot driving along it
     * slides along a wall instead of running into it. Movement calls it on every heading it
     * is about to drive, so a surfing or orbiting robot turns smoothly along walls and never
     * loses speed (and energy) to a wall hit.
     *
     * <p>The test is a "stick" of length {@code wallStick} held out from the robot along the
     * heading. While the stick's tip is outside {@link #rectangle}, the heading is replaced
     * by one that points at the offending wall and then rotated away from it by exactly the
     * angle that puts the tip back on the wall line: if the robot is {@code adjacent} px from
     * the wall, a stick at angle θ from the wall's normal reaches {@code wallStick × cos θ}
     * toward it, so θ = {@code acos(adjacent / wallStick)}. A further 0.0005 rad keeps the tip
     * just inside. Near a corner the new heading can poke through the other wall, so the loop
     * repeats, at most 25 times. A robot already outside the rectangle (negative
     * {@code adjacent}) is steered back in, lengthening the stick if it is shorter than the
     * overshoot so that {@code acos} stays defined.</p>
     *
     * @param startLocation the robot's centre
     * @param startAngle the heading it wants to drive, in radians
     * @param orientation which way to rotate off a wall: +1 clockwise, -1 counter-clockwise
     *     (the direction the robot is orbiting in)
     * @param wallStick the stick's length, in px: longer turns off a wall sooner and more gently
     * @return the smoothed heading, in radians; {@code startAngle} unchanged when the robot
     *     is more than {@code wallStick} from both walls
     */
    public double wallSmoothing(Point2D.Double startLocation, double startAngle,
            int orientation, double wallStick) {
        // Ask, for each axis, how much room the start point has before the nearer edge of the
        // area a robot's centre can occupy.
        double roomX = roomToEdge(startLocation.x, width);
        double roomY = roomToEdge(startLocation.y, height);
        if (roomX > wallStick && roomY > wallStick) {
            return startAngle; // the stick cannot reach a wall whichever way it points
        }

        double heading = startAngle;
        double reach = wallStick;
        // Turn away from the worst wall until the tip is inside. A corner can need a second
        // wall, and the cap stops a pathological input from hanging the tick.
        for (int pass = 0; pass < 25; pass++) {
            double tipX = startLocation.x + Math.sin(heading) * reach;
            double tipY = startLocation.y + Math.cos(heading) * reach;
            double tipRoomX = roomToEdge(tipX, width);
            double tipRoomY = roomToEdge(tipY, height);
            if (tipRoomX >= 0 && tipRoomY >= 0) {
                break;
            }
            double normal; // compass heading that points straight at the wall
            double gap;    // how far the start point is from that wall
            if (tipRoomY < 0 && tipRoomY < tipRoomX) {
                normal = tipY < 18.0 ? Math.PI : 0.0;
                gap = roomY;
            } else if (tipRoomX < 0 && tipRoomX <= tipRoomY) {
                normal = tipX < 18.0 ? 3.0 * Math.PI / 2.0 : Math.PI / 2.0;
                gap = roomX;
            } else {
                break;
            }
            if (gap < 0 && -gap > reach) {
                reach += -gap; // already past the wall: lengthen the stick so it can turn back in
            }
            heading = normal + turnOffWall(gap, reach, orientation);
        }
        return heading;
    }

    /** Room between {@code pos} and the nearer legal-centre edge of an axis {@code extent} long. */
    private static double roomToEdge(double pos, double extent) {
        return Math.min(pos - 18.0, extent - pos - 18.0);
    }

    /**
     * The turn, from a wall's normal, that leaves a stick of length {@code reach} just touching the wall
     * line when the start point is {@code gap} from it (a negative gap means the start point is past
     * the wall, so the stick turns back inward the other way round).
     */
    private static double turnOffWall(double gap, double reach, int orientation) {
        double spread = Math.abs(Math.acos(Math.abs(gap) / reach));
        return gap < 0
            ? Math.PI - orientation * (spread - 5e-4)
            : orientation * (spread + 5e-4);
    }
}
