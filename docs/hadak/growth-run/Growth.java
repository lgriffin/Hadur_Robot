package hadak.bench;

import hadak.Precision;
import java.util.*;

/** Fills each engine with the same samples as the store grows; at each size times a search and the adds, and checks answers. */
public final class Growth {
    static double[][] samples(int n, int dims, Random rnd) {
        double[][] x = new double[n][dims];
        for (int i = 0; i < n; i++) for (int a = 0; a < dims; a++) {
            switch (a % 3) {
                case 0: x[i][a] = rnd.nextDouble(); break;
                case 1: x[i][a] = rnd.nextInt(5) * 0.25 + rnd.nextDouble() * 0.02; break;
                default: x[i][a] = Math.min(1.0, Math.max(0.0, (i % 500) / 500.0 + rnd.nextGaussian() * 0.1));
            }
        }
        return x;
    }
    static double sink;
    public static void main(String[] args) throws Exception {
        int dims = Integer.parseInt(args[0]), k = Integer.parseInt(args[1]), max = Integer.parseInt(args[2]);
        int[] sizes = {500, 1000, 2000, 4000, 8000, 16000, 32000, 50000, 100000, 250000};
        Random rnd = new Random(20270102L);
        double[][] x = samples(max, dims, rnd);
        double[] scales = new double[dims];
        for (int a = 0; a < dims; a++) scales[a] = 0.5 + rnd.nextDouble() * 1.5;
        List<Backend> bs = new ArrayList<>();
        bs.add((Backend) Class.forName("hadak.bench.baseline.KdTreeBackend").getConstructor(int.class, int.class).newInstance(dims, max));
        bs.add(new HadakBackend(dims, max, k, Precision.DOUBLE, 128));
        bs.add(new HadakBackend(dims, max, k, Precision.DOUBLE));
        boolean rev = args.length > 3 && args[3].equals("rev");
        int[] ord = rev ? new int[] {2, 1, 0} : new int[] {0, 1, 2};
        int added = 0;
        double[] addNs = new double[bs.size()];
        System.out.println("size\tengine\tadd_us_each\tsearch_us\tanswers_match");
        for (int size : sizes) {
            if (size > max) break;
            int from = added;
            for (int bi = 0; bi < bs.size(); bi++) {
                int b = ord[bi];
                long t0 = System.nanoTime();
                for (int i = from; i < size; i++) bs.get(b).add(x[i]);
                addNs[b] = (System.nanoTime() - t0) / 1000.0 / (size - from);
            }
            added = size;
            double[][] q = new double[40][];
            for (int i = 0; i < q.length; i++) {
                q[i] = x[rnd.nextInt(size)].clone();
                for (int a = 0; a < dims; a++) q[i][a] = Math.min(1, Math.max(0, q[i][a] + rnd.nextGaussian() * 0.05));
            }
            // answers
            boolean[] ok = new boolean[bs.size()];
            Arrays.fill(ok, true);
            double[] ref = new double[k], got = new double[k];
            for (double[] p : q) {
                int nr = bs.get(2).search(p, scales, k, ref);
                for (int b = 0; b < bs.size(); b++) {
                    int ng = bs.get(b).search(p, scales, k, got);
                    if (ng != nr) ok[b] = false;
                    for (int i = 0; i < Math.min(ng, nr); i++) if (Math.abs(got[i] - ref[i]) > 1e-9 * Math.max(1, ref[i])) ok[b] = false;
                }
            }
            for (int bi = 0; bi < bs.size(); bi++) {
                int b = ord[bi];
                Backend be = bs.get(b);
                for (int w = 0; w < 5; w++) for (double[] p : q) sink += be.search(p, scales, k, got);  // warm
                double[] us = new double[15];
                for (int r = 0; r < us.length; r++) {
                    long t0 = System.nanoTime();
                    for (double[] p : q) sink += be.search(p, scales, k, got);
                    us[r] = (System.nanoTime() - t0) / 1000.0 / q.length;
                }
                Arrays.sort(us);
                System.out.printf("%d\t%s\t%.2f\t%.1f\t%s%n", size, be.name(), addNs[b], us[us.length / 2], ok[b]);
            }
        }
        if (sink == 42) System.out.print("");
    }
}
