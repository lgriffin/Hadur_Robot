/*
 * Parts of this file are an altered version of code in Diamond 1.8.22 by Voidious (voidious.utils.MovementPredictor). It is not the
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
 * Tick-by-tick prediction of a robot's movement under Robocode's physics, and the precise
 * maximum escape angle built on it.
 *
 * <p>Wave surfing and guess-factor targeting both ask "where can this robot get to before
 * the bullet arrives?". The classic answer, {@code asin(8 / bulletSpeed)}, assumes the
 * robot is already at full speed, perpendicular to the shooter, with no walls. This class
 * answers it by simulation instead: {@link #predict} applies the engine's own turn,
 * acceleration and braking rules one tick at a time, and
 * {@link #preciseEscapeAngle(int, Point2D.Double, long, double, RobotState, double, double)}
 * drives the robot flat out sideways (smoothing along walls where it has to) until the wave
 * reaches it. {@code hadur117.core.model.Wave} uses the result to scale guess factors, and the
 * surf uses the end points as the destinations it compares.</p>
 *
 * <p>Conventions: angles in radians, 0 north and clockwise; positions in px in field
 * coordinates; velocity in px/tick, negative when reversing; time in ticks. An "orientation"
 * or "direction" of +1 is clockwise round the wave's source, -1 counter-clockwise. The
 * predictor is stateless apart from the field it was built with, so the same inputs always
 * give the same prediction (CORE-2).</p>
 */
public class MovementPredictor {
    private static final double HALF_PI = Math.PI / 2;
    private static final double QUARTER_PI = Math.PI / 4;
    /** Far enough to stop from full speed many times over, px. */
    private static final double FAR = 900.0;
    /** Passes of the wall-smoothed escape search; each aims at where the last one ended. */
    private static final int PRECISE_MEA_ITERATIONS = 3;

    private final BattleField battleField;
    /** The field's legal-centre rectangle, cached from {@link BattleField#rectangle}. */
    private final Rectangle2D.Double rect;

    /**
     * A predictor for one battle field.
     *
     * @param battleField the field whose walls stop or smooth the predicted robot
     */
    public MovementPredictor(BattleField battleField) {
        this.battleField = battleField;
        this.rect = battleField.rectangle;
    }

    /**
     * Simulates a robot for {@code ticks} ticks as the engine would move it under
     * {@code setTurnRightRadians(turn)}, {@code setAhead(distance)} and
     * {@code setMaxVelocity(maxVelocity)}.
     *
     * <p>Each tick follows the engine's order: first the body turns, by at most the turn rate
     * allowed at the velocity it had coming into the tick
     * ({@link Rules#getTurnRateRadians(double)}); then the velocity changes by at most +1 or
     * -2 px/tick toward what the remaining distance allows ({@code getNewVelocity}); then
     * the robot moves that far along its new heading. The remaining turn and distance are
     * used up as it goes.</p>
     *
     * <p>If the robot would end a tick outside the field it is pulled back onto the wall
     * along its heading (unless {@code ignoreWalls}). As the engine does, it is
     * also stopped dead (PHYS-1): the next tick starts from velocity 0.</p>
     *
     * @param startState where the robot starts, with its heading, velocity and time
     * @param distance how far it is still told to move, in px: negative to reverse,
     *     {@link Double#POSITIVE_INFINITY} to never brake for a stop
     * @param turn how far it is still told to turn, in radians, positive clockwise
     * @param maxVelocity the speed cap it was given, in px/tick
     * @param ticks how many ticks to simulate
     * @param ignoreWalls true to let the robot drive through walls (for a hypothetical path
     *     whose wall crossing the caller checks itself)
     * @return the state after {@code ticks} ticks, with its time advanced by {@code ticks}
     */
    public RobotState predict(RobotState startState, double distance, double turn,
                              double maxVelocity, long ticks, boolean ignoreWalls) {
        if (ticks <= 0) return startState;
        // TIME-14: the state is carried in primitives and built once at the end, with the same arithmetic in the
        // same order as building one per tick did.
        double[] s = {startState.location.x, startState.location.y, startState.heading, startState.velocity,
            distance, turn};
        for (long t = 0; t < ticks; t++) tick(s, maxVelocity, ignoreWalls);
        return RobotState.newBuilder()
            .setLocation(new Point2D.Double(s[0], s[1])).setHeading(s[2])
            .setVelocity(s[3]).setTime(startState.time + ticks)
            .build();
    }

    /**
     * TIME-14: one tick of {@link #predict} on {@code {x, y, heading, velocity, distance, turn}}, in place.
     */
    private void tick(double[] s, double maxVelocity, boolean ignoreWalls) {
        double headingNow = swingHeading(s);
        double speed = getNewVelocity(s[3], s[4], maxVelocity);
        s[4] -= speed;
        double x = s[0] + Math.sin(headingNow) * speed;
        double y = s[1] + Math.cos(headingNow) * speed;
        if (!ignoreWalls && !rect.contains(x, y)) {
            Point2D.Double clamped = pushedBack(x, y, headingNow);
            x = clamped.x;
            y = clamped.y;
            // PHYS-1: the engine stops a robot that meets a wall dead.
            speed = 0;
        }
        s[0] = x;
        s[1] = y;
        s[2] = headingNow;
        s[3] = speed;
    }

    /**
     * The turn phase of a tick: the heading after turning toward the target by no more than the rate this
     * tick's starting speed allows (10 deg/tick standing, 4 at full speed). The turn still owed goes back
     * into slot 5 of {@code s}.
     */
    private static double swingHeading(double[] s) {
        double rate = Math.abs(Rules.getTurnRateRadians(s[3]));
        double owed = s[5];
        double swing = Math.abs(owed) < rate ? owed : rate * Math.signum(owed);
        s[5] = Math.abs(owed) < rate ? 0 : owed - swing;
        return s[2] + swing;
    }

    /**
     * Back-as-front steering for one tick: slots 4 and 5 of {@code s} get the turn and the nominal 1000 px
     * (negative when reversing) that drive the robot toward {@code goAngle} the short way round.
     */
    private static void steerToward(double[] s, double goAngle) {
        double bearing = Angles.normalRelativeAngle(goAngle - s[2]);
        boolean reverse = Math.abs(bearing) > HALF_PI;
        s[4] = reverse ? -1000 : 1000;
        s[5] = reverse ? bearing - Math.signum(bearing) * Math.PI : bearing;
    }

    /**
     * TIME-14: {@link #nextLocation(RobotState, double, double, boolean)} on a primitive state
     * {@code {x, y, heading, velocity, -, -}} (six slots, the last two scratch), in place: the same tick
     * with no state or point built, for a caller that plays thousands of steps a tick.
     *
     * @param s the robot now, and one tick on after the call
     * @param maxVelocity the speed cap, in px/tick
     * @param goAngle the direction to move in, in radians
     * @param ignoreWallHits true to let the robot drive through walls
     */
    public void nextLocation(double[] s, double maxVelocity, double goAngle, boolean ignoreWallHits) {
        steerToward(s, goAngle);
        tick(s, maxVelocity, ignoreWallHits);
    }

    /**
     * Pulls a location that has run past the field's legal-centre rectangle back onto its
     * edge, moving it backwards along {@code heading} so the robot ends where its path met
     * the wall rather than simply clamped sideways.
     *
     * <p>{@code xOut} and {@code yOut} are the corrections each axis needs on its own
     * (negative past the right or top edge, positive past the left or bottom, 0 inside).
     * Moving along heading h changes x and y in the ratio sin h : cos h, so a correction of
     * {@code xOut} on x goes with {@code xOut / tan h} on y, and {@code yOut} on y with
     * {@code yOut × tan h} on x. Each axis then takes the larger of its own correction and
     * the one carried over from the other axis, which also handles a corner, where both are
     * out. At an exact multiple of 45 degrees (where {@code tan} is 0 or infinite at the
     * right angles) the location is just moved by the two corrections.</p>
     *
     * @param location the predicted location, modified in place
     * @param heading the heading the robot moved along, in radians
     */
    private Point2D.Double pushedBack(double x, double y, double heading) {
        double overX = overshoot(x, rect.getMinX(), rect.getMaxX());
        double overY = overshoot(y, rect.getMinY(), rect.getMaxY());
        double moveX = overX;
        double moveY = overY;
        double h = heading;
        while (h < 0) {
            h += Math.PI * 2;
        }
        if (h % QUARTER_PI != 0) {
            double slope = Math.tan(h);
            if (Math.abs(overX) > 0) {
                moveY = overX / slope;
            }
            if (Math.abs(overY) > 0) {
                moveX = overY * slope;
            }
            moveY = Math.abs(overY) > Math.abs(moveY) ? overY : moveY;
            moveX = Math.abs(overX) > Math.abs(moveX) ? overX : moveX;
        }
        return new Point2D.Double(x + moveX, y + moveY);
    }

    /** How far {@code pos} is outside [{@code lo}, {@code hi}], signed toward the way back in; 0 inside. */
    private static double overshoot(double pos, double lo, double hi) {
        double past = Math.min(0, hi - pos);
        return past == 0 ? Math.max(0, lo - pos) : past;
    }

    /**
     * The velocity after one tick, by the engine's rule: speed up by at
     * most {@link Rules#ACCELERATION}, slow down by at most {@link Rules#DECELERATION}, never
     * past {@code maxVelocity}, and never so fast that the robot could not stop within the
     * remaining {@code distance}.
     *
     * <p>A robot told to reverse is handled by mirroring: with a negative distance, the
     * answer is the negated answer for the negated velocity and distance. A robot moving
     * backwards that is told to go forwards (velocity &lt; 0) first brakes and then, in the
     * same tick, may start accelerating: see {@code maxDecel}.</p>
     *
     * @param velocity the velocity coming into the tick, in px/tick
     * @param distance the distance still to go, in px (negative to reverse, infinite for no stop)
     * @param maxVelocity the speed cap, in px/tick
     * @return the new velocity, in px/tick
     */
    double getNewVelocity(double velocity, double distance, double maxVelocity) {
        if (distance < 0) {
            return -getNewVelocity(-velocity, -distance, maxVelocity);
        }
        // From FAR px off any legal speed can still be stopped, so the cap is the goal (TIME-24).
        double goalVel = (distance == Double.POSITIVE_INFINITY || (distance >= FAR && maxVelocity <= 8.0))
            ? maxVelocity
            : Math.min(getMaxVelocity(distance), maxVelocity);
        if (velocity >= 0) {
            // Moving the right way: brake by up to 2, speed up by up to 1.
            return DiaUtils.limit(velocity - 2.0, goalVel, velocity + 1.0);
        }
        // Moving the wrong way: it may reverse harder (accelerate backwards by 1) or come
        // forwards by up to maxDecel.
        return DiaUtils.limit(velocity - 1.0, goalVel, velocity + maxDecel(-velocity));
    }

    /**
     * The highest speed from which a robot can still stop within {@code distance}, braking
     * by 2 px/tick: the engine's formula.
     *
     * <p>{@code decelTime} is the number of ticks the stop takes, the smallest t with
     * t (t + 1) &ge; distance. Braking by 2 a tick from 2 (t - 1) px/tick to rest covers
     * {@code decelDist} = t (t - 1) px. The answer is that speed, 2 (t - 1), plus the
     * leftover distance ({@code distance - decelDist}) shared evenly over the t ticks.</p>
     *
     * @param distance the distance still to go, in px, not negative
     * @return the speed cap it implies, in px/tick
     */
    private double getMaxVelocity(double distance) {
        double decelTime = Math.max(1, Math.ceil((Math.sqrt(4.0 * distance + 1.0) - 1.0) / 2.0));
        double decelDist = decelTime / 2.0 * (decelTime - 1.0) * 2.0;
        return (decelTime - 1.0) * 2.0 + (distance - decelDist) / decelTime;
    }

    /**
     * How much a robot moving at {@code velocity} can change toward the opposite direction
     * in one tick. Above 2 px/tick it can only brake, by 2. At 2 or below it reaches 0 part
     * way through the tick (after {@code velocity / 2} of it, braking at 2) and accelerates
     * the other way at 1 for the rest, so the total change is {@code 1 + velocity / 2}.
     *
     * @param velocity the speed in the wrong direction, in px/tick (the sign is ignored)
     * @return the largest change in one tick, in px/tick, from 1 (standing) to 2
     */
    private double maxDecel(double velocity) {
        velocity = Math.abs(velocity);
        if (velocity > 2.0) return 2.0;
        double tickFractionDecel = velocity / 2.0;
        double tickFractionAccel = 1.0 - tickFractionDecel;
        return tickFractionDecel * 2.0 + tickFractionAccel * 1.0;
    }

    /**
     * Where the robot will be next tick if it keeps its heading and velocity: a straight-line
     * guess without acceleration, turning or walls. The core aims from here, since that is
     * where the gun will be when the shot it is aiming leaves.
     *
     * @param robotState the robot now
     * @return its location one tick on, in px
     */
    public Point2D.Double nextLocation(RobotState robotState) {
        return new Point2D.Double(
            robotState.location.x + Math.sin(robotState.heading) * robotState.velocity,
            robotState.location.y + Math.cos(robotState.heading) * robotState.velocity);
    }

    /**
     * One tick of driving toward {@code goAngle}, back-as-front: if the heading is more than
     * a quarter turn from it, the robot turns the short way and drives in reverse, as
     * {@link DiaUtils#setBackAsFront} orders it to. The distance is a nominal 1000 px either
     * way, far enough that the braking rule never slows the robot in the one tick simulated.
     *
     * @param robotState the robot now
     * @param maxVelocity the speed cap, in px/tick
     * @param goAngle the direction to move in, in radians
     * @param ignoreWallHits true to let the robot drive through walls
     * @return the robot one tick on
     */
    public RobotState nextLocation(RobotState robotState, double maxVelocity,
                                    double goAngle, boolean ignoreWallHits) {
        double[] s = {robotState.location.x, robotState.location.y, robotState.heading, robotState.velocity, 0, 0};
        nextLocation(s, maxVelocity, goAngle, ignoreWallHits);
        return RobotState.newBuilder()
            .setLocation(new Point2D.Double(s[0], s[1]))
            .setHeading(s[2])
            .setVelocity(s[3])
            .setTime(robotState.time + 1)
            .build();
    }

    /**
     * {@link #preciseEscapeAngle(int, Point2D.Double, long, double, RobotState, double, double)}
     * with no attack angle: the robot drives purely perpendicular to the source. This is the
     * form {@code Wave} uses to scale its guess factors.
     *
     * @param predictDirection +1 to escape clockwise round the source, -1 counter-clockwise
     * @param sourceLocation where the wave was fired from
     * @param fireTime the tick the wave was fired
     * @param bulletSpeed the wave's speed, in px/tick; must exceed 8 so the wave catches the robot
     * @param startState the robot when the wave was fired
     * @param wallStick the wall-smoothing stick length, in px
     * @return the widest escape found, with where and when it ends
     */
    public MaxEscapeTarget preciseEscapeAngle(int predictDirection,
            Point2D.Double sourceLocation, long fireTime, double bulletSpeed,
            RobotState startState, double wallStick) {
        return preciseEscapeAngle(predictDirection, sourceLocation, fireTime,
            bulletSpeed, startState, 0, wallStick);
    }

    /**
     * The precise maximum escape angle in one direction: how far round the source, seen
     * from it, the robot can get before the wave reaches it, if it drives flat out sideways.
     *
     * <p>First the robot drives in a straight line perpendicular to its bearing at fire time
     * (a line, not an orbit: the bearing is not updated) until the wave passes it or it
     * leaves the field. If it stays in the field, that is the answer: nothing gets further in
     * the time. If it hits a wall, the wall-smoothed search is tried too, and whichever gets
     * the wider angle wins. The surf takes the end location as the destination of that
     * direction's option; the guns and waves take the angle as the escape angle a guess
     * factor of ±1 stands for.</p>
     *
     * @param predictDirection +1 to escape clockwise round the source, -1 counter-clockwise
     * @param sourceLocation where the wave was fired from
     * @param fireTime the tick the wave was fired
     * @param bulletSpeed the wave's speed, in px/tick; must exceed 8 so the wave catches the robot
     * @param startState the robot at the start of the prediction
     * @param attackAngle how far to tilt the path off perpendicular, in radians: positive
     *     toward the source, negative away
     * @param wallStick the wall-smoothing stick length, in px
     * @return the widest escape found: its angle in radians (positive in
     *     {@code predictDirection}), the robot's end location (inside the field), the tick it
     *     gets there, and {@code hitWall} true only when the straight run is returned and it
     *     met a wall
     */
    public MaxEscapeTarget preciseEscapeAngle(int predictDirection,
            Point2D.Double sourceLocation, long fireTime, double bulletSpeed,
            RobotState startState, double attackAngle, double wallStick) {
        double absBearing = DiaUtils.absoluteBearing(sourceLocation, startState.location);
        MaxEscapeTarget straightTarget = straightPreciseEscapeAngle(
            predictDirection, absBearing, sourceLocation, fireTime,
            bulletSpeed, startState, attackAngle);

        MaxEscapeTarget smoothTarget = null;
        if (straightTarget.hitWall) {
            smoothTarget = smoothingPreciseEscapeAngle(
                predictDirection, absBearing, sourceLocation, fireTime,
                bulletSpeed, startState, attackAngle, wallStick, PRECISE_MEA_ITERATIONS);
        }
        if (smoothTarget != null && smoothTarget.angle > straightTarget.angle) {
            return smoothTarget;
        }
        return straightTarget;
    }

    /**
     * The straight run of the precise escape angle: drive at full speed along the fixed
     * perpendicular heading (walls ignored) until the robot leaves the field or the wave
     * passes it. It always ends, since the robot leaves the field eventually. The end point
     * is clamped into the field, so a run that hit a wall reports the angle to the wall.
     *
     * @param predictDirection +1 clockwise round the source, -1 counter-clockwise
     * @param absBearing the bearing from the source to the robot at the start, in radians
     * @param sourceLocation where the wave was fired from
     * @param fireTime the tick the wave was fired
     * @param bulletSpeed the wave's speed, in px/tick
     * @param startState the robot at the start
     * @param attackAngle the tilt off perpendicular, in radians, positive toward the source
     * @return the angle reached (positive in {@code predictDirection}), where and when, and
     *     whether the run left the field
     */
    MaxEscapeTarget straightPreciseEscapeAngle(int predictDirection, double absBearing,
            Point2D.Double sourceLocation, long fireTime, double bulletSpeed,
            RobotState startState, double attackAngle) {
        double[] st = {startState.location.x, startState.location.y, startState.heading, startState.velocity, 0, 0};
        double goAngle = Angles.normalRelativeAngle(absBearing + predictDirection * (HALF_PI + attackAngle));
        Drive drive = driveUntilWavePasses(st, startState.time, goAngle, true, 0,
            predictDirection, sourceLocation, fireTime, bulletSpeed);
        Point2D.Double end = battleField.translateToField(new Point2D.Double(st[0], st[1]));
        double swing = Angles.normalRelativeAngle(DiaUtils.absoluteBearing(sourceLocation, end) - absBearing);
        return new MaxEscapeTarget(predictDirection * swing, end, drive.time, drive.hitWall);
    }

    /**
     * The wall-smoothed run of the precise escape angle, for when the straight run meets a
     * wall. Each pass drives at full speed from {@code startState}, back-as-front, re-smoothing
     * the heading against the walls every tick, until the wave passes the robot. The first
     * pass starts from the smoothed perpendicular heading; each later pass starts by heading
     * straight at the point the previous pass reached, then smooths from there. The widest
     * angle over all passes is kept, so an extra pass can only widen the answer.
     *
     * <p>Only the wave's passing ends a pass, so this relies on the wave outrunning the robot
     * ({@code bulletSpeed} above 8 px/tick, true of every legal bullet, whose speed is 11 or
     * more).</p>
     *
     * @param predictDirection +1 clockwise round the source, -1 counter-clockwise
     * @param absBearing the bearing from the source to the robot at the start, in radians
     * @param sourceLocation where the wave was fired from
     * @param fireTime the tick the wave was fired
     * @param bulletSpeed the wave's speed, in px/tick
     * @param startState the robot at the start
     * @param attackAngle the tilt off perpendicular, in radians, positive toward the source
     * @param wallStick the wall-smoothing stick length, in px
     * @param iterations how many passes to make
     * @return the widest angle reached (0 at the start location if none was positive), where
     *     and when; {@code hitWall} is always false
     */
    MaxEscapeTarget smoothingPreciseEscapeAngle(int predictDirection, double absBearing,
            Point2D.Double sourceLocation, long fireTime, double bulletSpeed,
            RobotState startState, double attackAngle, double wallStick, int iterations) {
        MaxEscapeTarget best = new MaxEscapeTarget(0, startState.location, startState.time, false);
        double goAngle = absBearing + predictDirection * (HALF_PI + attackAngle);
        goAngle = battleField.wallSmoothing(startState.location, goAngle, predictDirection, wallStick);

        double[] st = new double[6];
        for (int pass = 0; pass < iterations; pass++) {
            st[0] = startState.location.x;
            st[1] = startState.location.y;
            st[2] = startState.heading;
            st[3] = startState.velocity;
            Drive drive = driveUntilWavePasses(st, startState.time, goAngle, false, wallStick,
                predictDirection, sourceLocation, fireTime, bulletSpeed);
            goAngle = drive.goAngle;
            Point2D.Double end = battleField.translateToField(new Point2D.Double(st[0], st[1]));
            double swing = predictDirection * Angles.normalRelativeAngle(
                DiaUtils.absoluteBearing(sourceLocation, end) - absBearing);
            if (swing > best.angle) {
                best = new MaxEscapeTarget(swing, end, drive.time, false);
            }
            if (pass + 1 < iterations) {
                goAngle = DiaUtils.absoluteBearing(startState.location, end);
            }
        }
        return best;
    }

    /** Where a run of {@link #driveUntilWavePasses} ended: the tick, whether it left the field, the last course. */
    private static final class Drive {
        long time;
        boolean hitWall;
        double goAngle;
    }

    /**
     * Drives {@code st} flat out along {@code goAngle} (8 px/tick cap, walls ignored by the engine step) until
     * the wave has passed it. With {@code stopAtWall} the run also ends the tick the robot leaves the
     * field, and the course never changes; otherwise {@code wallStick} above zero re-bends the course round
     * the walls after every tick. Both escape searches are this routine with a different course rule.
     * {@code st} is stepped in place (TIME-14).
     */
    private Drive driveUntilWavePasses(double[] st, long startTime, double goAngle, boolean stopAtWall,
            double wallStick, int side, Point2D.Double origin, long launchTick, double shotSpeed) {
        Drive drive = new Drive();
        drive.time = startTime;
        drive.goAngle = goAngle;
        Point2D.Double probe = new Point2D.Double();
        while (true) {
            nextLocation(st, 8.0, drive.goAngle, true);
            drive.time++;
            if (stopAtWall && !rect.contains(st[0], st[1])) {
                drive.hitWall = true;
                return drive;
            }
            if (wavePassed(origin, launchTick, shotSpeed, st[0], st[1], drive.time)) {
                return drive;
            }
            if (!stopAtWall) {
                probe.x = st[0];
                probe.y = st[1];
                drive.goAngle = battleField.wallSmoothing(probe, drive.goAngle, side, wallStick);
            }
        }
    }

    /**
     * Whether the wave has passed the robot by the tick after {@code enemyState.time}: the
     * robot's centre is inside the circle the wave will have reached then, of radius
     * {@code bulletSpeed × (time - fireTime + 1)}.
     *
     * <p>Comparing squared distances avoids a square root. Squaring would turn a negative
     * radius (a state from before the wave existed) into a positive one, so the squared
     * radius takes the radius's sign back, and such a wave never counts as passed.</p>
     *
     * @param sourceLocation where the wave was fired from
     * @param fireTime the tick the wave was fired
     * @param bulletSpeed the wave's speed, in px/tick
     * @param enemyState the robot's predicted state; its time is the tick tested
     * @return true once the wave has passed the robot's centre
     */
    private boolean wavePassed(Point2D.Double sourceLocation, long fireTime,
                               double bulletSpeed, double x, double y, long time) {
        double threshold = bulletSpeed * (time - fireTime) + bulletSpeed;
        // As Point2D.distanceSq from (x, y) to the source.
        double dx = sourceLocation.x - x;
        double dy = sourceLocation.y - y;
        return dx * dx + dy * dy < DiaUtils.square(threshold) * Math.signum(threshold);
    }
}
