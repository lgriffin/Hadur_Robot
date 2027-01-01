package hadur117.core.move;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
import hadur117.core.model.Wave;

/**
 * CROWD-2, CROWD-3: one member of the danger crowd: something that says, for an enemy wave, where its bullet
 * is likely to be, as values over the guess-factor bins. The crowd weighs its members by how much of their
 * say sat on the bullets we have since seen.
 */
abstract class CrowdMember {

    /** The member's name, for records and tests. */
    final String name;
    /** True when enemy bullets teach it; false when our own crossings do (a flattener). */
    final boolean taughtByBullets;
    /** CROWD-4: the enemy hit rates, as shares of its shots, between which the member is on whatever its record. */
    final double minRate;
    /** CROWD-4: the upper end of that band. */
    final double maxRate;
    /** CROWD-3: a fixed factor on the member's weight. */
    final double multiplier;

    /** CROWD-8: a further factor on the member's weight while the enemy's bullets keep to the middle; 1 for none. */
    double opening = 1.0;

    /** CROWD-3: the rolling sum the member's mean score is read from. */
    private double rolling;
    /** CROWD-3: how many bullets are in the rolling sum. */
    private int counted;
    /** CROWD-3: how many bullets it has been shown. */
    private int seen;

    CrowdMember(String name, boolean taughtByBullets, double minRate, double maxRate, double multiplier) {
        this.name = name;
        this.taughtByBullets = taughtByBullets;
        this.minRate = minRate;
        this.maxRate = maxRate;
        this.multiplier = multiplier;
    }

    /**
     * Where this member puts the wave's bullet: one value a bin, of any scale, or null when it has nothing
     * to say (no data yet, or no angle for the wave). Not to be changed: a member may give it again.
     *
     * @param w the wave
     * @param in the wave's eighteen inputs ({@link DangerCrowd#inputs})
     * @param crowd the crowd asking, for its bins and its guess-factor scale
     */
    abstract double[] say(Wave w, double[] in, DangerCrowd crowd);

    /** Files one outcome: a bullet's guess factor for a bullet-taught member, our crossing's for a flattener. */
    abstract void teach(double[] in, double guessFactor);

    /** How many outcomes it holds. */
    abstract int size();

    /** CROWD-9: one more tick of our movement across the line of fire, for a member that reads it; nothing by default. */
    void tick(int across) {
    }

    /**
     * CROWD-3: scores the member on a bullet just seen. The first bullet it is shown is not counted (it had
     * nothing to go on).
     *
     * @param estimate how much of its say lay on the bullet
     * @param keep the share of its past the rolling mean keeps at each bullet
     */
    final void score(double estimate, double keep) {
        if (seen > 0) {
            rolling = keep * rolling + (1 - keep) * estimate;
            counted++;
        }
        seen++;
    }

    /**
     * CROWD-3: the rolling mean of its scores, corrected for the mean's cold start so that the first score
     * counts in full; 0 until one is counted.
     */
    final double mean(double keep) {
        return counted == 0 ? 0 : rolling / (1 - Math.pow(keep, counted));
    }

    /** CROWD-3: the member's weight before the crowd scales the weights to sum to 1. */
    final double rawWeight(double keep, double power) {
        return seen <= 1 ? 1.0 : Math.pow(mean(keep), power);
    }

    /**
     * A member that keeps the outcomes it was taught and looks up the nearest in its own view of our
     * situation: a chosen few of the inputs, with a weight each.
     */
    static final class Knn extends CrowdMember {
        private final int[] inputs;
        private final double[] weights;
        private final int most;
        private final int least;
        private final double divisor;
        private final double fall;
        private final CrowdStore store;
        private final double[] distances;
        private final double[] found;
        /** CROWD-2: what it last said of each wave still about, kept while what it has learned since cannot change it. */
        private final Map<Wave, Said> saids = new IdentityHashMap<>();
        private int lastFound;
        /** What the kept says that have gone leave behind, for the next. */
        private final ArrayDeque<Said> spare = new ArrayDeque<>();
        private double[] asking;
        private final double[] filing;
        private double[] passing;

        private static final int SAID_MOST = 64;
        private static final int SAID_TICKS = 150;

        private static final class Said {
            double[] query;
            double[] out;
            double farthest;
            int asked;
            boolean full;
            boolean good;
        }

        /**
         * @param inputs which inputs it reads, by {@link CrowdInputs}' constants
         * @param weights one weight an input, in the same order
         * @param most the most neighbours it reads
         * @param least the fewest it asks for, however little it holds
         * @param divisor it reads at most its outcomes over this many
         * @param fall how fast a neighbour's say falls with its distance beyond the nearest one's
         * @param cap the most outcomes it keeps
         * @param cityBlock true to measure by the sum of the inputs' differences
         */
        Knn(String name, boolean taughtByBullets, double minRate, double maxRate, double multiplier, int[] inputs,
            double[] weights, int most, int least, double divisor, double fall, int cap, boolean cityBlock) {
            super(name, taughtByBullets, minRate, maxRate, multiplier);
            if (inputs.length != weights.length || inputs.length == 0) throw new IllegalArgumentException("one weight an input");
            if (most < 1 || least < 1 || !(divisor > 0)) throw new IllegalArgumentException("neighbours");
            this.inputs = inputs.clone();
            this.weights = weights.clone();
            this.most = most;
            this.least = least;
            this.divisor = divisor;
            this.fall = fall;
            this.store = new CrowdStore(inputs.length, cap, cityBlock);
            this.distances = new double[most];
            this.found = new double[most];
            this.asking = new double[inputs.length];
            this.filing = new double[inputs.length];
        }

        private double[] point(double[] in, double[] p) {
            for (int i = 0; i < p.length; i++) p[i] = weights[i] * in[inputs[i]];
            return p;
        }

        @Override
        double[] say(Wave w, double[] in, DangerCrowd crowd) {
            if (store.size() == 0) return null;
            double[] query = point(in, asking);
            // RAM-41: a supposed shot is gone when the tick is, so what is said of it is not kept.
            if (w.supposed) return sayAfresh(query, crowd, passing = room(passing, crowd));
            Said said = saids.get(w);
            if (said != null && said.good && Arrays.equals(said.query, query)) return said.out;
            if (said == null) {
                if (saids.size() > SAID_MOST) {
                    saids.entrySet().removeIf(e -> {
                        Wave k = e.getKey();
                        if (k.fireRound == w.fireRound && k.fireTime >= w.fireTime - SAID_TICKS) return false;
                        spare.addLast(e.getValue());
                        return true;
                    });
                    if (saids.size() > 8 * SAID_MOST) saids.clear();
                }
                said = spare.isEmpty() ? new Said() : spare.removeLast();
                saids.put(w, said);
            }
            said.good = false;
            // TIME-25: what a wave was told before goes, so its arrays serve again.
            said.out = sayMemo(query, crowd, room(said.out, crowd));
            asking = said.query == null ? new double[inputs.length] : said.query;
            said.query = query;
            said.asked = wanted();
            said.full = lastFound == said.asked;
            said.farthest = lastFarthest;
            said.good = true;
            return said.out;
        }

        /**
         * TIME-26: {@link #sayAfresh} for a wave's say, except that a search the member has just made with the same query,
         * the same number asked for and nothing taught since is not made again: waves made afresh on successive ticks
         * (the predicted shot's) ask the same thing. The result is copied, so no two waves share an array.
         */
        private double[] sayMemo(double[] query, DangerCrowd crowd, double[] out) {
            int asked = wanted();
            if (memoOut != null && memoVersion == version && memoAsked == asked && memoOut.length == out.length
                && Arrays.equals(memoQuery, query)) {
                System.arraycopy(memoOut, 0, out, 0, out.length);
                lastFound = memoFound;
                lastFarthest = memoFarthest;
                return out;
            }
            out = sayAfresh(query, crowd, out);
            memoQuery = memoQuery == null ? query.clone() : memoQuery;
            System.arraycopy(query, 0, memoQuery, 0, query.length);
            memoOut = memoOut == null || memoOut.length != out.length ? out.clone() : memoOut;
            System.arraycopy(out, 0, memoOut, 0, out.length);
            memoVersion = version;
            memoAsked = asked;
            memoFound = lastFound;
            memoFarthest = lastFarthest;
            return out;
        }

        private double[] memoQuery;
        private double[] memoOut;
        private int memoVersion = -1;
        private int memoAsked;
        private int memoFound;
        private double memoFarthest;
        private double lastFarthest;
        /** TIME-26: counts the points taught, so a kept search knows when the store changed. */
        private int version;

        private static double[] room(double[] kept, DangerCrowd crowd) {
            return kept == null || kept.length != crowd.bins().n ? new double[crowd.bins().n] : kept;
        }

        /** The say worked out from the store: every point is looked at. */
        private double[] sayAfresh(double[] query, DangerCrowd crowd, double[] out) {
            int n = store.nearest(query, wanted(), distances, found);
            lastFound = n;
            lastFarthest = n == 0 ? Double.NaN : distances[n - 1];
            CrowdBins bins = crowd.bins();
            Arrays.fill(out, 0);
            // A neighbour's say falls off with how much farther it is than the nearest one.
            for (int i = 0; i < n; i++) out[bins.bin(found[i])] += Math.exp(-fall * (distances[i] - distances[0]));
            return out;
        }

        /** {@link #say} with nothing remembered, for tests. */
        double[] sayPlain(double[] in, DangerCrowd crowd) {
            return store.size() == 0 ? null
                : sayAfresh(point(in, new double[inputs.length]), crowd, new double[crowd.bins().n]);
        }

        private int wanted() {
            return Math.min(most, Math.max(least, (int) (store.size() / divisor)));
        }

        @Override
        void teach(double[] in, double guessFactor) {
            double[] point = point(in, filing);
            // A say given earlier still stands when the new point lies beyond its farthest neighbour, the point
            // that makes room for it did too, and it would ask for as many neighbours as before. A tie is
            // looked up again.
            boolean full = store.full();
            int after = Math.min(most, Math.max(least, (int) ((store.size() + (full ? 0 : 1)) / divisor)));
            for (Said said : saids.values()) {
                if (!said.good) continue;
                if (!said.full || said.asked != after || !(store.distance(said.query, point) > said.farthest)
                    || (full && !(store.distanceToOldest(said.query) > said.farthest))) {
                    said.good = false;
                }
            }
            store.add(point, guessFactor);
            version++;
        }

        @Override
        int size() {
            return store.size();
        }
    }

    /**
     * A member that fires simple aims as rules (head-on, linear and the like): its say sits round each
     * aim's angle, with a share each, and it can add a standing say that leans to the middle.
     */
    static final class Aim extends CrowdMember {
        private final int[] aims;
        private final double[] shares;
        private final double spread;
        private final double centre;

        /**
         * @param aims the aims, as indices into {@link Wave#simpleAims()}
         * @param shares each aim's share of the say
         * @param spread how fast the say falls either side of an aim, per guess factor; 0 for the aim's bin alone
         * @param centre the size of the standing say, which is {@code centre / (0.05 + |guess factor|)} a bin
         */
        Aim(String name, double minRate, double maxRate, double multiplier, int[] aims, double[] shares,
            double spread, double centre) {
            super(name, true, minRate, maxRate, multiplier);
            if (aims.length != shares.length) throw new IllegalArgumentException("one share an aim");
            this.aims = aims.clone();
            this.shares = shares.clone();
            this.spread = spread;
            this.centre = centre;
        }

        @Override
        double[] say(Wave w, double[] in, DangerCrowd crowd) {
            double[] angles = w.simpleAims();
            CrowdBins bins = crowd.bins();
            double[] out = new double[bins.n];
            boolean any = false;
            for (int i = 0; i < aims.length; i++) {
                if (aims[i] >= CrowdAims.BASE) {
                    // CROWD-10: a rule of the crowd's own, read from our state that many ticks back.
                    int back = (aims[i] - CrowdAims.BASE) / 10;
                    double[] s = w.aimStates == null || back >= w.aimStates.length ? null : w.aimStates[back];
                    if (s == null) continue;
                    double[] raw = crowd.raw(w);
                    double mean = raw == null ? s[3] : raw[CrowdInputs.RAW_MEAN_SPEED];
                    double angle = CrowdAims.angle((aims[i] - CrowdAims.BASE) % 10, s, w.bulletSpeed(), w.field(), mean);
                    bins.addSpread(out, crowd.guessFactor(w, angle), spread, shares[i]);
                    any = true;
                    continue;
                }
                if (angles == null || aims[i] >= angles.length || Double.isNaN(angles[aims[i]])) continue;
                bins.addSpread(out, crowd.guessFactor(w, angles[aims[i]]), spread, shares[i]);
                any = true;
            }
            if (centre > 0) {
                for (int b = 0; b < bins.n; b++) out[b] += centre / (0.05 + Math.abs(bins.centre(b)));
                any = true;
            }
            return any ? out : null;
        }

        @Override
        void teach(double[] in, double guessFactor) {
            // Nothing to learn: the aim is a rule.
        }

        @Override
        int size() {
            return 0;
        }
    }

    /**
     * CROWD-28: a member that speaks for the learned copy of this enemy's gun (COPY-2), where the opponent has
     * one: its say sits at the copy's aim for the wave, with the copy's runner-up aims (COPY-4) at their shares.
     * The copy learns outside the crowd; the crowd only weighs what it says, as it weighs every member.
     */
    static final class Copy extends CrowdMember {

        /** @param multiplier the fixed factor on the member's weight */
        Copy(double multiplier) {
            super("copy", true, 0, 1, multiplier);
        }

        @Override
        double[] say(Wave w, double[] in, DangerCrowd crowd) {
            double angle = w.patternAngle();
            if (Double.isNaN(angle)) return null;
            CrowdBins bins = crowd.bins();
            double[] out = new double[bins.n];
            double[] alts = w.patternAlts();
            double[] shares = w.patternAltShares();
            double rest = 1.0;
            for (int a = 0; a < alts.length; a++) {
                if (Double.isNaN(alts[a])) continue;
                rest -= shares[a];
                out[bins.bin(crowd.guessFactor(w, alts[a]))] += shares[a];
            }
            out[bins.bin(crowd.guessFactor(w, angle))] += Math.max(0.0, rest);
            return out;
        }

        @Override
        void teach(double[] in, double guessFactor) {
            // Nothing to learn here: the copy is taught by the duel, from its own history of us.
        }

        @Override
        int size() {
            return 0;
        }
    }

    /**
     * A member for guns that fire where we stood on their last wave: its say is at our guess factor on the
     * nearest enemy wave when this one was made, and a share of it at the mirror of that.
     */
    static final class Here extends CrowdMember {
        private final double mirror;

        /** @param mirror the mirrored guess factor's share against the guess factor's own 1 */
        Here(String name, double minRate, double maxRate, double multiplier, double mirror) {
            super(name, true, minRate, maxRate, multiplier);
            this.mirror = mirror;
        }

        @Override
        double[] say(Wave w, double[] in, DangerCrowd crowd) {
            double[] raw = crowd.raw(w);
            if (raw == null) return null;
            CrowdBins bins = crowd.bins();
            double here = raw[CrowdInputs.RAW_HERE];
            double[] out = new double[bins.n];
            out[bins.bin(here)] += 1.0;
            out[bins.bin(-here)] += mirror;
            return out;
        }

        @Override
        void teach(double[] in, double guessFactor) {
            // Nothing to learn: where we stood is read off the wave.
        }

        @Override
        int size() {
            return 0;
        }
    }

    /**
     * CROWD-9: a flattener that needs no teaching: it plays a gun that matches patterns in how we move.
     * It keeps, tick by tick, our speed across the line of fire as a whole number of px. For a wave it
     * takes the ticks that led up to it, looks through the past for the places where the same run of
     * ticks occurred, and says we shall go on from the wave as we went on from each place.
     */
    static final class Pattern extends CrowdMember {
        private final int ahead;
        private final int longest;
        private final int most;
        private final int cap;
        /**
         * The past, newest first from {@link #newest} on. It is written from the back to the front, and the newest
         * {@link #cap} move to the back again when the front is reached, so a wave's past needs no laying out.
         */
        private final int[] past;
        private int newest;
        private long total;
        /** Places found a length, nearest in time first: {@code places[length][n]}. */
        private final long[][] places;
        private final int[] found;
        /** Each place's shared run: kept between questions so that none makes them anew. */
        private int[] shared = new int[0];
        /** TIME-25: what was said of each wave still about, and what it was said from. */
        private final Map<Wave, Told> tolds = new IdentityHashMap<>();
        private static final int TOLD_MOST = 64;
        private static final int TOLD_TICKS = 150;

        private static final class Told {
            double[] raw;
            Wave state;
            double speed;
            boolean firing;
            double bearing;
            double stateBearing;
            double stateDistance;
            int allowed;
            long end;
            int run;
            /** The oldest tick any place it was said from reads. */
            long reads;
            double[] out;
        }

        /**
         * For every place {@code j} of {@code line} (its first {@code n} entries), how many entries from
         * there on are the same as the line's own from its start: {@code line[j + i] == line[i]} for that
         * many {@code i}. Each place builds on the longest stretch already known to repeat the start, so
         * the whole costs a few steps a place even when the line is one value over and over.
         *
         * @param line the entries
         * @param n how many of them count
         * @param out filled with the lengths; {@code out[0]} is {@code n}
         */
        static void sharedRuns(int[] line, int n, int[] out) {
            sharedRuns(line, 0, n, out);
        }

        /** As {@link #sharedRuns(int[], int, int[])}, for the entries of {@code line} from {@code at} on. */
        static void sharedRuns(int[] line, int at, int n, int[] out) {
            if (n == 0) return;
            out[0] = n;
            int left = 0;
            int right = 0;
            for (int j = 1; j < n; j++) {
                int same = j < right ? Math.min(right - j, out[j - left]) : 0;
                while (j + same < n && line[at + same] == line[at + j + same]) same++;
                out[j] = same;
                if (j + same > right) {
                    left = j;
                    right = j + same;
                }
            }
        }

        /**
         * @param ahead a place counts only when it lies at least this many ticks before the wave's
         * @param longest the longest run of ticks compared
         * @param most the most places it speaks from
         * @param cap the most ticks it keeps
         */
        Pattern(String name, double minRate, double maxRate, double multiplier, int ahead, int longest, int most, int cap) {
            super(name, false, minRate, maxRate, multiplier);
            if (ahead < 1 || longest < 1 || most < 1 || cap <= ahead + longest) throw new IllegalArgumentException("pattern sizes");
            this.ahead = ahead;
            this.longest = longest;
            this.most = most;
            this.cap = cap;
            this.past = new int[2 * cap];
            this.newest = past.length;
            this.places = new long[longest + 1][most];
            this.found = new int[longest + 1];
        }

        @Override
        void tick(int across) {
            if (newest == 0) {
                newest = past.length - cap;
                System.arraycopy(past, 0, past, newest, cap);
            }
            past[--newest] = (short) across;
            total++;
        }

        private int at(long tick) {
            return past[newest + (int) (total - 1 - tick)];
        }

        @Override
        void teach(double[] in, double guessFactor) {
        }

        @Override
        int size() {
            return (int) Math.min(total, cap);
        }

        @Override
        double[] say(Wave w, double[] in, DangerCrowd crowd) {
            double[] raw = crowd.raw(w);
            if (raw == null || size() <= ahead) return null;
            // The wave's own run ends at the tick its inputs were read on.
            long end = (long) raw[CrowdInputs.RAW_TICK] - 1;
            long oldest = total - size();
            if (end < oldest || end >= total) return null;
            int run = (int) Math.min(Math.min(longest, end - oldest + 1), Math.max(1.0, raw[CrowdInputs.RAW_SPAN]));
            Wave state = crowd.state(w);
            double distance = Math.max(1.0, state.targetDistance);
            int flight = Math.max(1, (int) Math.ceil(distance / w.bulletSpeed()));
            int allowed = Math.min(most, size() / 10);
            // TIME-25: ticks filed since a wave was asked about change nothing it was told, until the oldest go
            // that a place it was told from reads. (A place cut short by their going is older than all of those,
            // so it comes after them, and as many are nearer as may speak.)
            Told told = tolds.get(w);
            if (told != null && told.raw == raw && told.state == state && told.speed == w.bulletSpeed()
                && told.firing == w.firingWave && told.bearing == w.absBearing && told.stateBearing == state.absBearing
                && told.stateDistance == state.targetDistance && told.allowed == allowed
                && told.end == end && told.run == run && told.reads >= oldest) {
                return told.out;
            }
            java.util.Arrays.fill(found, 0);
            // The past laid out newest first from the wave's own tick, and how long a run each place shares
            // with the wave's: worked out for all of them in one pass, however much the past repeats itself.
            int n = (int) (end - oldest + 1);
            if (shared.length < n) shared = new int[cap];
            sharedRuns(past, newest + (int) (total - 1 - end), n, shared);
            int full = 0;
            for (int j = ahead - 1; j < n && full < run; j++) {
                int same = Math.min(shared[j], run);
                if (same == 0 || found[same] == most) continue;
                places[same][found[same]++] = end - j;
                if (found[same] == most) full++;
            }
            double[] out = new double[crowd.bins().n];
            int spoken = 0;
            // The longest run first; a place that shares a longer run speaks again at each shorter one.
            for (int length = run; length >= 1 && spoken < allowed; length--) {
                long before = Long.MAX_VALUE;
                while (spoken < allowed) {
                    // The nearest place in time, not yet taken at this length, that shares at least this run.
                    long next = Long.MIN_VALUE;
                    for (int l = length; l <= run; l++) {
                        for (int k = 0; k < found[l]; k++) {
                            long place = places[l][k];
                            if (place < before && place > next) next = place;
                        }
                    }
                    if (next == Long.MIN_VALUE) break;
                    before = next;
                    double across = 0;
                    // No further than the wave's own tick: what it says must not change as more ticks are filed.
                    for (long t = next + 1; t <= next + flight && t <= end; t++) across += at(t);
                    double gf = crowd.guessFactor(w, state.absBearing + across / distance);
                    // Whole parts only: a long run at the head of the list counts, the tail hardly.
                    out[crowd.bins().bin(gf)] += length / (spoken + 1);
                    spoken++;
                }
            }
            if (spoken == 0) out = null;
            if (w.supposed) return out;
            if (told == null) {
                if (tolds.size() > TOLD_MOST) {
                    tolds.keySet().removeIf(k -> k.fireRound != w.fireRound || k.fireTime < w.fireTime - TOLD_TICKS);
                    if (tolds.size() > 8 * TOLD_MOST) tolds.clear();
                }
                told = new Told();
                tolds.put(w, told);
            }
            told.raw = raw;
            told.state = state;
            told.speed = w.bulletSpeed();
            told.firing = w.firingWave;
            told.bearing = w.absBearing;
            told.stateBearing = state.absBearing;
            told.stateDistance = state.targetDistance;
            told.allowed = allowed;
            told.end = end;
            told.run = run;
            told.reads = Long.MAX_VALUE;
            for (int l = 1; l <= run; l++) {
                if (found[l] > 0) told.reads = Math.min(told.reads, places[l][found[l] - 1] - run);
            }
            told.out = out;
            return out;
        }
    }
}
