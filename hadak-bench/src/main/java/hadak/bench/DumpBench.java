/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import hadak.Precision;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Times backends on a recorded run: every memory's filings and questions, in order, as a robot made
 * them. Records are: 0 new memory (id, axes, limit), 1 weights (id, doubles), 2 add (id, doubles),
 * 3 search (id, k, doubles). Each backend gets its own copy of every memory and the same questions.
 */
public final class DumpBench {
    private DumpBench() { }

    /** One memory of a backend, with the time its searches took. */
    private static final class Mem {
        final Backend backend;
        final int axes;
        final int limit;
        double[] weights;
        long nanos;
        long addNanos;
        long adds;
        long searches;
        long neighbours;

        Mem(Backend backend, int axes, int limit) {
            this.backend = backend;
            this.axes = axes;
            this.limit = limit;
        }
    }

    /** What a backend takes: its name and how to make one for (axes, limit, maxK). */
    public interface Maker {
        Backend make(int axes, int limit);
    }

    /** Replays the file through one backend; returns total search nanoseconds by "axes x limit". */
    static Map<String, long[]> replay(String path, Maker maker) throws IOException {
        Map<Integer, Mem> mems = new HashMap<>();
        Map<String, long[]> byShape = new HashMap<>();
        double[] out = new double[4096];
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(path), 1 << 20))) {
            while (true) {
                int kind;
                try {
                    kind = in.readUnsignedByte();
                } catch (EOFException e) {
                    break;
                }
                int id = in.readInt();
                if (kind == 0) {
                    int axes = in.readInt();
                    int limit = in.readInt();
                    mems.put(id, new Mem(maker.make(axes, limit), axes, limit));
                    continue;
                }
                Mem m = mems.get(id);
                int k = kind == 3 ? in.readInt() : 0;
                double[] v = new double[m.axes];
                for (int i = 0; i < m.axes; i++) {
                    v[i] = in.readDouble();
                }
                if (kind == 1) {
                    m.weights = v;
                } else if (kind == 2) {
                    long t1 = System.nanoTime();
                    m.backend.add(v);
                    m.addNanos += System.nanoTime() - t1;
                    m.adds++;
                } else {
                    int want = Math.min(k, out.length);
                    long t0 = System.nanoTime();
                    int n = m.backend.search(v, m.weights, want, out);
                    m.nanos += System.nanoTime() - t0;
                    m.searches++;
                    m.neighbours += n;
                }
            }
        }
        for (Mem m : mems.values()) {
            long[] a = byShape.computeIfAbsent(m.axes + " x " + m.limit, s -> new long[5]);
            a[0] += m.nanos;
            a[1] += m.searches;
            a[2] += m.neighbours;
            a[3] += m.addNanos;
            a[4] += m.adds;
            if (m.backend instanceof HadakBackend) {
                HadakBackend hb = (HadakBackend) m.backend;
                System.err.printf("%s %s points %d blocks %d searches %d%n", hb.name(), m.axes + "x" + m.limit, hb.points, hb.blocksRead, m.searches);
            }
        }
        return byShape;
    }

    public static void main(String[] args) throws Exception {
        String path = args[0];
        List<String> names = new ArrayList<>();
        List<Map<String, long[]>> results = new ArrayList<>();
        for (int round = 0; round < 2; round++) {
            names.clear();
            results.clear();
            for (String which : args.length > 1 ? args[1].split(",") : new String[] {"kdtree", "scan-double", "index-64", "index-128", "index-256"}) {
                Maker maker;
                if (which.equals("kdtree")) {
                    maker = (axes, limit) -> reflect(axes, limit);
                } else if (which.startsWith("index-")) {
                    int leaf = Integer.parseInt(which.substring(6));
                    maker = (axes, limit) -> new HadakBackend(axes, limit, Math.min(limit, 512), Precision.DOUBLE,
                            leaf, Math.max(leaf, limit / 20));
                } else {
                    Precision p = which.endsWith("float") ? Precision.FLOAT : Precision.DOUBLE;
                    maker = (axes, limit) -> new HadakBackend(axes, limit, Math.min(limit, 512), p);
                }
                names.add(which);
                results.add(replay(path, maker));
            }
        }
        List<String> shapes = new ArrayList<>(results.get(0).keySet());
        shapes.sort((x, y) -> Long.compare(results.get(0).get(y)[0], results.get(0).get(x)[0]));
        System.out.printf("%-14s %9s %8s |", "axes x limit", "searches", "mean k");
        for (String n : names) {
            System.out.printf(" %12s", n + " us");
        }
        System.out.println();
        long[] total = new long[names.size()];
        for (String s : shapes) {
            long[] first = results.get(0).get(s);
            System.out.printf("%-14s %9d %8.1f |", s, first[1], first[1] == 0 ? 0.0 : (double) first[2] / first[1]);
            for (int i = 0; i < names.size(); i++) {
                long[] a = results.get(i).get(s);
                if (a[2] != first[2]) {
                    // Neighbour counts must agree before any time is read; the full answer check is Bench.agree.
                    throw new IllegalStateException(names.get(i) + " returned " + a[2] + " neighbours for " + s
                            + " where " + names.get(0) + " returned " + first[2]);
                }
                total[i] += a[0];
                System.out.printf(" %12.1f", a[1] == 0 ? 0.0 : a[0] / 1000.0 / a[1]);
            }
            System.out.println();
        }
        long[] addTotal = new long[names.size()];
        long[] addCount = new long[names.size()];
        for (String s : shapes) {
            for (int i = 0; i < names.size(); i++) {
                addTotal[i] += results.get(i).get(s)[3];
                addCount[i] += results.get(i).get(s)[4];
            }
        }
        System.out.printf("%-14s %9s %8s |", "all adds us", "", "");
        for (int i = 0; i < names.size(); i++) {
            System.out.printf(" %12.2f", addCount[i] == 0 ? 0.0 : addTotal[i] / 1000.0 / addCount[i]);
        }
        System.out.println();
        System.out.printf("%-14s %9s %8s |", "all searches", "", "");
        for (long t : total) {
            System.out.printf(" %9.1f ms", t / 1e6);
        }
        System.out.println();
    }

    private static Backend reflect(int axes, int limit) {
        try {
            return (Backend) Class.forName("hadak.bench.baseline.KdTreeBackend")
                    .getConstructor(int.class, int.class).newInstance(axes, limit);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
}
