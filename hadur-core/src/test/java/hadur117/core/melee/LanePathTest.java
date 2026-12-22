package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.*;


import static org.junit.jupiter.api.Assertions.*;

import hadur117.core.world.EnemyTracker;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MMOVE-38: the time-resolved lane price of a drive. */
@Tag("MMOVE-38")
class LanePathTest {

    private final MinimumRiskMovement move = new MinimumRiskMovement(field(1000, 1000));

    private MinimumRiskMovement.View view(EnemyTracker tracker, double x, double y) {
        return new MinimumRiskMovement.View(pt(x, y), 100, 10, 3, tracker.alive(), List.of(),
            MeleeStrategy.Plan.normal());
    }

    private EnemyTracker crowd() {
        EnemyTracker tracker = new EnemyTracker();
        scan(tracker, "a", 100, 500, 100, 10);
        scan(tracker, "b", 900, 500, 100, 10);
        scan(tracker, "c", 500, 100, 100, 10);
        return tracker;
    }

    @Test
    @DisplayName("MMOVE-38: a drive along a lane, ahead of the shooter, pays; a drive well clear of every lane pays nothing")
    void alongPaysClearDoesNot() {
        MinimumRiskMovement.View v = view(crowd(), 300, 500);
        double along = move.lanePathDamage(v, pt(500, 500));
        double clear = move.lanePathDamage(view(crowd(), 500, 900), pt(520, 900));
        assertTrue(along > 0, "along: " + along);
        assertEquals(0.0, clear, 1e-9);
    }

    @Test
    @DisplayName("MMOVE-38: the lane price is off by default, so the melee mover plays as before")
    void offByDefault() {
        assertFalse(MinimumRiskMovement.LANE_PATH);
    }

    @Test
    @Tag("MMOVE-40")
    @DisplayName("MMOVE-40: the spread rerank set is off by default")
    void poolOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_POOL);
    }

    @Test
    @Tag("MMOVE-39")
    @DisplayName("MMOVE-39: the gun-ready lane timing is off by default")
    void readyOffByDefault() {
        assertFalse(MinimumRiskMovement.LANE_PATH_READY);
    }
}
