/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import hadak.Precision;
import hadak.Norm;
import hadak.Store;
import java.util.ArrayList;
import java.util.List;

/**
 * Defines truth: the plainest possible search. Every live sample's distance is computed with a scalar
 * loop in the store's own arithmetic, the samples are sorted by distance then slot, and the first k are
 * kept. Nothing here is fast, and nothing here is shared with the engine's kernel.
 */
public final class Oracle {
    private Oracle() { }

    /** One neighbour. */
    public static final class Hit {
        public final int slot;
        public final double distance;

        Hit(int slot, double distance) {
            this.slot = slot;
            this.distance = distance;
        }
    }

    /**
     * The distance of one sample, summed over axes in axis order, in the store's precision. An axis where
     * either side is NaN adds nothing.
     */
    public static double distance(Store s, int slot, double[] point, double[] scales) {
        boolean sq = s.norm() == Norm.SQUARED;
        if (s.precision() == Precision.FLOAT) {
            float sum = 0.0f;
            for (int a = 0; a < s.dims(); a++) {
                float q = (float) point[a];
                float x = (float) s.coordinate(slot, a);
                float sc = (float) scales[a];
                if (Float.isNaN(q) || Float.isNaN(x)) {
                    continue;
                }
                if (sq) {
                    float t = sc * (q - x);
                    sum += t * t;
                } else {
                    sum += sc * Math.abs(q - x);
                }
            }
            return sum;
        }
        double sum = 0.0;
        for (int a = 0; a < s.dims(); a++) {
            double q = point[a];
            double x = s.coordinate(slot, a);
            double sc = scales[a];
            if (Double.isNaN(q) || Double.isNaN(x)) {
                continue;
            }
            if (sq) {
                double t = sc * (q - x);
                sum += t * t;
            } else {
                sum += sc * Math.abs(q - x);
            }
        }
        return sum;
    }

    /** The k nearest live samples, nearest first, ties by slot. Fewer when fewer are live. */
    public static List<Hit> search(Store s, double[] point, double[] scales, int k) {
        List<Hit> all = new ArrayList<>();
        for (int slot = 0; slot < s.highWater(); slot++) {
            if (s.isLive(slot)) {
                all.add(new Hit(slot, distance(s, slot, point, scales)));
            }
        }
        all.sort((x, y) -> {
            int c = Double.compare(x.distance, y.distance);
            return c != 0 ? c : Integer.compare(x.slot, y.slot);
        });
        return new ArrayList<>(all.subList(0, Math.min(k, all.size())));
    }
}
