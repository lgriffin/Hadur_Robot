package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.*;
import static org.junit.jupiter.api.Assertions.*;

import hadur117.core.world.EnemyInfo;
import hadur117.core.world.EnemyTracker;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MMOVE-33: the opponent's term weighs by how likely Hadur is its target. */
@Tag("MMOVE-33")
class TargetWeightTest {

    private final MinimumRiskMovement move = new MinimumRiskMovement(field(1000, 1000));

    @Test
    @DisplayName("MMOVE-33: the likelihood is (nearest other / distance) squared, from 0.12 to 1")
    void weightIsClamped() {
        assertEquals(1.0, MinimumRiskMovement.targetWeight(300, 100), 0.0);
        assertEquals(1.0, MinimumRiskMovement.targetWeight(Double.POSITIVE_INFINITY, 100), 0.0);
        assertEquals(0.25, MinimumRiskMovement.targetWeight(100, 200), 1e-9);
        assertEquals(0.12, MinimumRiskMovement.targetWeight(10, 400), 0.0);
    }

    @Test
    @DisplayName("MMOVE-33: on, a far shooter with a close neighbour weighs less than the closest-robot factor; the closest keeps it")
    void onReplacesTheDoubling() {
        EnemyInfo a = scan(new EnemyTracker(), "a", 500, 500, 100, 1);
        Point2D.Double p = pt(500, 300);
        assertEquals(2.0, move.closestFactor(p, a, 1000, 40, 5, false, true), 1e-9);
        assertEquals(0.5, move.closestFactor(p, a, 100, 40, 5, false, true), 1e-9);
        assertEquals(4.0, move.closestFactor(p, a, 1000, 10, 5, false, true), 1e-9);
    }

    @Test
    @DisplayName("MMOVE-33: off, and on a team, the closest-robot doubling is as it was; the switch ships off")
    void offAsBefore() {
        EnemyInfo a = scan(new EnemyTracker(), "a", 500, 500, 100, 1);
        Point2D.Double p = pt(500, 300);
        assertEquals(2.0, move.closestFactor(p, a, 1000, 40, 5, false, false), 1e-9);
        assertEquals(1.0, move.closestFactor(p, a, 100, 40, 5, false, false), 1e-9);
        assertEquals(1.0, move.closestFactor(p, a, 100, 40, 5, true, true), 1e-9);
        assertEquals(2.0, move.closestFactor(p, a, 1000, 40, 5, true, true), 1e-9);
        assertFalse(MinimumRiskMovement.TARGET_WEIGHT);
    }
}
