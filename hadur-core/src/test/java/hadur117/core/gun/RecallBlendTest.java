package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Method;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-53: the blend of the learned density into a candidate's density, and the count of earlier shots. */
class RecallBlendTest {

    private static final double[] LEARNED = new double[RecallNet.B];

    static {
        for (int b = 0; b < RecallNet.B; b++) LEARNED[b] = 0.01 * (b + 1);
    }

    @Test
    @Tag("GUN-53")
    @DisplayName("the blend adds the learned bin's share at the candidate's guess factor; an empty view adds only the learned share; a guess factor off the bins adds nothing")
    void blend() {
        double plain = MainGun.recallBlend(2.0, 4.0, 0.0, 0.2, 1.0, LEARNED, 1.0);
        double share = 2.0 / (4.0 * (0.2 / 1.0 / 0.04 + 1));
        int b = (int) Math.round((0.0 + 1.2) / 0.04);
        assertEquals(share + LEARNED[b], plain, 1e-12);
        assertEquals(LEARNED[b], MainGun.recallBlend(2.0, 0.0, 0.0, 0.2, 1.0, LEARNED, 1.0), 1e-12);
        assertEquals(share, MainGun.recallBlend(2.0, 4.0, 5.0, 0.2, 1.0, LEARNED, 1.0), 1e-12);
        assertEquals(share, MainGun.recallBlend(2.0, 4.0, -5.0, 0.2, 1.0, LEARNED, 1.0), 1e-12);
        assertEquals(share + 2 * LEARNED[b], MainGun.recallBlend(2.0, 4.0, 0.0, 0.2, 1.0, LEARNED, 2.0), 1e-12);
    }

    @Test
    @Tag("GUN-53")
    @DisplayName("countBefore counts the entries of a sorted list under a time")
    void countBefore() throws Exception {
        Method m = GunController.class.getDeclaredMethod("countBefore", List.class, long.class);
        m.setAccessible(true);
        List<Long> sorted = List.of(1L, 5L, 5L, 9L);
        assertEquals(0, m.invoke(null, sorted, 0L));
        assertEquals(1, m.invoke(null, sorted, 5L));
        assertEquals(3, m.invoke(null, sorted, 6L));
        assertEquals(4, m.invoke(null, sorted, 100L));
        assertEquals(0, m.invoke(null, List.<Long>of(), 100L));
    }
}
