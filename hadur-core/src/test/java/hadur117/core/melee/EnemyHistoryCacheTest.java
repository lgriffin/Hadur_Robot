package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.field;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import hadur117.core.knn.KdTree;
import hadur117.core.physics.BattleField;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MGUN-33: between an opponent's scans the melee gun's neighbour search is answered from its last result. */
class EnemyHistoryCacheTest {

    private final BattleField field = field(1000, 1000);

    /** Scans an opponent weaving across the field every 4 ticks from {@code from} to {@code to}. */
    private static void feed(EnemyHistory h, BattleField field, long from, long to) {
        for (long t = from; t < to; t += 4) {
            double v = 8 * Math.sin(t / 23.0);
            h.onScan(t, 500 + 300 * Math.sin(t / 50.0), 500 + 300 * Math.cos(t / 70.0), t / 40.0, v,
                300 + (t % 200), 0.05 * Math.cos(t / 17.0), field);
        }
    }

    private static void assertSameNeighbours(List<KdTree.Entry<float[]>> a, List<KdTree.Entry<float[]>> b) {
        assertEquals(a.size(), b.size());
        for (int i = 0; i < a.size(); i++) {
            assertEquals(a.get(i).distance, b.get(i).distance, 0.0);
            assertSame(a.get(i).value, b.get(i).value);
        }
    }

    @Test
    @Tag("MGUN-33")
    @DisplayName("MGUN-33: a repeated query between scans gives the search's own answer")
    void repeatIsTheSearch() {
        EnemyHistory h = new EnemyHistory();
        feed(h, field, 0, 2000);
        double[] a = h.current();
        List<KdTree.Entry<float[]>> first = h.neighbours(a, 12);
        List<KdTree.Entry<float[]>> again = h.neighbours(a, 12);
        assertEquals(12, first.size());
        assertSameNeighbours(first, again);
        // A caller changing its copy leaves the cache alone.
        again.clear();
        assertSameNeighbours(first, h.neighbours(a, 12));
        // Another k is searched afresh.
        assertEquals(6, h.neighbours(a, 6).size());
    }

    @Test
    @Tag("MGUN-33")
    @DisplayName("MGUN-33: a commit between queries makes the next query search the changed tree")
    void commitRefreshes() {
        EnemyHistory h = new EnemyHistory();
        feed(h, field, 0, 2000);
        double[] a = h.current();
        List<KdTree.Entry<float[]>> before = h.neighbours(a, 12);
        int size = h.size();
        feed(h, field, 2000, 2400); // commits more situations
        assertEquals(true, h.size() > size);
        // A history fed the same scans, queried once, is the uncached answer on the same attributes.
        EnemyHistory fresh = new EnemyHistory();
        feed(fresh, field, 0, 2400);
        List<KdTree.Entry<float[]>> after = h.neighbours(a, 12);
        List<KdTree.Entry<float[]>> want = fresh.neighbours(a, 12);
        assertEquals(want.size(), after.size());
        for (int i = 0; i < want.size(); i++) assertEquals(want.get(i).distance, after.get(i).distance, 0.0);
        assertEquals(12, before.size());
    }
}
