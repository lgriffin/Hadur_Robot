package hadur117.core.move;

import hadur117.core.colony.Cell;
import hadur117.core.colony.Colony;
import hadur117.core.colony.Genome;
import hadur117.core.colony.Senses;
import hadur117.core.model.Wave;

import java.util.ArrayDeque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * COLONY-8, COLONY-9, COLONY-10: the watch, the colony as a model of the enemy's gun. An enemy wave opens a
 * situation in the colony when it is made (one wave in two, and every wave found to carry a bullet): our own
 * state as their gun sees it. Where we were when such a wave passed is a rehearsal. Every enemy bullet is
 * truth: its line when we get to see it (it hit us, or one of ours met it), and otherwise the range it was
 * not on, which is where we stood when its wave passed.
 *
 * <p>Its cells come in two diets. A mirror learns only from our crossings: what a gun that learns from our
 * movement could know. Its trust gene is the share of their fire it holds to follow those crossings (the
 * first mirrors carry a half to a sixteenth), the rest falling anywhere. A tracker learns only from their bullets: where their
 * gun has in fact pointed, the misses counted as well as the lines seen, so that being hit where we often
 * stand is not taken for their aiming there. Wealth is paid on every bullet, by the chance a cell had given
 * the range we stood on: a hit pays the cells that had put their mass there and a miss the cells that had
 * not. A mirror so counts for as much as their bullets find us where we usually are, and no more, and the
 * trust of the mirrors that stay rich is the colony's own reading of how far their gun has learned us.</p>
 *
 * <p>The surf reads the watch as one more source of danger: the colony's answer for the wave's situation, as
 * the cells believe now, summed over the part of an intersection the bullet shadows leave open. Its share of
 * the price is earned on the same bullets: the watch's danger for where we stood is set against the hit
 * rate alone at telling which bullets hit (or, for a bullet one of ours met, would have), and the share is
 * its most times the normal probability that the watch leads, less a handicap; nothing before
 * {@value #MIN_BULLETS} bullets.</p>
 */
final class ColonyWatch {

    /** The watch's inputs: the shared senses, then its own. */
    static final String[] INPUTS = Senses.names("last", "hit", "since");
    private static final int LAST = Senses.COUNT;
    private static final int HIT = Senses.COUNT + 1;
    private static final int SINCE = Senses.COUNT + 2;

    /** Enemy bullets settled before the watch carries any of the price. */
    static final int MIN_BULLETS = 20;
    /** Standard errors the watch must lead by to carry half its most: with nothing known it carries about a sixth. */
    static final double HANDICAP = 1.0;
    /** What a bullet counts for in the evidence after one more: a half-life of 800 bullets. */
    static final double KEEP = Math.pow(0.5, 1.0 / 800.0);
    /** The least and the most chance of a hit either side is taken to have given a bullet. */
    private static final double RARE = 1e-3, SURE = 0.9;
    /** A bullet counts as called dangerous (or safe) when the watch's chance is this many times the hit rate's (or one over it). */
    static final double CALL = 1.25;
    /** The range, in px, from which a bullet counts as fired from far: a near shot leaves us few crossings whatever we do. */
    static final double FAR = 350.0;
    /** The trust genes the first mirrors carry in turn: the share of their fire each holds to follow our crossings. */
    private static final double[] MIRROR_TRUSTS = {0.25, 0.125, 0.0625, 0.5};
    /** Passed waves whose tickets are kept a while, for a bullet reported just after its wave passed. */
    private static final int KEPT = 64;

    private static final class Entry {
        final Colony.Ticket ticket;
        final double[] x;
        /** The colony's answer for this wave as the cells believed at {@link #version}; made when first priced. */
        double[] answer;
        long version = -1;
        /** Whether the wave's bullet has had its part in the evidence. */
        boolean scored;
        /** Whether the wave's bullet hit us. */
        boolean hitUs;
        /** Whether one of ours met the wave's bullet, and the guess factor it was fired at. */
        boolean met;
        double line;

        Entry(Colony.Ticket ticket, double[] x) {
            this.ticket = ticket;
            this.x = x;
        }
    }

    private final Colony colony;
    private final double ceiling;
    private final boolean fixed;
    private final Map<Wave, Entry> entries = new IdentityHashMap<>();
    private final ArrayDeque<Wave> passed = new ArrayDeque<>();
    /** Where we crossed the last enemy bullet's wave, and where a bullet last hit us, as guess factors. */
    private double last;
    private double hit;
    /** Enemy shots since one last hit us. */
    private int since;
    /** The evidence: the faded sum of each bullet's log-likelihood ratio, the watch against the hit rate alone, and of their squares. */
    private double lead;
    private double spread;
    /** Faded sums that set both sides' level: hits taken, and the chances the watch and a flat guess gave those bullets. */
    private double hits;
    private double said;
    private double saidFlat;
    private int bullets;
    private int lines;
    private int misses;
    /** COLONY-12: what the last {@link #passed} made of its bullet: whether it joined the evidence, whether it was on the range, the watch's chance. */
    private boolean lastScored;
    private boolean lastOnRange;
    private double lastChance;
    /** Faded sums for {@link #follows}. */
    private double followsSum;
    private double followsWeight;
    /**
     * Bullets the watch called dangerous and those of them that were on the range we crossed at, then the same
     * for the ones it called safe: first for the bullets that hit or missed us, then for those of ours met.
     */
    private final int[] calls = new int[8];
    /** The same counts for the bullets fired from {@value #FAR} px or more, so the calls can be read apart from the range. */
    private final int[] callsFar = new int[8];
    private int visits;

    /**
     * @param ceiling the most of the surf's price the watch may carry, in (0, 1]
     * @param fixed whether it carries that much from the first wave (the ablation of the earned share)
     */
    ColonyWatch(double ceiling, boolean fixed) {
        Colony.Settings s = new Colony.Settings();
        s.diets = new int[] {Genome.REHEARSAL, Genome.TRUTH};
        // A hit says far more than a miss and comes once in a dozen bullets: the record must span several.
        s.record = 1.0 / 120.0;
        // The first mirrors hold that a half to a sixteenth of their fire follows our crossings, in turn; a
        // tracker speaks for all of it.
        s.trusts = new double[][] {MIRROR_TRUSTS, {1.0}};
        s.trustOdds = 0.5;
        s.seed ^= 0x57A7C4L;
        this.colony = new Colony(INPUTS, s);
        this.ceiling = ceiling;
        this.fixed = fixed;
    }

    Colony colony() {
        return colony;
    }

    double ceiling() {
        return ceiling;
    }

    boolean fixed() {
        return fixed;
    }

    /** Enemy bullets that have had their part in the evidence: every bullet whose wave has passed us and whose fate the watch knows. */
    int bullets() {
        return bullets;
    }

    /** Enemy bullets whose line we saw: they hit us or one of ours met them. */
    int lines() {
        return lines;
    }

    /** Enemy bullets that passed us unseen. */
    int misses() {
        return misses;
    }

    int visits() {
        return visits;
    }

    /**
     * COLONY-9: the evidence, in its own standard errors: how far the watch's danger for where we stood
     * leads the hit rate alone at telling which bullets hit, over the bullets settled so far (older ones
     * fading). 0 with nothing settled.
     */
    double evidence() {
        return spread > 0 ? lead / Math.sqrt(spread) : 0.0;
    }

    /**
     * {bullets the watch called dangerous, those of them that hit, bullets it called safe, those of them that
     * hit}, for the bullets that hit or missed us; then the same four for the bullets one of ours met, a hit
     * there being a line that lay on the range we crossed at.
     */
    int[] calls() {
        return calls.clone();
    }

    /** COLONY-12: whether the last wave passed joined the evidence. */
    boolean lastScored() {
        return lastScored;
    }

    /** COLONY-12: whether the last bullet that joined the evidence was on the range we crossed at. */
    boolean lastOnRange() {
        return lastOnRange;
    }

    /** COLONY-12: the watch's chance, at the level of the hits so far, that the last bullet scored was on the range we crossed at. */
    double lastChance() {
        return lastChance;
    }

    /** COLONY-12: how much the watch's chance counts for a judge that also sees the real outcome: its share over its ceiling when earned, else what the evidence would earn. */
    double trust() {
        return bullets < MIN_BULLETS ? 0.0 : Colony.normal(evidence() - HANDICAP);
    }

    /** {@link #calls} for the bullets fired from {@value #FAR} px or more alone. */
    int[] callsFar() {
        return callsFar.clone();
    }

    /** Our situation on an enemy wave, as the watch's cells sense it. */
    double[] inputs(Wave w) {
        double[] x = new double[INPUTS.length];
        Senses.read(w, x);
        x[LAST] = Senses.fromGf(last);
        x[HIT] = Senses.fromGf(hit);
        x[SINCE] = Senses.unit(since / 20.0);
        return x;
    }

    /**
     * An enemy wave was made. One wave in two (an even fire tick) opens our situation on it now and so
     * rehearses when it passes us; neighbouring waves are crossed almost alike, and half of them teach as
     * much for half the work. A wave found to carry a bullet, or one the surf prices, is opened then.
     */
    void tag(Wave w) {
        if ((w.fireTime & 1L) == 0L) open(w);
    }

    /** Opens our situation on the wave in the colony, once: the awake cells' beliefs are copied now. */
    private Entry open(Wave w) {
        Entry e = entries.get(w);
        if (e == null) {
            double[] x = inputs(w);
            e = new Entry(colony.open(x), x);
            entries.put(w, e);
        }
        return e;
    }

    /** Whether the wave's situation is open, so its crossing will be a rehearsal. */
    boolean rehearses(Wave w) {
        return entries.containsKey(w);
    }

    /** A wave was found to carry a bullet and its power corrected: its situation is opened again at that power. */
    void retag(Wave w) {
        Entry e = entries.remove(w);
        if (e != null) colony.release(e.ticket);
        since++;
        open(w);
    }

    /**
     * A wave passed us: a rehearsal. The cells that learn from our crossings are compared on it, the colony
     * learns where we were, and the wave's ticket is kept a little longer in case its bullet is reported next.
     *
     * @param gf the guess factor we crossed at, on the wave's classic scale
     * @param hw half our width there, in guess factor
     */
    void visit(Wave w, double gf, double hw) {
        Entry e = entries.get(w);
        if (e == null) return;
        colony.settle(e.ticket, gf - hw, gf + hw, Colony.REHEARSAL);
        colony.learn(e.x, gf, Colony.REHEARSAL);
        visits++;
        if (w.firingWave) last = Math.max(-1.0, Math.min(1.0, gf));
        passed.add(w);
        while (passed.size() > KEPT) drop(passed.poll());
    }

    private void drop(Wave w) {
        Entry e = entries.remove(w);
        if (e != null) colony.release(e.ticket);
    }

    /**
     * An enemy bullet's line was seen: truth. The wave's ticket is paid on the line and the colony learns
     * it. The bullet joins the evidence when its wave passes us ({@link #passed}), so that a hit, a miss and
     * a bullet one of ours met are all judged on one range: the one we crossed at.
     *
     * @param gf the guess factor the bullet was fired at, on the wave's classic scale
     * @param hw half our width at the bullet's range, in guess factor
     * @param hitUs whether the bullet hit us (false: one of ours met it)
     */
    void bullet(Wave w, double gf, double hw, boolean hitUs) {
        Entry e = entries.get(w);
        if (e != null && Colony.flat(gf - hw, gf + hw) > 0) {
            colony.settle(e.ticket, gf - hw, gf + hw, Colony.TRUTH);
            lines++;
            if (hitUs) {
                e.hitUs = true;
            } else {
                e.met = true;
                e.line = gf;
            }
        }
        colony.learn(e != null ? e.x : inputs(w), gf, Colony.TRUTH);
        if (hitUs) {
            hit = Math.max(-1.0, Math.min(1.0, gf));
            since = 0;
        }
    }

    /**
     * COLONY-10: an enemy bullet's wave passed us. Once for a wave; the bullet joins the evidence here, on the
     * range we crossed at, whatever became of it.
     *
     * <p>If it hit us, the evidence moves as a hit on that range (its line was paid and learned at the hit).
     * If one of ours met it, the evidence moves by whether its line lay on that range: a hit that did not
     * happen, or a miss that would have. If it was never seen, it was not on that range, and that is truth
     * of the other kind: the wave's ticket pays the cells by what each had left outside the range, the
     * evidence moves as a miss, and the cells that learn from bullets move their beliefs off it. A bullet
     * that hit us or met one of ours and whose line never reached the watch says nothing.</p>
     *
     * @param gf the guess factor we crossed at, on the wave's classic scale
     * @param hw half our width there, in guess factor
     * @param hitByBullet whether the wave's bullet hit us
     * @param metOurs whether one of our bullets met the wave's bullet
     */
    void passed(Wave w, double gf, double hw, boolean hitByBullet, boolean metOurs) {
        lastScored = false;
        Entry e = entries.get(w);
        double flat = Colony.flat(gf - hw, gf + hw);
        if (e == null || e.scored || !(flat > 0)) return;
        boolean far = w.targetDistance >= FAR;
        if (e.hitUs) {
            e.scored = true;
            score(e, colony.massAtOpening(e.ticket, gf - hw, gf + hw), flat, true, far);
        } else if (e.met) {
            e.scored = true;
            score(e, colony.massAtOpening(e.ticket, gf - hw, gf + hw), flat, Math.abs(e.line - gf) <= hw, far);
        } else if (!hitByBullet && !metOurs) {
            e.scored = true;
            score(e, colony.settleAbsent(e.ticket, gf - hw, gf + hw), flat, false, far);
            misses++;
            colony.learnAbsent(e.x, gf - hw, gf + hw);
        }
    }

    /**
     * Moves the evidence by one bullet that hit, missed or would have hit the range we stood on. Each side's chance for the
     * range is first set to the level of the hits taken so far (the watch's mass, and a flat guess's, times
     * hits over what that side had said in all), so that being right about how often we are hit earns
     * nothing: only telling the crossings that are hit from those that are not does.
     */
    private void score(Entry e, double mass, double flat, boolean wasHit, boolean far) {
        int kind = e.met ? 4 : 0;
        lastScored = true;
        lastOnRange = wasHit;
        followsSum = KEEP * followsSum + colony.trusted(e.ticket, Genome.REHEARSAL);
        followsWeight = KEEP * followsWeight + 1.0;
        double p = Math.max(RARE, Math.min(SURE, mass * (hits + 1.0) / (said + 1.0)));
        double b = Math.max(RARE, Math.min(SURE, flat * (hits + 1.0) / (saidFlat + 1.0)));
        lastChance = p;
        int call = p > CALL * b ? kind : p * CALL < b ? kind + 2 : -1;
        if (call >= 0) {
            calls[call]++;
            if (wasHit) calls[call + 1]++;
            if (far) {
                callsFar[call]++;
                if (wasHit) callsFar[call + 1]++;
            }
        }
        double ratio = wasHit ? Math.log(p / b) : Math.log((1.0 - p) / (1.0 - b));
        lead = KEEP * lead + ratio;
        spread = KEEP * spread + ratio * ratio;
        bullets++;
        hits = KEEP * hits + (wasHit ? 1.0 : 0.0);
        said = KEEP * said + mass;
        saidFlat = KEEP * saidFlat + flat;
    }


    /**
     * COLONY-9: the share of the surf's price the watch carries now: its most times the normal probability
     * that its evidence, less {@value #HANDICAP} standard error, is a real lead, and nothing before
     * {@value #MIN_BULLETS} bullets; or its most throughout when fixed.
     */
    double share() {
        if (fixed) return ceiling;
        if (bullets < MIN_BULLETS) return 0.0;
        return ceiling * Colony.normal(evidence() - HANDICAP);
    }

    /**
     * The watch's danger at an intersection of a wave: the colony's answer for the wave's situation, as the
     * cells believe now, over each open part of the intersection times what gets through it.
     *
     * @param segments the intersection cut at the shadows' edges: {from, to, transmission} in absolute angle
     * @return the mass, in [0, 1]
     */
    double mass(Wave w, List<double[]> segments) {
        Entry e = open(w);
        if (e.version != colony.version()) {
            if (e.answer == null) e.answer = new double[colony.bins()];
            colony.believe(e.x, e.answer);
            e.version = colony.version();
        }
        double mass = 0;
        for (double[] s : segments) {
            if (s[2] <= 0) continue;
            mass += s[2] * Colony.mass(e.answer, w.guessFactor(s[0]), w.guessFactor(s[1]));
        }
        return mass;
    }

    /** A round starts: the waves in flight will never pass, and the colony turns over. */
    void onRound() {
        for (Entry e : entries.values()) colony.release(e.ticket);
        entries.clear();
        passed.clear();
        last = 0;
        colony.onRound();
    }

    /**
     * COLONY-10: the share of their fire the colony takes to follow our crossings: over the bullets settled
     * (older ones fading as in the evidence), the mean share of the awake cells' wealth that mirrors held when
     * the bullet's wave was made, each mirror counted at its trust gene. 0 with nothing settled.
     */
    double follows() {
        return followsWeight > 0 ? followsSum / followsWeight : 0.0;
    }

    /**
     * The watch's state as one log line: {@code COLONY,mov,<generation>,<cells>,<births>,<arrivals>,<share of
     * wealth held by bred cells>,<the colony's score>,<stress 0 or 1>,<bullets settled>,<crossings>,<evidence
     * in standard errors>,<share of the price>,<share of wealth held by mirrors>,<share of their fire taken to
     * follow our crossings>,<lines seen>,<bullets called dangerous>,<of them hits>,<bullets called safe>,<of
     * them hits>,<the same four for the bullets one of ours met>,<those eight again for the bullets fired from
     * 350 px or more>}, then the richest cell's genes.
     */
    String report() {
        List<Cell> rich = colony.richest();
        double all = 0;
        double mirrors = 0;
        for (Cell c : rich) {
            all += c.wealth();
            if (c.genome().diet() == Genome.REHEARSAL) mirrors += c.wealth();
        }
        return "COLONY,mov," + colony.round() + ',' + colony.cells() + ',' + colony.births() + ',' + colony.arrivals()
            + ',' + fmt(colony.bredShare()) + ',' + fmt(colony.score()) + ',' + (colony.stressed() ? 1 : 0)
            + ',' + bullets + ',' + visits + ',' + fmt(evidence()) + ',' + fmt(share())
            + ',' + fmt(all > 0 ? mirrors / all : 0) + ',' + fmt(follows()) + ',' + lines
            + ',' + calls[0] + ',' + calls[1] + ',' + calls[2] + ',' + calls[3]
            + ',' + calls[4] + ',' + calls[5] + ',' + calls[6] + ',' + calls[7]
            + ',' + callsFar[0] + ',' + callsFar[1] + ',' + callsFar[2] + ',' + callsFar[3]
            + ',' + callsFar[4] + ',' + callsFar[5] + ',' + callsFar[6] + ',' + callsFar[7] + ','
            + (rich.isEmpty() ? "" : colony.describe(rich.get(0)).replace(',', ';'));
    }

    private static String fmt(double v) {
        return String.format(Locale.ROOT, "%.3f", v);
    }
}
