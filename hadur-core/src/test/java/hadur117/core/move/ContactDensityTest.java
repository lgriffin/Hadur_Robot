package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** RAM-35: the learned crossing density that prices the rammer escape's paths. */
class ContactDensityTest {

    @Test
    @Tag("RAM-35")
    @DisplayName("a density with no bullets read is flat and silent")
    void flatBeforeRead() {
        ContactDensity d = new ContactDensity();
        assertFalse(d.ready());
        assertEquals(1.0, d.weight(0.0, 150.0), 1e-9);
        assertEquals(1.0, d.weight(0.9, 50.0), 1e-9);
    }

    @Test
    @Tag("RAM-35")
    @DisplayName("bullets read at one guess factor make it heavier there than far from it, in its own range band only")
    void heavyWhereBulletsCrossed() {
        ContactDensity d = new ContactDensity();
        for (int i = 0; i < 12; i++) d.observe(0.4, 150.0);
        assertTrue(d.ready());
        assertTrue(d.weight(0.4, 150.0) > 1.5, "heavy at the read factor");
        assertTrue(d.weight(-0.8, 150.0) < 0.5, "light far from it");
        assertEquals(1.0, d.weight(0.4, 50.0), 1e-9, "another band is untouched");
        assertTrue(d.weight(0.4, 150.0) <= ContactDensity.CAP);
    }

    @Test
    @Tag("RAM-35")
    @DisplayName("a guess factor past the escape angle counts at the edge, and a missing one counts for nothing")
    void edgesAndGaps() {
        ContactDensity d = new ContactDensity();
        for (int i = 0; i < 8; i++) d.observe(3.0, 250.0);
        d.observe(Double.NaN, 250.0);
        assertTrue(d.ready());
        assertTrue(d.weight(1.0, 250.0) > 1.5, "clamped to the edge");
        assertTrue(d.weight(-5.0, 250.0) < 0.5, "the far edge is light");
        assertTrue(d.weight(7.0, 250.0) > 1.5, "a weight query clamps too");
    }

    @Test
    @Tag("RAM-35")
    @DisplayName("split by our lateral speed, bullets read while fast leave the slow segment flat")
    void splitBySpeed() {
        ContactDensity d = new ContactDensity(true);
        for (int i = 0; i < 12; i++) d.observe(0.3, 150.0, -6.0);
        assertTrue(d.weight(0.3, 150.0, 6.0) > 1.5, "fast segment, either direction");
        assertEquals(1.0, d.weight(0.3, 150.0, 1.0), 1e-9, "slow segment untouched");
    }
}
