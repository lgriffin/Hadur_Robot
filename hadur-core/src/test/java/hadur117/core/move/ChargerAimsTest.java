package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import hadur117.core.shieldmode.Knob;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** RAM-42: a charger's close shots priced by its plain aims. */
class ChargerAimsTest {

    /** A shot from 100 px below us while we drive east at 8: head-on is 0, linear well to the east of it. */
    private static Wave shot(double gap) {
        Wave w = PlanPublishTest.firingWave(new Point2D.Double(400, 300 - gap), new Point2D.Double(400, 300));
        double[] s = {400, 300, Math.PI / 2, 8, 0, 8, 400, 300 - gap, 0};
        w.aimStates = new double[][] {s, s, s};
        return w;
    }

    @Test
    @Tag("RAM-42")
    @DisplayName("before any bullet head-on and linear weigh alike, and a path between the two lines is cheaper than one on either")
    void stepsOffBothLines() {
        ChargerAims aims = new ChargerAims();
        Wave w = shot(100);
        double lin = w.simpleAims()[hadur117.core.physics.SimpleAims.TYPES + hadur117.core.physics.SimpleAims.LINEAR];
        double half = 0.1;
        double headOn = aims.mass(w, -half, half, 0);
        double linear = aims.mass(w, lin - half, lin + half, 0);
        double off = aims.mass(w, -lin - half, -lin + half, 0);
        assertTrue(lin > 0.3, "linear " + lin);
        assertEquals(headOn, linear, 0.15);
        assertTrue(off < 0.02 && headOn > 0.25, off + " / " + headOn);
    }

    @Test
    @Tag("RAM-42")
    @DisplayName("bullets seen on the linear line move the price there; one no aim explains, and a far one, change nothing")
    void learns() {
        ChargerAims aims = new ChargerAims();
        Wave w = shot(100);
        double lin = w.simpleAims()[hadur117.core.physics.SimpleAims.TYPES + hadur117.core.physics.SimpleAims.LINEAR];
        double before = aims.mass(w, -0.1, 0.1, 0);
        aims.onBullet(w, -1.0);
        aims.onBullet(shot(280), lin);
        assertEquals(before, aims.mass(w, -0.1, 0.1, 0), 0);
        for (int i = 0; i < 20; i++) aims.onBullet(w, lin);
        assertTrue(aims.mass(w, -0.1, 0.1, 0) < before / 3);
        assertTrue(aims.mass(w, lin - 0.1, lin + 0.1, 0) > 0.6);
    }

    @Test
    @Tag("RAM-42")
    @DisplayName("a quarter of the price stays with the crowd; a far wave or one with no aims is the crowd's alone")
    void leavesTheRestToTheCrowd() {
        ChargerAims aims = new ChargerAims();
        assertEquals(ChargerAims.REST, aims.mass(shot(100), 2.0, 2.2, 1.0), 1e-3);
        assertFalse(ChargerAims.close(shot(280)));
        assertFalse(ChargerAims.close(PlanPublishTest.firingWave(new Point2D.Double(400, 200), new Point2D.Double(400, 300))));
    }

    @Test
    @Tag("RAM-42")
    @DisplayName("mov.ram-aims is 0 or 1, and the aims are kept only while it is on")
    void knob() {
        assertEquals(Knob.MOV_RAM_AIMS, Knob.of("mov.ram-aims"));
        assertTrue(Knob.MOV_RAM_AIMS.accepts(1));
        assertFalse(Knob.MOV_RAM_AIMS.accepts(2));
        MoveController moves = PlanPublishTest.moveController();
        assertNull(moves.chargerAims());
        moves.setChargerAims(true);
        assertNotNull(moves.chargerAims());
        moves.setChargerAims(false);
        assertNull(moves.chargerAims());
    }
}
