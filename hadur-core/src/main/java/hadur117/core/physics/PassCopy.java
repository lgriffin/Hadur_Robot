package hadur117.core.physics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * COPY-3: the {@code pass} family of {@link GunCopy}, a copy of a gun that learns only from its real
 * bullets that passed us (not from its hits, not from bullets ours met, not from waves without a
 * bullet) and fires where its nearest earlier passes overlap most.
 *
 * <p>The gun reads us from its side of the wave. A target that is braking or stopped is taken as
 * already reversed, so "forward" is the way we are about to go. Guess factors are normalised each
 * side by the room a driven straight run (perpendicular to the first bearing, bent along the walls)
 * gets before the wave arrives. The inputs: bullet speed, our shots fired so far, lateral and
 * advancing speed, acceleration, flight time, the room ahead and behind, the ticks since we last
 * braked against the flight time, the distance moved in 10 ticks, and where the last learnt pass
 * found us. With {@link #own} on (COPY-5) there is one more: the angle, seen from us, between the
 * gun's place and the point where a wave of its bullet's speed sent from us would catch it on a
 * straight run at its present velocity, over the escape angle. Each is scaled by {@link #SPREAD},
 * fitted on our own truth logs.</p>
 *
 * <p>The aim: among the passes learnt by the aiming scan, the nearest {@code min(k, ceil(sqrt(n)))}
 * by summed absolute difference, weighted by a Gaussian of the distance over the mean distance of
 * the {@code near} nearest; the answer is the middle of where the weighted arrival ranges overlap
 * most.</p>
 *
 * <p>Pure: no engine types, no clock, no randomness.</p>
 */
final class PassCopy {

    /** The scale of each input, fitted on our own truth logs so the copy lands nearest the real bullets: the inputs are divided by it. */
    static final double[] SPREAD = {1.4, 3.0, 3.85, 1.25, 1.4, 0.0315, 0.125, 0.175, 0.3, 25.0, 0.6, 1.2};
    static final int NFEAT = SPREAD.length;
    /** A learnt wave waits this many scans after it has passed, so a hit seen late can still spoil it. */
    static final int SETTLE = 2;
    /** The overlap search runs over guess factors within this of 0. */
    static final double GF_BOUND = 1.01;
    /** The runner-up aim lies at least this much guess factor from the answer. */
    static final double SECOND_GAP = 0.15;
    /** The runner-up's odds against the answer: their overlap weights' ratio to this power (fitted on truth logs). */
    static final double SECOND_POWER = 5.0;
    private static final double HALF = 18.0;
    private static final int EDGE = 13;

    private final double width, height;
    private boolean own;
    private final int k, near;
    private int seconds;
    private static final double[] NONE = {};
    private double[] altAims = NONE, altShares = NONE;

    /** Per scan: mx, my, mh, mv, ex, ey, round, acc, sinceBrake, latDir, shots, tick. */
    private final List<double[]> ticks = new ArrayList<>();
    private int lastRound = Integer.MIN_VALUE;
    private double lastV, sinceBrake;
    private int velDir = 1, latDir = 1, shots;
    /** The engine tick of the next scan; NaN while the caller gives none, and scans then count as ticks. */
    private double nextTick = Double.NaN;
    private double lastTick;

    private static final class Flying {
        int aim, src, doneAt = -1;
        double speed, ref, ef, eb, lo = Double.NaN, hi = Double.NaN;
        int n2;
        double[] feat;
    }

    private final List<Flying> flying = new ArrayList<>();
    private final List<Flying> settling = new ArrayList<>();
    private final List<double[]> feats = new ArrayList<>();
    /** Learnt passes: {scan learnt on, low guess factor, high guess factor, middle signed clockwise}. */
    private final List<double[]> passes = new ArrayList<>();

    PassCopy(double width, double height, int k, int near) {
        this.width = width;
        this.height = height;
        this.k = k;
        this.near = near;
    }

    int size() {
        return ticks.size();
    }

    /** The passes learnt so far. */
    int learnt() {
        return passes.size();
    }

    void ourShot() {
        shots++;
    }

    /** The engine tick of the scan about to be observed, so a missed scan does not shorten time. */
    void tick(long time) {
        nextTick = time;
    }

    void observe(int round, double mx, double my, double mh, double mv, double ex, double ey) {
        int i = ticks.size();
        boolean fresh = round != lastRound;
        double now = Double.isNaN(nextTick) ? (fresh ? 0 : lastTick + 1) : nextTick;
        nextTick = Double.NaN;
        double gap = fresh ? 1 : Math.max(1, now - lastTick);
        lastTick = now;
        if (fresh) {
            flying.clear();
            settling.clear();
            lastRound = round;
            sinceBrake = 0;
            lastV = mv;
        }
        double acc = (mv - lastV) / gap;
        lastV = mv;
        int nd = Math.abs(mv) < 1e-9 ? velDir : mv > 0 ? 1 : -1;
        int sg = acc > 1e-9 ? 1 : acc < -1e-9 ? -1 : 0;
        sinceBrake = sg * nd < 0 ? 0 : sinceBrake + gap;
        velDir = nd;
        double lat = mv * Math.sin(mh - Math.atan2(mx - ex, my - ey));
        if (lat > 1e-12) latDir = 1;
        else if (lat < -1e-12) latDir = -1;
        ticks.add(new double[] {mx, my, mh, mv, ex, ey, round, acc, sinceBrake, latDir, shots, now});
        for (int w = 0; w < flying.size(); w++) {
            Flying f = flying.get(w);
            if (cross(f, i)) {
                flying.remove(w--);
                if (!Double.isNaN(f.lo)) {
                    f.doneAt = i;
                    settling.add(f);
                }
            }
        }
        for (int w = 0; w < settling.size(); w++) {
            Flying f = settling.get(w);
            if (now - ticks.get(f.doneAt)[11] < SETTLE) continue;
            settling.remove(w--);
            double a = gf(f, f.lo), b = gf(f, f.hi);
            double lo = Math.min(a, b), hi = Math.max(a, b);
            feats.add(f.feat);
            passes.add(new double[] {i, lo, hi, 0.5 * (lo + hi) * f.n2});
        }
    }

    /** A real shot that left the enemy on scan {@code src}, aimed on scan {@code aim}. */
    void shot(int aim, int src, double power) {
        if (aim < 0 || src >= ticks.size() || ticks.get(aim)[6] != ticks.get(src)[6]) return;
        Flying f = build(aim, src, power);
        for (int i = src + 1; i < ticks.size(); i++) {
            if (ticks.get(i)[6] != ticks.get(src)[6]) return;
            if (cross(f, i)) {
                if (!Double.isNaN(f.lo)) {
                    f.doneAt = i;
                    settling.add(f);
                }
                return;
            }
        }
        flying.add(f);
    }

    /** The bullet of the shot that left on scan {@code src} hit us or met ours: the gun does not learn it. */
    void spoil(int src) {
        flying.removeIf(f -> f.src == src);
        settling.removeIf(f -> f.src == src);
    }

    /** Where the gun fires the bullet that leaves on scan {@code src}, aimed on {@code aim}; NaN before any pass. */
    double aim(int aim, int src, double power) {
        altAims = NONE;
        altShares = NONE;
        if (aim < 0 || aim >= ticks.size()) return Double.NaN;
        int n = learntBy(aim);
        if (n == 0) return Double.NaN;
        Flying f = build(aim, src, power);
        double[] d = new double[n];
        for (int p = 0; p < n; p++) {
            double[] o = feats.get(p);
            double s = 0;
            for (int c = 0; c < NFEAT; c++) s += Math.abs(o[c] - f.feat[c]);
            d[p] = s;
        }
        int kk = Math.min(Math.min(k, (int) Math.ceil(Math.sqrt(n))), n);
        double[] sorted = d.clone();
        Arrays.sort(sorted);
        double cut = sorted[kk - 1];
        int m = Math.min(near, n);
        double sum = 0;
        for (int j = 0; j < m; j++) sum += sorted[j];
        double scale = m / Math.max(sum, 1e-20);
        // Sweep the ends of the neighbours' ranges: +weight at a low end, -weight at a high end.
        double[][] ends = new double[2 * kk][];
        int e = 0, taken = 0;
        for (int p = 0; p < n && taken < kk; p++) {
            if (d[p] > cut) continue;
            taken++;
            double[] w = passes.get(p);
            if (w[2] < -GF_BOUND || w[1] > GF_BOUND || !(w[1] < w[2])) continue;
            double z = d[p] * scale;
            double wt = Math.exp(-0.5 * z * z);
            ends[e++] = new double[] {w[1], wt};
            ends[e++] = new double[] {w[2], -wt};
        }
        if (e == 0) return Double.NaN;
        double[][] ev = Arrays.copyOf(ends, e);
        Arrays.sort(ev, (x, y) -> x[0] != y[0] ? Double.compare(x[0], y[0]) : Double.compare(x[1], y[1]));
        double best = 0, cur = 0, lo = Double.NaN, hi = Double.NaN;
        boolean open = false;
        for (double[] x : ev) {
            if (x[1] < 0 && open) {
                hi = x[0];
                open = false;
            }
            cur += x[1];
            if (cur > best + 1e-12) {
                best = cur;
                lo = x[0];
                open = true;
            }
        }
        if (Double.isNaN(lo) || Double.isNaN(hi)) return Double.NaN;
        double g = Math.max(-1, Math.min(1, 0.5 * (lo + hi)));
        if (seconds > 0) {
            // Each further aim keeps clear of the answer and of the aims found before it.
            double[] answered = new double[seconds + 1];
            double[] alts = new double[seconds], odds = new double[seconds];
            answered[0] = g;
            int found = 0;
            double total = 1;
            while (found < seconds) {
                double[] r = runnerUp(ev, answered, found + 1);
                if (r == null) break;
                answered[found + 1] = r[0];
                alts[found] = f.ref + (r[0] >= 0 ? r[0] * f.ef : r[0] * f.eb) * f.n2;
                odds[found] = Math.pow(Math.min(1, r[1] / best), SECOND_POWER);
                total += odds[found++];
            }
            altAims = Arrays.copyOf(alts, found);
            altShares = new double[found];
            for (int a = 0; a < found; a++) altShares[a] = odds[a] / total;
        }
        return f.ref + (g >= 0 ? g * f.ef : g * f.eb) * f.n2;
    }

    /**
     * The runner-up of the overlap search: where the weighted ranges overlap most at least
     * {@link #SECOND_GAP} of guess factor away from the answer {@code g}, on a grid of 0.01.
     *
     * @param ev the range ends, {guess factor, +weight} at a low end and {guess factor, -weight} at a high end
     * @param g the answer's guess factor
     * @return {guess factor, overlap weight}, or null when no range lies that far from the answer
     */
    static double[] runnerUp(double[][] ev, double g) {
        return runnerUp(ev, new double[] {g}, 1);
    }

    /**
     * The runner-up that keeps {@link #SECOND_GAP} clear of each of the first {@code n} of {@code taken}.
     *
     * @param ev the range ends, as for {@link #runnerUp(double[][], double)}
     * @param taken the guess factors already answered
     * @param n how many of them count
     * @return {guess factor, overlap weight}, or null when no range lies that far from them all
     */
    static double[] runnerUp(double[][] ev, double[] taken, int n) {
        int cells = (int) Math.round(2 * GF_BOUND * 100) + 1;
        double[] density = new double[cells + 1];
        for (double[] x : ev) {
            // A low end adds its weight from its cell on; a high end takes it off after its cell.
            int at = x[1] > 0 ? (int) Math.ceil((x[0] + GF_BOUND) * 100 - 1e-9) : (int) Math.floor((x[0] + GF_BOUND) * 100 + 1e-9) + 1;
            density[Math.max(0, Math.min(cells, at))] += x[1];
        }
        double cur = 0, best = 0;
        int from = -1, to = -1;
        for (int j = 0; j < cells; j++) {
            cur += density[j];
            double gf = j / 100.0 - GF_BOUND;
            boolean clear = true;
            for (int t = 0; t < n && clear; t++) clear = Math.abs(gf - taken[t]) >= SECOND_GAP;
            if (!clear) continue;
            if (cur > best + 1e-9) {
                best = cur;
                from = j;
                to = j;
            } else if (from >= 0 && to == j - 1 && Math.abs(cur - best) <= 1e-9) {
                to = j;
            }
        }
        if (from < 0) return null;
        double gf = Math.max(-1, Math.min(1, 0.5 * (from + to) / 100.0 - GF_BOUND));
        return new double[] {gf, best};
    }

    /** COPY-5: also read the gun's own straight run as an input (the {@code own} gene). */
    void own(boolean on) {
        own = on;
    }

    /** How many runner-up aims the copy gives beside its answer (the {@code alt} gene), 0 for none. */
    void seconds(int n) {
        seconds = Math.max(0, n);
    }

    /** The first runner-up aim of the last {@link #aim} call, absolute radians; NaN when off or there is none. */
    double secondAim() {
        return altAims.length == 0 ? Double.NaN : altAims[0];
    }

    /** The share of the copy's belief the first runner-up of the last {@link #aim} call takes, 0 to 0.5. */
    double secondShare() {
        return altShares.length == 0 ? 0 : altShares[0];
    }

    /** The runner-up aims of the last {@link #aim} call, heaviest first, absolute radians; empty when off or there are none. */
    double[] altAims() {
        return altAims;
    }

    /** The share of the copy's belief on each of {@link #altAims}; with the answer's they sum to 1. */
    double[] altShares() {
        return altShares;
    }

    private int learntBy(int scan) {
        int n = passes.size();
        while (n > 0 && passes.get(n - 1)[0] > scan) n--;
        return n;
    }

    private double gf(Flying f, double offset) {
        double a = offset * f.n2;
        return Math.max(-2, Math.min(2, a >= 0 ? a / f.ef : a / f.eb));
    }

    /**
     * COPY-5: the angle, seen from us at the aiming scan, from the gun's place to where a wave of
     * its bullet's speed sent from us would catch it if it kept its present velocity (its step
     * since the scan before, held inside the field). 0 when it has no earlier scan this round.
     */
    double ownRun(int aim, double speed) {
        double[] q = ticks.get(aim);
        if (aim == 0 || ticks.get(aim - 1)[6] != q[6]) return 0;
        double[] p = ticks.get(aim - 1);
        double dt = Math.max(1, q[11] - p[11]);
        double vx = (q[4] - p[4]) / dt, vy = (q[5] - p[5]) / dt;
        double lx = q[4], ly = q[5];
        for (int k = 1; k <= 120; k++) {
            lx = Math.max(18, Math.min(width - 18, q[4] + vx * k));
            ly = Math.max(18, Math.min(height - 18, q[5] + vy * k));
            if (speed * (k + 1) > Math.hypot(lx - q[0], ly - q[1])) break;
        }
        double a = Math.atan2(lx - q[0], ly - q[1]) - Math.atan2(q[4] - q[0], q[5] - q[1]);
        return Math.atan2(Math.sin(a), Math.cos(a));
    }

    private Flying build(int aim, int src, double power) {
        double[] q = ticks.get(aim);
        double[] s = src < ticks.size() && ticks.get(src)[6] == q[6] ? ticks.get(src) : q;
        Flying f = new Flying();
        f.aim = aim;
        f.src = src;
        f.speed = 20 - 3 * power;
        double sx = s[4], sy = s[5];
        f.ref = Math.atan2(q[0] - sx, q[1] - sy);
        double dist = Math.hypot(q[0] - q[4], q[1] - q[5]);
        double bft = Math.max(1e-6, dist / f.speed);
        double mea = Math.asin(Math.min(1.0, 8.0 / f.speed));
        double rel = Math.atan2(q[0] - q[4], q[1] - q[5]) - q[2];
        double latf = -Math.sin(rel), advf = Math.cos(rel);
        double mv = q[3], acc = q[7];
        int ld = (int) q[9];
        f.n2 = Math.abs(mv) < 1e-9 || (Math.abs(acc) > 1e-9 && acc * mv < 0) ? -ld : ld;
        double cw = Math.max(1e-3, escape(q[0], q[1], q[2], mv, sx, sy, f.speed, 1));
        double ccw = Math.max(1e-3, escape(q[0], q[1], q[2], mv, sx, sy, f.speed, -1));
        f.ef = f.n2 > 0 ? cw : ccw;
        f.eb = f.n2 > 0 ? ccw : cw;
        double moved = 0;
        // The scan 10 ticks back, by the clock: the latest one at least that old, in this round.
        for (int j = aim - 1; j >= 0 && ticks.get(j)[6] == q[6]; j--) {
            if (q[11] - ticks.get(j)[11] < 10) continue;
            moved = Math.hypot(q[0] - ticks.get(j)[0], q[1] - ticks.get(j)[1]);
            break;
        }
        int n = learntBy(aim);
        double last = n == 0 ? 0 : passes.get(n - 1)[3] * f.n2;
        double[] raw = {
            f.speed - 11, Math.pow(q[10] + 1, 0.3), mv * latf * f.n2, mv * advf, acc * f.n2, 1 / (1 + bft / 20),
            f.ef / mea, f.eb / mea, 1 / (1 + q[8] / (bft * 0.25)), moved, last, own ? ownRun(aim, f.speed) / mea * f.n2 : 0
        };
        f.feat = new double[NFEAT];
        for (int c = 0; c < NFEAT; c++) f.feat[c] = raw[c] / SPREAD[c];
        return f;
    }

    /** Whether wave {@code f} has wholly passed us by scan {@code i}; widens its arrival range on the way. */
    private boolean cross(Flying f, int i) {
        double[] m = ticks.get(i), s = ticks.get(f.src);
        double rad = f.speed * (m[11] - s[11] + 1);
        double dx = m[0] - s[4], dy = m[1] - s[5];
        double d = Math.hypot(dx, dy);
        // The band the wave swept since the scan before: one tick wide, wider across a missed scan.
        double back = i > f.src ? f.speed * (ticks.get(i - 1)[11] - s[11] + 1) : rad - f.speed;
        if (rad < d - 26) return false;
        if (back > d + 26) return true;
        for (int side = 0; side < 4; side++) {
            for (int j = 0; j < EDGE; j++) {
                double u = -HALF + 2 * HALF * j / (EDGE - 1);
                double px = dx + (side == 0 ? u : side == 1 ? u : side == 2 ? -HALF : HALF);
                double py = dy + (side == 0 ? -HALF : side == 1 ? HALF : u);
                double dd = Math.hypot(px, py);
                if (dd > rad || dd < back) continue;
                double a = Angles.normalRelativeAngle(Math.atan2(px, py) - f.ref);
                if (Double.isNaN(f.lo) || a < f.lo) f.lo = a;
                if (Double.isNaN(f.hi) || a > f.hi) f.hi = a;
            }
        }
        return false;
    }

    /** The bearing a driven straight run to side {@code n} gains before the wave reaches our centre, radians. */
    double escape(double x, double y, double h, double v, double sx, double sy, double speed, int n) {
        double b0 = Math.atan2(x - sx, y - sy);
        double rad = speed;
        double[] st = {x, y, h, v};
        for (int t = 0; t < 200 && rad * rad <= (st[0] - sx) * (st[0] - sx) + (st[1] - sy) * (st[1] - sy); t++) {
            double a = b0 + n * Math.PI / 2;
            double[] tgt = smooth(st[0] + 120 * Math.sin(a), st[1] + 120 * Math.cos(a), st[0], st[1], n);
            double to = Math.atan2(tgt[0] - st[0], tgt[1] - st[1]);
            double far = Math.hypot(tgt[0] - st[0], tgt[1] - st[1]);
            double head = st[2];
            double turn = Angles.normalRelativeAngle(to - head);
            int dir = 1;
            if (Math.abs(turn) > Math.PI / 2) {
                head += Math.PI;
                turn = Angles.normalRelativeAngle(to - head);
                dir = -1;
            }
            double max = 8;
            if (dir * st[3] >= 0) {
                double room = Math.abs(Math.min(far, wallDistance(st[0], st[1], head)));
                if (room < 20) {
                    int steps = (int) ((Math.sqrt(room * 4 + 1) - 1) / 2);
                    max = room == 0 ? 0 : Math.min(8, steps + room / (steps + 1));
                }
            }
            step(st, turn, dir, max);
            rad += speed;
        }
        return Math.abs(Angles.normalRelativeAngle(Math.atan2(st[0] - sx, st[1] - sy) - b0));
    }

    private double wallDistance(double x, double y, double h) {
        double dx = Math.sin(h), dy = Math.cos(h), best = 1e9, m = 18.1;
        if (dx > 1e-12) best = Math.min(best, (width - m - x) / dx);
        else if (dx < -1e-12) best = Math.min(best, (m - x) / dx);
        if (dy > 1e-12) best = Math.min(best, (height - m - y) / dy);
        else if (dy < -1e-12) best = Math.min(best, (m - y) / dy);
        return best;
    }

    /** One tick of a robot told to turn by {@code turn} and drive {@code dir} at up to {@code max}. */
    private void step(double[] st, double turn, int dir, double max) {
        double lim = Math.toRadians(10 - 0.75 * Math.abs(st[3]));
        st[2] += Math.max(-lim, Math.min(lim, turn));
        double v = st[3];
        if (v * dir >= 0) {
            double s = Math.abs(v);
            s = s > max ? Math.max(max, s - 2) : Math.min(max, s + 1);
            v = dir * s;
        } else {
            double s = Math.abs(v);
            v = s >= 2 ? -dir * (s - 2) : dir * Math.min(max, 1 - s / 2);
        }
        st[3] = v;
        st[0] = Math.min(Math.max(st[0] + v * Math.sin(st[2]), 18), width - 18);
        st[1] = Math.min(Math.max(st[1] + v * Math.cos(st[2]), 18), height - 18);
    }

    /** A drive target past a wall is slid along the wall, keeping its distance from us. */
    private double[] smooth(double tx, double ty, double px, double py, int n) {
        double d2 = Double.NaN, xMax = width - 19, yMax = height - 19;
        for (int pass = 0; pass < 4; pass++) {
            boolean left = tx < 19, right = tx > xMax, low = ty < 19, high = ty > yMax;
            if (!(left || right || low || high)) break;
            if (Double.isNaN(d2)) d2 = (tx - px) * (tx - px) + (ty - py) * (ty - py);
            if (left) {
                double dx = px - 19;
                tx = 19;
                ty = py + n * Math.sqrt(Math.max(0, d2 - dx * dx));
            } else if (right) {
                double dx = xMax - px;
                tx = xMax;
                ty = py - n * Math.sqrt(Math.max(0, d2 - dx * dx));
            } else if (low) {
                double dy = py - 19;
                tx = px - n * Math.sqrt(Math.max(0, d2 - dy * dy));
                ty = 19;
            } else {
                double dy = yMax - py;
                tx = px + n * Math.sqrt(Math.max(0, d2 - dy * dy));
                ty = yMax;
            }
        }
        return new double[] {tx, ty};
    }
}
