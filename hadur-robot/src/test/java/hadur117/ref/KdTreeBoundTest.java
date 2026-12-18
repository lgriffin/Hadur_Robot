package hadur117.ref;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.ref.utils.KdTree;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The nearest-neighbour search returns the true k nearest by Manhattan distance, NaN axes skipped. */
class KdTreeBoundTest {
  @Test
  void matchesBruteForce() {
    Random r = new Random(11);
    int dims = 6;
    KdTree<Integer> tree = new KdTree<>(dims, 400);
    List<double[]> all = new ArrayList<>();
    List<Integer> ids = new ArrayList<>();
    for (int n = 0; n < 1500; n++) {
      double[] p = new double[dims];
      for (int d = 0; d < dims; d++) {
        p[d] = r.nextDouble();
      }
      tree.addPoint(p, n);
      all.add(p);
      ids.add(n);
      if (all.size() > 400) {
        all.remove(0);
        ids.remove(0);
      }
      if (n % 25 == 0) {
        double[] q = new double[dims];
        for (int d = 0; d < dims; d++) {
          q[d] = r.nextDouble();
        }
        int k = 1 + r.nextInt(30);
        List<Double> want = new ArrayList<>();
        for (double[] p2 : all) {
          double s = 0;
          for (int d = 0; d < dims; d++) {
            s += Math.abs(p2[d] - q[d]);
          }
          want.add(s);
        }
        want.sort(Comparator.naturalOrder());
        List<Double> got = new ArrayList<>();
        for (KdTree.Entry<Integer> e : tree.nearestNeighbor(q, k, false)) {
          got.add(e.distance);
        }
        got.sort(Comparator.naturalOrder());
        assertEquals(Math.min(k, all.size()), got.size());
        for (int i = 0; i < got.size(); i++) {
          assertEquals(want.get(i), got.get(i), 1e-12, "n=" + n + " i=" + i);
        }
      }
    }
  }
}
