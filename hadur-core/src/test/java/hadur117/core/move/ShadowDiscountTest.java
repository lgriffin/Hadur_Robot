package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-102: the certain-shadow discount on a surf option's price. */
class ShadowDiscountTest {

    @Test
    @Tag("MOVE-102")
    @DisplayName("the price is discounted by exp(-k cover^2), cover held to [0, 1], none at k 0 or cover 0")
    void discount() {
        assertEquals(0.4, ShadowDiscount.apply(0.4, 0, 0.95), 1e-12);
        assertEquals(0.4, ShadowDiscount.apply(0.4, 0.7, 0), 1e-12);
        assertEquals(0.4 * Math.exp(-0.95 * 0.36), ShadowDiscount.apply(0.4, 0.6, 0.95), 1e-12);
        assertEquals(0.4 * Math.exp(-0.95), ShadowDiscount.apply(0.4, 3, 0.95), 1e-12);
        assertEquals(0.4, ShadowDiscount.apply(0.4, -1, 0.95), 1e-12);
    }

    @Test
    @Tag("MOVE-102")
    @DisplayName("at equal cover the discount keeps the price order; more cover can overturn it")
    void order() {
        assertTrue(ShadowDiscount.apply(0.3, 0.2, 0.95) < ShadowDiscount.apply(0.5, 0.2, 0.95));
        assertTrue(ShadowDiscount.apply(0.5, 1.0, 0.95) < ShadowDiscount.apply(0.3, 0, 0.95));
    }
}
