package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.colony.Colony;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.DiaUtils;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** COLONY-6, COLONY-7: the pack, the colony as a gun, and its licence earned on real shots. */
class ColonyGunTest {

    static final Point2D.Double ME = GunOpeningTest.ME;
    static final Point2D.Double ENEMY = GunOpeningTest.ENEMY;

    /** A gun wave at the test's fixed geometry whose target moves at {@code speed}. */
    private static Wave wave(double speed) {
        Wave w = new Wave("abc.Shadow 3.83c", ME, ENEMY, 0, 30, 1.95, Math.PI / 2, speed, 1, GunOpeningTest.FIELD,
            GunOpeningTest.PREDICTOR);
        w.setAccel(0).setDistance(ME.distance(ENEMY)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    /** The bearing of guess factor {@code gf} on the wave's precise scale. */
    private static double bearing(Wave w, double gf) {
        return w.absBearing + gf * w.orbitDirection * w.preciseEscapeAngle(gf >= 0);
    }

    /** The target standing at precise guess factor {@code gf} over the ticks the wave crosses it. */
    private static List<RobotState> statesAt(Wave w, double gf) {
        Point2D.Double at = DiaUtils.project(ME, bearing(w, gf), ME.distance(ENEMY));
        List<RobotState> states = new ArrayList<>();
        long arrival = w.fireTime + (long) Math.floor(ME.distance(at) / w.bulletSpeed());
        for (long t = arrival - 2; t <= arrival + 2; t++) {
            states.add(RobotState.newBuilder().setLocation(at).setTime(t).build());
        }
        return states;
    }

    /** {@code n} waves made and broken with the target ending at {@code gf}; real bullets' waves when {@code real}. */
    private static void pass(ColonyGun g, int n, double speed, double gf, boolean real) {
        for (int i = 0; i < n; i++) {
            Wave w = wave(speed);
            g.waveAdded(w);
            w.firingWave = real;
            g.broke(w, statesAt(w, gf));
        }
    }

    @Test
    @Tag("COLONY-6")
    @DisplayName("the pack proposes nothing before twenty real shots have paid, then the window where the target has ended")
    void proposesWhereTheTargetHasEnded() {
        ColonyGun g = new ColonyGun();
        pass(g, ColonyGun.MIN_TRUTH - 1, 8, 0.5, true);
        assertNull(g.propose(wave(8)), "nineteen real shots: no proposal");
        pass(g, 41, 8, 0.5, true);
        Wave w = wave(8);
        ColonyGun.Proposal p = g.propose(w);
        assertNotNull(p);
        assertEquals(0.5, p.gf, 0.05);
        assertEquals(0.0, Angles.normalRelativeAngle(p.angle - bearing(w, p.gf)), 1e-12, "the angle is the window's centre");
        assertTrue(p.quorum > 0.6, "most of the agreed mass lies on the window: " + p.quorum);
        assertEquals(60, g.colony().truths());
    }

    @Test
    @Tag("COLONY-6")
    @DisplayName("a virtual wave is a rehearsal: it teaches the cells but pays no wealth and counts towards no proposal")
    void virtualWavesOnlyRehearse() {
        ColonyGun g = new ColonyGun();
        pass(g, 200, 8, 0.5, false);
        assertEquals(0, g.colony().truths());
        assertNull(g.propose(wave(8)), "rehearsals alone license no proposal");
        double[] answer = new double[g.colony().bins()];
        g.colony().believe(g.inputs(wave(8)), answer);
        assertTrue(Colony.mass(answer, 0.4, 0.6) > 0.3, "but the cells that learn from rehearsals know: " + Colony.mass(answer, 0.4, 0.6));
    }

    @Test
    @Tag("COLONY-6")
    @DisplayName("one virtual wave in two rehearses, and a wave a bullet leaves on is always opened")
    void oneWaveInTwoRehearses() {
        ColonyGun g = new ColonyGun();
        for (long tick = 100; tick < 300; tick++) {
            Wave w = new Wave("abc.Shadow 3.83c", ME, ENEMY, 0, tick, 1.95, Math.PI / 2, 8, 1, GunOpeningTest.FIELD,
                GunOpeningTest.PREDICTOR);
            w.setAccel(0).setDistance(ME.distance(ENEMY)).setVchangeTime(10).setTargetEnergy(100)
                .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
            w.setWallDistances();
            g.waveAdded(w);
            if (tick % 20 == 1) {
                // An odd tick, and a real shot: opened when it is fired.
                w.firingWave = true;
                g.fired(w, w.absBearing, false);
            }
            g.broke(w, statesAt(w, 0.5));
        }
        assertEquals(10, g.colony().truths(), "every real shot pays, on odd ticks too");
        double[] answer = new double[g.colony().bins()];
        g.colony().believe(g.inputs(wave(8)), answer);
        assertTrue(Colony.mass(answer, 0.4, 0.6) > 0.3, "and the hundred even-tick waves rehearsed");
    }

    @Test
    @Tag("COLONY-6")
    @DisplayName("cells tell situations apart: a slow target that ends behind and a fast one that ends ahead get different proposals")
    void proposalsFollowTheSituation() {
        ColonyGun g = new ColonyGun();
        for (int i = 0; i < 120; i++) {
            pass(g, 1, 1, -0.4, true);
            pass(g, 1, 8, 0.5, true);
        }
        assertEquals(-0.4, g.propose(wave(1)).gf, 0.07);
        assertEquals(0.5, g.propose(wave(8)).gf, 0.07);
    }

    @Test
    @Tag("COLONY-7")
    @DisplayName("with nothing known the pack is given about one shot in six; its share follows the two guns' real hit rates, between a floor and a ceiling")
    void theLicenceFollowsRealHitRates() {
        ColonyGun.Licence fresh = new ColonyGun.Licence();
        assertEquals(0.1587, fresh.share(), 0.001, "the handicap of one standard error alone");
        assertEquals(0.5, ColonyGun.Licence.normal(0.0), 1e-7);
        assertEquals(0.9750, ColonyGun.Licence.normal(1.96), 1e-4);
        ColonyGun.Licence better = new ColonyGun.Licence();
        ColonyGun.Licence worse = new ColonyGun.Licence();
        ColonyGun.Licence level = new ColonyGun.Licence();
        for (int i = 0; i < 400; i++) {
            better.add(true, i % 5 == 0);
            better.add(false, i % 10 == 0);
            worse.add(true, i % 10 == 0);
            worse.add(false, i % 5 == 0);
            level.add(true, i % 8 == 0);
            level.add(false, i % 8 == 0);
        }
        assertTrue(better.share() > 0.9, "the pack hits twice as often: " + better.share());
        assertEquals(ColonyGun.Licence.LEAST, worse.share(), 1e-9, "the pick hits twice as often: the floor");
        assertEquals(0.16, level.share(), 0.03, "level: the handicap decides");
        assertTrue(better.rates()[0] > better.rates()[1]);
        // The records fade: when the pick takes the lead for long enough, the share comes back down.
        for (int i = 0; i < 3000; i++) {
            better.add(true, i % 10 == 0);
            better.add(false, i % 5 == 0);
        }
        assertEquals(ColonyGun.Licence.LEAST, better.share(), 1e-9);
    }

    @Test
    @Tag("COLONY-7")
    @DisplayName("the draw for a shot is made once and held until the shot leaves, and about the licence's share of shots are the pack's")
    void theDrawIsHeldForAShot() {
        ColonyGun g = new ColonyGun();
        pass(g, 60, 8, 0.5, true);
        int pack = 0;
        for (int shot = 0; shot < 400; shot++) {
            boolean first = !Double.isNaN(g.aim(wave(8), false));
            for (int tick = 0; tick < 3; tick++) {
                assertEquals(first, !Double.isNaN(g.aim(wave(8), false)), "the same answer on every tick before the shot");
            }
            Wave fired = wave(8);
            g.fired(fired, fired.absBearing, first);
            if (first) pack++;
        }
        // No shot has been scored, so the share stays at its start, about 0.16.
        assertTrue(pack > 40 && pack < 90, "pack shots of 400: " + pack);
        assertEquals(pack, g.packShots());
        assertEquals(bearing(wave(8), g.propose(wave(8)).gf), g.aim(wave(8), true), 1e-9, "forced: every shot with a proposal");
    }

    @Test
    @Tag("COLONY-7")
    @DisplayName("a real shot's outcome joins the record of the gun that fired it: a hit when the heading it left at lies in the hit range")
    void realOutcomesJoinTheGunThatFired() {
        ColonyGun g = new ColonyGun();
        pass(g, 60, 8, 0.5, true);
        double before = g.licence().share();
        for (int i = 0; i < 80; i++) {
            Wave ours = wave(8);
            ours.firingWave = true;
            ours.firedHeading = bearing(ours, 0.5);
            g.fired(ours, ours.absBearing, true);
            g.scored(ours, bearing(ours, 0.5), 0.05, 1.0);
            Wave theirs = wave(8);
            theirs.firingWave = true;
            theirs.firedHeading = theirs.absBearing;
            g.fired(theirs, theirs.absBearing, false);
            g.scored(theirs, bearing(theirs, 0.5), 0.05, 1.0);
        }
        double[] rates = g.licence().rates();
        // Each rate is pulled towards the pooled one by thirty shots' worth, so neither reads 1 or 0.
        assertTrue(rates[0] > 0.6 && rates[1] < 0.2, "the pack's shots hit, the pick's missed: " + rates[0] + " v " + rates[1]);
        assertTrue(g.licence().share() > 0.9 && g.licence().share() > before);
        assertTrue(g.report().startsWith("COLONY,gun,0,"), g.report());
    }

    /** The gun controller fed {@code n} real shots' waves that the target ends at {@code gf}. */
    private static void breakFiring(GunController c, int n, double gf) {
        for (int i = 0; i < n; i++) {
            Wave w = wave(8);
            c.waveAdded(w);
            w.firingWave = true;
            c.onWaveBreak(w, statesAt(w, gf));
        }
    }

    @Test
    @Tag("COLONY-7")
    @DisplayName("in the gun: off unless set and never with several opponents; forced, a shot is the pack's once a gun has aimed and it has a proposal")
    void inTheGunController() {
        GunController plain = new GunController(GunOpeningTest.FIELD, 1);
        GunController off = new GunController(GunOpeningTest.FIELD, 1);
        GunController forced = new GunController(GunOpeningTest.FIELD, 1);
        GunController melee = new GunController(GunOpeningTest.FIELD, 3);
        List<String> lines = new ArrayList<>();
        off.setColony(0, lines::add);
        forced.setColony(2, lines::add);
        melee.setColony(2, lines::add);
        assertEquals(0, plain.colonyMode());
        assertEquals(0, off.colonyMode());
        assertNull(off.colonyGun());
        assertEquals(2, forced.colonyMode());
        assertEquals(0, melee.colonyMode(), "a duel gun only");
        for (GunController c : new GunController[] {plain, off, forced}) breakFiring(c, ColonyGun.MIN_TRUTH - 1, 0.5);
        assertEquals(plain.aim(wave(8), ME, 30), off.aim(wave(8), ME, 30), 0.0);
        assertEquals(plain.aim(wave(8), ME, 30), forced.aim(wave(8), ME, 30), 0.0, "no proposal yet: the usual gun");
        breakFiring(forced, 41, 0.5);
        Wave w = wave(8);
        double aim = forced.aim(w, ME, 31);
        assertEquals(forced.colonyGun().propose(w).angle, aim, 0.0, "forced: the pack's angle");
        assertEquals(0.5, forced.colonyGun().propose(w).gf, 0.05);
        // The shot leaves the tick after the aim, on the next wave: it is counted as the pack's.
        Wave next = wave(8);
        forced.waveAdded(next);
        forced.fireVirtualBullets(next, ME, 32, 1.95);
        assertEquals(1, forced.colonyShots());
        assertEquals(0, plain.colonyShots());
        forced.initRound();
        assertEquals(1, lines.size(), "one line for the round that ended");
        assertTrue(lines.get(0).startsWith("COLONY,gun,0,"), lines.get(0));
    }
}
