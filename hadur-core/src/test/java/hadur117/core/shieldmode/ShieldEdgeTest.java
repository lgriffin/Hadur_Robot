package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-52: a config line's {@code shd.edge=M} lets shield mode, when no plan exists under the
 * half-diagonal contact bound, plan again with the meeting allowed up to the body box edge along the
 * bullet line plus M px. The opponent stands still straight north of us and fires one power 3 bullet.
 */
class ShieldEdgeTest {

    private static final double MY_X = 400, MY_Y = 100;

    private final List<String> records = new ArrayList<>();
    private ShieldMode mode;

    private void mode(String config) {
        List<String> lines = new ArrayList<>(List.of("list.Target"));
        if (config != null) lines.add("config: " + config);
        mode = new ShieldMode(ShieldList.parse(lines), records::add, 35, ShieldDesign.parse("stay"));
    }

    /** The power of the first shield shot fired at a power 3 bullet from {@code gap} px, or 0. */
    double shieldShot(double gap) {
        double ey = MY_Y + gap;
        double x = MY_X;
        double gun = 0;
        for (long t = 1; t <= 45; t++) {
            if (t == 30) mode.onEnemyShot(30, 3.0);
            mode.onScan("list.Target 1.0", t, x, MY_Y, Math.PI / 2, 0, MY_X, ey, Math.PI, 0);
            ShieldMode.Command c = mode.tick(new ShieldMode.Situation(t, x, MY_Y, Math.PI / 2, gun, 0,
                0.1, 100, MY_X, ey, 100, 0, 1.9, false, true, 800, 600));
            if (c == null) continue;
            if (t > 30 && c.firePower > 0 && !c.attack) return c.firePower;
            gun += c.gunTurn;
            x += c.ahead;
        }
        return 0;
    }

    @Test
    @Tag("SHIELD-52")
    @DisplayName("SHIELD-52: a bullet from 56 px gets no shield shot without the line and a 0.1 shot with it")
    void closeBulletShielded() {
        mode(null);
        assertEquals(0, shieldShot(56), 0, "the half-diagonal bound leaves no meeting turn");
        mode("shd.edge=0.5 list.Target");
        assertEquals(0.1, shieldShot(56), 1e-9, "the body-edge bound keeps one");
    }

    @Test
    @Tag("SHIELD-52")
    @DisplayName("SHIELD-52: farther bullets are shielded as before")
    void farBulletsUnchanged() {
        for (double gap : new double[] {70, 300}) {
            mode(null);
            double plain = shieldShot(gap);
            mode("shd.edge=0.5 list.Target");
            assertEquals(plain, shieldShot(gap), 1e-9, "gap " + gap);
            assertTrue(plain > 0);
        }
    }

    @Test
    @Tag("SHIELD-52")
    @DisplayName("SHIELD-52: the edge bound is the box edge along the line plus the margin, never past the half diagonal")
    void edgeBound() {
        // Straight north, 56 px, power 3 (11 px a tick): edge 18.5 px leaves 37.5 px = 4 turns; half diagonal 3.
        assertEquals(30 + 4 - 1, ShieldGeometry.lastTurnBeforeEdge(400, 156, 30, 11, 400, 100, Math.PI, 0.5));
        assertEquals(30 + 3 - 1, ShieldGeometry.lastTurnBeforeContact(400, 156, 30, 11, 400, 100));
        // On the diagonal the edge is the half diagonal, and a big margin cannot pass it.
        double d = 100;
        double ox = 400 + d / Math.sqrt(2), oy = 100 + d / Math.sqrt(2);
        double toUs = ShieldGeometry.bearing(ox, oy, 400, 100);
        assertEquals(ShieldGeometry.lastTurnBeforeContact(ox, oy, 30, 11, 400, 100),
            ShieldGeometry.lastTurnBeforeEdge(ox, oy, 30, 11, 400, 100, toUs, 7.5));
        // An off-centre line clips the box corner sooner than the centre line meets its edge.
        double ex = 340, ey = 100 + 103.923;
        double centre = ShieldGeometry.bearing(ex, ey, 400, 100);
        double off = centre - Math.toRadians(3);
        assertTrue(ShieldGeometry.lastTurnBeforeEdge(ex, ey, 0, 14, 400, 100, off, 0)
            <= ShieldGeometry.lastTurnBeforeEdge(ex, ey, 0, 14, 400, 100, centre, 0));
        // A line that misses the box falls back to the half-diagonal bound.
        assertEquals(ShieldGeometry.lastTurnBeforeContact(400, 156, 30, 11, 400, 100),
            ShieldGeometry.lastTurnBeforeEdge(400, 156, 30, 11, 400, 100, Math.PI / 2, 0.5));
    }
}
