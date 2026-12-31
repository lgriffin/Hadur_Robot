/*
 * Parts of this file are an altered version of code in Diamond 1.8.22 by Voidious (voidious.move.SurfMover and MoveEnemy). It is not the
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
package hadur117.core.move;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;
import hadur117.core.gun.*;
import hadur117.core.move.*;

import java.awt.geom.Point2D;
import java.util.*;
import java.util.function.Consumer;

/**
 * What the duel's surf knows about the enemy's gun: its waves in flight, the KNN danger
 * views that score where on a wave its bullets go, its hit rate on us, and our bullets in
 * flight with the shadows they cast on its waves (MOVE-1). {@link SurfMover} decides where
 * to drive; this class answers how dangerous a place on a wave is.
 *
 * <p><b>Where it sits in the tick.</b> {@code HadurCore} drives it only in the duel posture.
 * Each scan adds an enemy wave at the power the enemy last fired ({@link #addWave},
 * {@link #guessBulletPower}); when the energy ledger explains a drop as a shot (WAVE-1,
 * WAVE-2), {@link #updateFiringWave} marks the matching wave as a real bullet, and only
 * firing waves are surfed, scored or counted. Each duel tick then runs
 * {@link #setKShare} (TIME-1), {@link #checkWaves} (break waves that have passed
 * us and learn from them), {@link #takeBrokenWaveOutcomes} (read by the distance and flavour
 * policies), {@link #updateShadows} (MOVE-1) and finally {@link SurfMover#move}, which asks
 * {@link #findSurfableWave} and {@link #getDangerScore}. Bullet events arrive through
 * {@link #logBulletHit}, {@link #ourBulletFired} and {@link #ourBulletGone}.</p>
 *
 * <p><b>Danger views.</b> Eleven {@link KnnView}s hold past guess factors, each in its own
 * feature space ({@link SimpleFormula}, {@link MoveFormula}, {@link FlattenerFormula}). Most
 * learn only from bullets that hit us; the flatteners learn from every wave that breaks.
 * Each view is on only while the enemy's normalised hit rate on us clears its thresholds,
 * so a gun that rarely hits meets only the simple view, and one that hits often meets the
 * recent and flattener views too. The hit rate is normalised: each hit counts
 * {@code 0.1 / (our angular width)}, scaled by the wave's escape-angle range, so hits from
 * close range (where we look wide) count for less than hits from afar.</p>
 *
 * <p><b>Opponent memory.</b> The opening book can hand in the profile's hit rate as a prior
 * ({@link #setPrior}), which decides the views while it is more certain than the live
 * estimate (DIAL-1, ADAPT-2); it can force the flatteners on ({@link #setFlattenerFirst},
 * ADAPT-2, and MOVE-2's first flavour); and it replays stored hits as seeds that weigh
 * their {@link SeedWeight} against a live sample's 1 ({@link #seed}, ADAPT-3). RES-4 takes
 * the prior away ({@link #clearPrior}) and fades the seeds' weight.</p>
 *
 * <p><b>Units and conventions.</b> Angles are radians on Robocode's compass (0 north,
 * clockwise); guess factors are the firing angle's offset from the wave's bearing to us,
 * signed by our orbit direction, over the wave's maximum escape angle (nominally in
 * [-1, 1]); hit percentages and their margins are in percent, hit rates are fractions.</p>
 *
 * <p><b>Bounds (RES-2).</b> Each view caps its points ({@link KnnView#DEFAULT_MAX_DATA_POINTS}
 * or its own limit); waves are dropped by the {@link WaveManager} when they break and at
 * each round; our bullets leave the list when an event names them, when they leave the
 * field, or at the round's start; the broken-wave outcomes are drained each tick.</p>
 *
 * <p>The move package never sees the gun, melee, memory, adapt, policy or posture packages
 * (the ArchUnit rules): every decision from them comes in through the setters here.</p>
 */
public class MoveController {
    /** MOVE-5: the padded hit rate, in percent, at which the flattener views switch on. */
    public static final double FLATTENER_THRESHOLD = 4.5;

    /**
     * A surf seed sample: the flattener formula's 11 data-point values (the normal views use
     * the first 9), the simple view's lateral-velocity value, and the guess factor that hit us.
     */
    public static final int SAMPLE_WIDTH = 13;

    /**
     * The escape-angle range, in radians, a normalised hit is scaled to: a hit on a wave
     * whose precise escape range is wider than this counts for more, one narrower for less.
     */
    private static final double TYPICAL_ESCAPE_RANGE = 0.98;
    /**
     * The decaying views' age factor: among a search's neighbours, each one older than the
     * next weighs 1 / 1.8 as much (see {@link KnnView#getDecayWeights}), so the views that
     * set it follow a gun that changes its aim.
     */
    private static final double DECAY_RATE = 1.8;

    /** The danger views, in the order {@link #initSurfViews} adds them; never changes size. */
    private final List<KnnView<TimestampedGuessFactor>> views = new ArrayList<>();
    private final BattleField battleField;
    private final MovementPredictor predictor;
    private final WaveManager waveManager;

    /** Enemy firing waves that broke on us this battle, bullet-hit-bullet ones aside. */
    private int raw1v1ShotsFired;
    /** Of those, the ones whose bullet hit us. */
    private int raw1v1ShotsHit;
    /** The same hits, each weighted by our angular width and the escape range (normalised). */
    private double weighted1v1ShotsHit;
    /** The power of the enemy's last detected shot; 0 before the first one of a round. */
    private double lastBulletPower;
    /** The profile's normalised hit rate and margin, in percent; NaN when there is none (ADAPT-2). */
    private double priorHitPercentage = Double.NaN;
    private double priorMarginOfError = Double.NaN;
    /** ADAPT-2: the flattener views are on while the prior stands, whatever the thresholds say. */
    private boolean flattenerFirst;
    /** MOVE-24: the flattener views off (set per battle by the duel, duel only). */
    private boolean flattenerOff;
    /** MOVE-103: the clustered-hit monitor, null when off; while it is tripped the flattener views are on. */
    private LockMonitor lockMonitor;
    private long lockTime;
    private KnnView<TimestampedGuessFactor> flattener, flattener2;
    /** Seeded samples so far; their time, so the decaying views see them oldest first. */
    private int seedsLoaded;
    /** Lays out the first eleven values of each sample handed to {@link #sampleSink}. */
    private final FlattenerFormula sampleFormula = new FlattenerFormula();
    /** Where hits on us go, for the opponent profile's surf seed; null until the opening sets it. */
    private Consumer<double[]> sampleSink;
    /** SKEY-2: the kernel width's multiplier in the views' danger; 1 unless a surf key is set. */
    private double keyWidth = 1.0;
    /** SKEY-2: the hit views' default key weights, the {@link MoveFormula}'s. */
    private static final double[] KEY_DEFAULTS = new MoveFormula().weights.clone();

    /**
     * A controller with empty views and no waves, for a battle on {@code battleField}.
     *
     * @param battleField the field, for our bullets leaving it
     * @param predictor the movement predictor the waves share
     */
    public MoveController(BattleField battleField, MovementPredictor predictor) {
        this.battleField = battleField;
        this.predictor = predictor;
        this.waveManager = new WaveManager();
        initSurfViews();
    }

    /**
     * SKEY-2: the opponent's surf key. The hit views (the {@link MoveFormula} views that log bullet hits:
     * normal and recent1 to recent6, what the fit models) search with the default weights times the key's
     * first nine values, and their danger kernel is the key's last value times as wide. The flatteners and
     * the simple view keep their weights and width. Null restores the defaults, so a battle against an
     * opponent with no key plays exactly as before.
     *
     * @param key nine weight multipliers then the width's ({@link hadur117.core.shieldmode.ShieldList#surfKeyFor}), or null
     */
    public void setSurfKey(double[] key) {
        double[] w = KEY_DEFAULTS.clone();
        if (key != null) {
            for (int i = 0; i < w.length; i++) w[i] *= key[i];
        }
        keyWidth = key == null ? 1.0 : key[w.length];
        for (KnnView<TimestampedGuessFactor> view : views) {
            if (keyed(view)) view.setWeights(w.clone());
        }
    }

    /** SKEY-2: whether the surf key acts on {@code view}: a {@link MoveFormula} view that logs bullet hits. */
    private static boolean keyed(KnnView<TimestampedGuessFactor> view) {
        return view.logBulletHits && view.formula.getClass() == MoveFormula.class;
    }

    /** SKEY-2: the kernel width {@code view} uses: the key's width on a keyed view, else the bare bandwidth. */
    private double viewBandwidth(KnnView<TimestampedGuessFactor> view, double bandwidth) {
        return (keyed(view) ? bandwidth * keyWidth : bandwidth) * kernelScale;
    }

    /** SURF-3: whether the neighbour counts have been scaled (once a battle). */
    private boolean neighboursScaled;

    /** SURF-2: the multiplier on every view's kernel width; 1 is off. */
    private double kernelScale = 1.0;

    /** SURF-2: widen (over 1) or narrow (under 1) every danger view's kernel. */
    public void setKernelScale(double scale) {
        this.kernelScale = scale > 0 ? scale : 1.0;
    }

    /**
     * SURF-3: scale the neighbour count of every view that averages more than one: its cap by {@code m} and
     * its points per neighbour by {@code 1/m}, so a search returns about {@code m} times as many. Call once, at set-up.
     */
    public void scaleNeighbours(double m) {
        if (!(m > 0) || m == 1.0 || neighboursScaled) return;
        neighboursScaled = true;
        for (KnnView<TimestampedGuessFactor> v : views) {
            if (v.kSize <= 1) continue;
            v.kSize = Math.max(2, (int) Math.round(v.kSize * m));
            v.kDivisor = Math.max(1, (int) Math.round(v.kDivisor / m));
        }
    }

    /** SKEY-2: the kernel width's multiplier now in force (1 with no surf key). */
    public double keyWidth() {
        return keyWidth;
    }

    /** SKEY-2: view {@code i}'s key weights, for tests. */
    double[] viewKeyWeights(int i) {
        return views.get(i).formula.weights.clone();
    }

    /** SKEY-2: whether the surf key acts on view {@code i}, for tests. */
    boolean viewInKeySpace(int i) {
        return keyed(views.get(i));
    }

    /**
     * MOVE-4 or MOVE-21: the kernel's weight for a neighbour at angle {@code at}: the integrated
     * mass, or with the point kernel on, {@code 2^-|u|} at the intersection's centre
     * ({@code u} in bandwidths), scaled by the share of the intersection the shadows leave.
     */
    double kernel(double at, double bandwidth, List<double[]> segments) {
        return kernelMass(at, bandwidth, segments);
    }

    /** VISIT-1: the view of our own crossings on the enemy's waves, null while off (duel only). */
    private KnnView<TimestampedGuessFactor> visitView;

    /** CROWD-1: the danger crowd, null while off (duel only). */
    private DangerCrowd crowd;

    /**
     * CROWD-1: turns the danger crowd on or off. On, the views' score at an intersection is the share of
     * the crowd's distribution for the wave that lies on it, and the aim members and the head-on floor are
     * not laid over it (the crowd fires the simple aims itself). Off drops the crowd and what it learned.
     *
     * @param on whether the crowd prices the surf
     */
    public void setCrowd(boolean on) {
        setCrowd(on, 0);
    }

    /**
     * CROWD-1, CROWD-12: as {@link #setCrowd(boolean)}, with every member's store held to at most
     * {@code limit} outcomes. A crowd already on is kept, with what it learned, unless the limit changes;
     * then it is made again with the new one.
     *
     * @param on whether the crowd prices the surf
     * @param limit the most outcomes a member keeps; 0 for the bank's own caps
     */
    public void setCrowd(boolean on, int limit) {
        setCrowd(on, limit, false);
    }

    /**
     * CROWD-26: as {@link #setCrowd(boolean, int)}, with the bank chosen: our own, or the second bank of fitted
     * numbers ({@code mov.bank=1}). A crowd already on is kept unless the limit or the bank changes.
     *
     * @param on whether the crowd prices the surf
     * @param limit the most outcomes a member keeps; 0 for the bank's own caps
     * @param second true for the second bank
     */
    public void setCrowd(boolean on, int limit, boolean second) {
        setCrowd(on, limit, second, 0);
    }

    /**
     * CROWD-28: as {@link #setCrowd(boolean, int, boolean)}, with the learned copy of this enemy's gun as one
     * more member. A crowd already on is kept unless one of the settings changes.
     *
     * @param on whether the crowd prices the surf
     * @param limit the most outcomes a member keeps; 0 for the bank's own caps
     * @param second true for the second bank
     * @param copy the fixed factor on the copy member's weight; 0 for no such member
     */
    public void setCrowd(boolean on, int limit, boolean second, double copy) {
        int effective = Math.max(0, limit);
        double factor = Math.max(0, copy);
        if (!on) crowd = null;
        else if (crowd == null || effective != crowdLimit || second != crowdSecond || factor != crowdCopy) {
            crowd = second ? CrowdBank.second(effective) : effective > 0 ? CrowdBank.ours(effective) : CrowdBank.ours();
            if (factor > 0) crowd = crowd.with(new CrowdMember.Copy(factor));
        }
        crowdLimit = effective;
        crowdSecond = second;
        crowdCopy = factor;
    }

    /** CROWD-28: the factor the crowd's copy member was made with; 0 for none. */
    private double crowdCopy;

    /** CROWD-28: the copy member's share of the crowd's weight, for records and tests; 0 with none. */
    double crowdCopyWeight() {
        return crowd == null || crowdCopy == 0 ? 0 : crowd.weight(crowd.members().size() - 1);
    }

    /** CROWD-26: whether the crowd was made from the second bank. */
    private boolean crowdSecond;

    /** CROWD-12: the store limit the crowd was made with; 0 for the bank's own caps. */
    private int crowdLimit;

    /** CROWD-6: our last ticks, which the crowd's inputs are read from. */
    private final CrowdInputs crowdInputs = new CrowdInputs();
    /** CROWD-6: the tick of the enemy's last shot this round, 0 before one. */
    private long crowdLastShot;
    /** CROWD-6: the enemy wave made on the last tick we were given one, and that tick. */
    private Wave crowdState;
    private long crowdStateTime = Long.MIN_VALUE;

    /**
     * CROWD-6: with the crowd on, files our state this tick and has the crowd keep, for the enemy wave made
     * on it, what its inputs need beyond the wave's own fields. Does nothing while the crowd is off.
     *
     * @param w the enemy wave made this tick
     * @param time the tick
     * @param me where we are
     * @param velocity our velocity, px per tick, signed as the engine gives it
     * @param enemyHeatTicks ticks until the enemy's gun is cool, estimated
     */
    public void tagCrowd(Wave w, long time, Point2D.Double me, double velocity, double enemyHeatTicks) {
        if (crowd == null) return;
        // A gun aims on what it saw the tick before its bullet leaves, so the wave is given our state of
        // that tick: the wave made then, and our last ticks as they stood before this one is filed.
        Wave state = crowdStateTime == time - 1 ? crowdState : null;
        if (state == null) crowdInputs.record(time, me.x, me.y, velocity);
        long seen = state == null ? time : time - 1;
        Point2D.Double stood = state == null ? me : state.targetLocation;
        double heat = Math.floor(Math.max(0.0, enemyHeatTicks)) + (state == null ? 0 : 1);
        double virtuality = Math.min(heat, 1.0 + (seen - crowdLastShot));
        // Where we stood on the nearest bullet's wave still on its way, for guns that fire there again.
        double[] nearest = {Double.POSITIVE_INFINITY, 0.0};
        waveManager.forAllWaves(other -> {
            if (!other.firingWave || other.altWave) return;
            double toGo = other.sourceLocation.distance(stood) - other.distanceTraveled(seen);
            if (toGo > 0 && toGo < nearest[0]) {
                nearest[0] = toGo;
                nearest[1] = crowd.guessFactor(other, DiaUtils.absoluteBearing(other.sourceLocation, stood));
            }
        });
        // CROWD-9: our speed across the line of fire this tick, for the members that read our movement.
        double across = Math.abs(w.targetVelocity) * Math.sin(w.targetRelativeHeading) * w.orbitDirection;
        if (state == null) crowd.onTick(across);
        double[] raw = crowdInputs.raw(crowd.shots(), virtuality, nearest[1]);
        raw[CrowdInputs.RAW_TICK] = crowd.ticks();
        crowd.tag(w, raw, state);
        if (state != null) {
            crowdInputs.record(time, me.x, me.y, velocity);
            crowd.onTick(across);
        }
        crowdState = w;
        crowdStateTime = time;
    }

    /**
     * RAM-41: the wave of a shot the enemy has not fired yet, without what the crowd reads: enough to time a dodge by.
     *
     * @param fired our state on the tick it leaves
     * @param source where the enemy will be then
     * @param power the shot's power
     * @return the wave
     */
    Wave shotAhead(RobotState fired, Point2D.Double source, double power) {
        // The round is the real one: the caches drop what belongs to another.
        Wave w = new Wave("", source, fired.location, crowdState == null ? 0 : crowdState.fireRound, fired.time, power,
            fired.heading, fired.velocity, fired.velocity < 0 ? -1 : 1, battleField, predictor);
        w.setDistance(source.distance(fired.location));
        return w;
    }

    /**
     * RAM-41: tells the crowd what it reads of a shot not fired yet, at the end of a path we have not driven yet.
     * Only for pricing: the caller has the crowd forget it afterwards.
     *
     * @param shot the wave, from {@link #shotAhead}
     * @param path our states from now on, tick by tick; the shot leaves on the last one's tick
     * @param air the waves in the air now
     */
    void readAhead(Wave shot, List<RobotState> path, List<Wave> air) {
        // The wave made this tick holds what was seen before the path begins.
        Wave made = crowdStateTime == path.get(0).time ? crowdState : null;
        if (path.size() == 1 && made != null && crowd.raw(made) != null) {
            // A shot leaving now is the one this tick's wave stands for.
            shot.setWallDistances();
            shot.firingWave = true;
            shot.supposed = true;
            shot.aimStates = made.aimStates;
            crowd.tag(shot, crowd.raw(made), crowd.state(made));
            return;
        }
        Point2D.Double source = shot.sourceLocation;
        RobotState fired = path.get(path.size() - 1);
        // The gun aims on what it sees a tick before the bullet leaves.
        RobotState seen = path.size() > 1 ? path.get(path.size() - 2) : fired;
        CrowdInputs ahead = crowdInputs.copy();
        for (int i = 0; i + 1 < path.size(); i++) {
            RobotState s = path.get(i);
            ahead.record(s.time, s.location.x, s.location.y, s.velocity);
        }
        double here = 0;
        double nearest = Double.POSITIVE_INFINITY;
        for (Wave w : air) {
            double toGo = w.sourceLocation.distance(seen.location) - w.distanceTraveled(seen.time);
            if (toGo > 0 && toGo < nearest) {
                nearest = toGo;
                here = crowd.guessFactor(w, DiaUtils.absoluteBearing(w.sourceLocation, seen.location));
            }
        }
        double[] raw = ahead.raw(crowd.shots(), 0, here);
        // No tick of our recorded movement ends where this path does, so the pattern members keep silent.
        raw[CrowdInputs.RAW_TICK] = 0;
        Wave state = shotAhead(seen, source, shot.bulletPower());
        state.setWallDistances();
        shot.setWallDistances();
        shot.firingWave = true;
        shot.supposed = true;
        double[][] aims = new double[hadur117.core.physics.SimpleAims.LAGS][];
        double[][] before = made == null ? null : made.aimStates;
        for (int lag = 0; lag < aims.length; lag++) {
            int i = path.size() - 1 - lag;
            if (i <= 0 && before != null && -i < before.length) {
                aims[lag] = before[-i];
                continue;
            }
            if (i < 0) break;
            RobotState s = path.get(i);
            double turn = i > 0 ? Angles.normalRelativeAngle(s.heading - path.get(i - 1).heading) : 0;
            aims[lag] = new double[] {s.location.x, s.location.y, s.heading, s.velocity, turn,
                raw[CrowdInputs.RAW_MEAN_SPEED], source.x, source.y, 0};
        }
        shot.aimStates = aims;
        crowd.tag(shot, raw, state);
    }

    /** CROWD-1: the crowd, or null while it is off; for tests and records. */
    DangerCrowd crowd() {
        return crowd;
    }

    /** CROWD-1: how many enemy bullets the crowd has seen; -1 while it is off. */
    public int crowdBullets() {
        return crowd == null ? -1 : crowd.bullets();
    }

    /** VISIT-1: the visit view's share of the danger, in [0, 1]; 0 is off. */
    private double visitShare;

    /** VISIT-2: whether a wave that carried no bullet teaches the visit view (true unless a line says otherwise). */
    private boolean visitEveryWave = true;

    /** VISIT-1: the crossings the visit view holds before it joins the danger. */
    static final int VISIT_MIN = 150;

    /** VISIT-1: the most neighbours the visit view reads, and the crossings it holds per neighbour. */
    static final int VISIT_K = 100, VISIT_K_DIVISOR = 10;

    /** VISIT-1: the most crossings the visit view keeps, oldest dropped first (RES-2). */
    static final int VISIT_CAP = 30_000;

    /** VISIT-1: added to a neighbour's feature distance, so a crossing filed in the same situation counts for much, not for all. */
    static final double VISIT_FLOOR = 0.05;

    /**
     * VISIT-1: turns on the visit view: where we crossed every enemy wave, filed by our situation on the
     * wave's fire tick as a gun that learns from our movement files it ({@link VisitFormula}). Once it holds
     * {@value #VISIT_MIN} crossings, the views' score at an intersection is that score times
     * {@code 1 - share} plus the view's own density there times {@code share}. The view is never among
     * {@link #viewCount()}'s views: the records that list those keep their layout.
     *
     * <p>The mix is made on the views' score, before the aim members (MOVE-29) and the head-on floor are
     * laid over it: the views' member of that ensemble is priced, and taught, with the visit density in it,
     * so against a gun the members have found to fire one simple aim the view fades with the views' weight.
     * Where the other views hold no data, the same mix is made on their fallback score, which is on its own
     * scale (the sum of two assumed guns at weights 3 and 1). Like every view's, its neighbours are searched
     * once per surfed wave, so crossings filed while that wave is in the air join at the next wave.</p>
     *
     * @param share the view's share of the views' score, clamped to [0, 1]; 0 turns the view off and drops
     *     what it held
     * @param everyWave VISIT-2: false files only the waves that carried a bullet
     */
    public void setVisitView(double share, boolean everyWave) {
        visitShare = Math.max(0.0, Math.min(1.0, share));
        visitEveryWave = everyWave;
        if (visitShare <= 0) {
            // Off: nothing is filed and nothing is kept, so another opponent's crossings never price this one.
            visitView = null;
        } else if (visitView == null) {
            visitView = new KnnView<TimestampedGuessFactor>(new VisitFormula())
                .setK(VISIT_K).setKDivisor(VISIT_K_DIVISOR).setMaxDataPoints(VISIT_CAP).visitsOn()
                .setName("visit");
            visitView.setKShare(kShare);
        }
    }

    /** VISIT-1: the visit view's share of the danger. */
    public double visitShare() {
        return visitShare;
    }

    /** VISIT-1: the crossings the visit view holds; 0 while it is off. */
    public int visitCount() {
        return visitView == null ? 0 : visitView.size();
    }

    /**
     * VISIT-1: {@code score} with the visit view's density mixed in at its share: each neighbour puts the
     * surf's kernel at the guess factor we crossed its wave at, weighing 1 over its feature distance plus
     * {@value #VISIT_FLOOR}; the bullet shadows cut the kernel as they do for every view. Unchanged while
     * the view is off or holds fewer than {@value #VISIT_MIN} crossings.
     *
     * @param scale the size of {@code score} against a view's mean kernel: 1 for the views' own score, the
     *     sum of the fallback's weights for the no-data fallback, so the share is a share of like-sized scores
     */
    private double withVisits(double score, Wave w, double dangerAngle, double bandwidth, List<double[]> segments,
                              int surfWaveIndex, double scale) {
        if (visitView == null || visitShare <= 0 || visitView.size() < VISIT_MIN) return score;
        List<KdTree.Entry<TimestampedGuessFactor>> neighbors = getNearestNeighbors(visitView, w, surfWaveIndex);
        double density = 0;
        double weight = 0;
        for (KdTree.Entry<TimestampedGuessFactor> entry : neighbors) {
            double scanWeight = 1.0 / (VISIT_FLOOR + Math.sqrt(Math.max(entry.distance, 0.0)));
            double angle = DiaUtils.normalizeAngle(w.firingAngle(entry.value.guessFactor), dangerAngle);
            density += scanWeight * kernel(angle, bandwidth, segments);
            weight += scanWeight;
        }
        if (!(weight > 0)) return score;
        return (1.0 - visitShare) * score + visitShare * scale * density / weight;
    }

    /**
     * VISIT-2: files our crossing of a wave that carried no bullet in the visit view. A wave no logged
     * state touched (scans missed while it crossed us) files nothing.
     */
    private void onIdleWaveBreak(Wave w, List<RobotState> breakStates, long currentTime) {
        Wave.Intersection intersection = w.preciseIntersection(breakStates);
        if (intersection == null) return;
        double gf = w.guessFactor(intersection.angle);
        if (visitView != null && visitEveryWave) visitView.logWave(w, new TimestampedGuessFactor(w.fireRound, currentTime, gf));
        // CROWD-2: every wave we cross teaches the crowd's flatteners.
        if (crowd != null) crowd.onVisit(w, intersection.angle);
    }

    /** DODGE-2: the simple-aim dodger the surf asks, or null when it is off (duel only). */
    private ShotDodger shotDodger;

    /** MOVE-29: the simple aims as danger members beside the views, or null when off (duel only). */
    private AimMembers aimMembers;

    /** MOVE-29: sets the aim members; null turns them off. */
    public void setAimMembers(AimMembers members) {
        this.aimMembers = members;
    }

    /** MOVE-29: the aim members, or null when off. */
    public AimMembers aimMembers() {
        return aimMembers;
    }

    /**
     * MOVE-71: the head-on floor, 0 when off (duel only, per opponent). Against an opponent the
     * table names as a mostly head-on shooter, an intersection's danger is at least this share of
     * the surf's kernel on the head-on angle (the bearing to us at the wave's tick and the two
     * before, whichever lies closest), taken as a maximum with the views' and members' danger, so
     * a wave whose views are cold still keeps us off the fire bearing.
     */
    private double headOnFloor;

    /**
     * CONF-3: the hit percentage, less its margin, that turns the flattener and flattener2 views on (4.5 unless set).
     */
    public void setFlattenerThreshold(double percent) {
        flattener.setPaddedHitThreshold(percent);
        flattener2.setPaddedHitThreshold(percent);
    }

    /**
     * CONF-3: the decay divisor per step back in time of the four decaying hit views (recent3 to recent6) and
     * flattener2 (1.8 unless set).
     */
    public void setDecay(double divisor) {
        for (KnnView<TimestampedGuessFactor> v : views) {
            String n = v.name;
            if (n.equals("recent3") || n.equals("recent4") || n.equals("recent5") || n.equals("recent6")) v.setDecayRate(divisor);
        }
        flattener2.setDecayRate(divisor);
    }

    /**
     * MOVE-103: turns the flattener views on for {@code hold} ticks once {@code at} heavy bullets have hit us inside that
     * span; {@code at} of 0 leaves it off.
     */
    public void setLockBreak(int at, int hold) {
        lockMonitor = at > 0 ? new LockMonitor(at, hold) : null;
    }

    /** MOVE-103: the tick the next danger score is for, and a new round's reset of the monitor. */
    public void lockTick(long time, boolean newRound) {
        lockTime = time;
        if (newRound && lockMonitor != null) lockMonitor.reset();
    }

    /** MOVE-103: a bullet of {@code power} hit us at {@code time}. */
    public void lockHit(long time, double power) {
        if (lockMonitor != null) lockMonitor.hit(time, power);
    }

    /** MOVE-103: whether the lock break is tripped at the tick last given to {@link #lockTick}. */
    public boolean lockTripped() {
        return lockMonitor != null && lockMonitor.tripped(lockTime);
    }

    /** CONF-3: the flattener's padded threshold now in force. */
    public double flattenerThreshold() {
        return flattener.paddedHitThreshold;
    }

    /** CONF-3: flattener2's decay divisor now in force. */
    public double decay() {
        return flattener2.decayRate;
    }

    /** MOVE-71: sets the head-on floor's share; 0 turns it off. */
    public void setHeadOnFloor(double share) {
        this.headOnFloor = Math.max(0.0, Math.min(1.0, share));
    }

    /** MOVE-71: the head-on floor's share, 0 when off. */
    public double headOnFloor() {
        return headOnFloor;
    }

    /** MOVE-71: the danger with the head-on floor applied, {@code danger} as it is when off. */
    private double withHeadOnFloor(Wave w, double danger, double dangerAngle, double bandwidth, List<double[]> segments) {
        if (!(headOnFloor > 0)) return danger;
        double[] aims = w.simpleAims();
        if (aims == null) return danger;
        double best = 0;
        for (int lag = 0; lag < hadur117.core.physics.SimpleAims.LAGS; lag++) {
            double angle = aims[lag * hadur117.core.physics.SimpleAims.TYPES + hadur117.core.physics.SimpleAims.HEAD_ON];
            if (Double.isNaN(angle)) continue;
            best = Math.max(best, kernel(DiaUtils.normalizeAngle(angle, dangerAngle), bandwidth, segments));
        }
        double floor = headOnFloor * best;
        return Double.isNaN(danger) ? danger : Math.max(danger, floor);
    }

    /** MOVE-33: visit-trained learning-gun mimics as aim members after the aims, or null when off (duel only). */
    private GunMimics memberMimics;

    /**
     * MOVE-33: sets the mimic members, read only while the aim members are on and built with
     * room for them ({@link AimMembers#AimMembers(int)}); null turns them off.
     */
    public void setMemberMimics(GunMimics mimics) {
        this.memberMimics = mimics;
    }

    /** DODGE-2: sets the dodger the surf asks for each wave's danger; null turns it off. */
    public void setShotDodger(ShotDodger dodger) {
        this.shotDodger = dodger;
    }

    /** DODGE-5: whether a wave that passed us without a hit teaches the dodger (off by default). */
    private boolean dodgePasses;

    /** DODGE-5: sets whether the waves that pass us without a hit teach the dodger. */
    public void setDodgePasses(boolean on) {
        this.dodgePasses = on;
    }

    /** RAM-20: the wave the last {@link #updateFiringWave} marked, null when it found none. */
    private Wave lastFiringWave;

    /** RAM-20: the wave the last {@link #updateFiringWave} marked as the enemy's shot, null when it found none. */
    public Wave lastFiringWave() {
        return lastFiringWave;
    }

    /** DODGE-2: the dodger, or null. */
    public ShotDodger shotDodger() {
        return shotDodger;
    }

    /** MOVE-16: the view's weight in the danger average: its own, times its multiplier when on. */
    private double effectiveWeight(int i) {
        KnnView<TimestampedGuessFactor> view = views.get(i);
        return view.weight * viewLearnMultiplier(i);
    }

    /** MOVE-110: the exponent of each view's learned weight multiplier; 0 is off. */
    private double viewLearn;

    /** MOVE-110: each view's decayed sum of the shares of its mass at the angles bullets hit us at. */
    double[] viewHitScore = new double[0];

    /** MOVE-110: each view's decayed count of the hits it scored, the divisor of its mean. */
    private double[] viewHitCount = new double[0];

    /** MOVE-110: each view's weight multiplier, refreshed when a hit is scored or the exponent changes. */
    private double[] viewMultiplier = new double[0];

    /** MOVE-110: how fast a view's score forgets (per hit). */
    private static final double VIEW_LEARN_DECAY = 0.9;

    /**
     * MOVE-110: weights each danger view by the density it put where bullets hit us, to this power.
     *
     * @param exponent the power on a view's mean share over the mean of the views; 0 or less turns it off
     */
    public void setViewLearn(double exponent) {
        this.viewLearn = Math.max(0, exponent);
        refreshViewMultipliers();
    }

    /** MOVE-110: the view's weight multiplier; 1 when off or while fewer than two views have a mean. */
    double viewLearnMultiplier(int i) {
        return i < viewMultiplier.length ? viewMultiplier[i] : 1.0;
    }

    /** MOVE-110: recomputes every view's multiplier from the decayed means (mean over the views that have one). */
    private void refreshViewMultipliers() {
        int n = viewHitScore.length;
        viewMultiplier = new double[n];
        Arrays.fill(viewMultiplier, 1.0);
        if (viewLearn <= 0) return;
        double[] mean = new double[n];
        double sum = 0;
        int have = 0;
        for (int i = 0; i < n; i++) {
            if (viewHitCount[i] > 0) {
                mean[i] = viewHitScore[i] / viewHitCount[i];
                sum += mean[i];
                have++;
            }
        }
        if (have < 2 || sum <= 0) return;
        double avg = sum / have;
        for (int i = 0; i < n; i++) {
            if (viewHitCount[i] > 0) {
                viewMultiplier[i] = Math.min(4.0, Math.max(0.25, Math.pow((mean[i] + 1e-9) / avg, viewLearn)));
            }
        }
    }

    /**
     * MOVE-110: scores each view by the share of its mass that lies within our width of the angle a
     * bullet hit us at, as the view stood before it learned this hit. Every view with data scores,
     * whether or not it is in the danger blend yet.
     */
    void scoreViewsOnHit(Wave w, double hitGF, Point2D.Double bulletLocation) {
        int n = views.size();
        if (viewHitScore.length < n) {
            viewHitScore = Arrays.copyOf(viewHitScore, n);
            viewHitCount = Arrays.copyOf(viewHitCount, n);
        }
        double angle = w.firingAngle(hitGF);
        double range = Math.max(HitForensics.HALF_WIDTH, w.sourceLocation.distance(bulletLocation));
        Wave.Intersection at = new Wave.Intersection(angle, Math.atan(HitForensics.HALF_WIDTH / range));
        List<double[]> segments = w.transmission(at);
        try {
            validateCache(w, FORENSICS_CACHE);
            for (int i = 0; i < n; i++) {
                KnnView<TimestampedGuessFactor> view = views.get(i);
                if (view.effectiveSize() == 0) continue;
                List<KdTree.Entry<TimestampedGuessFactor>> neighbors =
                    getNearestNeighbors(view, w, FORENSICS_CACHE);
                double[] decay = view.getDecayWeights(neighbors);
                double density = 0;
                double mass = 0;
                for (int k = 0; k < decay.length; k++) {
                    KdTree.Entry<TimestampedGuessFactor> entry = neighbors.get(k);
                    double scanWeight = decay[k]
                        / Math.sqrt(Math.max(entry.distance, MIN_DISTANCE)) * entry.value.weight();
                    double x = DiaUtils.normalizeAngle(w.firingAngle(entry.value.guessFactor), angle);
                    density += scanWeight * kernel(x, viewBandwidth(view, at.bandwidth), segments);
                    mass += scanWeight;
                }
                viewHitScore[i] = viewHitScore[i] * VIEW_LEARN_DECAY + (mass > 0 ? density / mass : 0);
                viewHitCount[i] = viewHitCount[i] * VIEW_LEARN_DECAY + 1;
            }
        } finally {
            for (KnnView<TimestampedGuessFactor> view : views) view.cachedNeighbors.remove(FORENSICS_CACHE);
            cacheOwners.remove(FORENSICS_CACHE);
        }
        refreshViewMultipliers();
    }

    /**
     * Builds the eleven danger views. Each is set by its weight in the danger average, its k
     * (the most neighbours a search returns) and k divisor (a view of n points uses at most
     * n / divisor neighbours, and at least 1), its point cap, its thresholds, its age decay
     * and what it learns from:
     *
     * <ul>
     * <li>"simple": no thresholds, so it is on from the first hit; a stranger's surf starts
     *     with it alone (DIAL-1).</li>
     * <li>"normal": on once their hit rate is at least 3%.</li>
     * <li>"recent1" to "recent6": on at 2.5%, weight 100 each. recent1 and recent2 keep only
     *     the last 1 and 5 hits; recent3 to recent6 keep every hit (to the default cap) but
     *     decay by age, and use 1, 7, 35 and 100 neighbours.</li>
     * <li>"lightFlattener": the {@link MoveFormula} space, learning from every wave, on once
     *     the hit rate less its margin of error is at least 3% (a padded threshold, DIAL-1).</li>
     * <li>"flattener" and "flattener2": the {@link FlattenerFormula} space, learning from
     *     every wave, on once the padded hit rate is at least {@value #FLATTENER_THRESHOLD}% (MOVE-5); flattener2 holds 2,000
     *     points and decays by age. These are the views ADAPT-2 and MOVE-2 turn on early.</li>
     * </ul>
     *
     * <p>The hit views learn from {@link #logBulletHit}, the visit views from
     * {@link #checkWaves}. The weights, k values and thresholds are tuning values; nothing
     * in the repository derives them.</p>
     */
    private void initSurfViews() {
        views.add(new KnnView<TimestampedGuessFactor>(new SimpleFormula())
            .setWeight(3).setK(25).setKDivisor(5).bulletHitsOn()
            .setName("simple"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(40).setK(20).setKDivisor(5).setHitThreshold(3.0).bulletHitsOn()
            .setName("normal"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(100).setK(1).setMaxDataPoints(1).setHitThreshold(2.5).bulletHitsOn()
            .setName("recent1"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(100).setK(1).setMaxDataPoints(5).setHitThreshold(2.5).bulletHitsOn()
            .setName("recent2"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(100).setK(1).setHitThreshold(2.5).setDecayRate(DECAY_RATE).bulletHitsOn()
            .setName("recent3"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(100).setK(7).setKDivisor(4).setHitThreshold(2.5).setDecayRate(DECAY_RATE).bulletHitsOn()
            .setName("recent4"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(100).setK(35).setKDivisor(3).setHitThreshold(2.5).setDecayRate(DECAY_RATE).bulletHitsOn()
            .setName("recent5"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(100).setK(100).setKDivisor(2).setHitThreshold(2.5).setDecayRate(DECAY_RATE).bulletHitsOn()
            .setName("recent6"));
        views.add(new KnnView<TimestampedGuessFactor>(new MoveFormula())
            .setWeight(10).setK(50).setMaxDataPoints(1000).setKDivisor(5)
            .setPaddedHitThreshold(3.0).visitsOn()
            .setName("lightFlattener"));
        flattener = new KnnView<TimestampedGuessFactor>(new FlattenerFormula())
            .setWeight(50).setK(25).setMaxDataPoints(300).setKDivisor(12)
            .setPaddedHitThreshold(FLATTENER_THRESHOLD).visitsOn()
            .setName("flattener");
        views.add(flattener);
        flattener2 = new KnnView<TimestampedGuessFactor>(new FlattenerFormula())
            .setWeight(500).setK(50).setMaxDataPoints(2000).setKDivisor(14)
            .setPaddedHitThreshold(FLATTENER_THRESHOLD).setDecayRate(DECAY_RATE).visitsOn()
            .setName("flattener2");
        views.add(flattener2);
    }

    /**
     * MOVE-109: adds a hit view in the {@link WallFormula} space, 25 neighbours at most, decaying with age like
     * the longer recent views, on at the same 2.5% hit rate, at this weight in the danger average.
     *
     * @param weight the view's weight (the recent views carry 100); 0 or less adds nothing
     */
    public void addWallView(double weight) {
        if (weight <= 0) return;
        views.add(new KnnView<TimestampedGuessFactor>(new WallFormula())
            .setWeight(weight).setK(25).setKDivisor(3).setHitThreshold(2.5).setDecayRate(DECAY_RATE).bulletHitsOn()
            .setName("wall"));
    }

    /**
     * ADAPT-2, DIAL-1: the enemy's normalised hit rate on us as the profile knows it. While
     * its margin of error is narrower than the live estimate's, it decides which danger views
     * are enabled, so a gun the profile rates T3 meets the flattener from the first wave.
     *
     * @param hitRate the profile's normalised hit rate, as a fraction
     * @param marginOfError its 95% margin of error, as a fraction
     */
    public void setPrior(double hitRate, double marginOfError) {
        this.priorHitPercentage = 100.0 * hitRate;
        this.priorMarginOfError = 100.0 * marginOfError;
    }

    /**
     * MOVE-24: the two flattener views stay off whatever the hit rate, and nothing forces the
     * visit-logging views on (ADAPT-2's flattener-first is not read); the other views go by their
     * thresholds. The top-5 census (PR #222) measured this, as the {@code flat} ablation (nf), at part
     * of +0.34 APS with swall. The duel sets it, in a duel only.
     *
     * @param flattenerOff true to keep the flatteners off
     */
    public void setFlattenerOff(boolean flattenerOff) {
        this.flattenerOff = flattenerOff;
    }

    /** MOVE-24: whether the flatteners are kept off. */
    public boolean flattenerOff() {
        return flattenerOff;
    }

    /**
     * ADAPT-2: while the prior stands, turn on the flattener views (the ones that learn from
     * every wave, not only hits) as soon as they hold data, whatever their thresholds say.
     * MOVE-2's first flavour sets it too, when the live hit rate beats the profile's. It
     * takes effect at the next danger score.
     *
     * @param flattenerFirst true to force the visit-logging views on whatever the thresholds
     */
    public void setFlattenerFirst(boolean flattenerFirst) {
        this.flattenerFirst = flattenerFirst;
    }

    /**
     * RES-4: forget the profile's estimate and the flattener it asked for; live data decides.
     * {@code HadurCore} calls it once the surf seed's trust finds the live hit rate diverging
     * from the profile's.
     */
    public void clearPrior() {
        this.priorHitPercentage = Double.NaN;
        this.priorMarginOfError = Double.NaN;
        this.flattenerFirst = false;
    }

    /**
     * The views whose thresholds the current estimate meets, data or not: the policy the
     * danger score applies (a view also needs data to count).
     *
     * @return the names of the views on, in the order they were built
     */
    public List<String> viewsOn() {
        List<String> on = new ArrayList<>();
        double[] estimate = viewEstimate();
        for (KnnView<TimestampedGuessFactor> view : views) {
            if (viewOn(view, estimate)) on.add(view.name);
        }
        return on;
    }

    /**
     * DIAL-1: the hit percentage and margin that decide the views: the more certain estimate.
     * Element 0 is the percentage, element 1 its margin, both in percent.
     */
    private double[] viewEstimate() {
        double hitPercentage = normalizedEnemyHitPercentage();
        double marginOfError = hitPercentageMarginOfError();
        // Before any wave has broken the live margin is 100, so any prior wins; as live waves
        // accumulate the live margin narrows and takes over once it is the tighter one.
        if (!Double.isNaN(priorHitPercentage) && priorMarginOfError < marginOfError) {
            hitPercentage = priorHitPercentage;
            marginOfError = priorMarginOfError;
        }
        return new double[] {hitPercentage, marginOfError};
    }

    /**
     * Whether {@code view} is on for {@code estimate} (percentage, margin): forced on when it
     * is a visit-logging (flattener) view and the flattener is forced (ADAPT-2, MOVE-2),
     * otherwise by its thresholds ({@link KnnView#thresholdsMet}).
     */
    private boolean viewOn(KnnView<TimestampedGuessFactor> view, double[] estimate) {
        // MOVE-103: a tripped lock monitor turns the flattener views on even where the duel keeps them off.
        if (lockMonitor != null && view.logVisits && lockMonitor.tripped(lockTime)) return true;
        if (flattenerOff) return view != flattener && view != flattener2 && view.thresholdsMet(estimate[0], estimate[1]);
        if (flattenerFirst && view.logVisits) return true;
        return view.thresholdsMet(estimate[0], estimate[1]);
    }

    /**
     * Whether the profile's estimate is deciding the danger views right now (the same test
     * as the view estimate's).
     *
     * @return true while a prior is set and its margin is narrower than the live one
     */
    public boolean priorInUse() {
        return !Double.isNaN(priorHitPercentage) && priorMarginOfError < hitPercentageMarginOfError();
    }

    /**
     * Receives one {@link #SAMPLE_WIDTH}-value sample per enemy bullet that hits us: the
     * {@link FlattenerFormula} point of the wave (0 to 10), the {@link SimpleFormula}
     * lateral-velocity value (11) and the guess factor that hit (12). The opponent profile
     * stores them as the surf seed a later battle replays through {@link #seed}.
     *
     * @param sampleSink the receiver, or null for none
     */
    public void setSampleSink(Consumer<double[]> sampleSink) {
        this.sampleSink = sampleSink;
    }

    /**
     * ADAPT-3: adds a seeded hit to every view that learns from bullet hits. The flattener
     * views learn from visits, which a seed does not hold, so they get none.
     *
     * @param sample a stored surf sample, laid out as {@link #setSampleSink} describes
     * @param weight the weight all of this battle's surf seeds share; RES-4 lowers it
     * @throws IllegalArgumentException if the sample is not {@link #SAMPLE_WIDTH} values long
     */
    public void seed(double[] sample, SeedWeight weight) {
        if (sample.length != SAMPLE_WIDTH) throw new IllegalArgumentException("a surf sample has 13 values");
        // Seeds are filed under round -1, numbered in load order: older than anything this
        // battle observes, so the decaying views weigh them least.
        TimestampedGuessFactor tsgf = new TimestampedGuessFactor(Timestamped.SEED_ROUND,
            seedsLoaded++, sample[12], weight);
        for (KnnView<TimestampedGuessFactor> view : views) {
            if (!view.logBulletHits || view.formula instanceof WallFormula) continue;
            double[] point;
            // Cut the sample to the view's space: the simple view takes flight time (0),
            // lateral velocity (11) and acceleration (4); the MoveFormula views the first nine.
            if (view.formula instanceof SimpleFormula) {
                point = new double[] {sample[0], sample[11], sample[4]};
            } else {
                point = Arrays.copyOf(sample, view.formula.weights.length);
            }
            view.logSeed(point, tsgf, weight);
        }
    }

    /**
     * Samples in the danger view called {@code name}, or -1 if there is none.
     *
     * @param name a view name, as {@link #viewsOn} gives them
     * @return the view's point count, seeds included
     */
    public int viewSize(String name) {
        for (KnnView<TimestampedGuessFactor> view : views) {
            if (view.name.equals(name)) return view.size();
        }
        return -1;
    }

    /**
     * Firing waves that have broken on us this battle, bullet-hit-bullet ones aside: the
     * sample size of the normalised hit rate.
     *
     * @return the count since the controller was made (not reset by {@link #initRound})
     */
    public int enemyFiringWaves() {
        return raw1v1ShotsFired;
    }

    /**
     * Whether each firing wave that broke on us since the last call hit us, in the order
     * the waves broke, bullet-hit-bullet ones aside. The list is handed over and emptied.
     * {@code HadurCore} drains it once a duel tick into the rolling hit-rate window that
     * DIST-1 and MOVE-2 read, so it never holds more than a tick's breaks.
     *
     * @return a new list, true for each wave that hit us
     */
    public List<Boolean> takeBrokenWaveOutcomes() {
        List<Boolean> taken = new ArrayList<>(brokenWaveOutcomes);
        brokenWaveOutcomes.clear();
        return taken;
    }

    /**
     * The bullet power of each firing wave that broke on us since the last call, in the order
     * the waves broke and one for each outcome {@link #takeBrokenWaveOutcomes} hands over, so a
     * caller drains both together (POW-11 counts each outcome in its power class). The list is
     * handed over and emptied.
     *
     * @return a new list of powers, as the waves carried them
     */
    public List<Double> takeBrokenWavePowers() {
        List<Double> taken = new ArrayList<>(brokenWavePowers);
        brokenWavePowers.clear();
        return taken;
    }

    /**
     * Their hits on us over those waves, each weighted by our angular width (normalised).
     *
     * @return the weighted hit count this battle; divided by {@link #enemyFiringWaves} it is
     *     {@link #normalizedEnemyHitRate}
     */
    public double enemyWeightedHits() {
        return weighted1v1ShotsHit;
    }

    /**
     * Starts a round, or recovers after a fault (RES-1): drops the waves, our bullets and
     * this round's counts, and the cached neighbours. What the views learned and the
     * battle's hit counts are kept.
     */
    public void initRound() {
        waveManager.initRound();
        if (crowd != null) crowd.onRound();
        crowdInputs.newRound();
        crowdLastShot = 0;
        crowdState = null;
        crowdStateTime = Long.MIN_VALUE;
        raw1v1ShotsFiredThisRound = 0;
        raw1v1ShotsHitThisRound = 0;
        weighted1v1ShotsHitThisRound = 0;
        lastBulletPower = 0;
        brokenWaveOutcomes.clear();
        brokenWavePowers.clear();
        ourBullets.clear();
        deathTurns.clear();
        plan = List.of();
        lastPlans.clear();
        lastPlanTimes.clear();
        lastOptions.clear();
        lastChosen.clear();
        lastOptionTimes.clear();
        newestWave = null;
        provisionalTime = -1;
        provisionalAnchor = -1;
        shadowedWaves = 0;
        shadowComputations = 0;
        // A new version, so no wave can match a stale one and skip its shadow computation.
        bulletsVersion++;
        clearNeighborCache();
    }

    /** The round's share of the battle counts above; kept up to date but not read here. */
    private int raw1v1ShotsFiredThisRound;
    private int raw1v1ShotsHitThisRound;
    private double weighted1v1ShotsHitThisRound;
    /** Whether each firing wave broken since the last {@link #takeBrokenWaveOutcomes} hit us. */
    private final List<Boolean> brokenWaveOutcomes = new ArrayList<>();
    /** The power of each wave in {@link #brokenWaveOutcomes}, in the same order (POW-11). */
    private final List<Double> brokenWavePowers = new ArrayList<>();
    /** MOVE-1: our bullets in flight, oldest first, for the shadows they cast. */
    private final List<OurBullet> ourBullets = new ArrayList<>();
    /** MOVE-8: where the surf's plan puts us on each wave in the air; empty when it has none. */
    private List<PlanInterval> plan = List.of();
    /** MOVE-9: the last plan interval published for each wave this round, by identity. */
    private final Map<Wave, PlanInterval> lastPlans = new IdentityHashMap<>();
    /** MOVE-9: the tick each of {@link #lastPlans} was published. */
    private final Map<Wave, Long> lastPlanTimes = new IdentityHashMap<>();
    /**
     * MOVE-10: each three-option surf option's first plan on a wave, by option ordinal: the
     * first tick the wave was surfed, when the options were furthest apart.
     */
    private final Map<Wave, PlanInterval[]> lastOptions = new IdentityHashMap<>();
    /** MOVE-10: the ordinal of the option taken when {@link #lastOptions} was published. */
    private final Map<Wave, Integer> lastChosen = new IdentityHashMap<>();
    /** MOVE-10: the tick {@link #lastOptions} was published. */
    private final Map<Wave, Long> lastOptionTimes = new IdentityHashMap<>();
    /** The tick of the latest {@link #checkWaves}, the duel tick a plan is published on. */
    private long lastCheckTime = -1;
    /** MOVE-1: waves that have had a shadow this round. */
    private int shadowedWaves;
    /** Bumped whenever the bullets in flight change; a wave's shadows are current at one version. */
    private long bulletsVersion;
    /** MOVE-1: shadow computations this round, for the round record (TIME-1's saving shows here). */
    private int shadowComputations;

    /**
     * Forgets every view's cached neighbour searches. The cache is keyed by the index of the
     * surfed wave, so it must be cleared whenever the wave at an index changes (a new wave is
     * surfed), when k changes, and at each round.
     */
    public void clearNeighborCache() {
        for (KnnView<TimestampedGuessFactor> view : views) {
            view.clearCache();
        }
        if (visitView != null) visitView.clearCache();
        cacheOwners.clear();
    }

    /** MOVE-7: the wave each surf index's cached neighbours were searched for. */
    private final Map<Integer, Wave> cacheOwners = new HashMap<>();

    /**
     * MOVE-7: drops the cached neighbours of a surf index whose wave is not the one they
     * were searched for, so a wave that moved up the surf order never reads another's.
     */
    private void validateCache(Wave w, int surfWaveIndex) {
        if (cacheOwners.get(surfWaveIndex) == w) return;
        for (KnnView<TimestampedGuessFactor> view : views) view.cachedNeighbors.remove(surfWaveIndex);
        if (visitView != null) visitView.cachedNeighbors.remove(surfWaveIndex);
        cacheOwners.put(surfWaveIndex, w);
    }

    /**
     * TIME-1: the share of k every danger view uses; 1 is all of it. The tick budget
     * sets 0.5 from computation level 2.
     *
     * @param kShare the share, in (0, 1]
     */
    public void setKShare(double kShare) {
        // Called every duel tick: only a change costs anything (and drops the cached searches,
        // which were made with the old k).
        if (kShare == this.kShare) return;
        this.kShare = kShare;
        for (KnnView<TimestampedGuessFactor> view : views) view.setKShare(kShare);
        if (visitView != null) visitView.setKShare(kShare);
        clearNeighborCache();
    }

    /** The share of k last passed to the views. */
    private double kShare = 1.0;

    /**
     * MOVE-1: one of our bullets has left the gun.
     *
     * @param bullet the bullet, fired from where we stood along the gun's heading
     */
    public void ourBulletFired(OurBullet bullet) {
        ourBullets.add(bullet);
        bulletsVersion++;
    }

    /**
     * MOVE-1: one of our bullets hit, missed or met a bullet. The engine names it by heading
     * and power; an event without a heading (NaN) stands for the oldest bullet of that power.
     * An event that matches no bullet (one already dropped off the field, say) changes
     * nothing.
     *
     * @param heading the bullet's heading, in radians, or NaN when the event has none
     * @param power the bullet's power
     */
    public void ourBulletGone(double heading, double power) {
        // Oldest first, so of two matching bullets the older one goes.
        for (Iterator<OurBullet> it = ourBullets.iterator(); it.hasNext(); ) {
            OurBullet b = it.next();
            if (deathTurns.containsKey(b)) continue;
            if (Double.isNaN(heading) ? Math.abs(b.power - power) < 1e-6 : b.is(heading, power)) {
                // MOVE-43: the bullet stays for the shadows it cast before it died; the event
                // comes on the turn it died, the tick after the last updateShadows.
                if (keepShadows) deathTurns.put(b, shadowTime + 1);
                else it.remove();
                bulletsVersion++;
                return;
            }
        }
    }

    /**
     * MOVE-43: whether a bullet that has hit, missed or met a bullet keeps the shadows it cast
     * on the turns before (DrussGT 3.1.18's fix); off, it takes them with it, as before.
     */
    private boolean keepShadows;
    /** MOVE-43: the turn each gone bullet died on; a bullet in here casts only before it. */
    private final java.util.IdentityHashMap<OurBullet, Long> deathTurns = new java.util.IdentityHashMap<>();
    /** MOVE-43: the tick of the last {@link #updateShadows}. */
    private long shadowTime = -1;

    /** MOVE-43: turns kept shadows on or off. */
    public void setKeepShadows(boolean on) {
        this.keepShadows = on;
    }

    /**
     * MOVE-8: the surf publishes the intervals its plan occupies, one per enemy wave in the
     * air that it scored, nearest wave first. Replaces the last tick's.
     *
     * @param intervals the plan's intervals; copied
     */
    public void publishPlan(List<PlanInterval> intervals) {
        plan = intervals.isEmpty() ? List.of() : List.copyOf(intervals);
        // MOVE-9: the latest plan on each wave, kept after it stops being published.
        for (PlanInterval i : plan) {
            lastPlans.put(i.wave, i);
            lastPlanTimes.put(i.wave, lastCheckTime);
        }
    }

    /**
     * REF-3: the reference drive's plan, as {@code {fireTime, power, low, high}} records, published as plan
     * intervals on the enemy waves in the air they name (a wave matches within 2 ticks of fire time and 0.011
     * of power). The danger is the enemy's normalised hit rate, as the surf adds it before its views.
     *
     * @param records the plan's records, nearest wave first; empty withdraws the plan
     */
    public void publishExternalPlan(double[][] records) {
        if (records == null || records.length == 0) {
            clearPlan();
            return;
        }
        List<PlanInterval> out = new ArrayList<>();
        double hitRate = normalizedEnemyHitRate();
        for (double[] r : records) {
            Wave[] found = new Wave[1];
            waveManager.forAllWaves(w -> {
                if (found[0] == null && Math.abs(w.fireTime - (long) r[0]) <= 2
                        && Math.abs(w.bulletPower() - r[1]) < 0.011) {
                    found[0] = w;
                }
            });
            if (found[0] != null && r[3] >= r[2]) out.add(new PlanInterval(found[0], r[2], r[3], hitRate));
        }
        publishPlan(out);
    }

    /**
     * MOVE-9: the last interval the surf published for wave {@code w} this round, or null when
     * it never planned on it.
     */
    public PlanInterval lastPlanFor(Wave w) {
        return lastPlans.get(w);
    }

    /**
     * MOVE-10: the three-option surf's plan on its first wave for every option it rated this
     * tick, by option ordinal (a null slot for an option with no plan there), and the ordinal
     * it took. Only the first publication on each wave is kept, until the round ends: by the
     * tick before a wave arrives every option leads to the same place, so only the first
     * says whether another option would have dodged a hit. Measurement only.
     *
     * @param options one interval or null per option, all on the same wave; copied
     * @param chosen the ordinal of the option taken
     * @return true when these were the wave's first options, the ones kept
     */
    public boolean publishOptions(PlanInterval[] options, int chosen) {
        Wave w = null;
        for (PlanInterval i : options) if (i != null) w = i.wave;
        if (w == null) return false;
        if (lastOptions.containsKey(w)) return false;
        lastOptions.put(w, options.clone());
        lastChosen.put(w, chosen);
        lastOptionTimes.put(w, lastCheckTime);
        return true;
    }

    /** AES-1: whether wave {@code w} has had its first options published this round. */
    public boolean hasOptions(Wave w) {
        return lastOptions.containsKey(w);
    }

    /** MOVE-10: the tick {@link #lastOptionsFor} was published, or -1 when there is none. */
    public long lastOptionTime(Wave w) {
        Long t = lastOptionTimes.get(w);
        return t == null ? -1 : t;
    }

    /** MOVE-10: the options last published for wave {@code w}, or null when there are none. */
    public PlanInterval[] lastOptionsFor(Wave w) {
        PlanInterval[] o = lastOptions.get(w);
        return o == null ? null : o.clone();
    }

    /** MOVE-10: the ordinal of the option taken with {@link #lastOptionsFor}, or -1. */
    public int lastChosenFor(Wave w) {
        Integer c = lastChosen.get(w);
        return c == null ? -1 : c;
    }

    /** MOVE-9: the tick {@link #lastPlanFor} was published, or -1 when there is none. */
    public long lastPlanTime(Wave w) {
        Long t = lastPlanTimes.get(w);
        return t == null ? -1 : t;
    }

    /** MOVE-8: withdraws the plan, for a tick on which the surf does not drive. */
    public void clearPlan() {
        plan = List.of();
    }

    /**
     * MOVE-8: the guess-factor interval, as the absolute bearing interval from each wave's
     * source, that the current plan occupies when that wave arrives, for each enemy wave in
     * the air the surf scored. Read-only; the duel's gun reads it (GUN-7).
     *
     * @return an unmodifiable list, empty when the surf has no plan on any wave
     */
    public List<PlanInterval> planIntervals() {
        return plan;
    }

    /**
     * MOVE-1: forgets bullets that have left the field by {@code time} and computes the
     * shadow our bullets in flight cast on each firing wave. A shadow depends only on the
     * wave and the bullets, not the time, so a wave is recomputed only when it is new or the
     * bullets in flight have changed since (TIME-1: a slow tick repeats none of it).
     *
     * @param time the current tick
     */
    public void updateShadows(long time) {
        shadowTime = time;
        if (keepShadows) {
            // MOVE-43: a bullet off the field dies now (its walk already stops at the edge); a
            // dead one leaves once no firing wave in the air was fired before it died, since
            // it can shadow none of them (and none fired later).
            for (OurBullet b : ourBullets) {
                if (deathTurns.containsKey(b)) continue;
                java.awt.geom.Point2D.Double p = b.at(time);
                if (p.x < 0 || p.y < 0 || p.x > battleField.width || p.y > battleField.height) {
                    deathTurns.put(b, time);
                    bulletsVersion++;
                }
            }
            long[] firstFire = {Long.MAX_VALUE};
            waveManager.forAllWaves(w -> {
                if (w.firingWave) firstFire[0] = Math.min(firstFire[0], w.fireTime);
            });
            ourBullets.removeIf(b -> {
                Long d = deathTurns.get(b);
                if (d == null || (firstFire[0] != Long.MAX_VALUE && d > firstFire[0] + 1)) return false;
                deathTurns.remove(b);
                return true;
            });
        } else if (ourBullets.removeIf(b -> {
            // RES-2: a bullet whose event we never get (or have not got yet) still leaves the
            // list once it is off the field.
            java.awt.geom.Point2D.Double p = b.at(time);
            return p.x < 0 || p.y < 0 || p.x > battleField.width || p.y > battleField.height;
        })) {
            bulletsVersion++;
        }
        waveManager.forAllWaves(w -> {
            // Only real bullets can be shadowed; a wave already current needs nothing.
            if (!w.firingWave || w.shadowVersion == bulletsVersion) return;
            w.shadowVersion = bulletsVersion;
            shadowComputations++;
            if (ourBullets.isEmpty()) {
                w.setShadows(new ArrayList<>());
            } else {
                List<List<double[]>> shadows =
                    BulletShadows.of(w, ourBullets, b -> deathTurns.getOrDefault(b, Long.MAX_VALUE),
                        battleField.width, battleField.height);
                w.setShadows(shadows.get(0), shadows.get(1));
            }
            // Count each wave once per round, the first time it has any shadow at all.
            if (!w.possibleShadows().isEmpty() && !w.everShadowed) {
                w.everShadowed = true;
                shadowedWaves++;
            }
        });
    }

    /** MOVE-1: how many times a wave's shadows were computed this round. */
    public int shadowComputations() {
        return shadowComputations;
    }

    /** MOVE-1: enemy firing waves one of our bullets shadowed this round. */
    public int shadowedWaves() {
        return shadowedWaves;
    }

    /** The enemy waves in flight at us, firing or not. */
    public WaveManager getWaveManager() {
        return waveManager;
    }

    /**
     * Logs our position on every enemy wave and breaks the waves that have wholly passed us
     * this tick. A firing wave that breaks teaches the flattener views where we were
     * (whether or not it hit) and counts toward the enemy's hit rate on us.
     *
     * @param currentTime the current tick
     * @param myLocation our position this tick, in px
     */
    public void checkWaves(long currentTime, Point2D.Double myLocation) {
        lastCheckTime = currentTime;
        // Only location and time matter here: a wave's position test and the precise
        // intersection read our 36 x 36 px hit box, which Robocode keeps axis-aligned
        // whatever our heading.
        RobotState myState = RobotState.newBuilder()
            .setLocation(myLocation).setTime(currentTime).build();
        waveManager.checkActiveWaves(currentTime, myState, (w, breakStates) -> {
            if (w.firingWave) {
                onFiringWaveBreak(w, breakStates, currentTime);
            } else if (((visitView != null && visitEveryWave) || crowd != null) && !w.altWave) {
                onIdleWaveBreak(w, breakStates, currentTime);
            }
        });
    }

    /**
     * Learns from a firing wave that has passed us. The precise intersection is the range of
     * firing angles that would have hit us on any tick the wave was crossing us, from the
     * states logged while it did; its centre is the guess factor the flatteners log, and its
     * half-width ({@code bandwidth}) is how wide we looked from the source.
     */
    private void onFiringWaveBreak(Wave w, List<RobotState> breakStates,
                                    long currentTime) {
        Wave.Intersection intersection = w.preciseIntersection(breakStates);
        // No logged state touched the wave (scans missed while it crossed us): nothing to learn.
        if (intersection == null) return;

        int currentRound = w.fireRound;
        // DODGE-5: a bullet that neither hit us nor met ours missed: no expert it would have hit us with is its gun's.
        if (dodgePasses && shotDodger != null && !w.hitByBullet && !w.bulletHitBullet) {
            shotDodger.observePass(w.simpleAims(), intersection.angle, intersection.bandwidth);
        }
        // MOVE-33: the mimic members learn every visit too, as the guns they copy do.
        if (memberMimics != null) memberMimics.learnVisit(w, w.guessFactor(intersection.angle));
        for (KnnView<TimestampedGuessFactor> view : views) {
            if (!view.logVisits) continue;
            // Visits are logged even for a wave our bullet destroyed: we were still there.
            double gf = w.guessFactor(intersection.angle);
            view.logWave(w, new TimestampedGuessFactor(currentRound, currentTime, gf));
        }
        // VISIT-1: the visit view files every crossing, a bullet's wave included.
        if (visitView != null) {
            visitView.logWave(w, new TimestampedGuessFactor(currentRound, currentTime, w.guessFactor(intersection.angle)));
        }
        // CROWD-2, CROWD-4: a bullet's wave is a crossing for the flatteners and, unless our bullet met it, a
        // shot for the hit rate.
        if (crowd != null) {
            crowd.onVisit(w, intersection.angle);
            if (!w.bulletHitBullet) crowd.onPass(w.hitByBullet);
        }

        // A bullet that met one of ours never had its chance at us, so it is no shot at us.
        if (!w.bulletHitBullet) {
            raw1v1ShotsFired++;
            raw1v1ShotsFiredThisRound++;
            brokenWaveOutcomes.add(w.hitByBullet);
            brokenWavePowers.add(w.bulletPower());
            if (w.hitByBullet) {
                // Normalise the hit: it counts (range / width) * (0.1 / 0.98), where width is
                // our full angular width at the intersection and range the wave's precise
                // escape range, both in radians. range / width is the inverse of a uniformly
                // random shot's chance of hitting us, so a close-range hit on a wide target
                // counts less; a hit at 0.1 rad wide over a 0.98 rad range counts exactly 1.
                double angularBotWidth = intersection.bandwidth * 2.0;
                double thisHit = 0.1 / angularBotWidth
                    * (w.escapeAngleRange() / TYPICAL_ESCAPE_RANGE);
                weighted1v1ShotsHit += thisHit;
                weighted1v1ShotsHitThisRound += thisHit;
                raw1v1ShotsHit++;
                raw1v1ShotsHitThisRound++;
            }
        }
    }

    /**
     * An enemy bullet hit us: teaches every hit view the guess factor it was fired at, and
     * hands the stored-sample form to the sample sink. The wave's {@code hitByBullet} flag,
     * set by the caller, makes it count as a hit when it breaks.
     *
     * @param hitWave the wave the bullet belongs to ({@link #findBulletWave}); null does nothing
     * @param bulletLocation where the bullet was when it hit, in px
     * @param currentRound the round, for the sample's age
     * @param currentTime the tick, for the sample's age
     */
    public void logBulletHit(Wave hitWave, Point2D.Double bulletLocation,
                              int currentRound, long currentTime) {
        if (hitWave == null) return;
        // The bullet lies on its firing line, so its bearing from the source is the exact
        // angle it was fired at.
        double hitGF = hitWave.guessFactor(bulletLocation);
        // MOVE-29: score the aim members on this bullet before the views learn it.
        if (aimMembers != null) learnAimMembers(hitWave, hitGF);
        // MOVE-110: and score the views on it, as each stood before it learned this hit.
        if (viewLearn > 0) scoreViewsOnHit(hitWave, hitGF, bulletLocation);
        for (KnnView<TimestampedGuessFactor> view : views) {
            if (!view.logBulletHits) continue;
            view.logWave(hitWave, new TimestampedGuessFactor(
                currentRound, currentTime, hitGF));
        }
        // CROWD-3: a bullet seen scores every member of the crowd and teaches the bullet-taught ones.
        if (crowd != null) crowd.onBullet(hitWave, DiaUtils.absoluteBearing(hitWave.sourceLocation, bulletLocation));
        if (sampleSink != null) {
            // Laid out as setSampleSink says: the flattener point, then two extra slots.
            double[] sample = Arrays.copyOf(sampleFormula.dataPointFromWave(hitWave), SAMPLE_WIDTH);
            sample[11] = (hitWave.lateralVelocity() + 0.1) / 8.1;
            sample[12] = hitGF;
            sampleSink.accept(sample);
        }
    }

    /**
     * ORACLE-1 (K0, measurement): what each danger view would say about wave {@code w}, as the
     * {@link OracleRecord} line carries it: per view, whether it is on with data, its weight in the
     * danger average, how many neighbours it found, then each neighbour's guess factor and scan
     * weight (its decay over the square root of its distance, times its seed weight), exactly as
     * {@link #getDangerScore} weighs them. Any kernel can then be rebuilt offline, the surf's own
     * included. Read-only on the views: it uses {@link #dangerPercentile}'s cache slot and empties
     * it after, so the surf's cached neighbours and its choices are untouched.
     *
     * @param w the wave
     * @return the numbers, view after view
     */
    public double[] oracleNeighbours(Wave w) {
        int n = views.size();
        double[] estimate = viewEstimate();
        double[][] parts = new double[n][];
        int total = 0;
        try {
            validateCache(w, FORENSICS_CACHE);
            for (int i = 0; i < n; i++) {
                KnnView<TimestampedGuessFactor> view = views.get(i);
                if (view.effectiveSize() == 0 || !viewOn(view, estimate)) {
                    parts[i] = new double[] {0, effectiveWeight(i), 0};
                } else {
                    List<KdTree.Entry<TimestampedGuessFactor>> neighbors =
                        getNearestNeighbors(view, w, FORENSICS_CACHE);
                    double[] decay = view.getDecayWeights(neighbors);
                    double[] p = new double[3 + 2 * decay.length];
                    p[0] = 1;
                    p[1] = effectiveWeight(i);
                    p[2] = decay.length;
                    for (int k = 0; k < decay.length; k++) {
                        KdTree.Entry<TimestampedGuessFactor> entry = neighbors.get(k);
                        p[3 + 2 * k] = entry.value.guessFactor;
                        p[4 + 2 * k] = decay[k]
                            / Math.sqrt(Math.max(entry.distance, MIN_DISTANCE)) * entry.value.weight();
                    }
                    parts[i] = p;
                }
                total += parts[i].length;
            }
        } finally {
            for (KnnView<TimestampedGuessFactor> view : views) view.cachedNeighbors.remove(FORENSICS_CACHE);
            cacheOwners.remove(FORENSICS_CACHE);
        }
        double[] out = new double[total];
        int at = 0;
        for (double[] p : parts) {
            System.arraycopy(p, 0, out, at, p.length);
            at += p.length;
        }
        return out;
    }

    /** MOVE-9: the neighbour-cache key the HF danger reading uses, apart from every surf index. */
    private static final int FORENSICS_CACHE = -1;

    /**
     * GUN-54: the firing angle inside {@code [low, high]} where the danger views score the wave highest, the
     * most likely aim of the enemy's gun among the angles that would hit us at the plan's place. The interval
     * is cut into {@code samples} equal parts, each read as the views read a footprint of its width.
     *
     * @param w the enemy wave
     * @param low the interval's low end, absolute radians from the wave's source
     * @param high the interval's high end, radians
     * @param samples the parts the interval is cut into (at least 2)
     * @return the centre of the highest-scoring part, or NaN when the views give no part a higher score than the rest
     */
    public double dangerPeak(Wave w, double low, double high, int samples) {
        if (!(high > low) || samples < 2) return Double.NaN;
        double width = (high - low) / samples;
        double floor = headOnFloor;
        headOnFloor = 0;
        try {
            double best = Double.NEGATIVE_INFINITY;
            double least = Double.POSITIVE_INFINITY;
            double at = Double.NaN;
            for (int i = 0; i < samples; i++) {
                double centre = low + (i + 0.5) * width;
                double score = getDangerScore(w, new Wave.Intersection(centre, width / 2), FORENSICS_CACHE);
                if (score > best) {
                    best = score;
                    at = centre;
                }
                least = Math.min(least, score);
            }
            return best > least ? at : Double.NaN;
        } finally {
            headOnFloor = floor;
            for (KnnView<TimestampedGuessFactor> view : views) view.cachedNeighbors.remove(FORENSICS_CACHE);
            cacheOwners.remove(FORENSICS_CACHE);
        }
    }

    /**
     * MOVE-9: how the danger views rate the angle a bullet came from, as the share of the
     * wave's guess factors in [-1, 1] ({@link HitForensics#SAMPLES} of them) they score less
     * dangerous. Call it before {@link #logBulletHit} so the hit itself does not teach the
     * reading. It uses a cache slot of its own and empties it after, so the surf's cached
     * neighbours and its choices are untouched.
     *
     * @param w the wave that carried the bullet
     * @param hitGf the guess factor the bullet was fired at
     * @return the percentile in [0, 1]
     */
    public double dangerPercentile(Wave w, double hitGf) {
        double bandwidth = Math.atan(HitForensics.HALF_WIDTH / Math.max(w.targetDistance, HitForensics.HALF_WIDTH));
        double[] samples = new double[HitForensics.SAMPLES];
        // MOVE-71: the reading ranks the views' and members' danger, without the head-on floor.
        double floor = headOnFloor;
        headOnFloor = 0;
        try {
            double at = getDangerScore(w, new Wave.Intersection(w.firingAngle(hitGf), bandwidth), FORENSICS_CACHE);
            for (int i = 0; i < samples.length; i++) {
                samples[i] = getDangerScore(w, new Wave.Intersection(
                    w.firingAngle(HitForensics.sampleGuessFactor(i)), bandwidth), FORENSICS_CACHE);
            }
            return HitForensics.percentile(samples, at);
        } finally {
            headOnFloor = floor;
            for (KnnView<TimestampedGuessFactor> view : views) view.cachedNeighbors.remove(FORENSICS_CACHE);
            cacheOwners.remove(FORENSICS_CACHE);
        }
    }

    /**
     * The firing wave a bullet of {@code bulletPower} at {@code bulletLocation} belongs to:
     * the one whose radius this tick is nearest the bullet's distance from its source,
     * within 50 px (see {@link WaveManager#findClosestWave}).
     *
     * @param bulletLocation the bullet's position, in px
     * @param currentTime the current tick
     * @param botName the shooter's name, or null for any
     * @param bulletPower the bullet's power, which the wave's must match
     * @return the wave, or null when none matches
     */
    public Wave findBulletWave(Point2D.Double bulletLocation, long currentTime,
                                String botName, double bulletPower) {
        return waveManager.findClosestWave(bulletLocation, currentTime,
            true, botName, bulletPower);
    }

    /** The movement wave added last (MOVE-11's candidate). */
    private Wave newestWave;
    /** The tick whose newest wave may be surfed as a provisional one, or -1 (MOVE-11). */
    private long provisionalTime = -1;
    /**
     * MOVE-11: the fire time of the movement wave held as the provisional one, or -1. It is
     * held while the gun stays ready, so the surf ranks its options against one wave rather
     * than a new one each tick (which made it reverse almost every tick).
     */
    private long provisionalAnchor = -1;
    /** MOVE-13: whether the provisional wave is held (true) or taken afresh each tick. */
    private boolean provisionalHold = true;

    /**
     * Adds an enemy wave. {@code HadurCore} adds one every scan, at the power the enemy last
     * fired; only the one {@link #updateFiringWave} marks becomes a firing wave.
     *
     * @param w the wave, from the enemy's position to ours
     */
    public void addWave(Wave w) {
        waveManager.addWave(w);
        newestWave = w;
    }

    /**
     * MOVE-11: whether this tick's newest movement wave may be surfed as the enemy's next
     * shot. The duel decides (the enemy's gun is about to be cool, the switch is on) and
     * says so each tick; the move package never reads the enemy's gun heat.
     *
     * @param ready whether the gun-heat wave is wanted this tick
     * @param time the tick
     */
    /**
     * MOVE-13: whether the provisional wave is held while the gun stays ready (MOVE-11) or taken
     * afresh each tick, which makes the surf re-rank its options every tick.
     *
     * @param hold true to hold
     */
    public void setProvisionalHold(boolean hold) {
        provisionalHold = hold;
    }

    public void setProvisionalReady(boolean ready, long time) {
        provisionalTime = ready ? time : -1;
        if (!ready) provisionalAnchor = -1;
        if (!ready) shotSource = null;
    }

    /** MOVE-11: where, when and how hard the coming shot is predicted to leave, or null source for the plain form. */
    private Point2D.Double shotSource;
    private long shotTime;
    private double shotPower;
    /** MOVE-11: the predicted shot's wave and the tick it was made on. */
    private boolean shotStrict;
    private Wave shotWave;
    private long shotMade = -1;

    /**
     * MOVE-11: describes the coming shot for this tick: the surf is then given a wave of its own for it,
     * made afresh each tick and never filed, in place of this tick's movement wave. Call after
     * {@link #setProvisionalReady} with ready true.
     *
     * @param source where the enemy is predicted to be on the tick its gun is cool, in px
     * @param fireTime that tick
     * @param power the power assumed
     * @param strict whether the wave is priced by the bullet-taught members alone and never offered as a
     *     third wave
     */
    public void setProvisionalShot(Point2D.Double source, long fireTime, double power, boolean strict) {
        shotStrict = strict;
        shotSource = source;
        shotTime = fireTime;
        shotPower = power;
    }

    /**
     * The movement wave surfed in place of a bullet not yet fired, or null (MOVE-11). The wave
     * of the first ready tick is held while the gun stays ready; once it has gone or been found
     * to be a real shot, this tick's newest wave takes its place. A held wave about to pass
     * {@code myState} is not offered, but stays held until it has gone, so a predicted state
     * never moves the hold.
     */
    private Wave provisionalWave(RobotState myState) {
        if (shotSource != null) {
            if (shotMade != provisionalTime) {
                Wave w = newestWave;
                shotWave = null;
                shotMade = provisionalTime;
                if (w != null && w.fireTime == provisionalTime && !w.firingWave && !w.altWave) {
                    shotWave = w.predicted(shotSource, shotTime, shotPower);
                    shotWave.setWallDistances();
                    if (crowd != null) crowd.alias(shotWave, w, shotTime > w.fireTime, shotStrict);
                }
            }
            if (shotWave == null) return null;
            return shotWave.checkWavePosition(myState, Wave.WavePosition.BREAKING_CENTER).getIndex()
                >= Wave.WavePosition.BREAKING_CENTER.getIndex() ? null : shotWave;
        }
        if (!provisionalHold) provisionalAnchor = -1;
        Wave held = provisionalAnchor < 0 ? null : waveManager.getWaveByFireTime(provisionalAnchor);
        if (held == null || held.firingWave || held.altWave) {
            held = null;
            provisionalAnchor = -1;
            Wave w = newestWave;
            if (w != null && w.fireTime == provisionalTime && !w.firingWave && !w.altWave) {
                held = w;
                provisionalAnchor = w.fireTime;
            }
        }
        if (held == null) return null;
        return held.checkWavePosition(myState, Wave.WavePosition.BREAKING_CENTER).getIndex()
            >= Wave.WavePosition.BREAKING_CENTER.getIndex() ? null : held;
    }

    /**
     * Marks the wave the enemy fired as a real bullet of {@code bulletPower}. The shot was
     * fired between the previous scan and the tick before this one; after missed scans the
     * latest wave in that span stands in for it. Returns the fire time of the wave marked,
     * or {@code currentTime - 1} when no wave exists.
     *
     * <p>Called only for a drop the energy ledger could not explain, within [0.1, 3.0]
     * (WAVE-1, WAVE-2), so every firing wave stands for a real shot.</p>
     *
     * @param previousScanTime the tick of the scan before this one
     * @param currentTime the tick of this scan
     * @param bulletPower the shot's power, from the corrected energy drop
     * @param uncertain WAVE-3: whether a wall hit was inferred on the same interval, so the
     *     wave is surfed at half weight ({@code SurfMover})
     * @return the marked wave's fire time, or {@code currentTime - 1}
     */
    public long updateFiringWave(long previousScanTime, long currentTime, double bulletPower,
                                  boolean uncertain) {
        lastFiringWave = null;
        // Newest first: after missed scans the latest wave in the span is the best guess.
        for (long fireTime = currentTime - 1; fireTime >= previousScanTime; fireTime--) {
            Wave w = waveManager.getWaveByFireTime(fireTime);
            if (w != null) {
                w.firingWave = true;
                w.uncertain = uncertain;
                if (crowd != null) {
                    crowd.onShot();
                    crowdLastShot = fireTime;
                }
                // The wave was made at the guessed power; the real one fixes its speed and
                // escape angle.
                w.setBulletPower(bulletPower);
                // WAVE-4: the wall room is a function of the power's escape angle.
                w.setWallDistances();
                lastBulletPower = bulletPower;
                lastFiringWave = w;
                return fireTime;
            }
        }
        return currentTime - 1;
    }

    /**
     * The {@code surfIndex}-th firing wave (0 the first) that has not yet reached our centre
     * and has not already hit us or met one of our bullets.
     *
     * @param surfIndex which wave, counting from 0 in the order the waves were added
     * @param myState our state, real or predicted
     * @return the wave, or null when there are not that many
     */
    /**
     * CROWD-17: every wave whose bullet can still touch us: the firing waves that have not passed all of
     * our box, and the predicted shot's wave when one is ready, nearest first.
     *
     * @param myState our state now
     * @return the waves; empty when there is none
     */
    public List<Wave> wavesInAir(RobotState myState) {
        List<Wave> air = new ArrayList<>(4);
        for (int i = 0;; i++) {
            Wave w = waveManager.findSurfableWave(i, myState, Wave.WavePosition.GONE);
            if (w == null) break;
            air.add(w);
        }
        if (provisionalTime >= 0) {
            Wave shot = provisionalWave(myState);
            if (shot != null) air.add(shot);
        }
        air.sort(java.util.Comparator.comparingDouble(w ->
            (myState.location.distance(w.sourceLocation) - w.distanceTraveled(myState.time)) / w.bulletSpeed()));
        return air;
    }

    /** CROWD-15: the cache slot the danger of a passing wave is read through. */
    static final int PASSING_SLOT = 3;

    /**
     * CROWD-15: the firing waves whose front is past our centre but which have not yet passed all of us:
     * no longer surfable, yet their bullet can still touch the box.
     *
     * @param myState our state now
     * @return the waves, in the order they were fired; empty when there is none
     */
    public List<Wave> passingWaves(RobotState myState) {
        List<Wave> passing = null;
        for (int i = 0;; i++) {
            Wave w = waveManager.findSurfableWave(i, myState, Wave.WavePosition.GONE);
            if (w == null) break;
            // A faster bullet fired later can be passing while an older, slower one is still short of us.
            if (w.checkWavePosition(myState, Wave.WavePosition.BREAKING_CENTER) != Wave.WavePosition.BREAKING_CENTER) {
                continue;
            }
            if (passing == null) passing = new ArrayList<>(2);
            passing.add(w);
        }
        return passing == null ? List.of() : passing;
    }

    public Wave findSurfableWave(int surfIndex, RobotState myState) {
        // BREAKING_CENTER is the first unsurfable position: once the wave's front will pass
        // our centre next tick it is too late to dodge it.
        Wave real = waveManager.findSurfableWave(surfIndex, myState,
            Wave.WavePosition.BREAKING_CENTER);
        if (real != null || provisionalTime < 0) return real;
        // MOVE-11: with fewer than two real waves in the air, the next shot's wave follows
        // them. It is a movement wave still, so no statistic ever counts it.
        // A predicted shot of its own queues wherever it falls; the plain form only among the first two.
        if (surfIndex >= 2 && (shotSource == null || shotStrict)) return null;
        if (surfIndex > 0 && waveManager.findSurfableWave(surfIndex - 1, myState,
            Wave.WavePosition.BREAKING_CENTER) == null) {
            return null;
        }
        return provisionalWave(myState);
    }

    /**
     * How dangerous it is to be at {@code intersection} when wave {@code w} breaks, by the
     * views that are on: a weighted average, in [0, 1], of how close each neighbour's
     * firing angle falls to the intersection. The shadow (MOVE-1), the bullet's damage and
     * its time to impact are applied by {@link SurfMover}, not here.
     *
     * <p>Each neighbour found for the wave (the enemy's past firing situations most like
     * this one) contributes a kernel {@code 2^-|u|}, where {@code u} is the distance from its
     * firing angle to the intersection's centre in units of the intersection's half-width:
     * 1 at the centre, 1/2 at our edge, and falling off beyond. A neighbour weighs its age
     * decay, over its feature-space distance, times its seed weight (ADAPT-3). Each view's
     * weighted sum is multiplied by the view's weight; the total is divided by the total
     * weight, so the result is an average, not a sum.</p>
     *
     * <p>When no view is on with data, or all neighbours weigh nothing (faded seeds, RES-4),
     * it falls back to a fixed guess: a head-on gun and one aiming near the escape angle.</p>
     *
     * @param w the wave being surfed
     * @param intersection the firing angles that would hit us (centre and half-width)
     * @param surfWaveIndex the wave's index among the surfable waves, which keys the
     *     neighbour cache
     * @return the danger, in [0, 1] from the views; the fallback's sum can be up to 4
     */
    public double getDangerScore(Wave w, Wave.Intersection intersection,
                                  int surfWaveIndex) {
        return getDangerScore(w, intersection, surfWaveIndex, null);
    }

    /**
     * AES-1: {@link #getDangerScore}, also writing each view's two sums into {@code parts}
     * when it is not null: {@code parts[i]} is view {@code i}'s weight times its density,
     * {@code parts[n + i]} its weight times its scan weight (both 0 for a view that is off
     * or empty), and {@code parts[2n]} the fallback's danger when the fallback was used, else
     * NaN. The score is the sum of the first n over the sum of the next n. Measurement only.
     *
     * @param parts null, or at least {@code 2 * viewCount() + 1} long
     */
    double getDangerScore(Wave w, Wave.Intersection intersection, int surfWaveIndex,
                          double[] parts) {
        return getDangerScore(w, intersection, surfWaveIndex, parts, true);
    }

    /**
     * The danger, and with {@code mixAims} and MOVE-29 on, the views' score mixed with the
     * simple aims' as {@link AimMembers#danger} weighs them (only where the views have data;
     * the no-data fallback is left as it is). {@code parts} keeps the views' own sums.
     */
    private double getDangerScore(Wave w, Wave.Intersection intersection, int surfWaveIndex,
                                  double[] parts, boolean mixAims) {
        if (parts != null) Arrays.fill(parts, 0, 2 * views.size(), 0.0);
        double dangerAngle = intersection.angle;
        double bandwidth = intersection.bandwidth;
        validateCache(w, surfWaveIndex);
        // MOVE-3: the intersection cut at the shadows' edges, each part with what gets through.
        List<double[]> segments = w.transmission(intersection);
        double totalDanger = 0;
        double totalScanWeight = 0;
        int enabledSize = 0;
        double[] estimate = viewEstimate();
        // CROWD-1: with the crowd on, the surf is priced on its distribution alone.
        if (crowd != null && mixAims) {
            if (parts != null) parts[2 * views.size()] = Double.NaN;
            return crowd.mass(w, segments);
        }

        for (int vi = 0; vi < views.size(); vi++) {
            KnnView<TimestampedGuessFactor> view = views.get(vi);
            // RES-4: a view holding only faded seeds is as good as empty.
            if (view.effectiveSize() == 0 || !viewOn(view, estimate)) continue;
            double viewWeight = effectiveWeight(vi);
            enabledSize += view.effectiveSize();

            List<KdTree.Entry<TimestampedGuessFactor>> neighbors =
                getNearestNeighbors(view, w, surfWaveIndex);
            double[] decay = view.getDecayWeights(neighbors);

            double density = 0;
            double viewScanWeight = 0;
            for (int k = 0; k < decay.length; k++) {
                KdTree.Entry<TimestampedGuessFactor> entry = neighbors.get(k);
                TimestampedGuessFactor tsgf = entry.value;
                // ADAPT-3: a seeded sample counts for its seed's weight, a live one for 1.
                // entry.distance is the squared weighted distance, so this divides by the
                // Euclidean distance: nearer situations count for more.
                // An exact feature match has distance 0; the floor keeps the weight finite
                // (#50 item 4) while still letting that neighbour dominate.
                double scanWeight = decay[k]
                    / Math.sqrt(Math.max(entry.distance, MIN_DISTANCE)) * tsgf.weight();
                // The neighbour's guess factor as an angle on this wave, unwrapped near ours.
                double xFiringAngle = DiaUtils.normalizeAngle(
                    w.firingAngle(tsgf.guessFactor), dangerAngle);
                // MOVE-4: the kernel's mass over the whole intersection, not its height at the
                // centre; MOVE-3: counting only what the shadows let through.
                density += scanWeight * kernel(xFiringAngle, viewBandwidth(view, bandwidth), segments);
                viewScanWeight += scanWeight;
            }
            totalScanWeight += viewScanWeight * viewWeight;
            totalDanger += viewWeight * density;
            if (parts != null) {
                parts[vi] = viewWeight * density;
                parts[views.size() + vi] = viewWeight * viewScanWeight;
            }
        }

        // !(x > 0) also catches NaN.
        if (enabledSize == 0 || !(totalScanWeight > 0)) {
            double fallback = defaultDanger(w, segments, bandwidth);
            if (parts != null) parts[2 * views.size()] = fallback;
            // VISIT-1: the parts keep the views' own sums; the visit view joins the score returned.
            fallback = withVisits(fallback, w, dangerAngle, bandwidth, segments, surfWaveIndex, DEFAULT_WEIGHT_SUM);
            return mixAims ? withHeadOnFloor(w, fallback, dangerAngle, bandwidth, segments) : fallback;
        }
        if (parts != null) parts[2 * views.size()] = Double.NaN;
        double viewScore = withVisits(totalDanger / totalScanWeight, w, dangerAngle, bandwidth, segments, surfWaveIndex, 1.0);
        if (!mixAims) return viewScore;
        double mixed = aimMembers == null ? viewScore
            : aimMembers.danger(viewScore, aimScores(w, dangerAngle, bandwidth, segments));
        return withHeadOnFloor(w, mixed, dangerAngle, bandwidth, segments);
    }

    /**
     * MOVE-29: each aim member's score at an intersection: the surf's kernel on the aim's angle
     * over the intersection's segments; NaN for an aim the wave has no angle for.
     */
    private double[] aimScores(Wave w, double dangerAngle, double bandwidth, List<double[]> segments) {
        double[] aims = w.simpleAims();
        int mimics = memberMimics == null ? 0 : aimMembers.mimics();
        boolean pattern = aimMembers.pattern();
        double[] out = new double[AimMembers.AIMS.length + mimics + (pattern ? 1 : 0)];
        for (int a = 0; a < AimMembers.AIMS.length; a++) {
            double angle = aims == null ? Double.NaN : aims[AimMembers.AIMS[a]];
            out[a] = Double.isNaN(angle) ? Double.NaN
                : kernel(DiaUtils.normalizeAngle(angle, dangerAngle), bandwidth, segments);
        }
        mimicScores(w, dangerAngle, bandwidth, out, AimMembers.AIMS.length, mimics);
        if (pattern) {
            // MOVE-56: the pattern-matcher mimic's kernel on its angle, NaN with no match.
            double angle = w.patternAngle();
            double score = Double.isNaN(angle) ? Double.NaN
                : kernel(DiaUtils.normalizeAngle(angle, dangerAngle), bandwidth, segments);
            // COPY-4: the copy's runner-up aims take their shares of the member's kernel.
            double[] alts = w.patternAlts();
            if (!Double.isNaN(score) && alts.length > 0) {
                double[] shares = w.patternAltShares();
                double rest = 1, mix = 0;
                for (int a = 0; a < alts.length; a++) {
                    rest -= shares[a];
                    mix += shares[a] * kernel(DiaUtils.normalizeAngle(alts[a], dangerAngle), bandwidth, segments);
                }
                score = rest * score + mix;
            }
            out[out.length - 1] = score;
        }
        return out;
    }

    /**
     * MOVE-33: each mimic member's score over the intersection, in the aims' units (a member sure
     * of the window scores 2, its probability there), from {@code at} on in {@code out}; NaN for
     * a mimic with no data. The bullet shadows are not applied.
     */
    private void mimicScores(Wave w, double angle, double bandwidth, double[] out, int at, int mimics) {
        if (mimics == 0) return;
        double lo = w.guessFactor(angle - bandwidth);
        double hi = w.guessFactor(angle + bandwidth);
        for (int m = 0; m < mimics && m < memberMimics.size(); m++) {
            out[at + m] = 2.0 * memberMimics.mass(m, w, lo, hi);
        }
    }

    /**
     * MOVE-29: the share of the kernel on {@code angle} that lies between the wave's escape
     * angles, at least a quarter so an aim far outside cannot blow up its score.
     */
    static double reachableShare(Wave w, double angle, double bandwidth) {
        double lo = DiaUtils.normalizeAngle(w.firingAngle(-1), angle);
        double hi = DiaUtils.normalizeAngle(w.firingAngle(1), angle);
        if (lo > hi) {
            double t = lo;
            lo = hi;
            hi = t;
        }
        return Math.max(0.25, (kernelCdf(hi, angle, bandwidth) - kernelCdf(lo, angle, bandwidth)) / 2.0);
    }

    /**
     * MOVE-29: teaches the aim members a bullet fired at {@code hitGf} on {@code w}: every
     * member's score over a robot's width at that angle, the views' read in the forensics cache
     * slot, which is emptied after, as {@link #updateReplicator} does.
     */
    private void learnAimMembers(Wave w, double hitGf) {
        double bandwidth = Math.atan(HitForensics.HALF_WIDTH / Math.max(w.targetDistance, HitForensics.HALF_WIDTH));
        Wave.Intersection at = new Wave.Intersection(w.firingAngle(hitGf), bandwidth);
        try {
            double[] scores = new double[aimMembers.members()];
            boolean viewsHaveData = false;
            double[] estimate = viewEstimate();
            for (KnnView<TimestampedGuessFactor> view : views) {
                if (view.effectiveSize() > 0 && viewOn(view, estimate)) viewsHaveData = true;
            }
            scores[0] = viewsHaveData ? getDangerScore(w, at, FORENSICS_CACHE, null, false) : Double.NaN;
            double[] aims = aimScores(w, at.angle, bandwidth, w.transmission(at));
            double[] aimAngles = w.simpleAims();
            for (int a = 0; a < AimMembers.AIMS.length; a++) {
                // An aim's kernel is a probability over the reachable angles only, so a kernel
                // running past an escape angle is scaled up by the share it keeps inside.
                if (!Double.isNaN(aims[a])) aims[a] /= reachableShare(w, aimAngles[AimMembers.AIMS[a]], bandwidth);
            }
            if (aimMembers.pattern() && !Double.isNaN(aims[aims.length - 1])) {
                // COPY-4: with a runner-up aim the member's kernel is a mix, and so is its reachable share.
                double reach = reachableShare(w, w.patternAngle(), bandwidth);
                double[] alts = w.patternAlts();
                if (alts.length > 0) {
                    double[] shares = w.patternAltShares();
                    double rest = 1, mix = 0;
                    for (int a = 0; a < alts.length; a++) {
                        rest -= shares[a];
                        mix += shares[a] * reachableShare(w, alts[a], bandwidth);
                    }
                    reach = rest * reach + mix;
                }
                aims[aims.length - 1] /= reach;
            }
            System.arraycopy(aims, 0, scores, 1, aims.length);
            double escape = w.maxEscapeAngle();
            aimMembers.learn(scores, escape > 0 ? bandwidth / escape : Double.NaN);
        } finally {
            for (KnnView<TimestampedGuessFactor> view : views) view.cachedNeighbors.remove(FORENSICS_CACHE);
            cacheOwners.remove(FORENSICS_CACHE);
        }
    }

    /** How many danger views there are. */
    int viewCount() {
        return views.size();
    }

    /**
     * The view's neighbours for wave {@code w}, searched once per surfed-wave index and then
     * cached: a wave's features are fixed, and the surf asks for the same wave many times a
     * tick (every option, every predicted tick). {@link #clearNeighborCache} empties it.
     */
    @SuppressWarnings("unchecked")
    private List<KdTree.Entry<TimestampedGuessFactor>> getNearestNeighbors(
            KnnView<TimestampedGuessFactor> view, Wave w, int surfWaveIndex) {
        if (!view.cachedNeighbors.containsKey(surfWaveIndex)) {
            view.cachedNeighbors.put(surfWaveIndex,
                (List) view.nearestNeighbors(w, false));
        }
        return (List<KdTree.Entry<TimestampedGuessFactor>>)
            (List<?>) view.cachedNeighbors.get(surfWaveIndex);
    }

    /** The weights of the two assumed guns of {@link #defaultDanger}: head-on, then 0.85 of the escape angle. */
    private static final double[] DEFAULT_WEIGHTS = {3.0, 1.0};
    /** VISIT-1: the sum of those weights: the fallback's size against a view's mean kernel of 1. */
    static final double DEFAULT_WEIGHT_SUM = DEFAULT_WEIGHTS[0] + DEFAULT_WEIGHTS[1];

    /**
     * The danger with no data: the same kernel as {@link #getDangerScore}, summed (not
     * averaged) over two assumed guns: head-on (guess factor 0, weight 3) and one firing at
     * 0.85 of the escape angle toward our direction of travel (weight 1).
     */
    private double defaultDanger(Wave w, List<double[]> segments, double bandwidth) {
        double[] guessFactors = {0.0, 0.85};
        double[] weights = DEFAULT_WEIGHTS;
        double danger = 0;
        for (int i = 0; i < guessFactors.length; i++) {
            double firingAngle = w.firingAngle(guessFactors[i]);
            double centre = (segments.get(0)[0] + segments.get(segments.size() - 1)[1]) / 2;
            danger += weights[i] * kernel(DiaUtils.normalizeAngle(firingAngle, centre), bandwidth, segments);
        }
        return danger;
    }

    /**
     * MOVE-30: an enemy bullet our bullet met at {@code bulletLocation} scores the aim members, as
     * {@link #logBulletHit} does for a hit, and teaches nothing else. Does nothing with the
     * members off.
     */
    public void scoreInterceptAims(Wave w, Point2D.Double bulletLocation) {
        if (aimMembers == null || w == null) return;
        learnAimMembers(w, w.guessFactor(bulletLocation));
    }

    /**
     * MOVE-52: an enemy bullet our bullet met at {@code bulletLocation} teaches the danger views
     * that log hits, as {@link #logBulletHit} does for a hit (the aim members are scored apart, by
     * {@link #scoreInterceptAims}). The bullet lies on its firing line, so its angle is exact.
     * A bullet whose known owner is not the wave's robot teaches nothing, so another enemy's
     * bullet of the same power cannot be learnt as the focused enemy's.
     *
     * @param owner the robot that fired the bullet, or null when unknown
     */
    public void learnInterceptViews(Wave w, Point2D.Double bulletLocation, String owner,
                                    int currentRound, long currentTime) {
        if (w == null) return;
        if (owner != null && !owner.isEmpty() && !owner.equals(w.botName)) return;
        double gf = w.guessFactor(bulletLocation);
        for (KnnView<TimestampedGuessFactor> view : views) {
            if (!view.logBulletHits) continue;
            view.logWave(w, new TimestampedGuessFactor(currentRound, currentTime, gf));
        }
        if (crowd != null) crowd.onBullet(w, DiaUtils.absoluteBearing(w.sourceLocation, bulletLocation));
    }

    /** Floor for a neighbour's squared distance, so an exact match weighs a lot but not infinitely. */
    private static final double MIN_DISTANCE = 1e-12;

    /**
     * MOVE-3, MOVE-4: the mass of the kernel {@code 2^(-|a - at| / bandwidth)} over the
     * intersection's segments, each scaled by its transmission, and normalised so that a kernel
     * centred on an unshadowed intersection scores 1 (the value the point kernel gave there).
     * It is the kernel's antiderivative, so a wide intersection is charged for every angle that
     * hits, at the cost of a few exponentials a neighbour.
     */
    static double kernelMass(double at, double bandwidth, List<double[]> segments) {
        double mass = 0;
        for (double[] s : segments) {
            if (s[2] <= 0) continue;
            mass += s[2] * (kernelCdf(s[1], at, bandwidth) - kernelCdf(s[0], at, bandwidth));
        }
        return mass;
    }

    /** The kernel's integral from {@code at}, in units where [at - b, at + b] weighs 1. */
    private static double kernelCdf(double a, double at, double bandwidth) {
        double d = (a - at) / bandwidth;
        double m = 1.0 - Math.pow(2.0, -Math.abs(d));
        return d >= 0 ? m : -m;
    }

    /**
     * The enemy's normalised hit rate on us this battle: weighted hits per firing wave, a
     * fraction; 0 before any wave has broken. It is not capped at 1.
     *
     * @return the rate
     */
    public double normalizedEnemyHitRate() {
        return raw1v1ShotsFired == 0 ? 0.0
            : weighted1v1ShotsHit / (double) raw1v1ShotsFired;
    }

    /** {@link #normalizedEnemyHitRate}, in percent: what the views' thresholds compare to. */
    public double normalizedEnemyHitPercentage() {
        return 100.0 * normalizedEnemyHitRate();
    }

    /**
     * The 95% margin of error of {@link #normalizedEnemyHitPercentage}, in percent: the
     * normal approximation {@code 1.96 sqrt(p (1 - p) / n)} over the firing waves. With no
     * waves it is 100, as uncertain as can be (DIAL-1).
     *
     * @return the margin, in percent
     */
    public double hitPercentageMarginOfError() {
        if (raw1v1ShotsFired == 0) return 100.0;
        return 100.0 * DiaUtils.marginOfError(normalizedEnemyHitRate(), raw1v1ShotsFired);
    }

    /**
     * The power to give a new enemy wave before we know if it is a shot: the last shot's
     * power this round, else 1.9.
     *
     * @return a bullet power in [0.1, 3.0]
     */
    public double guessBulletPower() {
        return lastBulletPower > 0 ? lastBulletPower : 1.9;
    }
}
