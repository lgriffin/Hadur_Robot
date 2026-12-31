/*
 * Parts of this file are an altered version of code in Diamond 1.8.22 by Voidious (voidious.utils.RobotStateLog). It is not the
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
package hadur117.core.model;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;

import java.awt.geom.Point2D;

/**
 * A robot's {@link RobotState}s keyed by tick, with linear interpolation across the ticks
 * that were not observed.
 *
 * <p>Several parts of the core keep one. {@code HadurCore} logs our state and the duel
 * enemy's at every scan and asks how far each robot has moved over the last 8, 20 and 40
 * ticks, which become wave attributes for the KNN views. Each active {@link Wave} in a
 * {@link WaveManager} has a log of its target's states, from which the ticks the wave was
 * crossing the target are recovered when it breaks. The surf fills logs with predicted
 * states and clones them to branch on each option, and the melee brain keeps our own
 * path.</p>
 *
 * <p>Interpolation exists because states do not arrive every tick: the radar can miss a
 * tick, and a skipped turn loses one, yet a wave's break is checked tick by tick. An
 * interpolated state is marked {@link RobotState#interpolated}, is never used as an end
 * point for another interpolation, and is stored so the next request for that tick is a
 * lookup.</p>
 *
 * <p>The log is bounded (RES-2): past {@link #MAX_STATES} it drops the oldest tick. Its
 * owners clear it or drop it at the start of each round, since ticks restart at 0.</p>
 */
public class RobotStateLog implements Cloneable {

    /**
     * States by tick. Iteration is a hash map's, not time order; for identical inputs it is
     * still the same order every run, so replays stay identical (CORE-2). TIME-12: a
     * {@link TickMap}, which keeps HashMap's order without boxing a key or making an entry
     * per state.
     */
    private final TickMap robotStates = new TickMap();

    /** Forgets the state held for {@code time}, if any. */
    public void remove(long time) {
        robotStates.remove(time);
    }

    /** Forgets every state, as at the start of a round. */
    public void clear() {
        robotStates.clear();
    }

    /** Most states kept (RES-2); far more than any lookback the core uses. */
    public static final int MAX_STATES = 5_000;

    /**
     * Records {@code state} under its tick, replacing any state (interpolated or not) already
     * held for that tick, then drops the oldest if the log is over its bound.
     */
    public void addState(RobotState state) {
        robotStates.put(state.time, state);
        trim();
    }

    /**
     * RES-2: removes the state with the smallest tick once the log holds more than
     * {@link #MAX_STATES}. States arrive one at a time, so one removal keeps the bound.
     */
    private void trim() {
        if (robotStates.size() > MAX_STATES) {
            // A linear scan for the smallest tick; it runs only once the log is full.
            robotStates.remove(robotStates.minKey());
        }
    }

    /**
     * The state at {@code time}, interpolating when that tick was not observed; null when it
     * cannot be (see {@link #getState(long, boolean)}).
     */
    public RobotState getState(long time) {
        return getState(time, true);
    }

    /**
     * The state at {@code time}.
     *
     * <p>A state held for that tick is returned as it is, unless it was interpolated and
     * {@code interpolate} is false. Otherwise, with {@code interpolate}, the nearest observed
     * states before and after it are blended linearly: location and velocity directly, and
     * heading along the shorter way round. The result is stored in the log.</p>
     *
     * @param time the tick wanted
     * @param interpolate whether a state may be made up from its neighbours
     * @return the state, or null when there is none for that tick and it cannot be
     *     interpolated (no observed state on one side of it: the log never extrapolates)
     */
    public RobotState getState(long time, boolean interpolate) {
        RobotState held = robotStates.get(time);
        if (held != null) {
            return (interpolate || !held.interpolated) ? held : null;
        }
        if (!interpolate) return null;

        // The closest observed states on either side. Interpolated states are skipped, so a
        // made-up state never becomes the basis of another one.
        RobotState before = robotStates.observedBefore(time), after = robotStates.observedAfter(time);
        if (before == null || after == null) return null;

        // How far through the gap the tick lies, in (0, 1); before and after differ in time,
        // so the division is safe.
        double ratio = (double) (time - before.time) / (after.time - before.time);
        Point2D.Double loc = new Point2D.Double(
            before.location.x + (after.location.x - before.location.x) * ratio,
            before.location.y + (after.location.y - before.location.y) * ratio);
        // Headings wrap at 2 pi: turning through the relative angle in [-pi, pi) blends a
        // heading of 350 degrees and one of 10 degrees through 0, not through 180.
        double heading = before.heading + Angles.normalRelativeAngle(
            after.heading - before.heading) * ratio;
        double velocity = before.velocity + (after.velocity - before.velocity) * ratio;

        RobotState interpolated = RobotState.newBuilder()
            .setLocation(loc).setHeading(heading).setVelocity(velocity)
            .setTime(time).setInterpolated(true).build();
        // Kept, so the next request for this tick is a lookup; it counts towards the bound.
        robotStates.put(time, interpolated);
        trim();
        return interpolated;
    }

    /**
     * Pixels between {@code location} and where the robot was {@code ticksAgo} ticks before
     * {@code currentTime} (interpolated if need be). Early in a round, when the log does not
     * reach that far back, the oldest state stands in, so the result is the distance moved
     * so far. The log must hold at least one state.
     *
     * @param location the robot's location now, pixels
     * @param currentTime the current tick
     * @param ticksAgo how far back to look, ticks
     * @return the straight-line distance, pixels
     */
    public double getDisplacementDistance(Point2D.Double location, long currentTime, long ticksAgo) {
        RobotState then = getState(currentTime - ticksAgo);
        RobotState reference = then != null ? then : getOldestState();
        return reference.location.distance(location);
    }

    /** The state with the smallest tick; the log must not be empty. */
    private RobotState getOldestState() {
        return robotStates.get(robotStates.minKey());
    }

    /**
     * Calls {@code listener} with every state held, interpolated ones included, in the map's
     * order, which is not time order.
     */
    public void forAllStates(AllStateListener listener) {
        robotStates.forEach((time, state) -> listener.onRobotState(state));
    }

    /** States held, interpolated ones included; at most {@link #MAX_STATES}. */
    public int size() {
        return robotStates.size();
    }

    /**
     * A new log holding the same states. The states themselves are shared, which is safe
     * because they are immutable apart from their cached geometry; the surf clones a
     * predicted log to explore each surf option from the same start.
     */
    @Override
    public Object clone() {
        RobotStateLog copy = new RobotStateLog();
        robotStates.forEach(copy.robotStates::put);
        return copy;
    }

    /** Receives each state from {@link #forAllStates}. */
    public interface AllStateListener {
        /**
         * Called once per state held.
         *
         * @param state one of the log's states
         */
        void onRobotState(RobotState state);
    }
}
