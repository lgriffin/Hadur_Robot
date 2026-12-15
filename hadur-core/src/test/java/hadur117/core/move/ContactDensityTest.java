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
}
