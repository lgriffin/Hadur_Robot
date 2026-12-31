package hadur117.core.model;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;

import java.awt.geom.Point2D;
import java.util.*;

/**
 * The waves in flight on one side of the duel, and the bookkeeping that decides when each
 * one has passed its target.
 *
 * <p>The core keeps two. {@code HadurCore}'s gun wave manager holds a wave from us at the
 * enemy for every scan, real or virtual; when one breaks, the gun logs where the enemy went
 * and scores the virtual guns. {@code MoveController}'s holds a wave from the enemy at us for
 * every scan; the one whose fire time matches a shot the energy ledger found becomes a
 * firing wave (WAVE-1, WAVE-2), and only firing waves are surfed and, when they break,
 * logged as where the enemy aimed. Waves are kept in the order they were added, which is
 * fire-time order.</p>
 *
 * <p>A wave can only be judged against the target's states during its flight, and scans do
 * not arrive every tick. So every scan's target state is added to a per-wave
 * {@link RobotStateLog}, and when the wave is gone the log fills in the missing ticks by
 * interpolation to recover every tick on which the wave was crossing the target. That log
 * is dropped with its wave, so it holds at most one wave's flight (RES-2); the list itself
 * is cleared each round.</p>
 *
 * <p>The idea of the list and the names of its methods follow Diamond 1.8.22 by Voidious. The code is
 * our own.</p>
 */
public class WaveManager {
    /**
     * Pixels of slack when matching a bullet to the wave that carried it: a wave matches
     * if the bullet lies within this distance of the wave's front, measured along the line
     * from the wave's source.
     */
    private static final int WAVE_MATCH_THRESHOLD = 50;

    /** The waves in flight, in the order they were added. */
    private final List<Wave> waves = new ArrayList<>();
    /**
     * TIME-22: the target's states at every tick checked, one log for all the waves in flight. A wave's
     * own log held exactly these states from the tick of its first check, so a wave reads this log
     * from {@link Wave#logFrom} on (see {@link #getWaveBreakStates}).
     */
    private final RobotStateLog states = new RobotStateLog();
    /** The first tick still held in {@link #states}; the ticks before it were dropped. */
    private long statesFrom = Long.MIN_VALUE;
    /** Waves in flight that have had a first check: what the per-wave logs counted. */
    private int logged;

    /** Forgets every wave and its states, at the start of a round. */
    public void initRound() {
        waves.clear();
        states.clear();
        statesFrom = Long.MIN_VALUE;
        logged = 0;
    }

    /** Adds a wave; it is checked from the next call to {@link #checkActiveWaves} on. */
    public void addWave(Wave wave) {
        waves.add(wave);
    }

    /**
     * Advances every wave to {@code currentTime}: records the target's state in each wave's
     * log, and hands each wave that has now completely passed the target to
     * {@code listener}, with the states during which it was crossing the target, before
     * removing it.
     *
     * @param currentTime the current tick
     * @param lastScanState the target's latest state; nothing happens unless it is from
     *     {@code currentTime}
     * @param listener told about each wave that broke, once
     */
    public void checkActiveWaves(long currentTime, RobotState lastScanState,
                                  WaveBreakListener listener) {
        // Only a state from this very tick is logged and judged. Both callers pass one (the
        // gun at each scan, the movement with our own position each tick), so ticks in
        // between are filled in by interpolation when a wave breaks.
        if (currentTime != lastScanState.time) return;
        states.addState(lastScanState);

        long oldest = currentTime;
        for (int i = 0; i < waves.size(); ) {
            Wave w = waves.get(i);
            startLog(w, currentTime);
            // GONE: every corner of the target's box is inside the wave's current radius, so
            // no bullet on this wave can still touch it.
            boolean passed = w.checkWavePosition(lastScanState) == Wave.WavePosition.GONE;
            if (passed) {
                listener.onWaveBreak(w, getWaveBreakStates(w, currentTime));
                waves.remove(i);
                logged--;
            } else {
                oldest = Math.min(oldest, w.fireTime);
                i++;
            }
        }
        dropStatesBefore(oldest);
    }

    /** Marks {@code now} as the first tick {@code w} reads the shared log from, at its first check. */
    private void startLog(Wave w, long now) {
        if (w.logFrom != Long.MIN_VALUE) return;
        w.logFrom = now;
        logged++;
    }

    /** RES-2: lets go of the ticks no wave in flight reads any more; at most one wave's flight is held. */
    private void dropStatesBefore(long oldest) {
        if (statesFrom == Long.MIN_VALUE) statesFrom = oldest;
        for (; statesFrom < oldest; statesFrom++) states.remove(statesFrom);
    }

    /**
     * The target's states, one per tick from the wave's fire time to the tick before
     * {@code currentTime}, on which the wave was breaking (touching the target's box):
     * {@link Wave.WavePosition#BREAKING_FRONT} or {@link Wave.WavePosition#BREAKING_CENTER}.
     * Unobserved ticks are interpolated from the wave's log; ticks that cannot be are left
     * out. These are the states {@link Wave#preciseIntersection} turns into the range of
     * firing angles that would have hit.
     */
    List<RobotState> getWaveBreakStates(Wave w, long currentTime) {
        if (w.logFrom == Long.MIN_VALUE) return new ArrayList<>();
        // Before its first check the wave's own log held nothing, so those ticks are left out.
        long tick = Math.max(w.logFrom, w.fireTime);
        List<RobotState> touching = new ArrayList<>();
        while (tick < currentTime) {
            RobotState there = states.getState(tick++);
            if (there == null) continue;
            if (w.checkWavePosition(there).isBreaking()) touching.add(there);
        }
        return touching;
    }

    /**
     * The wave most likely to have carried a bullet seen at {@code targetLocation}: of the
     * waves that pass the filters, the one whose front at {@code currentTime} is nearest the
     * bullet, within 50 pixels ({@code WAVE_MATCH_THRESHOLD}). The core uses it to tie a bullet
     * that hit us, or hit one of ours, back to the enemy wave that fired it.
     *
     * @param targetLocation where the bullet was, pixels
     * @param currentTime the current tick
     * @param onlyFiring whether to consider firing waves only
     * @param botName the firer's name; null or empty matches any
     * @param bulletPower the bullet's power, matched to within 0.001; -1 matches any
     * @return the closest wave, or null when none is within the threshold
     */
    public Wave findClosestWave(Point2D.Double targetLocation, long currentTime,
                                boolean onlyFiring, String botName, double bulletPower) {
        Wave best = null;
        double bestGap = Double.POSITIVE_INFINITY;
        for (Wave w : waves) {
            if (!mayCarry(w, onlyFiring, botName, bulletPower)) continue;
            double gap = frontGap(w, targetLocation, currentTime);
            if (gap < bestGap) {
                best = w;
                bestGap = gap;
            }
        }
        return best;
    }

    /** Whether {@code w} passes the filters of {@link #findClosestWave}, wherever its front is. */
    private static boolean mayCarry(Wave w, boolean onlyFiring, String firer, double power) {
        boolean anyFirer = firer == null || firer.isEmpty();
        boolean anyPower = power == -1;
        return !w.altWave
            && (w.firingWave || !onlyFiring)
            && (anyFirer || firer.equals(w.botName))
            && (anyPower || Math.abs(power - w.bulletPower()) < 0.001);
    }

    /**
     * How far {@code point} lies from the front of {@code w}, in pixels along the line from its
     * source; infinite outside the ring of {@code WAVE_MATCH_THRESHOLD} either side of the front.
     * The ring is tested on squares, so a wave out of range costs no square root.
     */
    private static double frontGap(Wave w, Point2D.Double point, long now) {
        double front = w.distanceTraveled(now);
        double inner = Math.max(0, front - WAVE_MATCH_THRESHOLD);
        double outer = front + WAVE_MATCH_THRESHOLD;
        double squared = w.sourceLocation.distanceSq(point);
        boolean inRing = squared > inner * inner && squared < outer * outer;
        return inRing ? Math.abs(Math.sqrt(squared) - front) : Double.POSITIVE_INFINITY;
    }

    /**
     * The {@code surfIndex}-th wave (0 = the oldest) that is still worth dodging: a firing
     * wave whose bullet has not already hit us or been shot down, and which has not reached
     * {@code unsurfablePosition} relative to {@code targetState}. The surf asks with
     * {@link Wave.WavePosition#BREAKING_CENTER}, so it stops dodging a wave once the wave is
     * past our centre and turns to the next one.
     *
     * @param surfIndex which surfable wave, counting from the oldest
     * @param targetState our state, usually now or predicted
     * @param unsurfablePosition the first position at which a wave is no longer surfable
     * @return the wave, or null when there are not that many surfable waves
     */
    public Wave findSurfableWave(int surfIndex, RobotState targetState,
                                  Wave.WavePosition unsurfablePosition) {
        int toSkip = surfIndex;
        for (Wave w : waves) {
            if (stillToDodge(w, targetState, unsurfablePosition) && toSkip-- == 0) return w;
        }
        return null;
    }

    /** Whether {@code w} carries a live bullet and is short of {@code limit} at {@code target}. */
    private static boolean stillToDodge(Wave w, RobotState target, Wave.WavePosition limit) {
        if (w.processedBulletHit() || !w.firingWave) return false;
        // Passing the limit as the maximum lets the check stop early: it never needs to
        // tell BREAKING_CENTER from GONE when both mean "no longer surfable".
        return w.checkWavePosition(target, limit).getIndex() < limit.getIndex();
    }

    /**
     * The first wave fired at {@code fireTime}, or null. The movement side uses it to turn
     * the wave of the tick the ledger says the enemy fired on into a firing wave.
     */
    public Wave getWaveByFireTime(long fireTime) {
        for (Wave w : waves) {
            if (w.fireTime == fireTime) return w;
        }
        return null;
    }

    /** Calls {@code listener} with every wave in flight, oldest first. */
    public void forAllWaves(AllWaveListener listener) {
        for (Wave w : waves) {
            listener.onWave(w);
        }
    }

    /** Per-wave state logs held; one per active wave at most (RES-2). */
    int stateLogCount() {
        return logged;
    }

    /** Waves in flight. */
    public int size() {
        return waves.size();
    }

    /** Told when a wave has completely passed its target. */
    public interface WaveBreakListener {
        /**
         * Called once, just before the wave is removed.
         *
         * @param w the wave that broke
         * @param waveBreakStates the target's states on the ticks the wave was crossing it,
         *     in time order; empty when none could be recovered
         */
        void onWaveBreak(Wave w, List<RobotState> waveBreakStates);
    }

    /** Receives each wave from {@link #forAllWaves}. */
    public interface AllWaveListener {
        /**
         * Called once per wave in flight.
         *
         * @param w the wave
         */
        void onWave(Wave w);
    }
}
