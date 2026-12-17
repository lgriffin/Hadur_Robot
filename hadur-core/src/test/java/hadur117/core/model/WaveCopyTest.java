package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.GunCopy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** COPY-2: a wave carries the bearing the bred copy fires. */
class WaveCopyTest {

    @Test
    @Tag("COPY-2")
    @DisplayName("with no mimic, a wave's pattern angle is the copy's aim from the wave's scan; with neither it is NaN")
    void copyAngle() {
        Wave w = new Wave();
        assertTrue(Double.isNaN(w.patternAngle()));
        GunCopy c = GunCopy.parse(
            "hist;ticks=1;bins=31;s_lat=1;s_dist=1;d_max=900;s_accel=1;s_since=1;s_wall=1;roll=0.0;smooth=1;lag=0", 800, 600);
        c.observe(0, 400, 100, 0, 0, 400, 500, 0);
        w.gunCopy = c;
        w.copyIndex = 0;
        w.setBulletPower(2.0);
        assertEquals(c.aim(0, 2.0), w.patternAngle(), 1e-12);
        assertEquals(c.aim(0, 2.0), w.patternAngle(), 1e-12, "cached");
    }

    @Test
    @Tag("COPY-4")
    @DisplayName("a wave carries the pass copy's runner-up aim and its share; without the gene there is none")
    void copyAlt() {
        Wave none = new Wave();
        assertTrue(Double.isNaN(none.patternAlt()));
        assertEquals(0, none.patternAltShare(), 0);
        GunCopy c = GunCopy.parse("pass;k=100;near=11;lag=1;alt=1", 800, 600);
        double ang = 0, v = 0;
        int want = 1;
        for (int i = 0; i < 900; i++) {
            if (i % 37 == 0 && i > 0) want = -want;
            v = Math.max(-8, Math.min(8, v + want));
            ang += v / 200;
            c.observe(0, 400 + 200 * Math.sin(ang), 300 + 200 * Math.cos(ang), ang + Math.PI / 2, v, 400, 300, 0);
            if (i % 15 == 0) c.shot(i, 0.1);
        }
        Wave w = new Wave();
        w.gunCopy = c;
        w.copyIndex = c.size() - 1;
        w.setBulletPower(0.1);
        double aim = w.patternAngle();
        assertEquals(c.aim(c.size() - 1, 0.1), aim, 1e-12);
        assertEquals(c.altShare(), w.patternAltShare(), 0);
        assertEquals(Double.isNaN(c.altAim()), Double.isNaN(w.patternAlt()));
        assertEquals(c.altAims().length, w.patternAlts().length);
        assertEquals(c.altShares().length, w.patternAltShares().length);
        assertEquals(0, none.patternAlts().length);
        assertEquals(0, none.patternAltShares().length);
    }
}
