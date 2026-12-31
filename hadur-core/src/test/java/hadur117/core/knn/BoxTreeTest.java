package hadur117.core.knn;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class BoxTreeTest {

    @Test
    @Tag("TIME-23")
    @DisplayName("the tree finds what looking at every point finds, bit for bit and in the same order, as its slots fill and turn over")
    void findsWhatAFullLookFinds() {
        Random r = new Random(5);
        for (int form = 0; form < 24; form++) {
            boolean cityBlock = form % 2 == 0;
            int dims = new int[] {1, 5, 8, 20}[form / 2 % 4];
            int cap = form % 3 == 0 ? 90 : 700;
            // Spread out; few values that repeat; and a walk, large in size, whose points in a row are alike.
            int kind = form / 8;
            BoxTree tree = new BoxTree(dims, cap, cityBlock);
            List<double[]> all = new ArrayList<>();
            double[] walk = new double[dims];
            int[] slots = new int[60];
            double[] gaps = new double[60];
            for (int step = 0; step < 2200; step++) {
                double[] p = new double[dims];
                for (int d = 0; d < dims; d++) {
                    walk[d] += r.nextGaussian();
                    p[d] = kind == 0 ? r.nextGaussian() : kind == 1 ? r.nextInt(2) : 1000 + walk[d];
                }
                tree.put(step % cap, p);
                if (step < cap) all.add(p);
                else all.set(step % cap, p);
                assertEquals(all.size(), tree.size());
                if (step % 7 != 0) continue;
                double[] q = all.get(r.nextInt(all.size())).clone();
                for (int d = 0; d < dims; d++) if (r.nextInt(3) == 0) q[d] += kind == 1 ? 1 : r.nextGaussian();
                int want = 1 + r.nextInt(60);
                int n = tree.nearest(q, want, slots, gaps);
                double[] far = new double[all.size()];
                Integer[] order = new Integer[far.length];
                for (int i = 0; i < far.length; i++) {
                    order[i] = i;
                    for (int d = 0; d < dims; d++) {
                        double gap = all.get(i)[d] - q[d];
                        far[i] += cityBlock ? Math.abs(gap) : gap * gap;
                    }
                }
                java.util.Arrays.sort(order, java.util.Comparator.comparingDouble(i -> far[i]));
                assertEquals(Math.min(want, far.length), n);
                String at = "form " + form + " step " + step + " place ";
                for (int i = 0; i < n; i++) {
                    assertEquals(order[i].intValue(), slots[i], at + i);
                    double distance = cityBlock ? far[order[i]] : Math.sqrt(far[order[i]]);
                    assertEquals(distance, gaps[i], 0.0, at + i);
                    assertEquals(distance, tree.distance(q, slots[i]), 0.0, at + i);
                }
            }
        }
    }

    @Test
    @Tag("TIME-23")
    @DisplayName("a tree of points that are all alike stays whole as they are replaced")
    void alikePoints() {
        BoxTree tree = new BoxTree(3, 1000, true);
        for (int i = 0; i < 5000; i++) tree.put(i % 1000, new double[] {1, 2, 3});
        int[] slots = new int[10];
        double[] gaps = new double[10];
        assertEquals(10, tree.nearest(new double[] {1, 2, 4}, 10, slots, gaps));
        for (int i = 0; i < 10; i++) {
            assertEquals(i, slots[i], "the lowest slots of points as near");
            assertEquals(1.0, gaps[i], 0.0);
        }
        assertEquals(1000, tree.size());
    }
}
