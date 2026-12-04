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
        r.configure(300, 90);
        assertTrue(r.update(290));
    }

    @Test
    @Tag("RAM-26")
    @DisplayName("lap coordinates round-trip, grow clockwise, and the lap lies inside the walls by the inset")
    void lap() {
        RamRun r = new RamRun(FIELD);
        assertEquals(2080.0, r.perimeter(), 1e-9);
        for (double s = 0; s < 2080; s += 37) {
            Point2D.Double p = r.at(s);
            assertTrue(p.x >= 90 - 1e-9 && p.x <= 710 + 1e-9 && p.y >= 90 - 1e-9 && p.y <= 510 + 1e-9, "inside at " + s);
            assertEquals(s, r.project(p), 1e-6, "round trip at " + s);
        }
        assertEquals(r.at(0).x, r.at(2080).x, 1e-9, "wraps");
        assertEquals(510.0, r.at(420 + 100).y, 1e-9, "top edge after the left side");
        assertEquals(710.0, r.at(420 + 620 + 50).x, 1e-9, "right edge after the top");
    }

    @Test
    @Tag("RAM-26")
    @DisplayName("on entry it takes the way whose point is farther from the charger, and keeps it")
    void directionChosenAndKept() {
        RamRun r = new RamRun(FIELD);
        r.initRound();
        // On the bottom edge at x=400, the charger to the west: east (counter-clockwise: bottom edge runs west to east) is away.
        Point2D.Double me = new Point2D.Double(400, 90);
        Point2D.Double west = new Point2D.Double(300, 90);
        Point2D.Double t = r.target(me, west);
        assertTrue(t.x > 400, "runs east, away from a charger in the west: " + t);
        // The charger moves round to the east side but is still behind-ish: no flip while it is not cornering us.
        Point2D.Double t2 = r.target(new Point2D.Double(450, 90), new Point2D.Double(340, 90));
        assertTrue(t2.x > 450, "keeps the way");
    }

    @Test
    @Tag("RAM-26")
    @DisplayName("it turns round only when the charger is nearer the point ahead, inside 160 px, and not twice within 30 ticks")
    void flipsOnlyWhenCornered() {
        RamRun r = new RamRun(FIELD);
        r.initRound();
        Point2D.Double me = new Point2D.Double(400, 90);
        r.target(me, new Point2D.Double(300, 90));
        // Charger now ahead of us on the east side, 100 px away, nearer the point ahead than we are; hold has not run out.
        Point2D.Double ahead = new Point2D.Double(500, 90);
        Point2D.Double t = r.target(me, ahead);
        assertTrue(t.x > 400, "still the same way inside the hold");
        for (int i = 0; i < 30; i++) r.target(me, new Point2D.Double(300, 90));
        t = r.target(me, ahead);
        assertTrue(t.x < 400, "turned round once the hold ran out: " + t);
        // A far charger never turns it.
        r.initRound();
        r.target(me, new Point2D.Double(300, 90));
        for (int i = 0; i < 40; i++) r.target(me, new Point2D.Double(700, 500));
        assertTrue(r.target(me, new Point2D.Double(700, 500)).x > 400);
    }
}
