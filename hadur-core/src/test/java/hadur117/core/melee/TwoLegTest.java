package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MMOVE-34: the second leg of the wave check. */
@Tag("MMOVE-34")
class TwoLegTest {

    @Test
    @DisplayName("MMOVE-34: with no waves in flight the two legs cost nothing, and the switch ships off")
    void noWavesNoDamage() {
        assertEquals(0.0, MinimumRiskMovement.legsDamage(new Point2D.Double(100, 100),
            new Point2D.Double(200, 100), new Point2D.Double(200, 240), 0, List.of()), 0.0);
        assertFalse(MinimumRiskMovement.TWO_LEG);
    }

    @Test
    @Tag("MMOVE-35")
    @DisplayName("MMOVE-35: the second-leg pricing ships off")
    void pricingShipsOff() {
        assertFalse(MinimumRiskMovement.TWO_LEG_PRICE);
    }

    @Test
    @Tag("MMOVE-36")
    @DisplayName("MMOVE-36: the driven second leg ships off")
    void drivenLegShipsOff() {
        assertFalse(MinimumRiskMovement.TWO_LEG_DRIVE);
    }

    @Test
    @Tag("MMOVE-36")
    @DisplayName("MMOVE-36: a new round forgets a pending second leg")
    void newRoundClearsPendingLeg() throws Exception {
        MinimumRiskMovement m = new MinimumRiskMovement(Fixtures.field(1000, 1000));
        java.lang.reflect.Field f = MinimumRiskMovement.class.getDeclaredField("secondLeg");
        java.lang.reflect.Field g = MinimumRiskMovement.class.getDeclaredField("firstLeg");
        f.setAccessible(true);
        g.setAccessible(true);
        f.set(m, new java.awt.geom.Point2D.Double(1, 1));
        g.set(m, new java.awt.geom.Point2D.Double(2, 2));
        m.newRound();
        org.junit.jupiter.api.Assertions.assertNull(f.get(m));
        org.junit.jupiter.api.Assertions.assertNull(g.get(m));
    }
}
