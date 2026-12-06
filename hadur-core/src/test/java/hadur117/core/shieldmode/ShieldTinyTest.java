package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** SHIELD-33: shield-tiny lines name the opponents whose sub-0.1 shots shield mode builds waves for. */
class ShieldTinyTest {

    private static final double MY_X = 400;
    private static final double MY_Y = 300;

    private static ShieldMode mode(List<String> lines, String name) {
        ShieldMode mode = new ShieldMode(ShieldList.parse(lines), r -> { }, 0, ShieldDesign.NONE);
        mode.onScan(name, 1, MY_X, MY_Y, 0, 0, MY_X, MY_Y + 400, Math.PI, 0);
        return mode;
    }

    @Test
    @Tag("SHIELD-33")
    @DisplayName("a shield-tiny line matches its opponent by name alone and no other")
    void lineMatchesByName() {
        ShieldList list = ShieldList.parse(List.of("list.Target", "shield-tiny: list.Target 1.0"));
        assertTrue(list.tiny("list.Target 1.0"));
        assertTrue(list.tiny("list.Target 2.0"));
        assertFalse(list.tiny("other.Bot 1.0"));
        assertFalse(ShieldList.parse(List.of("list.Target")).tiny("list.Target 1.0"));
    }

    @Test
    @Tag("SHIELD-33")
    @DisplayName("shield mode passes sub-0.1 shots only for a shield-listed opponent with a shield-tiny line")
    void onlyListedAndTiny() {
        assertTrue(mode(List.of("list.Target", "shield-tiny: list.Target"), "list.Target 1.0").tiny());
        assertFalse(mode(List.of("list.Target"), "list.Target 1.0").tiny());
        assertFalse(mode(List.of("shield-tiny: list.Target"), "list.Target 1.0").tiny());
    }

    @Test
    @Tag("SHIELD-41")
    @DisplayName("three sub-0.1 hits switch the tiny-shot waves on for a shield-listed opponent no line names, and real shots do not")
    void tinyHitsSwitchItOn() {
        ShieldMode m = mode(List.of("list.Target"), "list.Target 1.0");
        m.tinyAuto(true);
        assertFalse(m.tiny());
        for (int i = 0; i < ShieldMode.TINY_AUTO_HITS - 1; i++) m.onHitByBullet(10 + i, 0.08, MY_X, MY_Y, 0);
        assertFalse(m.tiny(), "two are not enough");
        m.onHitByBullet(20, 0.5, MY_X, MY_Y, 0);
        m.onHitByBullet(21, 3.0, MY_X, MY_Y, 0);
        assertFalse(m.tiny(), "real shots do not count");
        m.onHitByBullet(22, 0.05, MY_X, MY_Y, 0);
        assertTrue(m.tiny(), "the third tiny hit switches it on");
    }

    @Test
    @Tag("SHIELD-41")
    @DisplayName("the count starts again against a new opponent, and an opponent off the shield list is never switched on")
    void countIsPerOpponentAndListed() {
        ShieldMode m = mode(List.of("list.Target"), "list.Target 1.0");
        m.tinyAuto(true);
        for (int i = 0; i < 3; i++) m.onHitByBullet(10 + i, 0.05, MY_X, MY_Y, 0);
        assertTrue(m.tiny());
        m.onScan("list.Target 2.0", 50, MY_X, MY_Y, 0, 0, MY_X, MY_Y + 400, Math.PI, 0);
        assertFalse(m.tiny(), "the count starts again against another opponent");
        m.onScan("other.Bot 1.0", 60, MY_X, MY_Y, 0, 0, MY_X, MY_Y + 400, Math.PI, 0);
        assertFalse(m.tiny(), "a robot off the list has no shield mode to wave for");
        ShieldMode off = mode(List.of("list.Target"), "other.Bot 1.0");
        off.tinyAuto(true);
        for (int i = 0; i < 5; i++) off.onHitByBullet(10 + i, 0.05, MY_X, MY_Y, 0);
        assertFalse(off.tiny());
    }

    @Test
    @Tag("SHIELD-41")
    @DisplayName("the hit-count rule is on by default and can be switched off")
    void autoSwitchIsOnByDefault() {
        ShieldMode m = mode(List.of("list.Target"), "list.Target 1.0");
        for (int i = 0; i < 3; i++) m.onHitByBullet(10 + i, 0.05, MY_X, MY_Y, 0);
        assertTrue(m.tiny());
        ShieldMode off = mode(List.of("list.Target"), "list.Target 1.0");
        off.tinyAuto(false);
        for (int i = 0; i < 6; i++) off.onHitByBullet(10 + i, 0.05, MY_X, MY_Y, 0);
        assertFalse(off.tiny());
    }
}
