package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.HadurCore;
import hadur117.core.model.BattleFacts;
import hadur117.core.model.BotEvent;
import hadur117.core.model.BotInput;
import hadur117.core.shieldmode.ShieldList;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** REF-1: the reference drive is on only where a {@code mov.ref} config line names the duel's opponent. */
class RefDriveSeamTest {

    private static HadurCore run(List<String> lines, int enemies) {
        BattleFacts facts = new BattleFacts(800, 600, enemies, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        core.newRound(0);
        for (long t = 1; t <= 5; t++) {
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan("a.B 1.0", Math.PI / 2, 400, 100, 8, 0));
            if (enemies > 1) events.add(new BotEvent.Scan("c.D 1.0", -Math.PI / 2, 300, 100, 0, 0));
            core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, 1.0, 0.1, 0, 0, 0, enemies, events));
        }
        return core;
    }

    private static boolean refOn(List<String> lines, int enemies) {
        return run(lines, enemies).duel().refDrive();
    }

    @Test
    @Tag("REF-1")
    @DisplayName("the reference drive is off unless a mov.ref line names the opponent, and only one on one")
    void offUnlessSet() {
        assertFalse(refOn(List.of(), 1), "no line");
        assertFalse(refOn(List.of("config: mov.ref=1 a.Other"), 1), "a line for another robot");
        assertFalse(refOn(List.of("config: mov.ref=0 a.B"), 1), "set to 0");
        assertTrue(refOn(List.of("config: mov.ref=1 a.B"), 1), "the named opponent");
        assertFalse(refOn(List.of("config: mov.ref=1 a.B"), 2), "never in a melee");
    }

    @Test
    @Tag("REF-2")
    @DisplayName("the reference aim needs mov.ref-aim and mov.ref; Hadur's power is published and the gun never fires; a shot is counted as ours")
    void aimOnlyWithItsLine() {
        assertFalse(run(List.of("config: mov.ref=1 a.B"), 1).duel().refAim(), "drive only");
        assertFalse(run(List.of("config: mov.ref-aim=1 a.B"), 1).duel().refAim(), "aim without the drive");
        HadurCore core = run(List.of("config: mov.ref=1 a.B", "config: mov.ref-aim=1 a.B"), 1);
        assertTrue(core.duel().refAim(), "both lines");
        assertTrue(core.duel().refPower() >= 0.1, "Hadur's power is published");
        assertTrue(core.duel().refMayFire(), "a shot may leave");
        core.duel().refShotFired(5, new java.awt.geom.Point2D.Double(200, 300), 1.0, 1.5);
        core.duel().dropRefDrive();
        assertFalse(core.duel().refAim(), "dropped with the drive");
    }

    @Test
    @Tag("REF-29")
    @DisplayName("mov.ref-seed reaches the robot only beside mov.ref, with its value, and falls with the drive")
    void seedOnlyWithTheDrive() {
        assertEquals(0, run(List.of("config: mov.ref=1 a.B"), 1).duel().refSeed(), "drive only");
        assertEquals(0, run(List.of("config: mov.ref-seed=1 a.B"), 1).duel().refSeed(), "seed without the drive");
        assertEquals(1, run(List.of("config: mov.ref=1,mov.ref-seed=1 a.B"), 1).duel().refSeed(), "load");
        HadurCore two = run(List.of("config: mov.ref=1,mov.ref-aim=1,mov.ref-pow=1,mov.ref-seed=2 a.B"), 1);
        assertEquals(2, two.duel().refSeed(), "load and record, beside the aim and power knobs");
        two.duel().dropRefDrive();
        assertEquals(0, two.duel().refSeed(), "dropped with the drive");
    }

    @Test
    @Tag("REF-3")
    @DisplayName("the plan hand-over needs mov.ref-plan and mov.ref, and is off beside the reference aim")
    void planOnlyWithItsLine() {
        assertFalse(run(List.of("config: mov.ref=1 a.B"), 1).duel().refPlan(), "drive only");
        assertFalse(run(List.of("config: mov.ref-plan=1 a.B"), 1).duel().refPlan(), "plan without the drive");
        assertTrue(run(List.of("config: mov.ref=1 a.B", "config: mov.ref-plan=1 a.B"), 1).duel().refPlan(), "both lines");
        assertFalse(run(List.of("config: mov.ref=1 a.B", "config: mov.ref-plan=1 a.B", "config: mov.ref-aim=1 a.B"), 1)
                .duel().refPlan(), "the reference aim brings its own plan");
    }

    @Test
    @Tag("REF-8")
    @DisplayName("the tree cap is read only with mov.ref and a mov.ref-cap line")
    void capOnlyWithItsLine() {
        assertEquals(0, run(List.of("config: mov.ref=1 a.B"), 1).duel().refCap(), "no cap line");
        assertEquals(0, run(List.of("config: mov.ref-cap=2000 a.B"), 1).duel().refCap(), "cap without the drive");
        assertEquals(2000, run(List.of("config: mov.ref=1 a.B", "config: mov.ref-cap=2000 a.B"), 1).duel().refCap(), "both lines");
    }

    @Test
    @Tag("REF-34")
    @DisplayName("the aim memory is read only with mov.ref, mov.ref-aim and a mov.ref-aim-mem line")
    void aimMemoryOnlyWithItsLine() {
        assertEquals(0, run(List.of("config: mov.ref=1,mov.ref-aim=1 a.B"), 1).duel().refAimMem(), "no memory line");
        assertEquals(0, run(List.of("config: mov.ref-aim-mem=250000 a.B"), 1).duel().refAimMem(), "without the drive");
        assertEquals(0, run(List.of("config: mov.ref=1,mov.ref-aim-mem=250000 a.B"), 1).duel().refAimMem(), "without the aim");
        assertEquals(250000, run(List.of("config: mov.ref=1,mov.ref-aim=1,mov.ref-aim-mem=250000 a.B"), 1).duel().refAimMem(), "with both");
    }

    @Test
    @Tag("REF-36")
    @DisplayName("the far end-point share on heavy waves is read only with mov.ref and a mov.ref-far-heavy line")
    void farHeavyOnlyWithItsLine() {
        assertEquals(0.0, run(List.of("config: mov.ref=1,mov.ref-aim=1 a.B"), 1).duel().refFarHeavy(), "no line");
        assertEquals(0.0, run(List.of("config: mov.ref-far-heavy=0.5 a.B"), 1).duel().refFarHeavy(), "without the drive");
        assertEquals(0.5, run(List.of("config: mov.ref=1,mov.ref-aim=1,mov.ref-far-heavy=0.5 a.B"), 1).duel().refFarHeavy(), 1e-9, "with the drive");
    }

    @Test
    @Tag("REF-18")
    @DisplayName("the drive yields to the shield only with mov.ref-yield and mov.ref, against a shield-listed opponent while the shield drives")
    void yieldOnlyWithItsLineAndAShield() {
        assertFalse(run(List.of("a.B 1.0", "config: mov.ref=1 a.B"), 1).duel().refYield(), "no yield line");
        assertFalse(run(List.of("a.B 1.0", "config: mov.ref-yield=1 a.B"), 1).duel().refYield(), "yield without the drive");
        assertFalse(run(List.of("config: mov.ref=1 a.B", "config: mov.ref-yield=1 a.B"), 1).duel().refYield(),
                "not shield-listed");
        HadurCore core = run(List.of("a.B 1.0", "config: mov.ref=1 a.B", "config: mov.ref-yield=1 a.B"), 1);
        assertTrue(core.duel().refYield(), "shield-listed, shield on, both lines");
        core.duel().dropRefDrive();
        assertFalse(core.duel().refYield(), "dropped with the drive");
    }

    @Test
    @Tag("REF-33")
    @DisplayName("the lean switch is on only with mov.ref-lean on a mov.ref-yield line")
    void leanOnlyWithItsLineOnAYieldLine() {
        assertFalse(run(List.of("a.B 1.0", "config: mov.ref=1,mov.ref-yield=1 a.B"), 1).duel().refLean(), "no lean line");
        assertFalse(run(List.of("a.B 1.0", "config: mov.ref=1,mov.ref-lean=1 a.B"), 1).duel().refLean(), "lean without yield");
        assertTrue(run(List.of("a.B 1.0", "config: mov.ref=1,mov.ref-yield=1,mov.ref-lean=1 a.B"), 1).duel().refLean(),
                "both lines");
    }

    @Test
    @Tag("REF-18")
    @DisplayName("the reference drive gives way only on a tick the shield gave orders, not on one it stepped back")
    void yieldFollowsTheShieldsOrders() {
        HadurCore core = run(List.of("a.B 1.0", "config: mov.ref=1 a.B", "config: mov.ref-yield=1 a.B"), 1);
        assertTrue(core.duel().refYield(), "the shield drove the last tick");
        // A tick without a scan: the shield is still on for the round but gives no orders, so the body is the
        // reference drive's again.
        core.tick(new BotInput(6, 0, 200, 300, 0, 0, 100, 1.0, 0.1, 0, 0, 0, 1, new ArrayList<>()));
        core.newRound(1);
        core.tick(new BotInput(1, 0, 200, 300, 0, 0, 100, 1.0, 0.1, 0, 0, 0, 1, new ArrayList<>()));
        assertFalse(core.duel().refYield(), "no shield orders on a tick with nothing scanned");
    }

    @Test
    @Tag("REF-19")
    @DisplayName("mov.ref-yield=2 keeps the reference drive off while the shield is listed and has not left the battle; value 1 and no value are unchanged")
    void battleYieldKeepsTheDriveOffUntilTheBattleExit() {
        HadurCore two = run(List.of("a.B 1.0", "config: mov.ref=1 a.B", "config: mov.ref-yield=2 a.B"), 1);
        assertFalse(two.duel().refDrive(), "shield listed, not left the battle: own drive");
        assertFalse(two.duel().refYield(), "value 2 is not the per-tick yield");
        HadurCore one = run(List.of("a.B 1.0", "config: mov.ref=1 a.B", "config: mov.ref-yield=1 a.B"), 1);
        assertTrue(one.duel().refDrive(), "value 1: the drive is on for the battle");
        HadurCore none = run(List.of("config: mov.ref=1 a.B", "config: mov.ref-yield=2 a.B"), 1);
        assertTrue(none.duel().refDrive(), "not shield-listed: the drive plays");
    }

    @Test
    @Tag("REF-25")
    @Tag("REF-26")
    @DisplayName("mov.ref-body=1 with the pair keeps this duel's own drive on the body while the reference aim plays; without the pair it does nothing")
    void ownBodyUnderTheReferenceAim() {
        HadurCore on = run(List.of("config: mov.ref=1,mov.ref-aim=1,mov.ref-body=1 a.B"), 1);
        assertTrue(on.duel().refKeepBody(), "the pair with the body knob: own body");
        assertTrue(on.duel().refAim(), "the reference aim still fires");
        assertFalse(on.duel().refBodyShield(), "value 1: the ported shield does not own the body");
        HadurCore two = run(List.of("config: mov.ref=1,mov.ref-aim=1,mov.ref-body=2 a.B"), 1);
        assertTrue(two.duel().refBodyShield(), "value 2: the ported shield owns the body while it shields");
        HadurCore noAim = run(List.of("config: mov.ref=1,mov.ref-body=1 a.B"), 1);
        assertFalse(noAim.duel().refKeepBody(), "without the aim the knob is inert");
        HadurCore off = run(List.of("config: mov.ref=1,mov.ref-aim=1 a.B"), 1);
        assertFalse(off.duel().refKeepBody(), "no knob, no change");
    }

    @Test
    @Tag("REF-27")
    @DisplayName("mov.ref-pow=2 without the aim keeps this duel's own body and gun and takes the ported power; with the aim it acts as value 1")
    void portedPowerAlone() {
        HadurCore alone = run(List.of("config: mov.ref=1,mov.ref-pow=2 a.B"), 1);
        assertTrue(alone.duel().refPowerAlone(), "pow=2 without the aim: own body and gun, ported power");
        assertFalse(alone.duel().refAim(), "the ported aim does not fire");
        HadurCore withAim = run(List.of("config: mov.ref=1,mov.ref-aim=1,mov.ref-pow=2 a.B"), 1);
        assertFalse(withAim.duel().refPowerAlone(), "with the aim it is the pair's power switch");
        assertTrue(withAim.duel().refPow(), "the pair takes the ported power");
        HadurCore off = run(List.of("config: mov.ref=1 a.B"), 1);
        assertFalse(off.duel().refPowerAlone(), "no knob, no change");
    }

    @Test
    @Tag("REF-27")
    @DisplayName("mov.ref-pow=2 aims, waves and fires at the ported selector's power; a no-fire answer holds the shot")
    void portedPowerReachesTheGun() {
        HadurCore core = run(List.of("config: mov.ref=1,mov.ref-pow=2 a.B"), 1);
        core.duel().refPowerPut(2.4);
        tick(core, 6);
        assertEquals(2.4, core.duel().refPower(), 1e-9, "the wave and the shot take the ported power");
        core.duel().refPowerPut(Double.NaN);
        tick(core, 7);
        assertTrue(core.duel().refPower() != 2.4, "no current ported power: the duel's own power");
        core.duel().refPowerPut(0.05);
        tick(core, 8);
        assertTrue(core.duel().refPower() != 0.05, "a no-fire answer is not a power");
    }

    private static void tick(HadurCore core, long t) {
        List<BotEvent> events = new ArrayList<>();
        events.add(new BotEvent.Scan("a.B 1.0", Math.PI / 2, 400, 100, 8, 0));
        core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, 1.0, 0.1, 0, 0, 0, 1, events));
    }

    @Test
    @Tag("REF-28")
    @DisplayName("mov.ref-pow=3 keeps the duel's aim and wave at its own power; only the bullet takes the ported power")
    void portedPowerSwapLeavesTheDuelAlone() {
        HadurCore swap = run(List.of("config: mov.ref=1,mov.ref-pow=3 a.B"), 1);
        assertTrue(swap.duel().refPowerAlone(), "own body and gun");
        assertTrue(swap.duel().refPowerSwap(), "the bullet alone takes the ported power");
        swap.duel().refPowerPut(2.4);
        tick(swap, 6);
        assertTrue(swap.duel().refPower() != 2.4, "the duel's own power stays its own");
        HadurCore two = run(List.of("config: mov.ref=1,mov.ref-pow=2 a.B"), 1);
        assertFalse(two.duel().refPowerSwap(), "value 2 is the whole-duel form");
    }
}
