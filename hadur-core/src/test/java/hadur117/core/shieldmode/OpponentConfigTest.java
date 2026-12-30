package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** CONF-1: the config line, one opponent's values for the knobs of every part of the robot. */
class OpponentConfigTest {

    @Test
    @Tag("CONF-1")
    @DisplayName("a config holds a value for each knob its settings name and nothing for the rest")
    void settingsParse() {
        OpponentConfig c = OpponentConfig.parse("pow.cap=1.2,mov.dist=450,gun.free=1,pow.gap=40");
        assertNotNull(c);
        assertEquals(4, c.size());
        assertEquals(1.2, c.get(Knob.POW_CAP, Double.NaN));
        assertEquals(450, c.get(Knob.MOV_DIST, Double.NaN));
        assertTrue(c.on(Knob.GUN_FREE, false));
        assertEquals(40, c.get(Knob.POW_GAP, 0));
        assertFalse(c.has(Knob.RAD_LOCK));
        assertEquals(2.0, c.get(Knob.RAD_LOCK, 2.0), "an unset knob answers what the caller plays without it");
        assertTrue(c.on(Knob.GUN_TRIP, true) && !c.on(Knob.GUN_MIX, false), "an unset switch likewise");
        assertTrue(OpponentConfig.NONE.isEmpty());
    }

    @Test
    @Tag("GUN-61")
    @DisplayName("gun.cap takes a whole number from 0 to 50000 and refuses a value outside it")
    void gunCapRange() {
        assertEquals(6000, OpponentConfig.parse("gun.cap=6000").get(Knob.GUN_CAP, 0.0));
        assertEquals(0, OpponentConfig.parse("gun.cap=0").get(Knob.GUN_CAP, 0.0));
        assertNull(OpponentConfig.parse("gun.cap=50001"), "a value over 50000 refuses the line");
        assertNull(OpponentConfig.parse("gun.cap=-1"), "a negative value refuses the line");
        assertNull(OpponentConfig.parse("gun.cap=2.5"), "a cap takes a whole number");
    }

    @Test
    @Tag("GUN-62")
    @DisplayName("gun.wall takes a whole number from 0 to 20 and refuses a value outside it")
    void gunWallRange() {
        assertEquals(6, OpponentConfig.parse("gun.wall=6").get(Knob.GUN_WALL, 0.0));
        assertNull(OpponentConfig.parse("gun.wall=21"), "a value over 20 refuses the line");
        assertNull(OpponentConfig.parse("gun.wall=-1"), "a negative value refuses the line");
        assertNull(OpponentConfig.parse("gun.wall=2.5"), "a weight takes a whole number");
    }

    @Test
    @Tag("POW-39")
    @DisplayName("pow.score takes 0 or 1 and refuses a value outside it")
    void powScoreRange() {
        assertEquals(1, OpponentConfig.parse("pow.score=1").get(Knob.POW_SCORE, 0.0));
        assertNull(OpponentConfig.parse("pow.score=2"), "a value over 1 refuses the line");
        assertNull(OpponentConfig.parse("pow.score=-1"), "a negative value refuses the line");
    }

    @Test
    @Tag("GUN-59")
    @DisplayName("gun.force takes 1, 2 or 3 (main, anti-surfer, hybrid), refuses a value outside 0 to 3, and is unset (0) by default")
    void gunForceKnob() {
        assertEquals(0, OpponentConfig.NONE.get(Knob.GUN_FORCE, 0.0), "no key leaves the picker alone");
        for (int n = 0; n <= 3; n++) assertEquals(n, OpponentConfig.parse("gun.force=" + n).get(Knob.GUN_FORCE, 0.0));
        assertNull(OpponentConfig.parse("gun.force=4"), "a value over 3 refuses the line");
        assertNull(OpponentConfig.parse("gun.force=-1"), "a negative value refuses the line");
        assertNull(OpponentConfig.parse("gun.force=2.5"), "a switch takes a whole number");
    }

    @Test
    @Tag("CONF-1")
    @DisplayName("a line is taken whole or not at all: any bad pair refuses it")
    void badSettingsRefuseTheLine() {
        assertNull(OpponentConfig.parse("pow.cap=1.2,pow.nonsense=3"), "an unknown key");
        assertNull(OpponentConfig.parse("pow.cap=abc"), "not a number");
        assertNull(OpponentConfig.parse("pow.cap=3.5"), "above the knob's range");
        assertNull(OpponentConfig.parse("pow.cap=0.05"), "below the knob's range");
        assertNull(OpponentConfig.parse("pow.cap=NaN"), "not a value");
        assertNull(OpponentConfig.parse("pow.gap=40.5"), "a fraction for a whole knob");
        assertNotNull(OpponentConfig.parse("shd.floor=0.3,shd.step=0.2,shd.bail-hits=3"), "the shield-mode knobs in range");
        assertNull(OpponentConfig.parse("shd.bail-hits=2.5"), "a fraction for shd.bail-hits");
        assertNull(OpponentConfig.parse("shd.floor=0.05"), "below shd.floor's range");
        assertNull(OpponentConfig.parse("gun.k=60.5"), "a fraction for gun.k");
        assertNull(OpponentConfig.parse("gun.k-div=7.9"), "a fraction for gun.k-div");
        assertNull(OpponentConfig.parse("gun.data-min=9.5"), "a fraction for gun.data-min");
        assertNotNull(OpponentConfig.parse("pow.finish-at=24,pow.finish-need=55,pow.b0=0.8,pow.b3=1.2"), "finish and band knobs in range");
        assertNotNull(OpponentConfig.parse("mov.dist-min=300,mov.dist-max=500,mov.stop-go=2,gun.open=1,rad.reacquire=3"), "the batch-4 knobs in range");
        assertNull(OpponentConfig.parse("gun.open=3"), "above gun.open's range");
        assertNull(OpponentConfig.parse("rad.reacquire=1.5"), "a fraction for rad.reacquire");
        assertNull(OpponentConfig.parse("pow.b1=2.5"), "above the band multiplier range");
        assertNull(OpponentConfig.parse("pow.finish-at=2"), "below pow.finish-at's range");
        assertNull(OpponentConfig.parse("gun.free=2"), "a switch is 0 or 1");
        assertNull(OpponentConfig.parse("pow.cap=1.0,pow.cap=2.0"), "a key named twice");
        assertNull(OpponentConfig.parse("pow.cap=1.0,"), "a trailing comma");
        assertNull(OpponentConfig.parse("pow.cap="), "no value");
        assertNull(OpponentConfig.parse("=1.0"), "no key");
        assertNull(OpponentConfig.parse(""));
        assertNull(OpponentConfig.parse(null));
    }

    @Test
    @Tag("CONF-1")
    @DisplayName("every knob has its own key in a known area, a real range, and takes both ends of it")
    void knobsAreWellFormed() {
        Set<String> keys = new HashSet<>();
        for (Knob k : Knob.values()) {
            assertTrue(keys.add(k.key), k.key + " twice");
            assertTrue(k.key.matches("(pow|mov|gun|shd|rad)\\.[a-z][a-z0-9-]*"), k.key);
            assertTrue(k.min < k.max, k.key);
            assertTrue(k.accepts(k.min) && k.accepts(k.max), k.key);
            assertFalse(k.accepts(k.min - 1) || k.accepts(k.max + 1) || k.accepts(Double.NaN), k.key);
            assertSame(k, Knob.of(k.key));
            assertNotNull(OpponentConfig.parse(k.key + "=" + k.max), k.key);
        }
        assertNull(Knob.of("pow.nonsense"));
        Set<String> areas = new HashSet<>();
        for (Knob k : Knob.values()) areas.add(k.key.substring(0, 3));
        assertEquals(Set.of("pow", "mov", "gun", "shd", "rad"), areas, "a knob in every part of the robot");
    }

    @Test
    @Tag("CONF-1")
    @DisplayName("config lines are matched as shield entries; lines for one opponent add up and the later value wins")
    void perOpponentConfig() {
        ShieldList l = ShieldList.parse(List.of("config: pow.cap=1.2,mov.dist=450 a.B 1.0", "config: rad.lock=1.5 c.D",
            "config: pow.cap=0.8,gun.mix=1 a.B 1.0", "config: pow.cap=9 e.F", "config: pow.cap=1.0", "config:",
            "config: pow.cap=1.0,bad=1 g.H"));
        OpponentConfig a = l.configFor("a.B 1.0");
        assertEquals(0.8, a.get(Knob.POW_CAP, Double.NaN), "the later line's value");
        assertEquals(450, a.get(Knob.MOV_DIST, Double.NaN), "the earlier line's other knob stays");
        assertTrue(a.on(Knob.GUN_MIX, false));
        assertEquals(3, a.size());
        assertEquals(3, l.configFor("a.B 1.1").size(), "a line carries over to a new version (SHIELD-26)");
        assertEquals(1.5, l.configFor("c.D 2.3").get(Knob.RAD_LOCK, 2.0), "a bare name matches every version");
        assertTrue(l.configFor("e.F 1.0").isEmpty(), "a value out of range refuses the line");
        assertTrue(l.configFor("g.H 1.0").isEmpty(), "an unknown key refuses the whole line");
        assertTrue(l.configFor("a.Bx 1.0").isEmpty(), "never a prefix match");
        assertSame(OpponentConfig.NONE, l.configFor(null));
        assertSame(OpponentConfig.NONE, ShieldList.NONE.configFor("a.B 1.0"));
        assertFalse(l.matches("a.B 1.0"), "not a shield entry");
        assertFalse(l.powerCap("a.B 1.0") || l.gunMix("a.B 1.0"), "the older lines are not touched");
    }

    @Test
    @DisplayName("PLAN-1: mov.plan-h and mov.plan-start parse, and are absent unless the line sets them")
    void planKnobs() {
        OpponentConfig c = OpponentConfig.parse("mov.plan-h=2.5,mov.plan-start=0");
        assertEquals(2.5, c.get(Knob.MOV_PLAN_H, 0), 1e-9);
        assertEquals(0, c.get(Knob.MOV_PLAN_START, 1));
        assertFalse(OpponentConfig.parse("mov.plan-race=1").has(Knob.MOV_PLAN_H));
        assertEquals(1, OpponentConfig.parse("mov.plan-race=1,mov.plan-h=2").get(Knob.MOV_PLAN_RACE, 0));
    }
}
