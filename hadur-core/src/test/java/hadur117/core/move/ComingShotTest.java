package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** COVER-1: the coming shot's cover as a movement term. */
class ComingShotTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 500);

    @Test
    @Tag("COVER-1")
    @DisplayName("driving ahead at a cap speeds up by 1 a tick and brakes by 2, along the heading")
    void kinematics() {
        // Heading east (pi/2): x grows.
        Point2D.Double p = ComingShot.after(new Point2D.Double(100, 100), Math.PI / 2, 0, 1, 8, 3);
        assertEquals(100 + 1 + 2 + 3, p.x, 1e-9);
        assertEquals(100, p.y, 1e-9);
        // From full speed, a cap of 0 brakes 8, 6, 4 then stops: 6 + 4 + 2 over three ticks.
        Point2D.Double q = ComingShot.after(new Point2D.Double(100, 100), Math.PI / 2, 8, 1, 0, 3);
        assertEquals(100 + 6 + 4 + 2, q.x, 1e-9);
        // Backwards (-1) runs the other way.
        Point2D.Double r = ComingShot.after(new Point2D.Double(100, 100), Math.PI / 2, -8, -1, 8, 2);
        assertEquals(100 - 16, r.x, 1e-9);
    }

    @Test
    @Tag("COVER-1")
    @DisplayName("with no plan on any wave, or no tick left, the path's own speed stands and nothing is gained")
    void nothingToCover() {
        ComingShot c = new ComingShot(0.01, 800, 600);
        ComingShot.Choice none = c.choose(new Point2D.Double(400, 100), 0, 8, 1, 8, 3,
            new Point2D.Double(400, 500), 1.9, 110, List.of());
        assertEquals(8, none.cap, 0);
        assertEquals(0, none.gain, 0);
        Wave w = BulletShadowsProperties.wave(SOURCE, 100, 2.0);
        PlanInterval plan = new PlanInterval(w, Math.PI - 0.1, Math.PI + 0.1, 0.3);
        ComingShot.Choice late = c.choose(new Point2D.Double(400, 100), 0, 8, 1, 8, 0,
            new Point2D.Double(400, 500), 1.9, 110, List.of(plan));
        assertEquals(8, late.cap, 0);
    }

    @Test
    @Tag("COVER-1")
    @DisplayName("a slower cap is taken only when its shadow stops more of the plan, and never a shift past 24 px")
    void picksCoveringPlace() {
        ComingShot c = new ComingShot(0.001, 800, 600);
        // Enemy wave from (400,500) toward us at the bottom; the plan occupies the bearing to (400,100) +- 0.06.
        Wave w = BulletShadowsProperties.wave(SOURCE, 100, 2.0);
        double mid = Math.atan2(0, -400);
        PlanInterval plan = new PlanInterval(w, mid - 0.06, mid + 0.06, 0.4);
        Point2D.Double me = new Point2D.Double(380, 100);
        double best = -1;
        for (double cap : new double[] {8, 6, 4, 2, 0}) {
            Point2D.Double place = ComingShot.after(me, Math.PI / 2, 8, 1, cap, 3);
            best = Math.max(best, c.value(place, SOURCE, 2.0, 112, List.of(plan)));
        }
        ComingShot.Choice pick = c.choose(me, Math.PI / 2, 8, 1, 8, 3, SOURCE, 2.0, 112, List.of(plan));
        assertTrue(pick.cap <= 8);
        assertTrue(pick.gain >= 0);
        Point2D.Double home = ComingShot.after(me, Math.PI / 2, 8, 1, 8, 3);
        assertTrue(pick.place.distance(home) <= ComingShot.MAX_SHIFT + 1e-9);
        // Never worse than the best of the caps tried, and nothing taken below the minimum gain.
        double base = c.value(home, SOURCE, 2.0, 112, List.of(plan));
        assertTrue(pick.gain <= best - base + 1e-9);
        ComingShot strict = new ComingShot(10, 800, 600);
        assertEquals(8, strict.choose(me, Math.PI / 2, 8, 1, 8, 3, SOURCE, 2.0, 112, List.of(plan)).cap, 0);
    }

    @Test
    @Tag("COVER-1")
    @DisplayName("somewhere along a run across the plan, braking puts the firing place under the shot line and the gain is positive")
    void somewhereItPays() {
        ComingShot c = new ComingShot(0.001, 800, 600);
        Wave w = BulletShadowsProperties.wave(SOURCE, 100, 2.0);
        double mid = Math.atan2(0, -400);
        PlanInterval plan = new PlanInterval(w, mid - 0.04, mid + 0.04, 0.4);
        // The enemy has moved 60 px sideways since it fired, so its wave's source is not on our shot line.
        Point2D.Double aim = new Point2D.Double(460, 500);
        double top = 0;
        double lowest = 8;
        for (double x = 330; x <= 400; x += 2) {
            ComingShot.Choice pick = c.choose(new Point2D.Double(x, 100), Math.PI / 2, 8, 1, 8, 3, aim, 2.0, 112,
                List.of(plan));
            top = Math.max(top, pick.gain);
            if (pick.gain > 0) lowest = Math.min(lowest, pick.cap);
        }
        assertTrue(top > 0, "a braking cap should add shadow somewhere along the run");
        assertTrue(lowest < 8);
    }
}
