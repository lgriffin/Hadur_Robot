package hadur117.core.move;

import hadur117.core.model.Wave;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * CROWD-1 to CROWD-7: the danger crowd. For an enemy wave it gives one distribution over the guess-factor
 * bins: where that wave's bullet is likely to be. The distribution is the weighted sum of many members'
 * (simple aims fired as rules, nearest-neighbour members with different views of our situation taught by
 * the enemy's bullets, and flatteners taught by our own crossings), and a member's weight is how much of
 * its say lay on the bullets we have since seen. So the crowd finds out, during a battle, which of its
 * members this enemy's gun shoots like.
 *
 * <p>Everything that is fitted is data: the members, their inputs and weights and the crowd's own
 * settings come from a bank ({@link CrowdBank}), so the engine here stays the same while the bank is
 * fitted on our own logs.</p>
 *
 * <p>The design follows the crowd of danger estimators in BeepBoop by Kev (RWPCL), read for its ideas;
 * the code is our own.</p>
 */
final class DangerCrowd {

    /** Half a robot's width, in px. */
    static final double HALF_BODY = 18.0;
    /** A guess factor on the field-reach scale is kept this far inside -1 and 1. */
    static final double EDGE = 0.99999;

    /** CROWD-7: the crowd's own settings, as a bank gives them. The defaults are our first hand-set ones. */
    static final class Settings {
        /** CROWD-5: how many guess-factor bins. */
        int bins = 121;
        /** CROWD-5: the smoothing rate: a say reaches about 1 / lambda of a guess factor either side. */
        double lambda = 12.0;
        /** CROWD-1: the share of a bullet shadow that is believed: 1 takes a shadowed angle as safe. */
        double trust = 1.0;
        /** CROWD-1: whether a wave's danger is scaled to sum to 1 again after the shadows are taken off. */
        boolean renorm;
        /** CROWD-3: the share of its past a member's rolling mean keeps at each bullet, under 1. */
        double keep = 0.95;
        /** CROWD-3: a member's weight is its mean score to this power. */
        double power = 2.0;
        /** CROWD-4: a member whose share of all weight is over this many equal shares is on whatever its band. */
        double proven = 1.5;
        /** CROWD-3: a score is never less than this. */
        double floor = 1e-4;
        /** CROWD-3: how much the smoothed say at the bullet's bin counts in a score, beside the say on the body. */
        double gain;
        /** CROWD-3: the body's half-width in a score, in half-widths of a robot; the square root of 2 is its diagonal. */
        double body = 1.0;
        /** CROWD-8: a seen bullet further than this from guess factor 0 is off the middle. */
        double middle = 0.1;
        /** CROWD-8: from this round on, one bullet off the middle is forgiven. */
        int middleRounds = 5;
        /** CROWD-5: true to scale a guess factor by the escape angle the field leaves on its side; false for the open one. */
        boolean reach;
        /** CROWD-4: how many standard errors either side the hit rate is taken to lie, before {@link #lateFrom} shots. */
        double early = 1.28;
        /** CROWD-4: the same from {@link #lateFrom} shots on. */
        double late = 0.84;
        /** CROWD-4: the shot count from which {@link #late} is used. */
        int lateFrom = 50;
        /** CROWD-2: whether the flatteners have a say on a wave no bullet has been seen for. */
        boolean flattenIdle = true;
    }

    /** What is kept for a wave: its inputs and reach at one bullet speed, and its distribution. */
    private static final class Entry {
        double speed = Double.NaN;
        /** Whether the wave was a real shot's when the inputs were worked out. */
        boolean firing;
        double[] in;
        double ahead;
        double behind;
        double[] dist;
        /** CROWD-25: whether the wave's shadows were read into the cover. */
        boolean coverRead;
        /** The whole wave's mass through its shadows, and what it was worked out from. */
        double whole;
        double[] wholeDist;
        List<double[]> wholeShadows;
        List<double[]> wholePossible;
        /** The running sum behind {@link #window}: the guess factors it is cut at, the mass below each, and what it was made from. */
        double[] cuts;
        double[] below;
        double[] cutsDist;
        List<double[]> cutsShadows;
        List<double[]> cutsPossible;
    }

    private final Settings settings;
    private final CrowdBins bins;
    private final List<CrowdMember> members;
    private final double[] weight;
    private final boolean[] on;
    private final Map<Wave, Entry> cache = new IdentityHashMap<>();
    /** A wave fired this many ticks before the one being asked for has passed any robot on the field. */
    private static final long STALE_TICKS = 150;
    /** CROWD-6: what each of this round's waves was given when it was made. */
    private final Map<Wave, double[]> raws = new IdentityHashMap<>();
    /** CROWD-6: for a tagged wave, the wave made the tick before it. */
    private final Map<Wave, Wave> states = new IdentityHashMap<>();
    /** The most waves' values kept in a round before the oldest round's worth is dropped. */
    static final int RAW_CAP = 8192;
    private int bullets;
    /** CROWD-8: seen bullets off the middle, and whether the enemy still counts as aiming at the middle. */
    private int offMiddle;
    private boolean middling = true;
    private int rounds;
    /** CROWD-9: ticks of our movement given to the members. */
    private long ticks;
    private int shots;
    private int passes;
    private int hits;

    DangerCrowd(Settings settings, List<CrowdMember> members) {
        if (!(settings.keep >= 0 && settings.keep < 1)) throw new IllegalArgumentException("keep is a share under 1");
        this.settings = settings;
        this.bins = new CrowdBins(settings.bins);
        this.members = new ArrayList<>(members);
        this.weight = new double[members.size()];
        this.on = new boolean[members.size()];
        reweigh();
    }

    /** A crowd with the default settings. */
    DangerCrowd(List<CrowdMember> members) {
        this(new Settings(), members);
    }

    /** The crowd's bins. */
    CrowdBins bins() {
        return bins;
    }

    /** The crowd's settings; not to be changed. */
    Settings settings() {
        return settings;
    }

    /** The members, in order. */
    List<CrowdMember> members() {
        return members;
    }

    /** CROWD-3: member {@code i}'s share of the weight among the members that are on; 0 when it is off. */
    /** CROWD-12: files one outcome straight into member {@code i}; for tests. */
    void teachMember(int i, double[] in, double guessFactor) {
        members.get(i).teach(in, guessFactor);
    }

    /** CROWD-12: how many outcomes member {@code i} holds. */
    int held(int i) {
        return members.get(i).size();
    }

    double weight(int i) {
        return on[i] ? weight[i] : 0;
    }

    /** CROWD-4: whether member {@code i} is on. */
    boolean on(int i) {
        return on[i];
    }

    /** How many enemy bullets the crowd has seen, hit or met by ours. */
    int bullets() {
        return bullets;
    }

    /** CROWD-6: how many shots the enemy has fired this battle. */
    int shots() {
        return shots;
    }

    /** CROWD-4: the enemy's hit rate on us: hits over the bullet waves that have passed or hit, 0 before any. */
    double hitRate() {
        return hits / (double) Math.max(1, passes);
    }

    /** CROWD-4: how far either side the true hit rate is taken to lie. */
    double hitRateMargin() {
        double p = hitRate();
        return (passes < settings.lateFrom ? settings.early : settings.late) * Math.sqrt(p * (1 - p) / Math.max(1, passes));
    }

    /** CROWD-6: the enemy fired. */
    void onShot() {
        shots++;
    }

    /**
     * CROWD-4: a bullet's wave went by us.
     *
     * @param hit whether the bullet hit us
     */
    void onPass(boolean hit) {
        passes++;
        if (hit) hits++;
        refresh();
    }

    /** A new round: the waves of the last one are gone. What the members learned stays. */
    void onRound() {
        cache.clear();
        raws.clear();
        states.clear();
        rounds++;
    }

    /** CROWD-8: whether the enemy's seen bullets have so far kept to the middle. */
    boolean middling() {
        return middling;
    }

    /**
     * CROWD-9: one more tick of our movement: our speed across the enemy's line of fire, px, positive
     * clockwise round the enemy. Members that read our movement keep its whole part.
     */
    void onTick(double across) {
        for (CrowdMember m : members) m.tick((int) across);
        ticks++;
    }

    /** CROWD-9: how many ticks of our movement the members have been given. */
    long ticks() {
        return ticks;
    }

    /** CROWD-6: the wave a tagged wave's state is read from: the one made the tick before it, or itself. */
    Wave state(Wave w) {
        return states.getOrDefault(w, w);
    }

    /**
     * CROWD-6: keeps, for a wave just made, what its inputs need beyond the wave's own fields.
     *
     * @param w the wave
     * @param raw the values, as {@link CrowdInputs#raw} lays them out
     */
    void tag(Wave w, double[] raw) {
        tag(w, raw, null);
    }

    /**
     * CROWD-6: as {@link #tag(Wave, double[])}, with the wave made the tick before: our state for the
     * wave's inputs is read from it, since a gun aims on what it saw a tick before its bullet leaves.
     *
     * @param w the wave
     * @param raw the values, as {@link CrowdInputs#raw} lays them out
     * @param state the wave made a tick earlier, or null to read the wave's own fields
     */
    void tag(Wave w, double[] raw, Wave state) {
        if (raws.size() >= RAW_CAP) {
            raws.clear();
            states.clear();
        }
        raws.put(w, raw);
        if (state != null) states.put(w, state);
        cache.remove(w);
    }

    /** MOVE-11: the predicted shot's wave that only the bullet-taught members speak on, or null. */
    private Wave hitOnly;

    /** MOVE-11: gives {@code copy}, a shot predicted from {@code made}, what was kept for {@code made}; {@code next} when it leaves a tick later, so it reads {@code made} as the state seen; {@code hitTaughtOnly} leaves the members taught by our crossings out of its picture. */
    void alias(Wave copy, Wave made, boolean next, boolean hitTaughtOnly) {
        hitOnly = hitTaughtOnly ? copy : null;
        double[] raw = raws.get(made);
        if (raw == null) return;
        tag(copy, raw, next ? made : states.get(made));
    }

    /** CROWD-6: what was kept for the wave, or null. */
    double[] raw(Wave w) {
        return raws.get(w);
    }

    private void refresh() {
        boolean[] was = on.clone();
        reweigh();
        if (!Arrays.equals(was, on)) clearDistributions();
    }

    private void clearDistributions() {
        for (Entry e : cache.values()) e.dist = null;
    }

    private Entry entry(Wave w) {
        Entry e = cache.get(w);
        if (e == null) {
            if (cache.size() > 64) {
                // Only waves long gone are dropped, so a wave being priced keeps its distribution within a tick.
                cache.keySet().removeIf(k -> k.fireRound != w.fireRound || k.fireTime < w.fireTime - STALE_TICKS);
                if (cache.size() > 512) cache.clear();
            }
            e = new Entry();
            cache.put(w, e);
        }
        // A waiting wave that turns out to be a real shot changes its inputs even at the guessed power.
        if (e.speed != w.bulletSpeed() || e.firing != w.firingWave) {
            e.speed = w.bulletSpeed();
            e.firing = w.firingWave;
            e.in = CrowdInputs.of(states.getOrDefault(w, w), w, raws.get(w));
            double open = Math.asin(8.0 / Math.max(8.5, e.speed));
            e.ahead = Math.max(1e-3, e.in[CrowdInputs.ESCAPE_AHEAD] * open);
            e.behind = Math.max(1e-3, e.in[CrowdInputs.ESCAPE_BEHIND] * open);
            e.dist = null;
        }
        return e;
    }

    /** CROWD-6: the wave's eighteen inputs; not to be changed. */
    double[] inputs(Wave w) {
        return entry(w).in;
    }

    /**
     * CROWD-5: the crowd's guess factor for an absolute firing angle on a wave: on the open scale the
     * wave's own, on the field-reach scale the angle over the escape angle the field leaves on its side,
     * kept just inside -1 and 1.
     */
    double guessFactor(Wave w, double angle) {
        if (!settings.reach) return w.guessFactor(angle);
        double off = w.guessAngle(angle);
        Entry e = entry(w);
        return Math.max(-EDGE, Math.min(EDGE, off / (off >= 0 ? e.ahead : e.behind)));
    }

    /** Half a body's width at the wave's fire distance, in guess factor on the side {@code gf} lies. */
    private double halfBody(Wave w, double gf) {
        double angle = Math.atan(settings.body * HALF_BODY / Math.max(w.targetDistance, HALF_BODY));
        if (!settings.reach) return angle / w.maxEscapeAngle();
        Entry e = entry(w);
        return angle / (gf >= 0 ? e.ahead : e.behind);
    }

    /**
     * CROWD-3: an enemy bullet seen, hit or met by ours. Every member is scored on how much of its own say
     * lay on the bullet: the share on a body's width there, plus (by the bank's gain) what the smoothing
     * gathers at the bullet's bin. Then the bullet-taught members learn it.
     *
     * @param w the bullet's wave
     * @param angle the bullet's absolute firing angle from the wave's source
     */
    void onBullet(Wave w, double angle) {
        onBullet(w, angle, false);
    }

    /** CROWD-25: how much a lesson from a bullet that met one of ours counts beside one that hit us; 1 for the same. */
    private double metCount = 1.0;
    /** CROWD-25: the most, and one over the least, a met bullet's lesson counts when weighed by how often its place is covered; 0 for off. */
    private double metCap;
    /** CROWD-25: per quarter of guess factor from -1, the share of it our bullets' shadows covered, summed over the real waves read. */
    private final double[] covered = new double[8];
    private int coveredWaves;
    /** CROWD-25: the waves read before the cover is believed. */
    static final int COVER_WAVES = 30;

    /** CROWD-25: sets how lessons from bullets that met ours count: a plain factor, and a cap for the weighing by cover (0 for none). */
    void setMet(double count, double cap) {
        metCount = count;
        metCap = cap;
    }

    /** CROWD-25: the mean share of each quarter of guess factor our shadows covered so far; for tests and records. */
    double[] cover() {
        double[] out = new double[8];
        for (int b = 0; b < 8; b++) out[b] = coveredWaves == 0 ? 0 : covered[b] / coveredWaves;
        return out;
    }

    private static int quarter(double gf) {
        return (int) Math.max(0, Math.min(7, Math.floor((gf + 1) * 4)));
    }

    /** CROWD-25: reads how much of each quarter of the wave's guess factors our bullets' shadows cover, once a wave. */
    private void readCover(Wave w, Entry e) {
        if (e.coverRead || !w.firingWave) return;
        e.coverRead = true;
        double span = Math.max(e.ahead, e.behind);
        for (double[] s : w.transmission(new Wave.Intersection(w.absBearing, span))) {
            double stopped = 1.0 - s[2];
            if (!(stopped > 0)) continue;
            double a = guessFactor(w, s[0]);
            double b = guessFactor(w, s[1]);
            double low = Math.max(-1.0, Math.min(a, b));
            double high = Math.min(1.0, Math.max(a, b));
            for (int q = quarter(low); q <= quarter(high) && high > low; q++) {
                double from = Math.max(low, -1.0 + q * 0.25);
                double to = Math.min(high, -0.75 + q * 0.25);
                if (to > from) covered[q] += stopped * (to - from) / 0.25;
            }
        }
        coveredWaves++;
    }

    /** CROWD-25: what a lesson from a bullet that met ours at {@code gf} counts. */
    double metCount(double gf) {
        double count = metCount;
        if (metCap > 0 && coveredWaves >= COVER_WAVES) {
            double all = 0;
            for (double c : covered) all += c;
            double here = covered[quarter(gf)];
            double mean = all / 8;
            if (mean > 0) count *= Math.max(1.0 / metCap, Math.min(metCap, here > 0 ? mean / here : metCap));
        }
        return count;
    }

    /**
     * CROWD-3, CROWD-25: as {@link #onBullet(Wave, double)}; {@code met} when the bullet met one of ours, so
     * its lesson may count other than 1.
     */
    void onBullet(Wave w, double angle, boolean met) {
        Entry e = entry(w);
        double gf = guessFactor(w, angle);
        if (metCap > 0) readCover(w, e);
        double count = met ? metCount(gf) : 1.0;
        double half = halfBody(w, gf);
        for (CrowdMember m : members) {
            double[] own = m.say(w, e.in, this);
            double estimate = settings.floor;
            if (own != null && CrowdBins.normalise(own) > 0) {
                estimate += bins.mass(own, gf - half, gf + half);
                if (settings.gain > 0) estimate += settings.gain * bins.smoothedAt(own, bins.bin(gf), settings.lambda);
            }
            m.score(estimate, settings.keep);
        }
        for (CrowdMember m : members) {
            if (!m.taughtByBullets) continue;
            if (count == 1.0) m.teach(e.in, gf);
            else m.teach(e.in, gf, count);
        }
        // CROWD-8: the first bullet off the middle ends the opening (the second from the bank's round on).
        if (Math.abs(gf) > settings.middle && ++offMiddle > (Math.max(0, rounds - 1) < settings.middleRounds ? 0 : 1)) {
            middling = false;
        }
        bullets++;
        reweigh();
        clearDistributions();
    }

    /**
     * CROWD-2: our crossing of an enemy wave, bullet or not: the flatteners learn it. The distributions
     * kept for the waves in the air are left as they are until the next bullet is seen (CROWD-5): we cross
     * a wave on most ticks, and working every wave's distribution out again each time would cost the turn.
     *
     * @param w the wave
     * @param angle the absolute angle from the wave's source at which we crossed it
     */
    void onVisit(Wave w, double angle) {
        Entry e = null;
        if (metCap > 0 && w.firingWave) {
            e = entry(w);
            readCover(w, e);
        }
        for (CrowdMember m : members) {
            if (m.taughtByBullets) continue;
            if (e == null) e = entry(w);
            m.teach(e.in, guessFactor(w, angle));
        }
    }

    /** CROWD-3, CROWD-4: who is on, and each one's share of the weight. */
    private void reweigh() {
        int n = members.size();
        double[] raw = new double[n];
        double all = 0;
        for (int i = 0; i < n; i++) {
            raw[i] = members.get(i).rawWeight(settings.keep, settings.power);
            all += raw[i];
        }
        double rate = hitRate();
        double margin = hitRateMargin();
        double total = 0;
        for (int i = 0; i < n; i++) {
            CrowdMember m = members.get(i);
            boolean inBand = m.minRate <= rate + margin && m.maxRate >= rate - margin;
            boolean proven = all > 0 && raw[i] / all > settings.proven / n;
            on[i] = inBand || proven;
            if (on[i]) total += raw[i];
        }
        for (int i = 0; i < n; i++) weight[i] = on[i] && total > 0 ? raw[i] / total : 0;
    }

    /**
     * CROWD-5: the wave's distribution: every member that is on and has something to say, each scaled to
     * sum to 1 and weighed, added, smoothed and scaled to sum to 1. With nothing to go on it is flat.
     * Kept for the wave until the next bullet is seen.
     *
     * @param w an enemy wave
     * @return one value a bin, summing to 1; not to be changed
     */
    double[] distribution(Wave w) {
        Entry e = entry(w);
        if (e.dist != null) return e.dist;
        double[] sum = new double[bins.n];
        for (int i = 0; i < members.size(); i++) {
            if (!on[i]) continue;
            CrowdMember m = members.get(i);
            if (!m.taughtByBullets && (w == hitOnly || (!w.firingWave && !settings.flattenIdle))) continue;
            double[] own = m.say(w, e.in, this);
            if (own == null) continue;
            double total = 0;
            for (double v : own) total += v;
            if (!(total > 0)) continue;
            double scale = weight[i] * m.multiplier * (middling ? m.opening : 1.0) / total;
            for (int b = 0; b < bins.n; b++) sum[b] += scale * own[b];
        }
        double[] dist = bins.smooth(sum, settings.lambda);
        if (!(CrowdBins.normalise(dist) > 0)) Arrays.fill(dist, 1.0 / bins.n);
        e.dist = dist;
        return dist;
    }

    /**
     * CROWD-1: the share of the wave's distribution on an intersection, counting each part by what our
     * bullets' shadows let through (a shadow is believed by the bank's trust). Where the bank asks, the
     * share is of what is left of the whole wave after its shadows.
     *
     * @param w the wave
     * @param segments the intersection cut at the shadows' edges: {@code {from, to, transmission}} in
     *     absolute firing angles, as {@link Wave#transmission} gives them
     * @return the mass, in [0, 1]
     */
    double mass(Wave w, List<double[]> segments) {
        double[] dist = distribution(w);
        double mass = through(w, dist, segments);
        if (!settings.renorm || !(mass > 0)) return mass;
        // The whole wave, from one end of its guess factors to the other, cut at the same shadows.
        // It changes only with the distribution or the wave's shadows (each replaced whole, never edited), and
        // a tick prices many intersections of one wave: worked out once for each.
        Entry e = entry(w);
        if (e.wholeDist != dist || e.wholeShadows != w.shadows() || e.wholePossible != w.possibleShadows()) {
            double span = settings.reach ? Math.max(e.ahead, e.behind) : w.maxEscapeAngle();
            e.whole = through(w, dist, w.transmission(new Wave.Intersection(w.absBearing, span)));
            e.wholeDist = dist;
            e.wholeShadows = w.shadows();
            e.wholePossible = w.possibleShadows();
        }
        double left = e.whole;
        return left > 0 ? Math.min(1.0, mass / left) : mass;
    }

    /**
     * CROWD-17: {@link #mass} for one stretch of firing angles, read off a running sum that is made once
     * for a wave's distribution and shadows. The same number to rounding, for a caller that asks for
     * many stretches of one wave in a tick.
     *
     * @param w the wave
     * @param low the stretch's lower firing angle, absolute radians
     * @param high its upper firing angle
     * @return the mass, in [0, 1]
     */
    double window(Wave w, double low, double high) {
        double[] dist = distribution(w);
        Entry e = entry(w);
        if (e.cutsDist != dist || e.cutsShadows != w.shadows() || e.cutsPossible != w.possibleShadows()) cut(e, w, dist);
        double mass = Math.abs(below(e, guessFactor(w, high)) - below(e, guessFactor(w, low)));
        if (!settings.renorm || !(mass > 0)) return mass;
        if (e.wholeDist != dist || e.wholeShadows != w.shadows() || e.wholePossible != w.possibleShadows()) {
            double span = settings.reach ? Math.max(e.ahead, e.behind) : w.maxEscapeAngle();
            e.whole = through(w, dist, w.transmission(new Wave.Intersection(w.absBearing, span)));
            e.wholeDist = dist;
            e.wholeShadows = w.shadows();
            e.wholePossible = w.possibleShadows();
        }
        return e.whole > 0 ? Math.min(1.0, mass / e.whole) : mass;
    }

    /** Makes the running sum: cut at every bin's edge and every shadow's edge, each piece counted by what gets through. */
    private void cut(Entry e, Wave w, double[] dist) {
        List<double[]> certain = spans(w, w.shadows());
        List<double[]> possible = spans(w, w.possibleShadows());
        java.util.TreeSet<Double> at = new java.util.TreeSet<>();
        for (int i = 0; i <= bins.n; i++) at.add(Math.min(1.0, -1.0 + i * bins.width));
        at.add(1.0);
        for (List<double[]> list : List.of(certain, possible)) {
            for (double[] span : list) {
                if (span[0] > -1.0 && span[0] < 1.0) at.add(span[0]);
                if (span[1] > -1.0 && span[1] < 1.0) at.add(span[1]);
            }
        }
        double[] cuts = new double[at.size()];
        int k = 0;
        for (double c : at) cuts[k++] = c;
        double[] below = new double[cuts.length];
        for (k = 0; k + 1 < cuts.length; k++) {
            double mid = (cuts[k] + cuts[k + 1]) / 2;
            double stopped = possible.isEmpty() ? 0 : ((in(certain, mid) ? 1 : 0) + (in(possible, mid) ? 1 : 0)) / 2.0;
            double let = Math.max(0.0, 1.0 - stopped * settings.trust);
            below[k + 1] = below[k] + let * dist[bins.bin(mid)] * (cuts[k + 1] - cuts[k]) / bins.width;
        }
        e.cuts = cuts;
        e.below = below;
        e.cutsDist = dist;
        e.cutsShadows = w.shadows();
        e.cutsPossible = w.possibleShadows();
    }

    /** Shadows as stretches of guess factor, low end first. */
    private List<double[]> spans(Wave w, List<double[]> shadows) {
        List<double[]> out = new ArrayList<>(shadows.size());
        for (double[] shadow : shadows) {
            double from = guessFactor(w, shadow[0]);
            double to = guessFactor(w, shadow[1]);
            if (Math.abs(w.guessAngle(shadow[0]) - w.guessAngle(shadow[1])) > Math.PI) {
                // A shadow across the direction straight behind the wave's bearing: its two ends lie at the far
                // ends of either side, and what it covers is beyond each of them, not what lies between.
                out.add(new double[] {Math.max(from, to), Double.POSITIVE_INFINITY});
                out.add(new double[] {Double.NEGATIVE_INFINITY, Math.min(from, to)});
                continue;
            }
            out.add(new double[] {Math.min(from, to), Math.max(from, to)});
        }
        return out;
    }

    private static boolean in(List<double[]> spans, double gf) {
        for (double[] span : spans) {
            if (gf >= span[0] && gf <= span[1]) return true;
        }
        return false;
    }

    /** The running sum at a guess factor. */
    private static double below(Entry e, double gf) {
        double g = Math.max(-1.0, Math.min(1.0, gf));
        int k = java.util.Arrays.binarySearch(e.cuts, g);
        if (k >= 0) return e.below[k];
        k = -k - 2;
        return e.below[k] + (e.below[k + 1] - e.below[k]) * (g - e.cuts[k]) / (e.cuts[k + 1] - e.cuts[k]);
    }

    private double through(Wave w, double[] dist, List<double[]> segments) {
        double mass = 0;
        for (double[] s : segments) {
            double let = 1.0 - (1.0 - s[2]) * settings.trust;
            if (let <= 0) continue;
            mass += let * bins.mass(dist, guessFactor(w, s[0]), guessFactor(w, s[1]));
        }
        return mass;
    }
}
