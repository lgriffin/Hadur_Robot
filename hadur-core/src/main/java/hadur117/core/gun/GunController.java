package hadur117.core.gun;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;
import hadur117.core.gun.*;
import hadur117.core.move.*;

import java.awt.geom.Point2D;
import java.util.*;
import java.util.function.Consumer;

/**
 * The duel's gun: owns every opponent's gun views, picks which gun aims, scores the virtual
 * guns, learns from each gun wave as it breaks, and chooses the bullet power.
 *
 * <p>Where it sits in the tick: {@code HadurCore} builds a gun wave at every scan of the
 * enemy and hands broken waves to {@link #onWaveBreak}; on each duel tick it calls
 * {@link #aim} (once the gun is within three ticks of cooling) and, when a real bullet goes
 * out, {@link #fireVirtualBullets}. It asks {@link #calculateBulletPower} for the power of
 * the next wave, which the core's power policy may then raise (POW-1, POW-2 live there).
 * The opening book's and the tick budget's decisions come in through {@link #setOpening}
 * and {@link #setKShare}, and the opponent profile's seeds through {@link #seed}.</p>
 *
 * <p>Which gun aims, in a duel:</p>
 * <ol>
 * <li>With an opening from the profile, that gun from the first wave (ADAPT-1), until the
 *     live virtual-gun ratings differ by more than their margin of error (DIAL-1, GUN-1).</li>
 * <li>Otherwise head-on until the main view holds {@link #DATA_THRESHOLD} points that still
 *     count, then whichever gun's live rating is highest by more than the margin of error
 *     (GUN-1's margin-gated form of 1.20's rule), main on a tie or while nothing clears it.</li>
 * </ol>
 * <p>GUN-4's third gun (the hybrid gun, see {@link HybridGun}) joins that live comparison,
 * in both cases, only while its gate is open: the live movement tier is M2 or M3, or the
 * plain main-vs-anti-surfer verdict already favours a switch. It is always rated alongside
 * the other two (see {@link #fireVirtualBullets}), gate open or not, so it already has a
 * history once the gate opens. Every live rating decays each shot with a 100-shot half-life
 * (GUN-1), so a surfer that changes its movement mid-battle can flip the choice again.</p>
 * <p>GUN-5 splits all of that by the power class of the shot. Every real duel bullet rates the
 * virtual guns, in the table of its own class: bullets under 0.2 ({@link #LIGHT_BELOW}) in the
 * light table, the rest in the other. The gun for a shot is read from the table of the class
 * the shot's wave carries (the core decides the power before it aims), so light bullets, which
 * are about nine shots in ten under the lead-aware rule, no longer share a verdict with the
 * rare heavy ones. {@link SampledGun} is the light class's fourth candidate. A class with no
 * verdict yet fires as the combined rule did with none: the opening gun, else the main gun.
 * Ratings are not kept in the profile (see docs/requirements.md, D3 notes).</p>
 * <p>With several opponents at the battle's start only the main gun aims and no virtual
 * guns are scored.</p>
 *
 * <p>Growth is bounded (RES-2): views are per opponent name and each is capped by its tree;
 * the virtual bullets are keyed by wave and cleared at each round's start. Angles are
 * Robocode bearings in radians (0 north, clockwise); guess factors are in [-1, 1].</p>
 */
public class GunController {
    /**
     * The gun an opening book asks for until the live virtual guns clearly disagree
     * (ADAPT-1). {@code HYBRID} is never an opening (the opening book only ever reads the
     * main and anti-surfer ratings from a profile): it is GUN-4's third gun, chosen live,
     * within a battle, once it rates above the other two outside the margin of error.
     */
    public enum Opening {
        MAIN, ANTI_SURFER, HYBRID,
        /** GUN-5: {@link SampledGun}, a candidate for light bullets only; never an opening. */
        SAMPLED
    }

    /** GUN-5: bullets under this power are the light class, rated apart (the same 0.2 as POW-11's class 0). */
    public static final double LIGHT_BELOW = 0.2;

    /** GUN-5: whether a bullet of {@code power} is in the light class. */
    public static boolean isLight(double power) {
        return power < LIGHT_BELOW;
    }

    /**
     * GUN-7: whether the aim weighs shadows at all. On in the release; a constant so the gate
     * can build an A/B without the term (set false and the aim is D3's, exactly).
     */
    public static final boolean SHADOW_AIM = true;

    /**
     * NG-2 test switch, off by default: in a duel, the learned recall density (RecallNet) is blended into the
     * main and anti-surfer guns' candidate densities, for real and virtual aims alike.
     */
    public static final boolean RECALL_AIM = false;
    static final double RECALL_WT = 1.0;
    private RecallNet recall;
    /** NG-2: our real shots' fire ticks (round x 100000 + tick), and our real waves' breaks with whether they hit. */
    private final List<Long> recallShots = new ArrayList<>();
    private final List<Long> recallHitBreaks = new ArrayList<>();
    private Wave recallWaveCached;
    private long recallTimeCached = -1;
    private double recallPowerCached = Double.NaN;
    private double[] recallCached;
    private int recallQueries;

    private boolean recallOn(Wave w) {
        return RECALL_AIM && is1v1 && w != null;
    }

    private static int countBefore(List<Long> sorted, long t) {
        int lo = 0, hi = sorted.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (sorted.get(mid) < t) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    private static double[] recallFeatures(Wave w, boolean real) {
        double v = w.targetVelocity * w.targetVelocitySign;
        return RecallNet.features(Math.abs(v * Math.sin(w.targetRelativeHeading)), -v * Math.cos(w.targetRelativeHeading),
            w.targetDistance / w.bulletSpeed(), w.targetAccel, Math.min(w.targetTicksSinceReversal, 60),
            Math.min(w.fireTime - w.targetVchangeTime, 60), w.targetDl8t, Math.min(w.targetWallDistance, 1.5),
            Math.min(w.targetRevWallDistance, 1.5), w.bulletPower(), real);
    }

    /** NG-2: a real shot left on this wave's fire tick. */
    public void recallShot(Wave w) {
        recallShot(w, w.bulletPower());
    }

    /** NG-2, GUN-63: a real shot left on this wave's fire tick at {@code power}, which the wave may not carry yet. */
    public void recallShot(Wave w, double power) {
        if (spanOn) spanFor(w.botName).shot(w, power);
        if (!recallOn(w)) return;
        recallShots.add(w.fireRound * 100000L + w.fireTime);
    }

    /** NG-2: the learned density for a shot on {@code w} now, cached for the tick; null while off or warming up. */
    private double[] recallFor(Wave w, long currentTime) {
        if (!recallOn(w)) return null;
        if (w == recallWaveCached && currentTime == recallTimeCached && w.bulletPower() == recallPowerCached) return recallCached;
        if (recall == null) recall = new RecallNet();
        long g = w.fireRound * 100000L + w.fireTime;
        recallCached = recall.density(recallFeatures(w, true), g, countBefore(recallShots, g),
            countBefore(recallHitBreaks, g), w.fireRound);
        recallWaveCached = w;
        recallTimeCached = currentTime;
        recallPowerCached = w.bulletPower();
        if (recallCached != null && ++recallQueries % 500 == 1) {
            gateLog.accept("NG2," + w.fireRound + "," + currentTime + ",memory," + recall.size() + ",queries," + recallQueries);
        }
        return recallCached;
    }

    private void prepRecall(Wave w, long currentTime) {
        double[] d = recallFor(w, currentTime);
        mainGun.recall = d;
        mainGun.recallWave = d == null ? null : w;
        antiSurferGun.recall = d;
        antiSurferGun.recallWave = d == null ? null : w;
    }

    /** NG-2: a broken wave joins the recall's memory. */
    private void recallBroke(Wave w, List<RobotState> waveBreakStates) {
        if (!recallOn(w)) return;
        Wave.Intersection in = w.preciseIntersection(waveBreakStates);
        double mea = w.maxEscapeAngle();
        if (in == null || in.bandwidth <= 0 || !(mea > 0)) return;
        if (recall == null) recall = new RecallNet();
        double c = w.orbitDirection * Angles.normalRelativeAngle(in.angle - w.absBearing) / mea;
        double h = in.bandwidth / mea;
        long g = w.fireRound * 100000L + w.fireTime;
        recall.add(recallFeatures(w, w.firingWave), c - h, c + h, g, countBefore(recallShots, g),
            countBefore(recallHitBreaks, g), w.fireRound);
        if (w.firingWave && !Double.isNaN(w.firedHeading)) {
            double f = w.orbitDirection * Angles.normalRelativeAngle(w.firedHeading - w.absBearing) / mea;
            if (f >= c - h && f <= c + h) {
                RobotState s = waveBreakStates.get(waveBreakStates.size() - 1);
                recallHitBreaks.add(w.fireRound * 100000L + s.time);
                java.util.Collections.sort(recallHitBreaks);
            }
        }
    }

    /** A gun seed sample: the main view's 10 data-point values, the guess factor, the displacement. */
    public static final int SAMPLE_WIDTH = 13;

    /** Points the main view must hold (that still count) before the learned guns aim. */
    public static final int DATA_THRESHOLD = 9;
    private int dataThreshold = DATA_THRESHOLD;

    private final MainGun mainGun;
    private final AntiSurferGun antiSurferGun;
    /** GUN-4: the third gun, rated and fired only while its gate is open. */
    private final HybridGun hybridGun;
    /** GUN-8: Diamond's duel main gun; the main candidate's aim when {@link #tripHammer} is on. */
    private final TripHammerGun tripHammerGun = new TripHammerGun();
    private final BattleField battleField;
    /** Opponents at the battle's start. */
    private final int enemiesTotal;
    /** One opponent at the battle's start. Fixed for the battle. */
    private final boolean is1v1;

    /** Per opponent name: the main view, then the four anti-surfer views, by view name. */
    private final Map<String, Map<String, KnnView<TimestampedFiringAngle>>> enemyViews =
        new HashMap<>();
    /**
     * GUN-5: per opponent name, the virtual guns' records for bullets of power 0.2 and over
     * (the rest class). A real shot is rated in the table of its own class only.
     */
    private final Map<String, Ratings> restRatings = new HashMap<>();
    /** GUN-5: per opponent name, the virtual guns' records for bullets under 0.2. */
    private final Map<String, Ratings> lightRatings = new HashMap<>();
    /** GUN-5: the light class's fourth gun; its phase is core state and moves with real shots. */
    private final SampledGun sampledGun = new SampledGun();
    /** Each real bullet's wave, until it breaks: the angles each gun would have fired and the shot's class. */
    private final Map<Wave, VirtualShot> virtualBullets = new HashMap<>();
    /** Builds the seed samples' first ten values, in the main view's space. */
    private final GunFormula sampleFormula;
    private Opening opening;
    /** GUN-8: the main candidate aims from the TripHammer view (duel only; off by default). */
    private boolean tripHammer;
    /** GUN-9: the live verdict is the best rating with no margin test (duel only; off by default). */
    private boolean freeGun;
    /** GUN-30: whether a duel wave's gun is mixed (see {@link #setGunMix}). */
    private boolean gunMix;
    /** GUN-30: this round's mixed aims by gun ({@link Opening} order), then how many the mix swapped. */
    private final int[] mixAims = new int[Opening.values().length + 1];
    /** GUN-10: ratings without the 100-shot half-life (duel only; off by default). */
    private boolean undecayed;
    /** GUN-28: the broken firing waves before the static histogram aims (duel only; 0, off, by default). */
    private int staticGfMin;
    /** GUN-28: per opponent, every broken firing wave's hit range in {@link #STATIC_GF_BINS} guess-factor bins, then the count. */
    private final Map<String, double[]> staticGf = new HashMap<>();
    /** GUN-28: guess-factor bins across [-1, 1]. */
    private static final int STATIC_GF_BINS = 61;
    private Consumer<double[]> sampleSink;
    /** Seeded samples so far; their time, so they keep their order. */
    private int seedsLoaded;

    /**
     * A gun for a battle.
     *
     * @param battleField the battle field
     * @param enemiesTotal the opponents at the battle's start; 1 makes this a duel gun
     */
    public GunController(BattleField battleField, int enemiesTotal) {
        this.battleField = battleField;
        this.enemiesTotal = enemiesTotal;
        this.is1v1 = (enemiesTotal <= 1);
        this.mainGun = new MainGun(battleField);
        this.antiSurferGun = new AntiSurferGun(battleField, is1v1);
        this.hybridGun = new HybridGun(battleField, is1v1);
        this.sampleFormula = new GunFormula(enemiesTotal);
    }

    /**
     * GUN-8: in a duel, the main gun aims from a TripHammer view (and its virtual bullet and
     * rating are the TripHammer's); the displacement view keeps logging. Set before the first
     * wave; ignored with several opponents.
     *
     * @param on whether the TripHammer view is the main candidate's
     */
    public void setTripHammer(boolean on) {
        this.tripHammer = on && is1v1;
        if (tripHammer) {
            for (Map<String, KnnView<TimestampedFiringAngle>> views : enemyViews.values()) {
                views.computeIfAbsent(TripHammerGun.viewName(),
                    k -> tripHammerGun.createView().setKShare(kShare));
            }
        }
    }

    /** GUN-61: the most points the main view keeps in a duel; 0 leaves the default. */
    private int mainCap;
    /** GUN-62: the weight of the wall-distance feature in the main view in a duel; 0 leaves the ten features. */
    private double mainWall;

    /**
     * GUN-62: gives the main gun's view in a duel a wall-distance feature at {@code weight}. Set before the first view is
     * made.
     *
     * @param weight the weight, 0 for none
     */
    public void setMainWall(double weight) {
        this.mainWall = Math.max(0, weight);
    }

    /** GUN-61: how many waves have broken with the cap on, for the log. */
    private int capBreaks;

    /**
     * GUN-61: caps the main gun's view in a duel at {@code points} points, the oldest dropped first. Set before the
     * first view is made.
     *
     * @param points the cap, 0 for the default of 50,000
     */
    public void setMainCap(int points) {
        this.mainCap = Math.max(0, points);
    }

    /** GUN-63: whether the span gun aims every duel shot. */
    private boolean spanOn;
    /** GUN-63: each opponent's span gun, made on its first wave while the switch is on. */
    private final Map<String, SpanGun> spanGuns = new HashMap<>();
    /** GUN-63: the bank the span guns are made from, read once. */
    private SpanBank spanBank;
    private int spanLevel;
    /** GUN-63: the most points each of the span gun's memories keeps, 0 for the bank's own. */
    private int spanCap;

    /**
     * GUN-63: holds each of the span gun's memories to at most {@code most} points, for long battles where a
     * full memory costs turns. Read when the gun is made.
     *
     * @param most the most points, 0 to leave the bank's own cap
     */
    public void setSpanCap(int most) {
        this.spanCap = Math.max(0, most);
    }
    private int spanAims;

    /**
     * GUN-63: in a duel, every shot aims with the span gun ({@link SpanGun}), whatever the ratings say, and its
     * memory learns from every gun wave from then on. Off as shipped; melee never reads it.
     *
     * @param level 0 off, 1 the shipped bank of settings, 2 the plain bank with every reading at one weight,
     *     3 the bank fitted on our own recorded battles
     */
    public void setSpan(int level) {
        this.spanOn = level > 0 && is1v1;
        this.spanLevel = level;
    }

    /** GUN-65: whether a span shot also weighs the cover its bullet gives the mover's published plan. */
    private boolean spanCover;
    private double spanLean = 1.0;
    /** GUN-65: 0 for the sum of hit and saving; above 0 the hit chance is divided by the danger left to this power. */
    private double spanTrade;
    /** GUN-65: what the saving counts for at an even battle; the lean scales it as its square. */
    private double spanSaving = 1.0;

    /**
     * GUN-65: sets what the damage a shot's cover saves counts for against the damage its hit would do, at
     * an even battle. In the sum the saving is multiplied by this and by the square of the lean, so cover
     * is bought at a real loss of hit chance when their gun out-threatens ours and hardly at all when ours
     * does.
     *
     * @param weight the weight, 1 for damage against damage
     */
    public void setSpanSaving(double weight) {
        this.spanSaving = weight > 0 ? weight : 1.0;
    }

    /** GUN-65: the least share of the gun's own chance a candidate must keep to be fired for its cover (0: any). */
    private double spanKeep;

    /**
     * GUN-65: sets the least share of the chance at the gun's own angle that another candidate must keep.
     *
     * @param share 0 for any (the default), up to 1 for angles as likely to hit as the gun's own
     */
    public void setSpanKeep(double share) {
        this.spanKeep = Math.max(0, Math.min(1, share));
    }

    /** GUN-65: the share of the plan's danger counted as always left, so a full cover cannot be worth any hit. */
    static final double SPAN_LEFT_FLOOR = 0.25;
    private int spanCoverAims;
    private int spanCoverOther;
    private int spanCoverMeet;

    /**
     * GUN-65: with the span gun on, a shot is chosen among the gun's deepest stretches and the angles that
     * meet an enemy bullet bound for our plan, by the damage a hit would do plus the damage the bullet's
     * shadows save us. Off as shipped.
     *
     * @param on whether to weigh cover
     */
    public void setSpanCover(boolean on) {
        this.spanCover = on;
    }

    /**
     * GUN-65: how a span shot's hit is traded against its cover. At 0 the two are summed in damage. Above 0
     * the value is the hit chance divided by the share of the plan's danger the bullet leaves standing (on
     * a floor of {@value #SPAN_LEFT_FLOOR}), raised to this power times the lean: a shot that takes much of
     * the danger off the plan then wins at a real loss of hit chance.
     *
     * @param power the power at an even lean, 0 for the sum
     */
    public void setSpanTrade(double power) {
        this.spanTrade = Math.max(0, power);
    }

    /** GUN-65: a candidate's value: {@code hit} is its chance times the damage, {@code saved} what its shadows save of {@code all}. */
    private double spanValue(double hit, double saved, double all) {
        if (!(spanTrade > 0)) return hit + spanSaving * spanLean * spanLean * saved;
        double left = all > 0 ? Math.max(0, 1 - saved / all) : 1;
        return hit / Math.pow(SPAN_LEFT_FLOOR + left, spanTrade * spanLean);
    }

    /**
     * GUN-65: how much cover counts against a hit for the next aims ({@link SpanGun#coverLean}).
     *
     * @param lean the factor, 1 for an even trade
     */
    public void setSpanLean(double lean) {
        this.spanLean = lean > 0 ? lean : 1.0;
    }

    /** GUN-65: our span gun's real hit rate against an opponent, for the lean; the starting rate before its first wave. */
    public double spanHitRate(String botName) {
        SpanGun span = spanGuns.get(botName);
        return span == null ? SpanGun.PRIOR_RATE : span.hitRate();
    }

    /**
     * GUN-65: the span shot that is worth most. The candidates are the gun's own angle, the other deep
     * stretches of its recall, and the covering angles the shadow term offers; a candidate's value is the
     * gun's chance at it times the bullet's damage, plus the damage its shadows save us times the lean.
     * The gun's own angle is first and keeps every tie.
     */
    private double spanCovered(Wave w, Point2D.Double myNextLocation, double base, ShadowValue shadow) {
        SpanGun span = spanFor(w.botName);
        double[] tops = span.lastTops(w, myNextLocation);
        if (tops.length == 0) return base;
        double power = w.bulletPower();
        double[] meet = shadow.coverAngles(power);
        double damage = Rules.getBulletDamage(power);
        double all = shadow.ceiling(power);
        double best = base;
        double baseChance = span.chanceAt(w, myNextLocation, base);
        double bestValue = spanValue(baseChance * damage, shadow.avoided(base, power), all);
        int kind = 0;
        for (int i = 1; i < tops.length + meet.length; i++) {
            double a = i < tops.length ? tops[i] : meet[i - tops.length];
            if (!(a == a) || Double.isInfinite(a)) continue;
            double chance = span.chanceAt(w, myNextLocation, a);
            if (spanKeep > 0 && chance < spanKeep * baseChance - 1e-12) continue;
            double hitValue = chance * damage;
            // Even stopping everything cannot beat the best so far: skip the shadow geometry.
            if (spanValue(hitValue, all, all) <= bestValue) continue;
            double value = spanValue(hitValue, shadow.avoided(a, power), all);
            if (value > bestValue) {
                bestValue = value;
                best = a;
                kind = i < tops.length ? 1 : 2;
            }
        }
        spanCoverAims++;
        if (kind == 1) spanCoverOther++;
        if (kind == 2) spanCoverMeet++;
        if (spanCoverAims % 100 == 0) {
            gateLog.accept("SPANC," + spanCoverAims + "," + spanCoverOther + "," + spanCoverMeet);
        }
        return Angles.normalAbsoluteAngle(best);
    }

    /** GUN-63: whether the span gun aims every duel shot. */
    public boolean spanOn() {
        return spanOn;
    }

    private SpanGun spanFor(String botName) {
        return spanGuns.computeIfAbsent(botName, k -> {
            if (spanBank == null) {
                String text = spanLevel == 2 ? SpanBankText.EVEN_LINES
                    : spanLevel == 3 ? SpanBankText.OWN_LINES : SpanBankText.LINES;
                spanBank = SpanBank.parse(spanCap > 0 ? SpanBank.capped(text, spanCap) : text);
            }
            return new SpanGun(spanBank);
        });
    }

    /**
     * GUN-63: one of our bullets hit the enemy (a duel has one opponent, so no name is needed).
     *
     * @param power the bullet's power
     */
    public void ourBulletHit(double power) {
        if (spanOn) for (SpanGun span : spanGuns.values()) span.bulletHit(power);
    }

    /**
     * GUN-63: one of our bullets left the field without hitting.
     *
     * @param power the bullet's power
     */
    public void ourBulletMissed(double power) {
        if (spanOn) for (SpanGun span : spanGuns.values()) span.bulletMissed(power);
    }

    /**
     * GUN-63: one of our bullets met one of the enemy's.
     *
     * @param power our bullet's power
     */
    public void ourBulletMet(double power) {
        if (spanOn) for (SpanGun span : spanGuns.values()) span.bulletMet(power);
    }

    /** GUN-59: the gun every duel shot aims with, whatever the ratings say; null (the default) leaves the choice to them. */
    private Opening forceGun;
    /** GUN-59: whether a gun is forced (static GF aim and the pass gun then stand aside; gun.trip makes TripHammer the main gun; the idle line, head-on before the enemy fires, is unchanged). */
    public boolean isGunForced() {
        return forceGun != null;
    }

    /** GUN-59: how many aims the forced gun has made, for the log. */
    private int forcedAims;

    /**
     * GUN-59: aims every duel shot with one gun.
     *
     * @param code 0 for the ratings' choice, 1 main, 2 anti-surfer, 3 hybrid
     */
    public void setForceGun(int code) {
        this.forceGun = code == 1 ? Opening.MAIN : code == 2 ? Opening.ANTI_SURFER : code == 3 ? Opening.HYBRID : null;
    }

    /**
     * GUN-9: in a duel, {@link #liveVerdict} returns the highest-rated candidate with no margin
     * test, as Diamond's {@code bestGun}. The hybrid gun's gate is unchanged.
     *
     * @param on whether the margin test is dropped
     */
    public void setFreeGun(boolean on) {
        this.freeGun = on && is1v1;
    }

    /**
     * GUN-30: in a duel, each wave aims with the other of the main and anti-surfer guns than the
     * ratings pick, on a keyed half of the waves, so a surfer that learns our gun learns two.
     *
     * @param on whether the guns are mixed
     */
    public void setGunMix(boolean on) {
        this.gunMix = on && is1v1;
    }

    /**
     * GUN-30: the gun a wave fired at {@code fireTime} aims with: {@code use}, or on a keyed half of the
     * waves the anti-surfer gun (the main gun when {@code use} is the anti-surfer). A hybrid or sampled pick
     * is thus mixed with the anti-surfer gun, the one a surfer has not learned. The key mixes the fire tick
     * (SplitMix finaliser), so the choice is fixed per wave and the enemy sees no pattern in its own state.
     * The head-on warm-up, with no gun data yet, is not mixed.
     */
    private Opening mixAim(Opening use, long fireTime) {
        Opening m = mixed(use, fireTime);
        mixAims[m.ordinal()]++;
        if (m != use) mixAims[mixAims.length - 1]++;
        return m;
    }

    /**
     * GUN-30: this round's mixed aims as "main,antiSurfer,hybrid,sampled,swapped", then clears them.
     *
     * @return the counts, comma-separated
     */
    public String takeMixCounts() {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < mixAims.length; i++) {
            if (i > 0) b.append(',');
            b.append(mixAims[i]);
            mixAims[i] = 0;
        }
        return b.toString();
    }

    static Opening mixed(Opening use, long fireTime) {
        long z = fireTime + 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        z ^= z >>> 31;
        if ((z & 1L) == 0L) return use;
        return use == Opening.ANTI_SURFER ? Opening.MAIN : Opening.ANTI_SURFER;
    }

    /**
     * GUN-10: in a duel, a gun's rating is its lifetime hits over shots, with no 100-shot
     * half-life, as Diamond's. Set before the first shot is rated.
     *
     * @param on whether the decay is dropped
     */
    public void setUndecayed(boolean on) {
        this.undecayed = on && is1v1;
    }

    /**
     * GUN-28: in a duel, once this many of our firing waves have broken, the gun aims at the peak of a histogram of
     * every broken firing wave's precise hit range, in guess factors, with no segmentation and no decay. Before that,
     * and with 0 (the default), the gun aims as it always has. The virtual guns are rated as before.
     *
     * <p>As measured: the peak is turned into a bearing from the aim wave's own source and zero-GF bearing
     * ({@link Wave#absBearing}), not re-based on our next location as the other guns are, and the shot skips GUN-7's
     * shadow choice (no gun is named as aiming, so {@link #aim(Wave, Point2D.Double, long, ShadowValue)} keeps the
     * plain angle). Changing either changes the line's measured play.</p>
     *
     * @param minWaves the broken firing waves needed before the histogram aims; 0 for off
     */
    public void setStaticGf(int minWaves) {
        this.staticGfMin = is1v1 ? Math.max(0, minWaves) : 0;
    }

    /**
     * ADAPT-1: the gun to use from the first firing wave, until the live virtual-gun ratings
     * disagree by more than their margin of error. Null (the default) keeps 1.20's choice:
     * head-on for the first nine waves, then whichever virtual gun rates higher.
     *
     * <p>The core sets it from the opening book at the first scan, and back to null once
     * the gun seed is distrusted (RES-4).</p>
     *
     * @param opening the opening gun, or null for 1.20's rule
     */
    public void setOpening(Opening opening) {
        this.opening = opening;
    }

    /** The opening gun in force, or null when 1.20's rule picks the gun. */
    public Opening opening() {
        return opening;
    }

    /**
     * Receives one {@link #SAMPLE_WIDTH}-value sample per real bullet's wave as it breaks.
     *
     * @param sampleSink where the samples go (the profile's folder), or null for none
     */
    public void setSampleSink(Consumer<double[]> sampleSink) {
        this.sampleSink = sampleSink;
    }

    /**
     * ADAPT-3: adds a seeded sample (as the sample sink produced it) to every gun view for
     * {@code botName}. The main view takes all ten values, the anti-surfer views the first nine.
     *
     * @param botName the opponent
     * @param sample {@link #SAMPLE_WIDTH} values: ten features, the guess factor, then the
     *     displacement vector's x and y
     * @param weight the weight every gun seed shares, which the seed trust may lower (RES-4)
     * @throws IllegalArgumentException if the sample is not {@link #SAMPLE_WIDTH} long
     */
    public void seed(String botName, double[] sample, SeedWeight weight) {
        if (sample.length != SAMPLE_WIDTH) throw new IllegalArgumentException("a gun sample has 13 values");
        // Filed under SEED_ROUND, before any round of this battle, with a running count
        // for its time, so seeds sort before live samples and in their stored order.
        TimestampedFiringAngle tfa = new TimestampedFiringAngle(Timestamped.SEED_ROUND, seedsLoaded++,
            sample[10], new Point2D.Double(sample[11], sample[12]), weight);
        for (KnnView<TimestampedFiringAngle> view : getOrCreateViews(botName).values()) {
            // GUN-8: a seed sample holds the main view's features, not the TripHammer space's.
            if (view.name.equals(TripHammerGun.viewName())) continue;
            view.logSeed(seedPoint(sample, view.formula), tfa, weight);
        }
    }

    /**
     * The point a gun seed sample gives {@code formula}: truncated to the view's dimensions
     * for the main view (10) and, before GUN-2, the anti-surfer views (9). GUN-2 grew the
     * anti-surfer formula (and the hybrid gun's, which shares it) to 12 features, three of
     * which a sample recorded before R3 never captured; those three are seeded at
     * {@link AntiSurferFormula#NEUTRAL_NEW_FEATURE} rather than guessed from data that was
     * never collected.
     */
    private static double[] seedPoint(double[] sample, hadur117.core.knn.DistanceFormula formula) {
        int dims = formula.weights.length;
        if (!(formula instanceof AntiSurferFormula) || dims <= AntiSurferFormula.LEGACY_FEATURES) {
            return Arrays.copyOf(sample, dims);
        }
        double[] point = Arrays.copyOf(sample, dims);
        Arrays.fill(point, AntiSurferFormula.LEGACY_FEATURES, dims, AntiSurferFormula.NEUTRAL_NEW_FEATURE);
        return point;
    }

    /** TIME-1: the k share every gun view uses, kept for views made later. */
    private double kShare = 1.0;

    /**
     * Starts a round: drops the virtual bullets still in flight (their waves will never
     * break) and the views' neighbour caches. What the views have learned is kept.
     */
    public void initRound() {
        virtualBullets.clear();
        for (Map<String, KnnView<TimestampedFiringAngle>> views : enemyViews.values()) {
            for (KnnView<TimestampedFiringAngle> view : views.values()) {
                view.clearCache();
            }
        }
    }

    /**
     * The gun views for {@code botName}, made on first use: the main view, then the four
     * anti-surfer views, each at the current k share.
     *
     * @param botName the opponent
     * @return the views by name, in that order
     */
    public Map<String, KnnView<TimestampedFiringAngle>> getOrCreateViews(String botName) {
        return enemyViews.computeIfAbsent(botName, k -> {
            Map<String, KnnView<TimestampedFiringAngle>> views = new LinkedHashMap<>();
            KnnView<TimestampedFiringAngle> mainView = mainGun.createView(enemiesTotal, is1v1 ? mainWall : 0, battleField);
            if (mainCap > 0 && is1v1) mainView.setMaxDataPoints(mainCap);
            views.put(MainGun.viewName(), mainView.setKShare(kShare));
            for (KnnView<TimestampedFiringAngle> asView : antiSurferGun.createViews()) {
                views.put(asView.name, asView.setKShare(kShare));
            }
            views.put(HybridGun.viewName(), hybridGun.createView().setKShare(kShare));
            if (tripHammer) views.put(TripHammerGun.viewName(), tripHammerGun.createView().setKShare(kShare));
            return views;
        });
    }

    /**
     * TIME-1: the share of k every gun view uses; 1 is all of it.
     *
     * @param kShare the share, 1 at full computation and 0.5 from level 2
     */
    public void setKShare(double kShare) {
        if (kShare == this.kShare) return;
        this.kShare = kShare;
        for (Map<String, KnnView<TimestampedFiringAngle>> views : enemyViews.values()) {
            for (KnnView<TimestampedFiringAngle> view : views.values()) view.setKShare(kShare);
        }
    }

    /**
     * The bearing to turn the gun to for the shot on {@code w}, chosen as the class
     * description sets out.
     *
     * @param w the latest gun wave at the target
     * @param myNextLocation where we will be when the bullet leaves, the next tick
     * @param currentTime the present tick
     * @return an absolute bearing in radians
     */
    public double aim(Wave w, Point2D.Double myNextLocation, long currentTime) {
        return aim(w, myNextLocation, currentTime, null);
    }

    /**
     * GUN-7: {@link #aim(Wave, Point2D.Double, long)}, then the shot's angle chosen among a few
     * nearby candidates by the damage a hit would do plus the damage the bullet's shadows save
     * us ({@link ShadowAim}). The chosen gun still decides which angle is the centre of the
     * choice; the virtual guns are rated on their own angles, not on the shifted one.
     *
     * <p>Without a shadow term, with {@link #SHADOW_AIM} off, while no wave has a published
     * interval, and in the head-on warm-up, the answer is the plain aim's, exactly.</p>
     *
     * @param w the latest gun wave at the target
     * @param myNextLocation where we will be when the bullet leaves, the next tick
     * @param currentTime the present tick
     * @param shadow what a firing angle's shadows are worth, or null for none
     * @return an absolute bearing in radians
     */
    public double aim(Wave w, Point2D.Double myNextLocation, long currentTime, ShadowValue shadow) {
        boolean shadowed = SHADOW_AIM && shadow != null && shadow.active();
        aimedGun = null;
        aimMass = null;
        wantMass = shadowed || CHANCE_LOG;
        double base = plainAim(w, myNextLocation, currentTime);
        lastAimAngle = base;
        if (spanOn && spanCover && shadowed) return spanCovered(w, myNextLocation, base, shadow);
        if (!shadowed || aimedGun == null) return base;
        double halfWidth = DiaUtils.botWidthAimAngle(myNextLocation.distance(w.targetLocation));
        ShadowAim.Mass mass = aimMass != null ? aimMass : ShadowAim.Mass.around(base, 2.0 * halfWidth);
        return ShadowAim.choose(base, mass, halfWidth, w.bulletPower(), shadow);
    }

    /** GUN-38: the power the last {@link #aimSwap} chose, or 0 when it kept the planned power. */
    private double swapChosen;

    /** GUN-38: the power the last {@link #aimSwap} chose, or 0 when it kept the planned power. */
    public double swapChosen() {
        return swapChosen;
    }

    /**
     * GUN-38: {@link #aim(Wave, Point2D.Double, long, ShadowValue)}, then the same shot weighed again at the light
     * {@code swapPower}: when the planned power is {@code swapMin} or more and the light shot's value (its
     * hit chance times its damage, plus the damage its bullet's cover and shadows save us) is more than
     * {@code margin} times the planned shot's, the light shot's angle is returned and {@link #swapChosen()}
     * names its power; the wave then takes the fired power on at the shot (POW-10), so the guns learn from it
     * as from any light shot. Otherwise the planned shot's angle, exactly as {@code aim} gives it.
     *
     * @param swapPower the light power to weigh (0 or less is off)
     * @param swapMin the least planned power that may be swapped
     * @param margin the factor the light shot's value must exceed the planned shot's by
     * @return an absolute bearing in radians
     */
    public double aimSwap(Wave w, Point2D.Double myNextLocation, long currentTime, ShadowValue shadow,
                          double swapPower, double swapMin, double margin) {
        swapChosen = 0;
        double planned = w.bulletPower();
        double angle = aim(w, myNextLocation, currentTime, shadow);
        if (!ShadowAim.swapAllowed(swapPower, planned, swapMin, shadow != null && shadow.active(),
                aimedGun != null && aimMass != null)) {
            return angle;
        }
        double heavy = ShadowAim.value(angle, aimMass, planned, shadow);
        Opening gun = aimedGun;
        ShadowAim.Mass mass = aimMass;
        double mainAim = lastMainAim;
        Wave mainWave = lastMainAimWave;
        w.setBulletPower(swapPower);
        double light;
        double lightAngle;
        try {
            lightAngle = aim(w, myNextLocation, currentTime, shadow);
            light = ShadowAim.value(lightAngle, aimMass == null ? mass : aimMass, swapPower, shadow);
        } finally {
            w.setBulletPower(planned);
            w.setWallDistances();
        }
        if (ShadowAim.swapWins(light, heavy, margin)) {
            swapChosen = swapPower;
            return lightAngle;
        }
        aimedGun = gun;
        aimMass = mass;
        lastMainAim = mainAim;
        lastMainAimWave = mainWave;
        return angle;
    }

    /** GUN-7: the gun that aimed last, null in the head-on warm-up; read by {@link #aim(Wave, Point2D.Double, long, ShadowValue)}. */
    private Opening aimedGun;
    /** GUN-7: the main gun's mass for the last aim, when it aimed and one was asked for. */
    private ShadowAim.Mass aimMass;
    /** GUN-7: whether the main gun is to keep its mass for this aim. */
    private boolean wantMass;
    /**
     * POW-36 (bench only): when set by a build-time constant, the main gun keeps its mass on every aim, not only
     * when shadow aim is on, so {@link #lastHitChance()} can be read. The mass is built from the same search and the
     * angle returned is the same, so no aim or power changes.
     */
    private static final boolean CHANCE_LOG = false;
    /** POW-36: the angle the last {@link #aim(Wave, Point2D.Double, long, ShadowValue)} returned. */
    private double lastAimAngle = Double.NaN;

    /**
     * POW-36: the gun's own chance that a bullet fired along the last aim hits, from the mass behind that aim.
     *
     * @return a probability in [0, 1], or NaN when the aiming gun kept no mass (read-only; nothing here changes an aim)
     */
    public double lastHitChance() {
        return aimMass == null || tripHammer || Double.isNaN(lastAimAngle) ? Double.NaN : aimMass.at(lastAimAngle);
    }

    private double plainAim(Wave w, Point2D.Double myNextLocation, long currentTime) {
        if (spanOn) {
            SpanGun span = spanFor(w.botName);
            double angle = span.aim(w, myNextLocation);
            if (++spanAims % 100 == 0) {
                int[] tally = span.tally();
                gateLog.accept("SPAN," + span.lastSpace() + "," + spanAims + "," + span.size() + "," + tally[0] + "," + tally[1]);
            }
            return angle;
        }
        if (staticGfMin > 0 && !(is1v1 && forceGun != null)) {
            double angle = staticGfAim(w);
            if (!Double.isNaN(angle)) return angle;
        }
        Map<String, KnnView<TimestampedFiringAngle>> views = getOrCreateViews(w.botName);
        KnnView<TimestampedFiringAngle> mainView = views.get(MainGun.viewName());
        if (is1v1 && forceGun != null) {
            if (++forcedAims % 100 == 0) gateLog.accept("FORCE," + forceGun + "," + forcedAims);
            return fireWith(forceGun, w, views, mainView, myNextLocation, currentTime);
        }
        // GUN-5: the wave carries the power the shot will go at (D1 decides power before aim),
        // so the class is known here and the gun is picked from that class's ratings.
        boolean light = isLight(w.bulletPower());

        if (is1v1 && opening != null) {
            // ADAPT-1: the profile's gun from the first wave, unless the live ratings disagree
            // (GUN-1) or GUN-4's third gun rates above both. There is no head-on warm-up here:
            // the seeds are the data, and each gun falls back to head-on by itself while it
            // has none.
            Opening live = liveVerdict(w.botName, light);
            Opening use = live != null ? live : opening;
            if (gunMix) use = mixAim(use, w.fireTime);
            return fireWith(use, w, views, mainView, myNextLocation, currentTime);
        }

        // Warm-up: too few points to learn from, so fire head-on from our next position.
        // effectiveSize, not size: a seed that has faded to nothing is no data (RES-4).
        if (mainView.effectiveSize() < dataThreshold) {
            return DiaUtils.absoluteBearing(myNextLocation, w.targetLocation);
        }

        // GUN-1: 1.20's rule (main unless another gun rates strictly higher) is now
        // margin-gated like every other DIAL-1 comparison, through the same liveVerdict this
        // gun uses once an opening is set, so ties and noise-sized gaps no longer flip it.
        Opening live = is1v1 ? liveVerdict(w.botName, light) : null;
        Opening use = live != null ? live : Opening.MAIN;
        if (gunMix) use = mixAim(use, w.fireTime);
        return fireWith(use, w, views, mainView, myNextLocation, currentTime);
    }

    /** Aims with whichever of the three guns {@code use} names. */
    private double fireWith(Opening use, Wave w, Map<String, KnnView<TimestampedFiringAngle>> views,
                            KnnView<TimestampedFiringAngle> mainView, Point2D.Double myNextLocation,
                            long currentTime) {
        aimedGun = use;
        prepRecall(w, currentTime);
        if (use == Opening.SAMPLED) {
            return sampledGun.aim(w, views.get(HybridGun.viewName()), myNextLocation);
        }
        if (use == Opening.HYBRID) {
            return hybridGun.aim(w, views.get(HybridGun.viewName()), myNextLocation, currentTime);
        }
        if (use == Opening.ANTI_SURFER) {
            return antiSurferGun.aim(w, views, myNextLocation, currentTime);
        }
        if (tripHammer) {
            // GUN-8: the TripHammer view aims for the main candidate.
            KnnView<TimestampedFiringAngle> thView = views.get(TripHammerGun.viewName());
            if (wantMass) {
                TripHammerGun.Aimed aimed = tripHammerGun.aimWithMass(w, thView);
                aimMass = aimed.mass;
                return aimed.angle;
            }
            return tripHammerGun.aim(w, thView);
        }
        mainGun.setSpread(!learnGateOn() || gateOpen(w.botName));
        double angle;
        if (wantMass) {
            // GUN-7: the same angle as aim() gives, with the mass behind it, from one search.
            MainGun.Aimed aimed = mainGun.aimWithMass(w, mainView, myNextLocation, currentTime);
            aimMass = aimed.mass;
            angle = aimed.angle;
        } else {
            angle = mainGun.aim(w, mainView, myNextLocation, currentTime);
        }
        mainGun.setSpread(true);
        lastMainAim = angle;
        lastMainAimWave = w;
        return angle;
    }

    /** GUN-36: the main gun's last real aim and its wave, the angle a learner-gate score reads as fired. */
    private double lastMainAim = Double.NaN;
    private Wave lastMainAimWave;
    /** GUN-36: margin of the best aim over the fired one that opens the gate; 0 is off. */
    private double learnGate = 0;
    /** GUN-36: where the gate's records go (the duel's telemetry line sink). */
    private Consumer<String> gateLog = line -> { };

    public void setGateLog(Consumer<String> sink) {
        this.gateLog = sink;
    }
    private static final int GATE_MIN_WAVES = 40;
    private static final double GATE_DECAY = 0.98;
    /** GUN-36: per opponent, the decayed weighted scores of the fired angle and the deterministic best angle. */
    private final Map<String, double[]> gateScores = new HashMap<>();
    private final java.util.Set<String> gateOpened = new java.util.HashSet<>();

    /**
     * GUN-36: with a margin above 0, peak-k and sample-t apply only to an opponent whose wave scores show the best
     * aim out-scoring the fired one by that margin (relative), over at least {@value #GATE_MIN_WAVES} waves; it then
     * stays on for the battle.
     */
    public void setLearnGate(double margin) {
        this.learnGate = Math.max(0, margin);
    }

    private boolean learnGateOn() {
        return learnGate > 0;
    }

    private boolean gateOpen(String bot) {
        return gateOpened.contains(bot);
    }

    private void gateRecord(String bot, double fired, double best) {
        double[] g = gateScores.computeIfAbsent(bot, k -> new double[3]);
        g[0] = g[0] * GATE_DECAY + fired;
        g[1] = g[1] * GATE_DECAY + best;
        g[2] += 1;
        if (((int) g[2]) % 25 == 0) gateLog.accept("GATE," + bot + ",waves," + (int) g[2] + ",fired," + g[0] + ",best," + g[1]);
        if (g[2] >= GATE_MIN_WAVES && g[0] > 0 && g[1] > (1 + learnGate) * g[0] && gateOpened.add(bot)) {
            gateLog.accept("GATE," + bot + ",open,wave," + (int) g[2] + ",ratio," + g[1] / g[0]);
        }
    }

    /**
     * GUN-1, GUN-4: the gun the live virtual ratings pick, or null while no gun clears every
     * other candidate's margin of error (Agresti-Coull, 95%; DIAL-1). Always compares the
     * main and anti-surfer guns; the hybrid gun joins the comparison only while
     * {@link #hybridGateOpen} (GUN-4's gate: the live movement tier is M2 or M3, or the
     * plain main-vs-anti-surfer verdict already names a switch) and it has been rated at
     * least once. Null before the first virtual bullet has been scored.
     *
     * @param botName the opponent
     * @return the best-rated gun, or null while the gap to every other candidate is within
     *     margin
     */
    Opening liveVerdict(String botName) {
        return liveVerdict(botName, false);
    }

    /**
     * GUN-5: {@link #liveVerdict(String)} for one power class: the ratings of bullets under
     * 0.2 when {@code light}, of the rest otherwise. {@link Opening#SAMPLED} is a candidate in
     * the light class only.
     *
     * @param botName the opponent
     * @param light the class of the shot about to be fired
     * @return the best-rated gun for that class, or null while the gap to every other
     *     candidate is within margin
     */
    Opening liveVerdict(String botName, boolean light) {
        Ratings table = (light ? lightRatings : restRatings).get(botName);
        if (table == null) return null;
        GunStats m = table.main;
        GunStats a = table.antiSurfer;
        if (m.shotsFired == 0) return null;

        Map<Opening, GunStats> candidates = new EnumMap<>(Opening.class);
        candidates.put(Opening.MAIN, m);
        candidates.put(Opening.ANTI_SURFER, a);
        if (hybridGateOpen(m, a)) {
            GunStats h = table.hybrid;
            if (h.shotsFired > 0) candidates.put(Opening.HYBRID, h);
        }
        if (light && table.sampled.shotsFired > 0) candidates.put(Opening.SAMPLED, table.sampled);

        Opening best = null;
        double bestRating = Double.NEGATIVE_INFINITY;
        for (Map.Entry<Opening, GunStats> e : candidates.entrySet()) {
            double r = e.getValue().gunRating();
            if (r > bestRating) {
                bestRating = r;
                best = e.getKey();
            }
        }
        // GUN-9: Diamond's bestGun, the highest rating with no margin test.
        if (freeGun) return best;
        GunStats bestStats = candidates.get(best);
        // GUN-1: the choice changes only once it clears every other candidate's margin.
        for (Map.Entry<Opening, GunStats> e : candidates.entrySet()) {
            if (e.getKey() == best) continue;
            double gap = bestRating - e.getValue().gunRating();
            double widestMargin = Math.max(margin(bestStats.shotsHit, bestStats.shotsFired),
                margin(e.getValue().shotsHit, e.getValue().shotsFired));
            if (gap <= widestMargin) return null;
        }
        return best;
    }

    /**
     * The widest margin (DIAL-1) at which a movement tier is named, matching
     * {@code hadur117.core.memory.Tiers.MAX_MARGIN}. Duplicated rather than shared: the gun
     * package must not depend on {@code hadur117.core.memory} (see
     * {@code ArchitectureTest.memoryIsLeaf}), so GUN-4's gate reads the live ratings' own
     * margin ({@link #margin}) directly instead of building a
     * {@code hadur117.core.memory.Estimate} and asking {@code Tiers.move}.
     */
    private static final double MAX_TIER_MARGIN = 0.03;
    /** Matching {@code Tiers.M0_RATING}: at or above this the main gun already hits enough. */
    private static final double M0_TIER_RATING = 0.25;
    /** Matching {@code Tiers.M3_RATING}: below this, certainly, neither gun can find them. */
    private static final double M3_TIER_RATING = 0.10;

    /**
     * GUN-4's gate: whether the hybrid gun is rated and eligible to fire this scan. Open
     * while the live movement tier - read from the main and anti-surfer guns' own decayed
     * ratings, the same bounds {@code Tiers.move} reads a profile's with - is M2 or M3, or
     * while the plain main-vs-anti-surfer live verdict already names a switch away from the
     * main gun (DIAL-1's margin, not the three-way one {@link #liveVerdict} uses).
     */
    private static boolean hybridGateOpen(GunStats main, GunStats antiSurfer) {
        double mainMargin = margin(main.shotsHit, main.shotsFired);
        double asMargin = margin(antiSurfer.shotsHit, antiSurfer.shotsFired);
        double mainRating = main.gunRating();
        double asRating = antiSurfer.gunRating();
        if (mainMargin <= MAX_TIER_MARGIN && asMargin <= MAX_TIER_MARGIN && mainRating < M0_TIER_RATING) {
            boolean m3 = mainRating + mainMargin < M3_TIER_RATING && asRating + asMargin < M3_TIER_RATING;
            boolean m2 = asRating - mainRating > Math.max(mainMargin, asMargin);
            if (m3 || m2) return true;
        }
        double gap = asRating - mainRating;
        return gap > Math.max(mainMargin, asMargin);
    }

    /**
     * Test seam: records one virtual bullet's weighted hit score directly against
     * {@code botName} for {@code gun}, bypassing the KNN aim and precise-intersection
     * machinery {@link #fireVirtualBullets}/{@link #onWaveBreak} normally go through, so a
     * test can drive GUN-1's decay and GUN-4's gate with a controlled hit/miss sequence
     * instead of engineering wave geometry to produce one. Package-private; nothing in
     * production calls it.
     *
     * @param botName the opponent
     * @param gun which gun's record to add to
     * @param hitScore the weighted hit score, as {@link #score} would compute it
     */
    void recordVirtualShotForTest(String botName, Opening gun, double hitScore) {
        recordVirtualShotForTest(botName, gun, hitScore, false);
    }

    /** GUN-5's test seam: as above, into the light class's table when {@code light}. */
    void recordVirtualShotForTest(String botName, Opening gun, double hitScore, boolean light) {
        Ratings table = (light ? lightRatings : restRatings).computeIfAbsent(botName, k -> new Ratings(undecayed));
        table.of(gun).record(hitScore);
    }

    /** Test seam: how many virtual shots have been rated for a class (the main gun's count). */
    double ratedShotsForTest(String botName, boolean light) {
        Ratings table = (light ? lightRatings : restRatings).get(botName);
        return table == null ? 0 : table.main.lifetimeFired;
    }

    /** Test seam: the sampled gun's phase, in [0, 1). */
    double samplePhaseForTest() {
        return sampledGun.phase();
    }

    /**
     * The 95% margin of error of a rate of {@code hits} in {@code n} (Agresti-Coull).
     *
     * <p>Agresti-Coull adds z^2 / 2 (about 2) successes and z^2 (about 4) trials, with
     * z = 1.96, before taking the normal approximation's half-width
     * {@code z * sqrt(p (1 - p) / n)}. The adjustment keeps the margin sensible at small
     * {@code n} and at rates near 0, where the plain formula gives a margin of zero.</p>
     */
    static double margin(double hits, double n) {
        double p = (hits + 2) / (n + 4);
        return 1.96 * Math.sqrt(p * (1 - p) / (n + 4));
    }

    /**
     * Fires one virtual bullet for each of the three guns along with a real bullet: records
     * the angle each gun would have fired on {@code w}, to be scored when the wave breaks.
     * Duels only. The core skips this call at its lowest computation level (TIME-1).
     *
     * <p>The hybrid gun is always rated here, whether or not GUN-4's gate is open, so it
     * already has a history by the time the gate opens rather than starting from nothing.</p>
     *
     * @param w the wave the real bullet rides
     * @param myNextLocation where we will be when the bullet leaves
     * @param currentTime the present tick
     */
    public void fireVirtualBullets(Wave w, Point2D.Double myNextLocation,
                                    long currentTime) {
        fireVirtualBullets(w, myNextLocation, currentTime, w.bulletPower());
    }

    /**
     * As {@link #fireVirtualBullets(Wave, Point2D.Double, long)}, for a real bullet that went
     * out at {@code firedPower}: GUN-5 rates the virtual guns in the table of that bullet's
     * class. The light class is also rated for the {@link SampledGun}.
     *
     * @param w the wave the real bullet rides
     * @param myNextLocation where we will be when the bullet leaves
     * @param currentTime the present tick
     * @param firedPower the power the real bullet was fired at
     */
    public void fireVirtualBullets(Wave w, Point2D.Double myNextLocation,
                                    long currentTime, double firedPower) {
        prepRecall(w, currentTime);
        if (!is1v1) return;
        boolean light = isLight(firedPower);

        Map<String, KnnView<TimestampedFiringAngle>> views = getOrCreateViews(w.botName);
        // Each gun's own choice, whichever gun actually aimed the real bullet.
        // GUN-8: with the TripHammer on, the main candidate's virtual bullet is its aim.
        mainGun.setSpread(!learnGateOn() || gateOpen(w.botName));
        double mainAngle = tripHammer
            ? tripHammerGun.aim(w, views.get(TripHammerGun.viewName()))
            : mainGun.aim(w, views.get(MainGun.viewName()), myNextLocation, currentTime);
        mainGun.setSpread(true);
        double asAngle = antiSurferGun.aim(w, views, myNextLocation, currentTime);
        double hybridAngle = hybridGun.aim(w, views.get(HybridGun.viewName()), myNextLocation, currentTime);
        double sampledAngle = light
            ? sampledGun.aim(w, views.get(HybridGun.viewName()), myNextLocation) : Double.NaN;
        VirtualShot shot = new VirtualShot(light, mainAngle, asAngle, hybridAngle, sampledAngle);
        if (learnGateOn() && !tripHammer && !gateOpen(w.botName) && lastMainAimWave != null
                && lastMainAimWave.botName.equals(w.botName) && !Double.isNaN(lastMainAim)) {
            // GUN-36: the angle fired and the deterministic best one, scored alike on this wave when it breaks.
            mainGun.setSpread(false);
            shot.best = mainGun.aim(w, views.get(MainGun.viewName()), myNextLocation, currentTime);
            mainGun.setSpread(true);
            shot.fired = lastMainAim;
        }
        virtualBullets.put(w, shot);

        // Records exist from the first virtual bullet, so liveVerdict can read them.
        (light ? lightRatings : restRatings).computeIfAbsent(w.botName, k -> new Ratings(undecayed));
    }

    /**
     * SHIELD-6, GUN-5: a real shield-mode attack shot went out at {@code firedPower}, which the
     * shield may have cut from the wave's. The virtual guns are rated in the class of that
     * power (unless the tick budget has shed them) and the sampled gun's phase moves on. An
     * intercept bullet, shot at an enemy bullet, is no attack and does not come here.
     *
     * @param w the wave the real bullet rides
     * @param myLocation where the bullet leaves from
     * @param currentTime the present tick
     * @param firedPower the power the real bullet was fired at
     * @param virtualGuns whether the virtual guns are scored this tick (TIME-1)
     */
    public void shieldAttackFired(Wave w, Point2D.Double myLocation, long currentTime,
                                  double firedPower, boolean virtualGuns) {
        if (virtualGuns) fireVirtualBullets(w, myLocation, currentTime, firedPower);
        shotFired();
    }

    /**
     * GUN-5: a real shot went out. The sampled gun's phase moves on, so the next shot
     * samples a different neighbour; called once per real duel bullet, whether or not the
     * virtual guns were fired for it.
     */
    public void shotFired() {
        sampledGun.shotFired();
    }

    /**
     * A gun wave has passed the target: scores its virtual bullets (a real bullet's wave in
     * a duel) and logs where the target went into every view that learns from it.
     *
     * @param w the wave that broke
     * @param waveBreakStates the target's states on the ticks the wave was crossing it,
     *     oldest first; nothing is done when empty
     */
    public void onWaveBreak(Wave w, List<RobotState> waveBreakStates) {
        if (waveBreakStates.isEmpty()) return;

        Map<String, KnnView<TimestampedFiringAngle>> views = getOrCreateViews(w.botName);

        if (mainCap > 0 && is1v1 && ++capBreaks % 2000 == 0) {
            gateLog.accept("CAP," + mainCap + "," + views.get(MainGun.viewName()).size());
        }
        if (is1v1 && w.firingWave) {
            scoreVirtualGuns(w, waveBreakStates);
            if (staticGfMin > 0) logStaticGf(w, waveBreakStates);
        }

        if (spanOn) spanFor(w.botName).learn(w, w.preciseIntersection(waveBreakStates));

        logWaveData(w, waveBreakStates, views);
    }

    /**
     * Scores both virtual bullets on a broken real-bullet wave against the precise range
     * of angles that would have hit the target.
     *
     * <p>{@link Wave#preciseIntersection} gives the centre and half-width of the bearings,
     * from the wave's source, at which a bullet would have touched the target's 36 px box
     * while the wave crossed it. Each gun earns {@code hitWeight * 1.6^(-u)}, {@code u} its
     * error from the centre in half-widths: full credit dead centre, 1/1.6 at the robot's
     * edge, and a little for a near miss.</p>
     *
     * <p>{@code hitWeight} normalises for how easy the shot was: it is the escape-angle
     * range over the target's angular width, divided by 9, so a target that fills a ninth of
     * the range scores 1 for a centred hit, a smaller (further) one more and a larger
     * (nearer) one less. So a rating can exceed 1.</p>
     */
    private void scoreVirtualGuns(Wave w, List<RobotState> waveBreakStates) {
        VirtualShot vb = virtualBullets.remove(w);
        if (vb == null) return;
        Ratings table = (vb.light ? lightRatings : restRatings).get(w.botName);
        if (table == null) return;

        Wave.Intersection intersection = w.preciseIntersection(waveBreakStates);
        if (intersection == null) return;

        double hitAngle = intersection.angle;
        double tolerance = intersection.bandwidth;
        if (tolerance <= 0) return;

        double angularBotWidth = tolerance * 2.0;
        // 0.1 / width * range / 0.9 = (range / width) / 9.
        double hitWeight = 0.1 / angularBotWidth * (w.escapeAngleRange() / 0.9);

        score(table.main, vb.main, hitAngle, tolerance, hitWeight);
        score(table.antiSurfer, vb.antiSurfer, hitAngle, tolerance, hitWeight);
        score(table.hybrid, vb.hybrid, hitAngle, tolerance, hitWeight);
        if (vb.light) score(table.sampled, vb.sampled, hitAngle, tolerance, hitWeight);
        if (!Double.isNaN(vb.fired) && !Double.isNaN(vb.best)) {
            gateRecord(w.botName, gateScore(vb.fired, hitAngle, tolerance, hitWeight),
                gateScore(vb.best, hitAngle, tolerance, hitWeight));
        }
    }

    /**
     * GUN-28: adds one broken firing wave's precise hit range to its opponent's histogram: every bin whose guess
     * factor (the wave's orbit direction, over its maximum escape angle) a bullet could have hit with.
     */
    private void logStaticGf(Wave w, List<RobotState> waveBreakStates) {
        Wave.Intersection in = w.preciseIntersection(waveBreakStates);
        if (in == null || in.bandwidth <= 0) return;
        double mea = w.maxEscapeAngle();
        double a = Angles.normalRelativeAngle(in.angle - in.bandwidth - w.absBearing) * w.orbitDirection / mea;
        double b = Angles.normalRelativeAngle(in.angle + in.bandwidth - w.absBearing) * w.orbitDirection / mea;
        double lo = Math.min(a, b), hi = Math.max(a, b);
        double[] h = staticGf.computeIfAbsent(w.botName, k -> new double[STATIC_GF_BINS + 1]);
        for (int i = 0; i < STATIC_GF_BINS; i++) {
            double gf = -1.0 + 2.0 * i / (STATIC_GF_BINS - 1);
            if (gf >= lo && gf <= hi) h[i] += 1.0;
        }
        h[STATIC_GF_BINS] += 1.0;
    }

    /**
     * GUN-28: the bearing to the histogram's peak (each bin with half of each neighbour; a tie keeps guess factor 0
     * or the lower guess factor), or NaN while fewer than the line's broken firing waves are in.
     */
    private double staticGfAim(Wave w) {
        double[] h = staticGf.get(w.botName);
        if (h == null || h[STATIC_GF_BINS] < staticGfMin) return Double.NaN;
        int best = STATIC_GF_BINS / 2;
        double bestValue = smoothedBin(h, best);
        for (int i = 0; i < STATIC_GF_BINS; i++) {
            double v = smoothedBin(h, i);
            if (v > bestValue) {
                bestValue = v;
                best = i;
            }
        }
        double gf = -1.0 + 2.0 * best / (STATIC_GF_BINS - 1);
        return Angles.normalAbsoluteAngle(w.absBearing + gf * w.orbitDirection * w.maxEscapeAngle());
    }

    /** GUN-28: bin {@code i} plus half of each neighbour. */
    private static double smoothedBin(double[] h, int i) {
        return h[i] + 0.5 * ((i > 0 ? h[i - 1] : 0) + (i < STATIC_GF_BINS - 1 ? h[i + 1] : 0));
    }

    private static double gateScore(double angle, double hitAngle, double tolerance, double hitWeight) {
        double ux = Math.abs(Angles.normalRelativeAngle(angle - hitAngle)) / tolerance;
        return hitWeight * Math.pow(1.6, -ux);
    }

    /** Scores one gun's virtual bullet against the precise intersection; see {@link #scoreVirtualGuns}. */
    private static void score(GunStats stats, double angle, double hitAngle, double tolerance,
                              double hitWeight) {
        if (stats == null) return;
        double ux = Math.abs(Angles.normalRelativeAngle(angle - hitAngle)) / tolerance;
        stats.record(hitWeight * Math.pow(1.6, -ux));
    }

    /**
     * Logs the wave's outcome into the views, and a seed sample to the sink.
     *
     * <p>The outcome is read at the last break state, where the target was on the last tick
     * the wave was crossing it: its displacement vector (for the main gun) and its precise guess
     * factor (for the anti-surfer gun), stamped with the wave's round and that tick. Only
     * real-bullet waves in a duel that are not marked {@code altWave} become samples (MEM-2 folds them into the
     * profile at the round's end).</p>
     */
    private void logWaveData(Wave w, List<RobotState> waveBreakStates,
                             Map<String, KnnView<TimestampedFiringAngle>> views) {
        RobotState breakState = waveBreakStates.get(waveBreakStates.size() - 1);
        Point2D.Double dv = w.displacementVector(breakState);
        double gf = w.guessFactorPrecise(breakState.location);

        TimestampedFiringAngle tfa = new TimestampedFiringAngle(
            w.fireRound, breakState.time, gf, dv);

        for (KnnView<TimestampedFiringAngle> view : views.values()) {
            if (shouldLog(view, w)) {
                view.logWave(w, tfa);
            }
        }
        if (RECALL_AIM && !w.altWave) recallBroke(w, waveBreakStates);
        if (sampleSink != null && is1v1 && w.firingWave && !w.altWave) {
            // The layout seed() reads back: ten features, gf, dv.x, dv.y.
            double[] sample = Arrays.copyOf(sampleFormula.dataPointFromWave(w), SAMPLE_WIDTH);
            sample[10] = gf;
            sample[11] = dv.x;
            sample[12] = dv.y;
            sampleSink.accept(sample);
        }
    }

    /**
     * Whether {@code view} learns from {@code w}: never from a wave marked {@code altWave},
     * never unless the view logs visits, and from a virtual wave or in a melee battle only
     * when the view is built for them.
     */
    private boolean shouldLog(KnnView<?> view, Wave w) {
        if (w.altWave) return false;
        if (!view.logVisits) return false;
        if (!w.firingWave && !view.logVirtual) return false;
        if (enemiesTotal > 1 && !view.logMelee) return false;
        return true;
    }

    /**
     * How the lead-aware regime (POW-7 to POW-9, decided by the core's power policy) bears on
     * the duel's own power: {@code NORMAL} keeps 1.20's choice, power-down included;
     * {@code CHAFF} fires the minimum power; {@code DEFAULT} fires the base power (1.95, or
     * 2.95 inside 150 px) without the cubic power-down, the one thing the regime replaces.
     */
    public enum Stakes {
        NORMAL, CHAFF, DEFAULT }

    /**
     * The bullet power for the next gun wave, before the core's power policy.
     *
     * @param distance the distance to the target, px
     * @param myEnergy our energy
     * @param enemyEnergy the target's energy
     * @param enemiesAlive the opponents alive
     * @return the power; at least 0.1 unless our energy is lower, and never above it
     */
    public double calculateBulletPower(double distance, double myEnergy,
                                        double enemyEnergy, int enemiesAlive) {
        return calculateBulletPower(distance, myEnergy, enemyEnergy, enemiesAlive, Stakes.NORMAL);
    }

    /**
     * The bullet power for the next gun wave, before the core's power policy, under the
     * lead-aware regime's call. In a melee battle {@code stakes} is ignored.
     *
     * @param distance the distance to the target, px
     * @param myEnergy our energy
     * @param enemyEnergy the target's energy
     * @param enemiesAlive the opponents alive
     * @param stakes what the lead-aware regime asks of the power (POW-7 to POW-9)
     * @return the power; at least 0.1 unless our energy is lower, and never above it
     */
    public double calculateBulletPower(double distance, double myEnergy,
                                        double enemyEnergy, int enemiesAlive, Stakes stakes) {
        if (is1v1) {
            return calculate1v1BulletPower(distance, myEnergy, enemyEnergy, stakes);
        }
        return calculateMeleeBulletPower(distance, myEnergy, enemyEnergy, enemiesAlive);
    }

    /** The duel's close-range power band: 2.95 inside 150 px. */
    public static final double CLOSE_RANGE = 150.0;

    /** POW-13: the power fired inside {@link #CLOSE_RANGE}. */
    public static final double CLOSE_POWER = 2.95;

    private double closeRange = CLOSE_RANGE;
    private double closePower = CLOSE_POWER;

    /**
     * GUN-34: the main gun fires at one of its {@code k} strongest separate density peaks, picked per wave by
     * weight; 1 keeps the single best peak.
     *
     * @param k the peaks to pick among
     */
    public void setPeakK(int k) {
        mainGun.setPeakK(k);
    }

    /** GUN-35: the main gun's sampling temperature (0: best angle). */
    public double sampleT() {
        return mainGun.sampleT();
    }

    /**
     * GUN-35: the main gun draws its shot from its candidates with weight {@code (density / best) ^ (1 / t)}, per
     * wave; 0 keeps the best candidate.
     *
     * @param t the sampling temperature
     */
    public void setSampleT(double t) {
        mainGun.setSampleT(t);
    }

    /**
     * CONF-2: the main gun's k ({@code gun.k}), points per neighbour ({@code gun.k-div}) and the points it needs
     * before it leaves the head-on warm-up ({@code gun.data-min}); views made after the call use them, and so do the
     * main views that already exist (MEND-18: a melee's survivor has one before its final duel starts).
     *
     * @param k the most neighbours one aim uses
     * @param kDivisor the points in the view per neighbour
     * @param dataMin the effective points the main view needs to aim by
     */
    public void setMainGun(int k, int kDivisor, int dataMin) {
        mainGun.setNeighbours(k, kDivisor);
        this.dataThreshold = dataMin;
        for (Map<String, KnnView<TimestampedFiringAngle>> views : enemyViews.values()) {
            KnnView<TimestampedFiringAngle> main = views.get(MainGun.viewName());
            if (main != null) main.setK(k).setKDivisor(kDivisor);
        }
    }

    /**
     * CONF-2: the close-range band of the duel's power ({@code pow.close-range}, {@code pow.close-power}).
     *
     * @param range the distance inside which the close power is fired, in px
     * @param power the close power, in energy
     */
    public void setCloseBand(double range, double power) {
        this.closeRange = range;
        this.closePower = power;
    }

    /**
     * 1.20's duel power: 1.95, or 2.95 inside 150 px; beyond 325 px, cut while our energy
     * is below a threshold of 63 (4 lower per point of energy we lead by, never below 35),
     * to 1.95 times the cube of our energy's share of that threshold. Then capped at a quarter of the enemy's
     * energy, floored at 0.1 and capped at our own energy. Under the lead-aware regime the
     * power-down is skipped ({@link Stakes#DEFAULT}) or the base power is replaced by the
     * minimum ({@link Stakes#CHAFF}); the caps and the floor still apply.
     */
    private double calculate1v1BulletPower(double distance, double myEnergy,
                                            double enemyEnergy, Stakes stakes) {
        double bulletPower = 1.95;
        if (distance < closeRange) {
            bulletPower = closePower;
        }
        if (stakes == Stakes.CHAFF) {
            bulletPower = Rules.MIN_BULLET_POWER;
        } else if (stakes == Stakes.NORMAL && distance > 325.0) { // DEFAULT skips it
            // 63 at an even or worse energy balance, 4 lower per point we lead, never below 35.
            double powerDownPoint = DiaUtils.limit(35.0,
                63.0 + (enemyEnergy - myEnergy) * 4.0, 63.0);
            if (myEnergy < powerDownPoint) {
                bulletPower = Math.min(bulletPower,
                    Math.pow(myEnergy / powerDownPoint, 3) * 1.95);
            }
        }
        // A bullet does at least 4 x power damage, so a quarter of their energy kills.
        bulletPower = Math.min(bulletPower, enemyEnergy / 4.0);
        // Robocode's minimum bullet power.
        bulletPower = Math.max(bulletPower, 0.1);
        bulletPower = Math.min(bulletPower, myEnergy);
        return bulletPower;
    }

    /**
     * 1.20's melee power, by opponents alive, distance and energy: 2.999 in a crowd, 1.999
     * with three or fewer left, 1.499 with five or fewer beyond 500 px, and 0.999 beyond
     * 700 px or, with five or fewer left, beyond 300 px while we have less energy than the
     * target. Below 20 energy and behind the target, capped at {@code 2 - (20 - energy) / 11}.
     * Then floored at 0.1 and capped at our energy.
     */
    private double calculateMeleeBulletPower(double distance, double myEnergy,
                                              double enemyEnergy, int enemiesAlive) {
        double bulletPower = 2.999;
        if (enemiesAlive <= 3) bulletPower = 1.999;
        if (enemiesAlive <= 5 && distance > 500.0) bulletPower = 1.499;
        if ((myEnergy < enemyEnergy && enemiesAlive <= 5 && distance > 300.0)
                || distance > 700.0) {
            bulletPower = 0.999;
        }
        if (myEnergy < 20.0 && myEnergy < enemyEnergy) {
            bulletPower = Math.min(bulletPower, 2.0 - (20.0 - myEnergy) / 11.0);
        }
        bulletPower = Math.max(bulletPower, 0.1);
        bulletPower = Math.min(bulletPower, myEnergy);
        return bulletPower;
    }

    /**
     * The virtual guns' battle totals against {@code botName}: main-gun waves, main weighted
     * hits, anti-surfer waves, anti-surfer weighted hits. Zeros before any virtual bullet.
     *
     * <p>These are the undecayed lifetime totals for the battle, not GUN-1's decayed live
     * rating: what folds into the profile (MEM-2) must stay a plain count across the whole
     * battle, since the profile is read across future battles too, where GUN-1's 100-shot
     * half-life (meant to let this battle's live choice track a surfer that changes
     * movement mid-fight) has no meaning. The core also checks the gun seed against the
     * main gun's rating here (RES-4). With the TripHammer on (GUN-8) the main pair is zero. The hybrid gun's rating is not folded into the profile
     * (GUN-4 is a live, in-battle gate only; the profile format is unchanged).</p>
     *
     * @param botName the opponent
     * @return four totals, as above
     */
    public double[] virtualGunScores(String botName) {
        // Both classes' lifetime totals add up: the profile's counts are per battle, not per class.
        double mFired = 0, mHit = 0, aFired = 0, aHit = 0;
        for (Map<String, Ratings> classTable : List.of(restRatings, lightRatings)) {
            Ratings r = classTable.get(botName);
            if (r == null) continue;
            // GUN-8: with the TripHammer on, the main rating is the TripHammer's, not the displacement
            // gun the seeds and profiles describe, so it is left out (zero waves: no RES-4 check either).
            if (!tripHammer) {
                mFired += r.main.lifetimeFired;
                mHit += r.main.lifetimeHit;
            }
            aFired += r.antiSurfer.lifetimeFired;
            aHit += r.antiSurfer.lifetimeHit;
        }
        return new double[] {mFired, mHit, aFired, aHit};
    }

    /** One real bullet's virtual guns' angles and its power class, until its wave breaks. */
    private static final class VirtualShot {
        final boolean light;
        final double main, antiSurfer, hybrid, sampled;
        /** GUN-36: the fired and best-candidate angles for the learner gate; NaN when not read. */
        double fired = Double.NaN, best = Double.NaN;

        VirtualShot(boolean light, double main, double antiSurfer, double hybrid, double sampled) {
            this.light = light;
            this.main = main;
            this.antiSurfer = antiSurfer;
            this.hybrid = hybrid;
            this.sampled = sampled;
        }
    }

    /** GUN-5: the virtual guns' records against one opponent for one power class. */
    private static final class Ratings {
        final GunStats main;
        final GunStats antiSurfer;
        final GunStats hybrid;
        /** Rated for the light class only. */
        final GunStats sampled;

        /** @param undecayed GUN-10: whether the records drop the 100-shot half-life */
        Ratings(boolean undecayed) {
            double decay = undecayed ? 1.0 : GunStats.DECAY;
            main = new GunStats(decay);
            antiSurfer = new GunStats(decay);
            hybrid = new GunStats(decay);
            sampled = new GunStats(decay);
        }

        GunStats of(Opening gun) {
            switch (gun) {
                case ANTI_SURFER: return antiSurfer;
                case HYBRID: return hybrid;
                case SAMPLED: return sampled;
                default: return main;
            }
        }
    }

    /**
     * One virtual gun's record against one opponent over the battle: both a GUN-1 decayed
     * live rating (100-shot half-life, for this battle's gun choice) and the undecayed
     * lifetime totals the profile folds (see {@link #virtualGunScores}).
     */
    private static class GunStats {
        /** GUN-1: each shot's weight relative to the next one; a half-life of 100 shots. */
        static final double DECAY = Math.pow(0.5, 1.0 / 100.0);

        /** GUN-1: the decayed shot count and weighted-hit sum {@link #gunRating} reads. */
        double shotsFired = 0.0;
        double shotsHit = 0.0;
        /** The plain lifetime totals for the battle, what {@link #virtualGunScores} reads. */
        double lifetimeFired = 0.0;
        double lifetimeHit = 0.0;
        /** The factor the older shots are scaled by per shot: {@link #DECAY}, or 1 for GUN-10. */
        final double decay;

        GunStats(double decay) {
            this.decay = decay;
        }

        /** Records one virtual bullet's weighted hit score, decaying what came before it. */
        void record(double hitScore) {
            shotsFired = shotsFired * decay + 1.0;
            shotsHit = shotsHit * decay + hitScore;
            lifetimeFired += 1.0;
            lifetimeHit += hitScore;
        }

        /** GUN-1's live, decayed weighted hits per virtual bullet; 0 before the first. */
        double gunRating() {
            return shotsFired == 0 ? 0.0 : shotsHit / shotsFired;
        }
    }
}
