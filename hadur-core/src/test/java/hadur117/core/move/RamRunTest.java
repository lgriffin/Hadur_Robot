package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class RamRunTest {
    static final BattleField FIELD = new BattleField(800, 600);

    @Test
    @Tag("RAM-26")
    @DisplayName("the run starts inside its distance and ends 60 px past it")
    void latch() {
        RamRun r = new RamRun(FIELD);
        assertFalse(r.update(210));
        assertTrue(r.update(190));
        assertTrue(r.update(250));
        assertFalse(r.update(265));
        r.configure(300, 0.92);
        assertTrue(r.update(290));
    }

    @Test
    @Tag("RAM-26")
    @DisplayName("the circle at full speed with 92% of the turn is about 125 px, and tighter with more turn")
    void radius() {
        RamRun r = new RamRun(FIELD);
        assertEquals(8.0 / (Math.toRadians(4.0) * 0.92), r.radius(), 1e-9);
        assertTrue(r.radius() > 120 && r.radius() < 130);
        r.configure(200, 1.0);
        assertTrue(r.radius() < 115);
    }

    @Test
    @Tag("RAM-26")
    @DisplayName("on entry the way is the circle that fits the field; on a tie the one keeping the charger outside")
    void entry() {
        RamRun r = new RamRun(FIELD);
        r.initRound();
        // Heading north near the right wall: a right turn puts the centre in the wall, so it turns left.
        assertEquals(-1, r.choose(new Point2D.Double(700, 300), 0.0, new Point2D.Double(700, 200)));
        r.initRound();
        assertEquals(1, r.choose(new Point2D.Double(100, 300), 0.0, new Point2D.Double(100, 200)));
        r.initRound();
        // Mid-field both circles fit: the centre farther from the charger wins (charger to the east: turn left, centre west).
        assertEquals(-1, r.choose(new Point2D.Double(400, 300), 0.0, new Point2D.Double(450, 300)));
    }

    @Test
    @Tag("RAM-26")
    @DisplayName("the way turns over only when its circle leaves the field and the other fits better, and not twice within 20 ticks")
    void turnsOverOnlyAtAWall() {
        RamRun r = new RamRun(FIELD);
        r.initRound();
        Point2D.Double enemy = new Point2D.Double(400, 300);
        assertEquals(1, r.choose(new Point2D.Double(100, 300), 0.0, enemy));
        // Mid-field the same way stays however the heading is.
        for (int i = 0; i < 40; i++) assertEquals(1, r.choose(new Point2D.Double(400, 300), 1.0 + i * 0.1, enemy));
        // Heading north at the left wall the right circle (centre east) fits, so no turn over; heading south it does not fit and the left does not either.
        assertEquals(1, r.choose(new Point2D.Double(100, 300), 0.0, enemy));
        // Heading north at the right wall: right circle leaves the field, left fits.
        assertEquals(-1, r.choose(new Point2D.Double(720, 300), 0.0, enemy));
        // Held for 20 ticks, even where the new circle would leave the field.
        assertEquals(-1, r.choose(new Point2D.Double(100, 300), Math.PI, enemy));
    }
}
