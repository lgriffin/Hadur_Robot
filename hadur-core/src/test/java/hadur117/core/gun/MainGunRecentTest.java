package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-47: a neighbour's weight on a heavy shot halves every half-life of rounds. */
class MainGunRecentTest {

    @Test
    @Tag("GUN-47")
    @DisplayName("a sample from this round counts in full, one half-life older counts half, two a quarter")
    void halvesPerHalfLife() {
        assertEquals(1.0, MainGun.recency(10, 10, 4), 1e-12);
        assertEquals(0.5, MainGun.recency(10, 6, 4), 1e-12);
        assertEquals(0.25, MainGun.recency(10, 2, 4), 1e-12);
    }

    @Test
    @Tag("GUN-47")
    @DisplayName("a sample from a later round than the wave is not weighted above 1")
    void neverAboveOne() {
        assertEquals(1.0, MainGun.recency(3, 5, 4), 1e-12);
    }
}
