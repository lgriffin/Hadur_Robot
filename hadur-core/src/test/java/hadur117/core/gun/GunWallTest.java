package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-62: the main gun's wall-distance feature. */
class GunWallTest {

    @Test
    @Tag("GUN-62")
    @DisplayName("without gun.wall the main key has ten features; with it an eleventh, the wall distance, at the weight")
    void wallFeature() {
        Wave w = GunOpeningTest.wave();
        GunFormula plain = new GunFormula(1);
        GunFormula walled = new GunFormula(1, 6, GunOpeningTest.FIELD);
        assertEquals(10, plain.dataPointFromWave(w, true).length);
        assertEquals(10, plain.weights.length);
        assertEquals(10, new GunFormula(1, 0, GunOpeningTest.FIELD).weights.length);
        double[] p = walled.dataPointFromWave(w, true);
        assertEquals(11, p.length);
        assertEquals(11, walled.weights.length);
        assertEquals(6.0, walled.weights[10]);
        assertTrue(p[10] >= 0.0 && p[10] <= 1.0, "feature " + p[10]);
        for (int i = 0; i < 10; i++) assertEquals(plain.dataPointFromWave(w, true)[i], p[i], 1e-12);
    }

    @Test
    @Tag("GUN-62")
    @DisplayName("a gun controller with gun.wall set makes the main view with the extra feature in a duel, and not in a melee")
    void duelOnly() {
        GunController duel = new GunController(GunOpeningTest.FIELD, 1);
        duel.setMainWall(6);
        assertEquals(11, duel.getOrCreateViews("a").get(MainGun.viewName()).formula.weights.length);
        GunController melee = new GunController(GunOpeningTest.FIELD, 3);
        melee.setMainWall(6);
        assertEquals(10, melee.getOrCreateViews("a").get(MainGun.viewName()).formula.weights.length);
        GunController off = new GunController(GunOpeningTest.FIELD, 1);
        assertEquals(10, off.getOrCreateViews("a").get(MainGun.viewName()).formula.weights.length);
    }
}
