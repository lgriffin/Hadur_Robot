package hadur117.core.gun;

import hadur117.core.colony.Cell;
import hadur117.core.colony.Colony;
import hadur117.core.colony.Senses;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.DiaUtils;

import java.awt.geom.Point2D;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * COLONY-6, COLONY-7: the pack, the colony as a gun. A gun wave opens a situation in the colony when it is
 * made (one virtual wave in two, and every wave a bullet leaves on). A virtual wave's break is a rehearsal
 * and a real bullet's is truth, so the cells grow rich only on where the enemy went when a bullet was really
 * coming.
 *
 * <p>The pack's proposal for a shot is the firing angle whose window, one robot wide, holds the most of what
 * the richest awake cells agree on ({@link Colony#agreement}); that mass is its quorum.</p>
 *
 * <p>Whether a shot is the pack's is not read from virtual bullets: a robot that reacts to the bullet really
 * fired dodges the gun that fires and flatters the one that does not. The pack earns its share on real shots
 * ({@link Licence}): each shot is given to the pack or left with the gun pick by a draw, the real bullet is
 * scored where its wave breaks, and the pack's chance of the next shot is how surely its real hit rate stands
 * above the pick's, less a handicap.</p>
 */
final class ColonyGun {

    /** The pack's inputs: the shared senses, then the gun's own. */
    static final String[] INPUTS = Senses.names("reversal", "turns", "virtuality", "last", "before-last", "since");
    private static final int REVERSAL = Senses.COUNT;
    private static final int TURNS = Senses.COUNT + 1;
    private static final int VIRTUALITY = Senses.COUNT + 2;
    private static final int LAST = Senses.COUNT + 3;
    private static final int BEFORE = Senses.COUNT + 4;
    private static final int SINCE = Senses.COUNT + 5;

    /** Real shots' outcomes the colony must have been paid on before the pack proposes anything. */
    static final int MIN_TRUTH = 20;
    /** The most cells that speak in a proposal, richest first. */
    static final int VOICES = 16;

    /** A shot's proposal: where the pack would fire and how sure it is. */
    static final class Proposal {
        /** The absolute firing angle, radians. */
        final double angle;
        /** The guess factor of the window's centre, on the wave's precise scale. */
        final double gf;
        /** The agreed mass on the window: the pack's own estimate of its chance. */
        final double quorum;

        Proposal(double angle, double gf, double quorum) {
            this.angle = angle;
            this.gf = gf;
            this.quorum = quorum;
        }
    }

    /**
     * COLONY-7: the pack's licence, earned on real shots. Two faded records, the pack's shots and the gun
     * pick's, each of shots and hits; the pack's chance of the next shot is the normal probability that its
     * hit rate leads the pick's, after a handicap.
     */
    static final class Licence {
        /** What an old shot counts for after one more of either gun's: a half-life of 400 real shots. */
        static final double KEEP = Math.pow(0.5, 1.0 / 400.0);
        /** Shots' worth of the two guns' pooled hit rate that each record starts from. */
        static final double PRIOR = 30.0;
        /** Standard errors the pack must lead by for an even share: with nothing known it gets about one shot in six. */
        static final double HANDICAP = 1.0;
        /** The least and the most of the shots the pack may be given. */
        static final double LEAST = 0.02, MOST = 0.95;

        private double packShots;
        private double packHits;
        private double pickShots;
        private double pickHits;

        /** A real shot's outcome joins the record of the gun that fired it; both records fade. */
        void add(boolean pack, boolean hit) {
            packShots *= KEEP;
            packHits *= KEEP;
            pickShots *= KEEP;
            pickHits *= KEEP;
            if (pack) {
                packShots++;
                if (hit) packHits++;
            } else {
                pickShots++;
                if (hit) pickHits++;
            }
        }

        /** The pack's and the pick's hit rates, each pulled towards the pooled rate by {@link #PRIOR} shots. */
        double[] rates() {
            double pooled = (packHits + pickHits + 1.0) / (packShots + pickShots + 10.0);
            return new double[] {
                (packHits + PRIOR * pooled) / (packShots + PRIOR), (pickHits + PRIOR * pooled) / (pickShots + PRIOR)};
        }

        /** The chance the next shot is the pack's. */
        double share() {
            double[] r = rates();
            double spread = Math.sqrt(r[0] * (1.0 - r[0]) / (packShots + PRIOR) + r[1] * (1.0 - r[1]) / (pickShots + PRIOR));
            double z = (r[0] - r[1]) / Math.max(spread, 1e-9) - HANDICAP;
            return Math.max(LEAST, Math.min(MOST, normal(z)));
        }

        /** The standard normal's distribution function (Abramowitz and Stegun 26.2.17, good to 7.5e-8). */
        static double normal(double z) {
            double t = 1.0 / (1.0 + 0.2316419 * Math.abs(z));
            double tail = Math.exp(-0.5 * z * z) / Math.sqrt(2.0 * Math.PI)
                * t * (0.319381530 + t * (-0.356563782 + t * (1.781477937 + t * (-1.821255978 + t * 1.330274429))));
            return z >= 0 ? 1.0 - tail : tail;
        }
    }

    private static final class Entry {
        final Colony.Ticket ticket;
        final double[] x;

        Entry(Colony.Ticket ticket, double[] x) {
            this.ticket = ticket;
            this.x = x;
        }
    }

    /** One real shot in flight: the two virtual angles and whose shot it was. */
    private static final class Shot {
        final double pack;
        final double other;
        final boolean packAimed;

        Shot(double pack, double other, boolean packAimed) {
            this.pack = pack;
            this.other = other;
            this.packAimed = packAimed;
        }
    }

    private final Colony colony;
    private final Licence licence = new Licence();
    private final Map<Wave, Entry> entries = new IdentityHashMap<>();
    private final Map<Wave, Shot> shots = new IdentityHashMap<>();
    private final double[] answer;
    /** Where the enemy was on the last two real bullets' waves to break, as guess factors; 0 before any. */
    private double last;
    private double before;
    /** The real shot the draw below was made for, and the draw: whether that shot is the pack's. */
    private int drawnFor = -1;
    private boolean drawn;
    private int packShots;
    private int realShots;
    private double packScore;
    private double otherScore;
    private int scored;

    ColonyGun() {
        this(new Colony.Settings());
    }

    ColonyGun(Colony.Settings settings) {
        this.colony = new Colony(INPUTS, settings);
        this.answer = new double[colony.bins()];
    }

    /** The colony under the pack. */
    Colony colony() {
        return colony;
    }

    /** The pack's licence. */
    Licence licence() {
        return licence;
    }

    /** Real shots the pack has aimed. */
    int packShots() {
        return packShots;
    }

    /** The situation a gun wave's target is in, as the pack's cells sense it. */
    double[] inputs(Wave w) {
        double[] x = new double[INPUTS.length];
        Senses.read(w, x);
        double flight = Math.max(1.0, w.targetDistance / w.bulletSpeed());
        x[REVERSAL] = Senses.unit(w.targetTicksSinceReversal / flight);
        x[TURNS] = Senses.unit(w.targetOrbitChanges40 / 6.0);
        x[VIRTUALITY] = Senses.unit(w.virtuality());
        x[LAST] = Senses.fromGf(last);
        x[BEFORE] = Senses.fromGf(before);
        x[SINCE] = Senses.unit(w.shotsSinceHit / 20.0);
        return x;
    }

    /**
     * A gun wave was made. One wave in two (an even fire tick) opens its situation now and so rehearses when
     * it breaks; neighbouring waves end almost alike, and half of them teach as much for half the work. A
     * wave that is aimed or fired on opens its situation then ({@link #open}), whatever its tick.
     */
    void waveAdded(Wave w) {
        if ((w.fireTime & 1L) == 0L) open(w);
    }

    /** Opens the wave's situation in the colony, once: the awake cells' beliefs are copied now. */
    private Entry open(Wave w) {
        Entry e = entries.get(w);
        if (e == null) {
            double[] x = inputs(w);
            e = new Entry(colony.open(x), x);
            entries.put(w, e);
        }
        return e;
    }

    /**
     * The pack's proposal for a shot on this wave: among firing angles half a bin apart, the one whose window
     * of the target's width holds the most of what the richest awake cells agree on, the nearer to head-on on
     * a tie.
     *
     * @return the proposal, or null before the colony has been paid on {@value #MIN_TRUTH} real shots or when
     *     the wave has no escape angle to scale by
     */
    Proposal propose(Wave w) {
        if (colony.truths() < MIN_TRUTH) return null;
        colony.agreement(open(w).ticket, VOICES, answer);
        double ahead = w.preciseEscapeAngle(true);
        double behind = w.preciseEscapeAngle(false);
        if (!(ahead > 1e-6) || !(behind > 1e-6)) return null;
        double half = DiaUtils.botWidthAimAngle(w.sourceLocation.distance(w.targetLocation));
        int bins = colony.bins();
        double best = -1;
        double bestGf = 0;
        for (int k = 0; k <= 2 * bins; k++) {
            double gf = -1.0 + (double) k / bins;
            double hw = half / (gf >= 0 ? ahead : behind);
            double m = Colony.mass(answer, gf - hw, gf + hw);
            if (m > best + 1e-12 || (m > best - 1e-12 && Math.abs(gf) < Math.abs(bestGf))) {
                best = m;
                bestGf = gf;
            }
        }
        double angle = Angles.normalAbsoluteAngle(
            w.absBearing + bestGf * w.orbitDirection * (bestGf >= 0 ? ahead : behind));
        return new Proposal(angle, bestGf, best);
    }

    /**
     * The angle the pack fires at, if the next shot is the pack's. The draw is made once for each real shot
     * (from the shot's number by a fixed hash, RES-6) and held until that shot has left, so the gun is not
     * turned between two aims while it waits.
     *
     * @param forced whether the pack fires every shot it has a proposal for (the bench's ablation)
     * @return the absolute firing angle, or NaN when the shot stays with the other guns
     */
    double aim(Wave w, boolean forced) {
        Proposal p = propose(w);
        if (p == null) return Double.NaN;
        if (forced) return p.angle;
        if (drawnFor != realShots) {
            drawnFor = realShots;
            drawn = unit(realShots) < licence.share();
        }
        return drawn ? p.angle : Double.NaN;
    }

    /** A number in [0, 1) from a shot's number (SplitMix64's finaliser). */
    private static double unit(long shot) {
        long z = shot * 0x9E3779B97F4A7C15L + 0xC0107EL;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return ((z ^ (z >>> 31)) >>> 11) * 0x1.0p-53;
    }

    /**
     * A real shot left on this wave: the pack's proposal and the angle the gun that would otherwise have
     * fired chose are kept until the wave breaks, with whose shot it was.
     *
     * @param other the other gun's angle, or NaN when it had none (the head-on warm-up)
     * @param packAimed whether the shot that left was the pack's
     */
    void fired(Wave w, double other, boolean packAimed) {
        realShots++;
        if (packAimed) packShots++;
        // A real bullet's wave is always opened: it is the truth the cells are paid on.
        open(w);
        Proposal p = propose(w);
        if (p == null || Double.isNaN(other)) return;
        shots.put(w, new Shot(p.angle, other, packAimed));
    }

    /**
     * A real shot's wave broke and the virtual guns were scored. The real bullet joins the licence: it is a
     * hit when the heading it left at lies within the angles that would have hit. The pack's virtual bullet
     * and the other gun's are scored as the virtual guns are, for the log.
     *
     * @param hitAngle the centre of the angles that would have hit
     * @param tolerance half their width
     * @param hitWeight what a centred hit on this wave scores
     */
    void scored(Wave w, double hitAngle, double tolerance, double hitWeight) {
        Shot s = shots.remove(w);
        if (s == null) return;
        if (!Double.isNaN(w.firedHeading)) {
            licence.add(s.packAimed, Math.abs(Angles.normalRelativeAngle(w.firedHeading - hitAngle)) <= tolerance);
        }
        packScore += hitWeight * Math.pow(1.6, -Math.abs(Angles.normalRelativeAngle(s.pack - hitAngle)) / tolerance);
        otherScore += hitWeight * Math.pow(1.6, -Math.abs(Angles.normalRelativeAngle(s.other - hitAngle)) / tolerance);
        scored++;
    }

    /**
     * A gun wave passed the target: its ticket is paid (a real bullet's wave as truth, any other as a
     * rehearsal), the colony learns where the target was, and the ticket goes back.
     *
     * @param states the target's states while the wave crossed it, oldest first
     */
    void broke(Wave w, List<RobotState> states) {
        Entry e = entries.remove(w);
        if (e == null) return;
        Point2D.Double at = states.get(states.size() - 1).location;
        double angle = DiaUtils.absoluteBearing(w.sourceLocation, at);
        double half = DiaUtils.botWidthAimAngle(w.sourceLocation.distance(at));
        if (w.firingWave) {
            Wave.Intersection hit = w.preciseIntersection(states);
            if (hit != null && hit.bandwidth > 0) {
                angle = hit.angle;
                half = hit.bandwidth;
            }
        }
        double guess = w.guessAngle(angle);
        double escape = w.preciseEscapeAngle(guess >= 0);
        if (escape > 1e-6) {
            double gf = guess / escape;
            double hw = half / escape;
            int channel = w.firingWave ? Colony.TRUTH : Colony.REHEARSAL;
            colony.settle(e.ticket, gf - hw, gf + hw, channel);
            colony.learn(e.x, gf, channel);
            if (w.firingWave) {
                before = last;
                last = Math.max(-1.0, Math.min(1.0, gf));
            }
        }
        colony.release(e.ticket);
    }

    /** A round starts: the waves still in flight will never break, and the colony turns over. */
    void onRound() {
        for (Entry e : entries.values()) colony.release(e.ticket);
        entries.clear();
        shots.clear();
        last = 0;
        before = 0;
        colony.onRound();
    }

    /**
     * The pack's state as one log line: {@code COLONY,gun,<generation>,<cells>,<births>,<arrivals>,<share of
     * wealth held by bred cells>,<the colony's score>,<stress 0 or 1>,<real shots paid>,<real shots>,<of them
     * the pack's>,<the pack's chance of the next shot>,<the pack's real hit rate>,<the pick's>,<shots scored
     * beside the other gun>,<the pack's mean virtual score>,<the other gun's>}, then the richest cell's genes.
     * The two real hit rates are the licence's, each pulled towards the pooled rate.
     */
    String report() {
        double[] rates = licence.rates();
        List<Cell> rich = colony.richest();
        return "COLONY,gun," + colony.round() + ',' + colony.cells() + ',' + colony.births() + ',' + colony.arrivals()
            + ',' + fmt(colony.bredShare()) + ',' + fmt(colony.score()) + ',' + (colony.stressed() ? 1 : 0)
            + ',' + colony.truths() + ',' + realShots + ',' + packShots + ',' + fmt(licence.share())
            + ',' + fmt(rates[0]) + ',' + fmt(rates[1]) + ',' + scored
            + ',' + fmt(scored > 0 ? packScore / scored : 0) + ',' + fmt(scored > 0 ? otherScore / scored : 0)
            + ',' + (rich.isEmpty() ? "" : colony.describe(rich.get(0)).replace(',', ';'));
    }

    private static String fmt(double v) {
        return String.format(Locale.ROOT, "%.3f", v);
    }
}
