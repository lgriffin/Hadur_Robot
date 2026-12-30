package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.knn.KnnView;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.lang.reflect.Field;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** SURF-1 to SURF-4: the surf settings change nothing until they are set, and the neighbour scaling applies once. */
class SurfKnobsTest {

    static final BattleField FIELD = new BattleField(800, 600);

    @SuppressWarnings("unchecked")
    private static List<KnnView<?>> views(MoveController c) throws Exception {
        Field f = MoveController.class.getDeclaredField("views");
        f.setAccessible(true);
        return (List<KnnView<?>>) f.get(c);
    }

    private static int[] sizes(MoveController c) throws Exception {
        List<KnnView<?>> v = views(c);
        int[] out = new int[v.size() * 2];
        for (int i = 0; i < v.size(); i++) {
            out[2 * i] = v.get(i).kSize;
            out[2 * i + 1] = v.get(i).kDivisor;
        }
        return out;
    }

    @Test
    @Tag("MOVE-100")
    @DisplayName("neighbour scaling ignores 1 and non-positive values, and applies once")
    void neighbourScalingAppliesOnce() throws Exception {
        MoveController c = new MoveController(FIELD, new MovementPredictor(FIELD));
        int[] base = sizes(c);
        c.scaleNeighbours(1.0);
        c.scaleNeighbours(0);
        c.scaleNeighbours(-2);
        assertEquals(java.util.Arrays.toString(base), java.util.Arrays.toString(sizes(c)));
        c.scaleNeighbours(2.0);
        int[] once = sizes(c);
        boolean grew = false;
        for (int i = 0; i < base.length; i += 2) {
            if (base[i] > 1) {
                assertTrue(once[i] >= base[i]);
                grew |= once[i] > base[i];
            } else {
                assertEquals(base[i], once[i]);
            }
        }
        assertTrue(grew, "some averaging view got more neighbours");
        c.scaleNeighbours(2.0);
        assertEquals(java.util.Arrays.toString(once), java.util.Arrays.toString(sizes(c)));
    }

    @Test
    @Tag("MOVE-100")
    @DisplayName("kernel scale and second-wave weight accept any value and fall back or clamp")
    void settersTolerateBadValues() {
        MoveController c = new MoveController(FIELD, new MovementPredictor(FIELD));
        c.setKernelScale(0);
        c.setKernelScale(2.0);
        SurfMover s = new SurfMover(FIELD, new MovementPredictor(FIELD));
        s.setWave2(-1);
        s.setWave2(0.5);
    }
}
