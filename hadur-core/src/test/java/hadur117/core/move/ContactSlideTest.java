package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ContactSlideTest {
    static final BattleField FIELD = new BattleField(800, 600);

    static double offAway(Point2D.Double me, Point2D.Double enemy, double heading) {
        return Math.abs(Angles.normalRelativeAngle(heading - DiaUtils.absoluteBearing(enemy, me)));
    }

    @Test
    @Tag("MOVE-78")
    @DisplayName("the latch starts inside 50 px and ends past 80 px")
    void latch() {
        ContactSlide s = new ContactSlide(FIELD);
        assertFalse(s.update(60));
        assertTrue(s.update(45));
        assertTrue(s.update(75));
        assertFalse(s.update(85));
    }

    @Test
    @Tag("MOVE-78")
    @DisplayName("in the open the slide leaves 45-105 degrees off straight away, never straight away")
    void sideways() {
        ContactSlide s = new ContactSlide(FIELD);
        Point2D.Double me = new Point2D.Double(400, 300);
        Point2D.Double enemy = new Point2D.Double(400, 260);
        double off = offAway(me, enemy, s.heading(me, enemy));
        assertTrue(off >= Math.toRadians(44.9) && off <= Math.toRadians(105.1), "off " + Math.toDegrees(off));
    }

    @Test
    @Tag("MOVE-78")
    @DisplayName("pinned against a wall by the enemy, the slide runs along the wall, not into it")
    void alongWall() {
        ContactSlide s = new ContactSlide(FIELD);
        Point2D.Double me = new Point2D.Double(30, 300);      // left wall behind us
        Point2D.Double enemy = new Point2D.Double(72, 300);   // charger on our right
        double h = s.heading(me, enemy);
        assertTrue(s.wallRun(me, h) >= 100, "run " + s.wallRun(me, h));
        assertTrue(Math.abs(Math.cos(h)) > 0.5, "heading has a strong up or down part");
    }

    @Test
    @Tag("MOVE-78")
    @DisplayName("the side chosen on entry is kept while it still has room")
    void keepsSide() {
        ContactSlide s = new ContactSlide(FIELD);
        s.update(40);
        Point2D.Double enemy = new Point2D.Double(400, 260);
        double first = s.heading(new Point2D.Double(400, 300), enemy);
        double next = s.heading(new Point2D.Double(400 + 8 * Math.sin(first), 300 + 8 * Math.cos(first)), enemy);
        assertEquals(Math.signum(Angles.normalRelativeAngle(first - Math.PI)),
            Math.signum(Angles.normalRelativeAngle(next - Math.PI)), "same side of straight away (heading pi)");
    }
}
