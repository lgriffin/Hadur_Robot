package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GHOST-1: the wall-bump run: speed 1 to 4 over four ticks, one shot at speed 4 within two pixels of the wall. */
class GhostDriveTest {

    private static GhostDrive.Situation at(double x, double y, double heading, double velocity, double heat) {
        return new GhostDrive.Situation(x, y, heading, velocity, 100, heat, 0.1, 0, 0, 0, true, 800, 600);
    }

    @Test
    @Tag("GHOST-1")
    @DisplayName("from the start gap the run reaches speed 4 on its fifth tick, shoots 1.59 there and slows to 2")
    void runShootsAtSpeedFour() {
        GhostDrive drive = new GhostDrive();
        double y = 600 - GhostDrive.HALF - GhostDrive.START;
        double v = 0;
        GhostDrive.Command c = null;
        int shotTick = -1;
        for (int tick = 0; tick < 8; tick++) {
            c = drive.tick(at(400, y, 0, v, 0));
            if (c.firePower() > 0) {
                shotTick = tick;
                break;
            }
            v = Math.min(c.maxVelocity(), v + 1);
            y += v;
        }
        assertEquals(4, shotTick, "the shot goes on the observation after four ticks of speed");
        assertEquals(4, v, 1e-9);
        assertEquals(GhostDrive.POWER, c.firePower(), 1e-9);
        assertEquals(GhostDrive.SHOT_SPEED, c.maxVelocity(), 1e-9);
        double gap = 600 - GhostDrive.HALF - y;
        assertTrue(gap >= GhostDrive.GAP_MIN && gap <= GhostDrive.GAP_MAX, "gap " + gap);
        assertEquals(0, drive.run(), "the run ends with the shot");
    }

    @Test
    @Tag("GHOST-1")
    @DisplayName("a hot gun waits: no run starts while the gun is more than four ticks from cool")
    void hotGunWaits() {
        GhostDrive drive = new GhostDrive();
        double y = 600 - GhostDrive.HALF - GhostDrive.START;
        GhostDrive.Command c = drive.tick(at(400, y, 0, 0, 0.5));
        assertEquals(0, c.ahead(), 0.0);
        assertEquals(0, drive.run());
        c = drive.tick(at(400, y, 0, 0, 0.4));
        assertEquals(1, drive.run(), "four ticks from cool the run starts");
        assertTrue(c.ahead() > 0);
    }

    @Test
    @Tag("GHOST-1")
    @DisplayName("a robot backed to the wall backs off to the start gap, and one facing away runs in reverse")
    void backsOffAndReverses() {
        GhostDrive drive = new GhostDrive();
        // At the wall (gap 0) facing it: back off by the start gap.
        GhostDrive.Command c = drive.tick(at(400, 600 - GhostDrive.HALF, 0, 0, 1));
        assertEquals(-GhostDrive.START, c.ahead(), 1e-9);
        // Facing south at the north wall, the run is driven backwards.
        drive = new GhostDrive();
        c = drive.tick(at(400, 600 - GhostDrive.HALF - GhostDrive.START, Math.PI, 0, 0));
        assertTrue(c.ahead() < 0 && Math.abs(c.bodyTurn()) < 1e-9, "reverse run: " + c);
        // Across the field from every wall it turns to the nearest, the west one here.
        drive = new GhostDrive();
        c = drive.tick(at(60, 300, 0, 0, 0));
        assertEquals(-Math.PI / 2, c.bodyTurn(), 1e-9);
    }
}
