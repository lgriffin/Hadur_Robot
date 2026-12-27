package hadur117.ref.game;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("REF-30")
@DisplayName("REF-30: a shot on a slow step into the wall")
class SlowStepWallShotTest {

    @Test
    @DisplayName("REF-30: from 1.96 px/tick a drop of 3.43 is 0.48 of wall damage and a 2.95 shot")
    void stepShot() {
        assertEquals(0.48, GameState.slowStepWallDamage(1.96, 0, 2, 3.43), 1e-9);
    }

    @Test
    @DisplayName("REF-30: a drop of a full shot or less, a stop away from the wall, or a faster stop is not read this way")
    void otherStops() {
        assertEquals(0, GameState.slowStepWallDamage(1.96, 0, 2, 2.95), 0);
        assertEquals(0, GameState.slowStepWallDamage(1.96, 0, 40, 3.43), 0);
        assertEquals(0, GameState.slowStepWallDamage(4, 0, 2, 3.43), 0);
        assertEquals(0, GameState.slowStepWallDamage(1.96, 1, 2, 3.43), 0);
    }

    @Test
    @DisplayName("REF-30: a drop too large for any step and shot stays unexplained")
    void tooLarge() {
        assertEquals(0, GameState.slowStepWallDamage(1.0, 0, 2, 3.6), 0);
    }
}
