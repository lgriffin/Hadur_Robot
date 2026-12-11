package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.MovementPredictor;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MOVE-103: the clustered heavy-hit monitor. */
class LockMonitorTest {
    @Test
    @Tag("MOVE-103")
    void tripsOnEnoughHeavyHitsInsideTheHold() {
        LockMonitor m = new LockMonitor(2, 100);
        m.hit(10, 2.0);
        assertFalse(m.tripped(20));
        m.hit(60, 1.5);
        assertTrue(m.tripped(70));
        assertTrue(m.tripped(110));
        assertFalse(m.tripped(111));
    }

    @Test
    @Tag("MOVE-103")
    void lightBulletsDoNotCount() {
        LockMonitor m = new LockMonitor(1, 100);
        m.hit(10, 1.4);
        assertFalse(m.tripped(20));
    }

    @Test
    @Tag("MOVE-103")
    void resetForgetsTheRound() {
        LockMonitor m = new LockMonitor(1, 100);
        m.hit(10, 3.0);
        m.reset();
        assertFalse(m.tripped(20));
    }

    @Test
    @Tag("MOVE-103")
    void offSwitchOfTheControllerNeverTrips() {
        MoveController c = new MoveController(InterceptViewsTest.FIELD, new MovementPredictor(InterceptViewsTest.FIELD));
        c.setLockBreak(0, 150);
        c.lockHit(5, 3.0);
        c.lockTick(10, false);
        assertFalse(c.lockTripped());
        c.setLockBreak(1, 150);
        c.lockHit(5, 3.0);
        assertTrue(c.lockTripped());
    }
}
