package hadur117.ref;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.ref.utils.TreeCap;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

/** REF-22: the reference drive's subsystems are built before the battle's first turn. */
@Tag("REF-22")
class RefDrivePrepareTest {

    /** A robot off the engine: the battle facts the subsystems read when they are built. */
    private static class FieldRobot extends AdvancedRobot {
        @Override
        public double getBattleFieldWidth() {
            return 800;
        }

        @Override
        public double getBattleFieldHeight() {
            return 600;
        }

        @Override
        public double getGunCoolingRate() {
            return 0.1;
        }

        @Override
        public int getRoundNum() {
            return 0;
        }

        @Override
        public int getOthers() {
            return 1;
        }

        @Override
        public long getTime() {
            return 0;
        }
    }

    /** A robot with no battle facts: every getter fails, as on a robot the engine has not started. */
    private static class NoFieldRobot extends AdvancedRobot {
        @Override
        public double getBattleFieldWidth() {
            throw new IllegalStateException("no battle");
        }
    }

    @AfterEach
    void drop() {
        TreeCap.set(0);
        TreeCap.setAim(0);
        RefDrive.setActive(false);
        RefDrive.prepare(new NoFieldRobot());
    }

    @Test
    @DisplayName("prepare builds the subsystems, and they wait while no opponent has been scanned")
    void builtAheadAndKeptUntilTheFirstScan() {
        AdvancedRobot bot = new FieldRobot();
        RefDrive.setActive(false);
        RefDrive.prepare(bot);
        assertTrue(RefDrive.prepared(), "built before the first turn");
        RefDrive.turn(bot);
        RefDrive.turn(bot);
        assertTrue(RefDrive.prepared(), "no scan yet: the opponent is not known, so they are kept");
    }

    @Test
    @DisplayName("an opponent with no reference line lets them go at its first scan")
    void releasedForAnOpponentWithNoLine() {
        AdvancedRobot bot = new FieldRobot();
        RefDrive.setActive(false);
        RefDrive.prepare(bot);
        RefDrive.onScanned(new ScannedRobotEvent("sample.Enemy", 100, 0, 300, 0, 0, false));
        RefDrive.turn(bot);
        assertFalse(RefDrive.prepared(), "let go once a scan shows the drive is off");
    }

    @Test
    @DisplayName("a set built under another tree cap than the opponent's is let go on its first turn")
    void releasedWhenTheOpponentsTreeCapDiffers() {
        AdvancedRobot bot = new FieldRobot();
        TreeCap.set(0);
        RefDrive.prepare(bot);
        RefDrive.onScanned(new ScannedRobotEvent("sample.Enemy", 100, 0, 300, 0, 0, false));
        TreeCap.set(5000);
        RefDrive.setActive(true);
        assertTrue(RefDrive.prepared(), "still waiting before the drive's first turn");
        try {
            RefDrive.turn(bot);
        } catch (RuntimeException | Error offEngine) {
            // The stub robot cannot play a turn; the hand-over is decided before the turn's own work.
        }
        assertFalse(RefDrive.prepared(), "not kept as a spare once the drive has taken or dropped it");
        assertEquals(5000, RefDrive.builtCap(), "the drive's set was made under this opponent's cap");
    }

    @Test
    @DisplayName("REF-34: a set built under another aim memory than the opponent's is let go on its first turn")
    void releasedWhenTheOpponentsAimMemoryDiffers() {
        AdvancedRobot bot = new FieldRobot();
        TreeCap.setAim(0);
        RefDrive.prepare(bot);
        RefDrive.onScanned(new ScannedRobotEvent("sample.Enemy", 100, 0, 300, 0, 0, false));
        TreeCap.setAim(250000);
        RefDrive.setActive(true);
        try {
            RefDrive.turn(bot);
        } catch (RuntimeException | Error offEngine) {
            // The stub robot cannot play a turn; the hand-over is decided before the turn's own work.
        }
        assertFalse(RefDrive.prepared(), "not kept as a spare once the drive has taken or dropped it");
        assertEquals(250000, RefDrive.builtAim(), "the drive's set was made under this opponent's aim memory");
    }

    @Test
    @DisplayName("a build that fails leaves nothing behind, so the first scanned turn builds as before")
    void failedBuildLeavesNothing() {
        RefDrive.prepare(new FieldRobot());
        RefDrive.prepare(new NoFieldRobot());
        assertFalse(RefDrive.prepared(), "nothing half built is kept");
    }

    @Test
    @Tag("REF-33")
    @DisplayName("on a lean tick Hadur's own shot is taken into the ported state, and with no shot nothing is")
    void leanTickRegistersTheShieldsShot() {
        AdvancedRobot bot = new FieldRobot();
        RefDrive.prepare(bot);
        RefDrive.setActive(true);
        int before = RefDrive.registeredShots();
        RefDrive.leanShot();
        assertEquals(before, RefDrive.registeredShots(), "no shot ordered, none registered");
        RefDrive.shotFired(5, 100, 100, 1.0, 1.0);
        try {
            RefDrive.leanShot();
        } catch (RuntimeException noState) {
            // The stub has played no scan, so the ported state is empty; the shot was taken before it failed.
        }
        assertEquals(before + 1, RefDrive.registeredShots(), "the shot ordered this tick is registered");
    }
}
