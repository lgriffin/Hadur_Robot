package hadur117.ref.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;
import org.junit.jupiter.api.Test;

class KdTreeNanTest {

    /**
     * A full leaf whose points all have a NaN coordinate has NaN bounds on that axis. The split
     * test compared the bounds with ==, which is false for NaN, so the leaf split again and
     * again (all points to one side, the child as full as the parent) and never returned,
     * allocating nodes until the heap was gone. Run on its own thread so a regression fails
     * the test rather than hanging it.
     */
    @Test
    void aLeafOfNanPointsDoesNotSplitForever() throws Exception {
        KdTree<Integer> tree = new KdTree.Manhattan<>(4, 50_000);
        Thread worker = new Thread(() -> {
            for (int i = 0; i < 200; i++) {
                tree.addPoint(new double[] {Double.NaN, Double.NaN, Double.NaN, Double.NaN}, i);
            }
        });
        worker.setDaemon(true);
        worker.start();
        worker.join(10_000);
        assertFalse(worker.isAlive(), "adding NaN points did not return");
        assertEquals(200, tree.size());
    }

    @Test
    void aSearchAmongNanPointsReturns() {
        KdTree<Integer> tree = new KdTree.Manhattan<>(2, null);
        for (int i = 0; i < 100; i++) {
            tree.addPoint(new double[] {Double.NaN, Double.NaN}, -1);
        }
        for (int i = 0; i < 100; i++) {
            tree.addPoint(new double[] {i, i * 2.0}, i);
        }
        List<KdTree.Entry<Integer>> found = tree.nearestNeighbor(new double[] {7.1, 14.2}, 1, false);
        // NaN axes are skipped in the distance, so a NaN point is at distance 0 from everything.
        assertEquals(1, found.size());
    }
}
