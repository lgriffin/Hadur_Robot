package hadur117.ref.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("REF-24")
class KdTreePackedSearchTest {

  /** Same entries in the same order: the distance bit for bit and the very value object. */
  private static void assertSameEntries(
      List<KdTree.Entry<Integer>> want, List<KdTree.Entry<Integer>> got, String where) {
    assertEquals(want.size(), got.size(), where);
    for (int i = 0; i < want.size(); i++) {
      assertEquals(
          Double.doubleToRawLongBits(want.get(i).distance),
          Double.doubleToRawLongBits(got.get(i).distance),
          where + " distance " + i);
      assertSame(want.get(i).value, got.get(i).value, where + " value " + i);
    }
  }

  private static double[] point(Random random, int dims, int grid, boolean gaps) {
    double[] p = new double[dims];
    for (int d = 0; d < dims; d++) {
      // A coarse grid on some runs, so that many points tie on distance; a missing axis now and then.
      p[d] = grid > 0 ? random.nextInt(grid) / (double) grid : random.nextDouble() * (1 + d % 3);
      if (gaps && random.nextInt(40) == 0) {
        p[d] = Double.NaN;
      }
    }
    return p;
  }

  @Test
  @DisplayName("REF-24: a search over the packed coordinates returns the entries of a search over the points")
  void packedSearchFindsTheSameNeighbours() {
    Random random = new Random(2424);
    for (int run = 0; run < 60; run++) {
      int dims = run % 4 == 0 ? 3 : 20;
      int grid = run % 3 == 0 ? 3 : 0;
      boolean gaps = run % 5 == 0;
      Integer limit = run % 2 == 0 ? null : 400 + random.nextInt(600);
      int points = 200 + random.nextInt(4000);
      KdTree<Integer> tree = new KdTree.Manhattan<>(dims, limit);
      for (int n = 0; n < points; n++) {
        tree.addPoint(point(random, dims, grid, gaps), n);
        if (n % 97 == 0 || n == points - 1) {
          for (int k : new int[] {1, 5, 40, 200}) {
            double[] q = point(random, dims, grid, false);
            String where = "run " + run + " after " + (n + 1) + " points, k " + k;
            assertSameEntries(tree.nearestNeighborFromPoints(q, k), tree.nearestNeighbor(q, k, false), where);
          }
        }
      }
    }
  }

  @Test
  @DisplayName("REF-24: a query that sits on stored points, with many equal distances")
  void queryOnStoredPoints() {
    Random random = new Random(2425);
    KdTree<Integer> tree = new KdTree.Manhattan<>(20, null);
    double[][] stored = new double[3000][];
    for (int n = 0; n < stored.length; n++) {
      stored[n] = point(random, 20, 2, false);
      tree.addPoint(stored[n], n);
    }
    for (int n = 0; n < stored.length; n += 37) {
      for (int k : new int[] {1, 7, 200}) {
        assertSameEntries(
            tree.nearestNeighborFromPoints(stored[n], k),
            tree.nearestNeighbor(stored[n], k, false),
            "point " + n + ", k " + k);
      }
    }
  }
}
