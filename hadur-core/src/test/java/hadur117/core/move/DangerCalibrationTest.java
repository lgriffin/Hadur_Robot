package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.shieldmode.ShieldList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-102: the fitted price recalibration and its shadow discount. */
class DangerCalibrationTest {

    private static final List<String> TABLE = List.of("0.16 0.08", "0 0.03", "0.05 0.12");

    @Test
    @Tag("MOVE-102")
    @DisplayName("a price takes the hit rate of the band it falls in, rows in any order, the end bands open")
    void bands() {
        DangerCalibration c = DangerCalibration.parse(TABLE);
        assertNotNull(c);
        assertEquals(3, c.bands());
        assertEquals(0.03, c.rate(-1), 1e-12);
        assertEquals(0.03, c.rate(0.049), 1e-12);
        assertEquals(0.12, c.rate(0.05), 1e-12);
        assertEquals(0.08, c.rate(0.5), 1e-12);
        assertEquals(0.08, c.rate(99), 1e-12);
    }

    @Test
    @Tag("MOVE-102")
    @DisplayName("the calibrated value need not follow the raw price: a dearer price can rate cheaper")
    void notMonotone() {
        DangerCalibration c = DangerCalibration.parse(TABLE);
        assertTrue(c.value(1.0, 0, 0.95) < c.value(0.1, 0, 0.95));
    }

    @Test
    @Tag("MOVE-102")
    @DisplayName("certain shadow cover discounts the value by exp(-k cover^2), cover held to [0, 1]")
    void shadowDiscount() {
        DangerCalibration c = DangerCalibration.parse(TABLE);
        assertEquals(0.12, c.value(0.1, 0, 0.95), 1e-12);
        assertEquals(0.12 * Math.exp(-0.95 * 0.25), c.value(0.1, 0.5, 0.95), 1e-12);
        assertEquals(0.12 * Math.exp(-0.95), c.value(0.1, 3, 0.95), 1e-12);
        assertEquals(0.12, c.value(0.1, 0.7, 0), 1e-12);
    }

    @Test
    @Tag("MOVE-102")
    @DisplayName("mov.cal=2's discount keeps the raw price and its order at equal cover")
    void rawDiscount() {
        assertEquals(0.4, DangerCalibration.discount(0.4, 0, 0.95), 1e-12);
        assertEquals(0.4 * Math.exp(-0.95 * 0.36), DangerCalibration.discount(0.4, 0.6, 0.95), 1e-12);
        assertTrue(DangerCalibration.discount(0.3, 0.2, 0.95) < DangerCalibration.discount(0.5, 0.2, 0.95));
    }

    @Test
    @Tag("MOVE-102")
    @DisplayName("no rows or only malformed rows give no table, so the knob stays off")
    void unusable() {
        assertNull(DangerCalibration.parse(null));
        assertNull(DangerCalibration.parse(List.of()));
        assertNull(DangerCalibration.parse(List.of("x 1", "0.1", "0.2 -1", "0.3 NaN")));
        assertEquals(1, DangerCalibration.parse(List.of("x 1", "0.2 0.1")).bands());
    }

    @Test
    @Tag("MOVE-102")
    @DisplayName("the mode table's danger-cal rows reach the list's price table; a list without them has none")
    void throughShieldList() {
        ShieldList list = ShieldList.parse(List.of(
            ShieldList.DANGER_CAL_PREFIX + " 0 0.03", ShieldList.DANGER_CAL_PREFIX + "  0.05   0.12"));
        assertNotNull(list.priceCalibration());
        assertEquals(2, list.priceCalibration().bands());
        assertEquals(0.12, list.priceCalibration().rate(0.07), 1e-12);
        assertNull(ShieldList.parse(List.of(ShieldList.CONFIG_PREFIX + " mov.cal=1 a.B")).priceCalibration());
    }
}
