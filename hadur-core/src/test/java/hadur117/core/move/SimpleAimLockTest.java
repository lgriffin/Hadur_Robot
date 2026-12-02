package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.SimpleAims;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SimpleAimLockTest {

    /** A wave's aims with the linear aim one tick back at {@code linear} and the rest unknown. */
    static double[] aims(double linear) {
        double[] a = new double[SimpleAims.COUNT];
        Arrays.fill(a, Double.NaN);
        a[SimpleAims.TYPES + SimpleAims.LINEAR] = linear;
        return a;
    }

    @Test
    @Tag("MOVE-91")
    @DisplayName("a match is a simple aim within a robot's half width of the bullet at the wave's distance")
    void match() {
        assertTrue(SimpleAimLock.matches(aims(1.00), 1.03, 400));
        assertFalse(SimpleAimLock.matches(aims(1.00), 1.10, 400));
        // Close in the half width spans more angle.
        assertTrue(SimpleAimLock.matches(aims(1.00), 1.10, 100));
        // Across the compass's seam.
        assertTrue(SimpleAimLock.matches(aims(2 * Math.PI - 0.01), 0.01, 300));
    }

    @Test
    @Tag("MOVE-91")
    @DisplayName("the lock closes once 40% of 3 or more bullets match, and then holds")
    void locks() {
        SimpleAimLock lock = new SimpleAimLock();
        lock.observe(aims(1.0), 1.0, 300);
        lock.observe(aims(1.0), 2.0, 300);
        assertFalse(lock.locked(), "two read");
        lock.observe(aims(1.0), 2.0, 300);
        assertFalse(lock.locked(), "1 of 3");
        lock.observe(aims(1.0), 1.0, 300);
        lock.observe(aims(1.0), 2.0, 300);
        assertTrue(lock.locked(), "2 of 5");
        lock.observe(aims(1.0), 2.0, 300);
        assertTrue(lock.locked(), "holds");
    }

    @Test
    @Tag("MOVE-91")
    @DisplayName("a learning gun's bullets, mostly off the simple aims, never lock")
    void learner() {
        SimpleAimLock lock = new SimpleAimLock();
        for (int i = 0; i < 40; i++) lock.observe(aims(1.0), i % 5 == 4 ? 1.0 : 1.5, 300);
        assertFalse(lock.locked());
        lock.observe(null, 1.0, 300);
        assertTrue(lock.read() == 40);
    }

    @Test
    @Tag("MOVE-91")
    @DisplayName("the lock acts only against an opponent we lead threefold in bullet damage")
    void dominance() {
        assertTrue(SimpleAimLock.dominant(300, 100));
        assertFalse(SimpleAimLock.dominant(299, 100));
        assertFalse(SimpleAimLock.dominant(300, 0));
        assertFalse(SimpleAimLock.dominant(120, 10), "too early to tell");
    }
}
