package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-61: the main view's point cap. */
class GunCapTest {

    private static final Point2D.Double ENEMY = GunOpeningTest.ENEMY;

    private static List<RobotState> states(Wave w) {
        List<RobotState> states = new ArrayList<>();
        long arrival = w.fireTime + (long) Math.floor(GunOpeningTest.ME.distance(ENEMY) / w.bulletSpeed());
        for (long t = arrival - 2; t <= arrival + 2; t++) {
            states.add(RobotState.newBuilder().setLocation(ENEMY).setTime(t).build());
        }
        return states;
    }

    private static int breakWaves(GunController g, int n, List<String> log) {
        g.setGateLog(log::add);
        for (int i = 0; i < n; i++) {
            Wave w = GunOpeningTest.wave();
            w.firingWave = true;
            g.onWaveBreak(w, states(w));
        }
        return g.getOrCreateViews(GunOpeningTest.wave().botName).get(MainGun.viewName()).size();
    }

    @Test
    @Tag("GUN-61")
    @DisplayName("with a cap the main view keeps at most that many points and the log shows it; without one it keeps more")
    void capsTheMainView() {
        List<String> capLog = new ArrayList<>();
        GunController capped = new GunController(GunOpeningTest.FIELD, 1);
        capped.setMainCap(40);
        int kept = breakWaves(capped, 2100, capLog);
        assertTrue(kept <= 40, "kept " + kept);
        assertTrue(capLog.stream().anyMatch(l -> l.startsWith("CAP,40,")), "the CAP line is written");

        List<String> plainLog = new ArrayList<>();
        GunController plain = new GunController(GunOpeningTest.FIELD, 1);
        assertTrue(breakWaves(plain, 2100, plainLog) > 40, "no cap: the default memory");
        assertTrue(plainLog.stream().noneMatch(l -> l.startsWith("CAP,")), "no CAP line without the cap");

        List<String> meleeLog = new ArrayList<>();
        GunController melee = new GunController(GunOpeningTest.FIELD, 3);
        melee.setMainCap(40);
        assertTrue(breakWaves(melee, 5, meleeLog) > 0 && meleeLog.stream().noneMatch(l -> l.startsWith("CAP,")),
            "the cap is for duels only");
    }
}
