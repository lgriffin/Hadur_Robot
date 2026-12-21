package hadur117.core.knn;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** RES-4: a size-limited core tree that keeps evicting is rebuilt from its points, with the same neighbours. */
class KdTreeRebuildTest {

    private static final int DIMS = 3;
    private static final int LIMIT = 200;

    /** The tree's distance with every weight 1: squared Euclidean, no square root. */
    private static double sqDist(double[] a, double[] b) {
        double d = 0;
        for (int i = 0; i < a.length; i++) {
            d += (a[i] - b[i]) * (a[i] - b[i]);
        }
        return d;
    }

    @Test
    @DisplayName("RES-4: neighbours match a brute-force search over the points still held, across rebuilds")
    void neighboursMatchBruteForce() {
        Random rnd = new Random(2160000L);
        KdTree<Integer> tree = new KdTree<>(DIMS, LIMIT);
        Deque<double[]> held = new ArrayDeque<>();
        List<Integer> heldIds = new ArrayList<>();
        for (int n = 0; n < 6000; n++) {
            double[] p = {rnd.nextDouble(), rnd.nextDouble() * 4, rnd.nextGaussian()};
            tree.addPoint(p, n);
            held.addLast(p);
            heldIds.add(n);
            if (held.size() > LIMIT) {
                held.removeFirst();
                heldIds.remove(0);
            }
            if (n % 97 == 0) {
                assertEquals(held.size(), tree.size());
                double[] q = {rnd.nextDouble(), rnd.nextDouble() * 4, rnd.nextGaussian()};
                int k = Math.min(10, held.size());
                double[] want = held.stream().mapToDouble(h -> sqDist(h, q)).sorted().limit(k).toArray();
                double[] got = tree.nearestNeighbor(q, k, true).stream().mapToDouble(e -> e.distance)
                    .sorted().toArray();
                assertArrayEquals(want, got, 1e-12, "neighbours after " + (n + 1) + " points");
                for (KdTree.Entry<Integer> e : tree.nearestNeighbor(q, k, true)) {
                    assertTrue(heldIds.contains(e.value), "an evicted point came back: " + e.value);
                }
            }
        }
    }

    @Test
    @DisplayName("RES-4: the node count stays bounded however many points have been evicted")
    void nodeCountStaysBounded() {
        Random rnd = new Random(2160001L);
        KdTree<Integer> tree = new KdTree<>(DIMS, LIMIT);
        int most = 0;
        int afterFill = 0;
        for (int n = 0; n < 40 * LIMIT; n++) {
            // A drifting cloud, as a battle's features drift: old regions empty out.
            double drift = n / (double) LIMIT;
            tree.addPoint(new double[] {rnd.nextDouble() + drift, rnd.nextDouble(), rnd.nextDouble()}, n);
            if (n == KdTree.rebuildEvery(LIMIT) - 1) {
                afterFill = tree.nodeCount();
            }
            most = Math.max(most, tree.nodeCount());
        }
        assertEquals(LIMIT, tree.size());
        assertTrue(afterFill > 0);
        assertTrue(most <= 4 * afterFill + 8,
            "nodes grew to " + most + " (first rebuild point " + afterFill + ")");
    }

    @Test
    @DisplayName("RES-4: a tree without a size limit is never rebuilt and keeps every point")
    void unlimitedTreeKeepsEverything() {
        KdTree<Integer> tree = new KdTree<>(DIMS, null);
        for (int n = 0; n < 1000; n++) {
            tree.addPoint(new double[] {n, n % 7, n % 3}, n);
        }
        assertEquals(1000, tree.size());
        assertArrayEquals(new double[] {0.0},
            tree.nearestNeighbor(new double[] {500, 500 % 7, 500 % 3}, 1, true).stream()
                .mapToDouble(e -> e.distance).toArray(), 0.0);
        assertEquals(Arrays.asList(500), Arrays.asList(
            tree.nearestNeighbor(new double[] {500, 500 % 7, 500 % 3}, 1, true).get(0).value));
    }

    @Test
    void rebuildIntervalDoesNotOverflowForHugeLimits() {
        assertTrue(KdTree.rebuildEvery(Integer.MAX_VALUE) > Integer.MAX_VALUE);
    }

    @Test
    @Tag("RES-16")
    @DisplayName("RES-16: the rebuild spread over the adds before it leaves the same tree, node for node, as the rebuild in one go")
    void spreadRebuildIsTheSameTree() {
        Random rnd = new Random(3661000L);
        KdTree<Integer> spread = new KdTree<>(DIMS, LIMIT);
        KdTree<Integer> whole = new KdTree<>(DIMS, LIMIT);
        whole.oneShotRebuild = true;
        long every = KdTree.rebuildEvery(LIMIT);
        for (int n = 0; n < 4 * every + 57; n++) {
            // Repeated and tied points too: every third point repeats one of forty locations.
            double[] p = n % 3 == 0
                ? new double[] {(n / 3) % 40 * 0.025, 0.5, 0.25}
                : new double[] {rnd.nextDouble() + n * 1e-3, rnd.nextDouble() * 4, rnd.nextGaussian()};
            spread.addPoint(p, n);
            whole.addPoint(p.clone(), n);
            long sinceRebuild = (n + 1) % every;
            if (sinceRebuild < 3 || sinceRebuild > every - 3 || n % 61 == 0) {
                StringBuilder a = new StringBuilder();
                StringBuilder b = new StringBuilder();
                spread.describe(a);
                whole.describe(b);
                assertEquals(b.toString(), a.toString(), "tree after " + (n + 1) + " points");
                double[] q = {rnd.nextDouble() + n * 1e-3, rnd.nextDouble() * 4, rnd.nextGaussian()};
                List<Integer> want = new ArrayList<>();
                for (KdTree.Entry<Integer> e : whole.nearestNeighbor(q, 12, true)) want.add(e.value);
                List<Integer> got = new ArrayList<>();
                for (KdTree.Entry<Integer> e : spread.nearestNeighbor(q, 12, true)) got.add(e.value);
                assertEquals(want, got, "neighbours, in order, after " + (n + 1) + " points");
            }
        }
        assertEquals(LIMIT, spread.size());
    }

    @Test
    @Tag("RES-16")
    @DisplayName("RES-16: no single add re-adds the held points once the tree is full")
    void noAddPaysForTheWholeRebuild() {
        Random rnd = new Random(3661001L);
        KdTree<Integer> tree = new KdTree<>(DIMS, LIMIT);
        for (int n = 0; n < 5 * KdTree.rebuildEvery(LIMIT); n++) {
            tree.addPoint(new double[] {rnd.nextDouble(), rnd.nextDouble(), rnd.nextDouble()}, n);
        }
        assertEquals(0, tree.wholeRebuilds, "rebuilds done in one go");
    }
}
