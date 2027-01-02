package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.field;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.knn.Neighbour;
import hadur117.core.knn.NeighbourMemory;
import hadur117.core.physics.BattleField;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MGUN-40: the flat neighbour search finds the neighbours a memory of the same situations does. */
class EnemyHistoryFlatTest {

    private final BattleField field = field(1000, 1000);

    /** Scans an opponent every 4 ticks from {@code from} to {@code to}; {@code steps} puts its speed on 0 or 8. */
    private static void feed(EnemyHistory h, BattleField field, long from, long to, boolean steps) {
        for (long t = from; t < to; t += 4) {
            double v = steps ? (Math.sin(t / 23.0) > 0 ? 8 : 0) : 8 * Math.sin(t / 23.0);
            h.onScan(t, 500 + 300 * Math.sin(t / 50.0), 500 + 300 * Math.cos(t / 70.0), t / 40.0, v,
                300 + (t % 200), steps ? 0 : 0.05 * Math.cos(t / 17.0), field);
        }
    }

    private final NeighbourMemory<float[]> memory = memory();
    private final EnemyHistory h = new EnemyHistory(memory);

    /** As long a memory as a history's own, so both hold the same situations. */
    private static NeighbourMemory<float[]> memory() {
        NeighbourMemory<float[]> m = new NeighbourMemory<>(EnemyHistory.DIMENSIONS, EnemyHistory.SITUATIONS);
        m.setWeights(EnemyHistory.WEIGHTS);
        return m;
    }

    private static List<Double> sorted(List<Neighbour<float[]>> near) {
        List<Double> d = new ArrayList<>();
        for (Neighbour<float[]> e : near) d.add(e.distance);
        Collections.sort(d);
        return d;
    }

    /** Same distances; the same points where the k-th distance is not tied with a point left out. */
    private static void assertSame(List<Neighbour<float[]>> want, List<Neighbour<float[]>> flat, boolean points) {
        assertEquals(want.size(), flat.size());
        assertEquals(sorted(want), sorted(flat));
        if (!points) return;
        Map<float[], Boolean> in = new IdentityHashMap<>();
        for (Neighbour<float[]> e : want) in.put(e.value, true);
        for (Neighbour<float[]> e : flat) assertTrue(in.containsKey(e.value));
    }

    @Test
    @Tag("MGUN-40")
    @DisplayName("MGUN-40: the flat search finds the memory's neighbours, before and after both are full")
    void sameAsMemory() {
        feed(h, field, 0, 160, false);
        assertTrue(h.size() < 24);
        assertSame(memory.nearest(h.current(), Math.min(24, h.size())), h.flatNearest(h.current(), Math.min(24, h.size())), true);
        // Past the size limit, the oldest situations have left both.
        feed(h, field, 160, 4 * (EnemyHistory.SITUATIONS + 800), false);
        assertEquals(EnemyHistory.SITUATIONS, h.size());
        for (long t = 0; t < 400; t += 40) {
            double[] q = EnemyHistory.attributes(200 + t, 8 * Math.cos(t), 0.03, t / 4, 100 + t);
            q = java.util.Arrays.copyOf(q, h.current().length);
            for (int k : new int[] {1, 12, 24}) assertSame(memory.nearest(q, k), h.flatNearest(q, k), true);
        }
        for (int k : new int[] {1, 12, 24}) assertSame(memory.nearest(h.current(), k), h.flatNearest(h.current(), k), true);
    }

    @Test
    @Tag("MGUN-40")
    @DisplayName("MGUN-40: on attributes piled on a few values the flat search finds the memory's distances")
    void tiedValues() {
        feed(h, field, 0, 4 * (EnemyHistory.SITUATIONS + 800), true);
        for (int k : new int[] {1, 12, 24}) assertSame(memory.nearest(h.current(), k), h.flatNearest(h.current(), k), false);
    }

    @Test
    @Tag("MGUN-40")
    @DisplayName("MGUN-40: the gun's neighbour search is the flat search")
    void neighboursUseFlatSearch() {
        feed(h, field, 0, 4 * (EnemyHistory.SITUATIONS + 800), false);
        for (int k : new int[] {1, 12, 24}) {
            List<Neighbour<float[]>> near = h.neighbours(h.current(), k);
            List<Neighbour<float[]>> flat = h.flatNearest(h.current(), k);
            assertEquals(flat.size(), near.size());
            for (int i = 0; i < near.size(); i++) assertTrue(near.get(i).value == flat.get(i).value);
        }
    }
}
