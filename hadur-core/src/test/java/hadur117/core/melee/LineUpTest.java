package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.*;
import static org.junit.jupiter.api.Assertions.*;

import hadur117.core.world.EnemyTracker;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MMOVE-32: the line-up, scored at a candidate point. */
@Tag("MMOVE-32")
class LineUpTest {

    private final MinimumRiskMovement move = new MinimumRiskMovement(field(1000, 1000));

    private MinimumRiskMovement.View view(EnemyTracker tracker) {
        return new MinimumRiskMovement.View(pt(100, 100), 100, 10, 2, tracker.alive(), List.of(),
            MeleeStrategy.Plan.normal());
    }

    @Test
    @DisplayName("MMOVE-32: a point that sees the two enemies in one direction pays less than one between them")
    void lineUpPaysLess() {
        EnemyTracker tracker = new EnemyTracker();
        scan(tracker, "a", 500, 500, 100, 10);
        scan(tracker, "b", 700, 500, 100, 10);
        MinimumRiskMovement.View v = view(tracker);
        double behind = move.lineUpRisk(pt(100, 500), v);
        double between = move.lineUpRisk(pt(600, 500), v);
        assertTrue(behind < 0.01, "behind: " + behind);
        assertTrue(between > 0.9, "between: " + between);
    }

    @Test
    @DisplayName("MMOVE-32: with three opponents alive the term is zero")
    void onlyWithTwoLeft() {
        EnemyTracker tracker = new EnemyTracker();
        scan(tracker, "a", 500, 500, 100, 10);
        scan(tracker, "b", 700, 500, 100, 10);
        scan(tracker, "c", 300, 800, 100, 10);
        assertEquals(0.0, move.lineUpRisk(pt(600, 500), view(tracker)), 0.0);
    }

    @Test
    @DisplayName("MMOVE-32: a living opponent at zero energy still counts, and the term scores only with two left off a team")
    void disabledOpponentAndGate() {
        EnemyTracker tracker = new EnemyTracker();
        scan(tracker, "a", 500, 500, 0, 10);
        scan(tracker, "b", 700, 500, 100, 10);
        assertTrue(move.lineUpRisk(pt(600, 500), view(tracker)) > 0.9);
        assertTrue(MinimumRiskMovement.lineUpApplies(true, 2, false));
        assertFalse(MinimumRiskMovement.lineUpApplies(true, 3, false));
        assertFalse(MinimumRiskMovement.lineUpApplies(true, 2, true));
        assertFalse(MinimumRiskMovement.lineUpApplies(false, 2, false));
    }

    @Test
    @DisplayName("MMOVE-32: the line-up is off by default, so the melee mover plays as before")
    void offByDefault() {
        assertFalse(MinimumRiskMovement.LINE_UP);
    }
}
