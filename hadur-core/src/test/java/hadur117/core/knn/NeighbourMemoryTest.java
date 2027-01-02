package hadur117.core.knn;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** A memory answers every question as a plain sort of the points it should still hold does. */
class NeighbourMemoryTest {
    /** The answer by definition: every held point's distance, sorted by distance and then by age. */
    private static List<Neighbour<Integer>> sorted(List<double[]> filed, int limit, double[] w, double[] q, int k) {
        List<Neighbour<Integer>> all = new ArrayList<>();
        for (int i = Math.max(0, filed.size() - limit); i < filed.size(); i++) {
            double d = 0;
            for (int a = 0; a < q.length; a++) {
                double diff = (filed.get(i)[a] - q[a]) * w[a];
                if (!Double.isNaN(diff)) d += diff * diff;
            }
            all.add(new Neighbour<>(d, i));
        }
        all.sort((x, y) -> x.distance != y.distance ? Double.compare(x.distance, y.distance) : x.value - y.value);
        return all.subList(0, Math.min(k, all.size()));
    }

    private static void run(long seed, int axes, int limit, int points, int ask, boolean gridded) {
        Random rnd = new Random(seed);
        NeighbourMemory<Integer> memory = new NeighbourMemory<>(axes, limit);
        List<double[]> filed = new ArrayList<>();
        double[] w = new double[axes];
        for (int a = 0; a < axes; a++) w[a] = 0.5 + rnd.nextDouble();
        memory.setWeights(w);
        for (int i = 0; i < points; i++) {
            double[] p = place(rnd, axes, gridded);
            filed.add(p.clone());
            memory.add(p, i);
            p[0] = 99; // the memory keeps its own copy
            assertEquals(Math.min(limit, i + 1), memory.size());
            if (i % ask == 0) {
                double[] q = place(rnd, axes, gridded);
                int k = 1 + rnd.nextInt(30);
                List<Neighbour<Integer>> want = sorted(filed, limit, w, q, k);
                List<Neighbour<Integer>> got = memory.nearest(q, k);
                assertEquals(want.size(), got.size());
                for (int j = 0; j < want.size(); j++) {
                    String at = "place " + j + " after " + i;
                    assertEquals(want.get(j).distance, got.get(j).distance, 1e-12 * (1 + want.get(j).distance), at);
                    // Which of the points tied at the last place are kept is the engine's choice.
                    if (want.size() == memory.size() || want.get(j).distance < want.get(want.size() - 1).distance) {
                        assertEquals(want.get(j).value, got.get(j).value, at);
                    }
                }
            }
        }
    }

    private static double[] place(Random rnd, int axes, boolean gridded) {
        double[] p = new double[axes];
        for (int a = 0; a < axes; a++) {
            p[a] = rnd.nextInt(40) == 0 ? Double.NaN : gridded ? rnd.nextInt(4) : rnd.nextDouble();
        }
        return p;
    }

    @Test
    @Tag("KNN-1")
    void answersAreTheNearestPointsNearestFirst() {
        for (long seed = 1; seed <= 6; seed++) run(seed, 5 + (int) seed, 150, 700, 7, false);
    }

    @Test
    @Tag("KNN-1")
    void equalDistancesComeOldestFirstThroughEviction() {
        for (long seed = 1; seed <= 6; seed++) run(seed, 3, 120, 600, 7, true);
    }

    @Test
    @Tag("KNN-1")
    void aBigMemoryAnswersAsASmallOneDoes() {
        int limit = NeighbourMemory.SCANNED + 500;
        run(1, 10, limit, 2 * limit, 97, false);
        run(2, 4, limit, 2 * limit, 97, true);
    }

    @Test
    @Tag("KNN-1")
    void theSignOfAWeightDoesNotMatter() {
        NeighbourMemory<Integer> memory = new NeighbourMemory<>(2, 50);
        memory.setWeights(new double[] {-2.0, 0.5});
        memory.add(new double[] {1, 2}, 7);
        assertEquals(4 * 1 + 0.25 * 4, memory.nearest(new double[] {0, 0}, 1).get(0).distance, 1e-12);
    }

    @Test
    @Tag("KNN-1")
    void pointsWithNothingKnownOrInfiniteAreHeldAndNeverStopASearch() {
        NeighbourMemory<Integer> memory = new NeighbourMemory<>(2, 50_000);
        for (int i = 0; i < 300; i++) memory.add(new double[] {Double.NaN, Double.NaN}, -1);
        memory.add(new double[] {Double.POSITIVE_INFINITY, 0}, -2);
        memory.add(new double[] {3, 4}, 1);
        assertEquals(302, memory.size());
        List<Neighbour<Integer>> all = memory.nearest(new double[] {3, 4}, 302);
        assertEquals(302, all.size());
        assertEquals(0.0, all.get(300).distance);
        assertEquals(-2, all.get(301).value);
        assertTrue(memory.nearest(new double[] {0, 0}, 0).isEmpty());
        assertTrue(new NeighbourMemory<Integer>(2, 10).nearest(new double[] {0, 0}, 3).isEmpty());
    }
}
