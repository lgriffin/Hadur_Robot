package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CommittedPlanTest {

    @Test
    @Tag("MOVE-93")
    @DisplayName("a plan drives its opening way until each reversal tick, then the other way, by the clock")
    void sideFollowsTheClock() {
        CommittedPlan p = new CommittedPlan(1, new int[] {4, 12}, 100);
        assertEquals(1, p.sideAt(100));
        assertEquals(1, p.sideAt(103));
        assertEquals(-1, p.sideAt(104));
        assertEquals(-1, p.sideAt(111));
        assertEquals(1, p.sideAt(112));
        assertEquals(1, p.sideAt(500));
    }

    @Test
    @Tag("MOVE-93")
    @DisplayName("the family holds both ways steady, then every reversal on the grid, two apart at least eight ticks when asked")
    void familyShape() {
        List<CommittedPlan> one = CommittedPlan.family(20, false, 0);
        // 2 steady + 2 sides x reversals at 4, 8, 12, 16
        assertEquals(2 + 2 * 4, one.size());
        for (CommittedPlan p : one) assertTrue(p.flipCount() <= 1);
        List<CommittedPlan> two = CommittedPlan.family(20, true, 0);
        // per side: 4 singles; pairs (4,12), (4,16), (8,16)
        assertEquals(2 + 2 * (4 + 3), two.size());
        for (CommittedPlan p : two) {
            int[] f = p.flips();
            if (f.length == 2) assertTrue(f[1] - f[0] >= CommittedPlan.MIN_GAP);
            for (int t : f) assertTrue(t % CommittedPlan.GRID == 0 && t < 20);
        }
        assertArrayEquals(new int[0], two.get(0).flips());
    }

    @Test
    @Tag("MOVE-93")
    @DisplayName("a short horizon leaves only the steady plans")
    void shortHorizon() {
        assertEquals(2, CommittedPlan.family(4, true, 0).size());
    }
}
