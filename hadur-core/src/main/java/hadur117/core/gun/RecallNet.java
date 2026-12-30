package hadur117.core.gun;

import java.util.Arrays;
import java.util.Base64;

/**
 * NG-2 (test switch {@link GunController#RECALL_AIM}, local build only): a learned neighbour gun. The battle's last
 * {@link #M} broken gun waves are remembered with their situation and hit range; a shot's density over guess factors
 * is the attention-weighted sum of their hit ranges, the weights coming from a small network over the situation plus
 * learned biases for how long ago (ticks, our shots, our hits, rounds) each wave left. Trained offline on the robot's
 * own wave log; the weights are in {@link RecallWeights}.
 */
public final class RecallNet {
    public static final int F = 14;
    public static final int B = 61;
    public static final int M = 1536;
    private static final int HID = 48;
    private static final int H = 4;
    private static final int D = 16;
    private static final int AGES = 12;
    /** Guess factor of bin b: -1.2 + 0.04 b. */
    public static double gfOf(int b) {
        return -1.2 + 2.4 * b / (B - 1);
    }

    // weights
    private final float[] w1, b1, w2, b2, wq, bq, wk, bk, age, wmix, bmix;
    private final double[] prior;

    // memory ring
    private final float[][] keys = new float[M][H * D];
    private final int[] lo = new int[M], hi = new int[M];
    private final long[] gt = new long[M];
    private final int[] shots = new int[M], hits = new int[M], round = new int[M];
    private int size, head;

    public RecallNet() {
        float[] all = decode(RecallWeights.B64);
        int[] at = {0};
        w1 = take(all, at, HID * F); b1 = take(all, at, HID);
        w2 = take(all, at, HID * HID); b2 = take(all, at, HID);
        wq = take(all, at, H * D * HID); bq = take(all, at, H * D);
        wk = take(all, at, H * D * HID); bk = take(all, at, H * D);
        age = take(all, at, 4 * AGES * H);
        wmix = take(all, at, H * HID); bmix = take(all, at, H);
        float[] pr = take(all, at, B);
        if (at[0] != all.length) throw new IllegalStateException("weights " + at[0] + " v " + all.length);
        double mx = Double.NEGATIVE_INFINITY;
        for (float p : pr) mx = Math.max(mx, p);
        prior = new double[B];
        double s = 0;
        for (int i = 0; i < B; i++) s += prior[i] = Math.exp(pr[i] - mx);
        for (int i = 0; i < B; i++) prior[i] /= s;
    }

    private static float[] decode(String b64) {
        byte[] b = Base64.getDecoder().decode(b64);
        float[] f = new float[b.length / 4];
        for (int i = 0; i < f.length; i++) {
            int k = 4 * i;
            f[i] = Float.intBitsToFloat((b[k] & 0xff) | (b[k + 1] & 0xff) << 8 | (b[k + 2] & 0xff) << 16 | (b[k + 3] & 0xff) << 24);
        }
        return f;
    }

    private static float[] take(float[] all, int[] at, int n) {
        float[] r = Arrays.copyOfRange(all, at[0], at[0] + n);
        at[0] += n;
        return r;
    }

    private static double silu(double x) {
        return x / (1 + Math.exp(-x));
    }

    /** The 48-wide embedding of a scaled feature row. */
    private double[] embed(double[] x) {
        double[] h1 = new double[HID];
        for (int i = 0; i < HID; i++) {
            double s = b1[i];
            for (int j = 0; j < F; j++) s += w1[i * F + j] * x[j];
            h1[i] = silu(s);
        }
        double[] h2 = new double[HID];
        for (int i = 0; i < HID; i++) {
            double s = b2[i];
            for (int j = 0; j < HID; j++) s += w2[i * HID + j] * h1[j];
            h2[i] = silu(s);
        }
        return h2;
    }

    private static double[] lin(float[] w, float[] b, double[] x, int out) {
        double[] r = new double[out];
        int in = x.length;
        for (int i = 0; i < out; i++) {
            double s = b[i];
            for (int j = 0; j < in; j++) s += w[i * in + j] * x[j];
            r[i] = s;
        }
        return r;
    }

    /** Bin index of a guess factor's lower / upper edge as the trainer covers it (0.02 margin). */
    private static int binLo(double g) {
        return Math.max(0, (int) Math.ceil(((g - 0.02) + 1.2) / 0.04 - 1e-9));
    }

    private static int binHi(double g) {
        return Math.min(B - 1, (int) Math.floor(((g + 0.02) + 1.2) / 0.04 + 1e-9));
    }

    private static int bucket(long a) {
        if (a < 0) a = 0;
        return Math.min(AGES - 1, 63 - Long.numberOfLeadingZeros(a + 1));
    }

    /** A wave broke: remember it. */
    public void add(double[] x, double gfLo, double gfHi, long gtime, int shotsBefore, int hitsBefore, int rnd) {
        double[] k = lin(wk, bk, embed(x), H * D);
        float[] key = keys[head];
        for (int i = 0; i < H * D; i++) key[i] = (float) k[i];
        lo[head] = binLo(gfLo);
        hi[head] = binHi(gfHi);
        gt[head] = gtime;
        shots[head] = shotsBefore;
        hits[head] = hitsBefore;
        round[head] = rnd;
        head = (head + 1) % M;
        if (size < M) size++;
    }

    public int size() {
        return size;
    }

    /** The density over the {@link #B} guess-factor bins for a shot, or null with fewer than 30 waves remembered. */
    public double[] density(double[] x, long gtime, int shotsBefore, int hitsBefore, int rnd) {
        if (size < 30) return null;
        double[] eq = embed(x);
        double[] q = lin(wq, bq, eq, H * D);
        double[] mixRaw = lin(wmix, bmix, eq, H);
        double mm = Double.NEGATIVE_INFINITY;
        for (double v : mixRaw) mm = Math.max(mm, v);
        double[] mix = new double[H];
        double ms = 0;
        for (int h = 0; h < H; h++) ms += mix[h] = Math.exp(mixRaw[h] - mm);
        for (int h = 0; h < H; h++) mix[h] /= ms;
        double inv = 1 / Math.sqrt(D);
        double[][] sc = new double[size][H];
        double[] best = new double[H];
        Arrays.fill(best, Double.NEGATIVE_INFINITY);
        for (int n = 0; n < size; n++) {
            float[] k = keys[n];
            int a0 = bucket(gtime - gt[n]), a1 = bucket(shotsBefore - shots[n]), a2 = bucket(hitsBefore - hits[n]);
            int a3 = (int) Math.min(AGES - 1, Math.max(0, rnd - round[n]));
            for (int h = 0; h < H; h++) {
                double s = 0;
                for (int d = 0; d < D; d++) s += q[h * D + d] * k[h * D + d];
                s = s * inv + age[a0 * H + h] + age[(AGES + a1) * H + h] + age[(2 * AGES + a2) * H + h]
                    + age[(3 * AGES + a3) * H + h];
                sc[n][h] = s;
                if (s > best[h]) best[h] = s;
            }
        }
        double[] dens = new double[B];
        double[] z = new double[H];
        double[][] acc = new double[H][B + 1];
        for (int n = 0; n < size; n++) {
            if (lo[n] > hi[n]) continue;
            for (int h = 0; h < H; h++) {
                double e = Math.exp(sc[n][h] - best[h]);
                z[h] += e;
                acc[h][lo[n]] += e;
                acc[h][hi[n] + 1] -= e;
            }
        }
        // waves with an empty range still count in the softmax's total
        for (int n = 0; n < size; n++) {
            if (lo[n] <= hi[n]) continue;
            for (int h = 0; h < H; h++) z[h] += Math.exp(sc[n][h] - best[h]);
        }
        for (int h = 0; h < H; h++) {
            double run = 0;
            for (int b = 0; b < B; b++) {
                run += acc[h][b];
                dens[b] += mix[h] * run / z[h];
            }
        }
        double tot = 0;
        for (int b = 0; b < B; b++) tot += dens[b] += 0.02 * prior[b];
        for (int b = 0; b < B; b++) dens[b] /= tot;
        return dens;
    }

    /** The scaled feature row the trainer uses (FEAT in s3.py), live: our bullets in the air are not known (0, 40, 0). */
    public static double[] features(double lat, double adv, double bft, double acc, double tsd, double tsv, double d10,
                                    double fw, double rv, double power, boolean real) {
        return new double[] {lat / 8, adv / 8, Math.max(0, Math.min(2, bft / 90)), acc / 2, tsd / 60, tsv / 60,
            d10 / 80, fw, rv, 0, 1, 0, power / 3, real ? 1 : 0};
    }
}
