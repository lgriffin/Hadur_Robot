package hadur117.core.knn;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.knn.NeighbourMemories.Engine;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** The port: both engines answer a recorded sequence of filings and questions with the same lists. */
class NeighbourMemoryTest {
    /** Files points and asks questions on both engines; returns how many answers differed by a tie at the k-th place. */
    private static int run(long seed, int axes, int limit, int points, boolean gridded) {
        Random rnd = new Random(seed);
        NeighbourMemory<Integer> tree = NeighbourMemories.create(Engine.TREE, axes, limit);
        NeighbourMemory<Integer> hadak = NeighbourMemories.create(Engine.HADAK, axes, limit);
        double[] weights = new double[axes];
        for (int a = 0; a < axes; a++) weights[a] = 0.5 + rnd.nextDouble();
        tree.setWeights(weights);
        hadak.setWeights(weights);
        int tieAtK = 0;
        for (int i = 0; i < points; i++) {
            double[] p = new double[axes];
            for (int a = 0; a < axes; a++) {
                p[a] = gridded ? rnd.nextInt(4) : rnd.nextDouble();
                if (rnd.nextInt(40) == 0) p[a] = Double.NaN;
            }
            tree.add(p.clone(), i);
            hadak.add(p.clone(), i);
            assertEquals(tree.size(), hadak.size());
            if (i % 7 == 0) {
                double[] q = new double[axes];
                for (int a = 0; a < axes; a++) {
                    q[a] = gridded ? rnd.nextInt(4) : rnd.nextDouble();
                    if (rnd.nextInt(40) == 0) q[a] = Double.NaN;
                }
                int k = 1 + rnd.nextInt(30);
                List<KdTree.Entry<Integer>> a = new java.util.ArrayList<>(tree.nearest(q, k));
                // The tree promises no order: put it in Hadak's (distance, then age, the value being the age here).
                a.sort((x, y) -> {
                    int c = Double.compare(x.distance, y.distance);
                    return c != 0 ? c : Integer.compare(x.value, y.value);
                });
                List<KdTree.Entry<Integer>> b = hadak.nearest(q, k);
                assertEquals(a.size(), b.size());
                boolean same = true;
                for (int j = 0; j < a.size(); j++) {
                    assertEquals(Double.doubleToLongBits(a.get(j).distance), Double.doubleToLongBits(b.get(j).distance),
                        "distance " + j + " at point " + i);
                    same &= a.get(j).value.equals(b.get(j).value);
                }
                if (!same) {
                    // Only a tie at the k-th distance may choose different points.
                    double kth = a.get(a.size() - 1).distance;
                    for (int j = 0; j < a.size(); j++) {
                        if (!a.get(j).value.equals(b.get(j).value)) {
                            assertEquals(kth, a.get(j).distance, "a difference away from the k-th place");
                        }
                    }
                    tieAtK++;
                }
            }
        }
        return tieAtK;
    }

    @Test
    @Tag("KNN-1")
    void bothEnginesGiveTheSameListsOnContinuousPoints() {
        for (long seed = 1; seed <= 6; seed++) {
            assertEquals(0, run(seed, 5 + (int) seed, 150, 700, false));
        }
    }

    @Test
    @Tag("KNN-1")
    void bothEnginesAgreeThroughTiesAndWrap() {
        for (long seed = 1; seed <= 6; seed++) {
            int ties = run(seed, 3, 120, 600, true);
            assertTrue(ties >= 0);
        }
    }

    @Test
    @Tag("KNN-1")
    void smallEngineAnswersSmallMemoriesWithHadakAndKeepsTheTreeForBigOnes() {
        assertTrue(NeighbourMemories.create(Engine.HADAK_SMALL, 9, NeighbourMemories.SMALL) instanceof HadakMemory);
        assertTrue(NeighbourMemories.create(Engine.HADAK_SMALL, 9, NeighbourMemories.SMALL + 1) instanceof TreeMemory);
        assertTrue(NeighbourMemories.create(Engine.HADAK, 9, 50_000) instanceof HadakMemory);
        assertTrue(NeighbourMemories.create(Engine.TREE, 9, 10) instanceof TreeMemory);
    }

    @Test
    @Tag("KNN-1")
    void aNegativeWeightGivesTheTreesDistances() {
        NeighbourMemory<Integer> tree = NeighbourMemories.create(Engine.TREE, 2, 50);
        NeighbourMemory<Integer> hadak = NeighbourMemories.create(Engine.HADAK, 2, 50);
        double[] w = {-2.0, 0.5};
        tree.setWeights(w);
        hadak.setWeights(w);
        Random rnd = new Random(7);
        for (int i = 0; i < 40; i++) {
            double[] p = {rnd.nextDouble(), rnd.nextDouble()};
            tree.add(p.clone(), i);
            hadak.add(p.clone(), i);
        }
        double[] q = {0.3, 0.6};
        List<KdTree.Entry<Integer>> a = new java.util.ArrayList<>(tree.nearest(q, 5));
        a.sort((x, y) -> Double.compare(x.distance, y.distance));
        List<KdTree.Entry<Integer>> b = hadak.nearest(q, 5);
        assertEquals(a.size(), b.size());
        for (int j = 0; j < a.size(); j++) {
            assertEquals(a.get(j).distance, b.get(j).distance, 1e-12);
        }
    }
}
