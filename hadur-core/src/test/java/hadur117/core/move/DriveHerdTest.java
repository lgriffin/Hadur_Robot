package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** COLONY-11 to COLONY-13: the herd of driving habits. */
class DriveHerdTest {

    private static final BattleField FIELD = new BattleField(800, 600);
    private static final Point2D.Double ME = new Point2D.Double(400, 200);
    private static final Point2D.Double ENEMY = new Point2D.Double(400, 500);

    private static Wave wave(long fireTime) {
        Wave w = new Wave("abc.Shadow 3.83c", ENEMY, ME, 0, fireTime, 2.0, Math.PI / 2, 8, 1, FIELD,
            new MovementPredictor(FIELD));
        w.setAccel(0).setDistance(ME.distance(ENEMY)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    private static double scattered(long i) {
        long z = (i + 1) * 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return ((z ^ (z >>> 31)) >>> 11) * 0x1.0p-53;
    }

    @Test
    @Tag("COLONY-11")
    @DisplayName("the herd starts on the shipped drive with twelve different habits, and each enemy shot draws the habit for the next")
    void startsOnTheShippedDrive() {
        DriveHerd herd = new DriveHerd();
        assertArrayEquals(new double[] {0, 0, 0}, herd.habit(), 0.0);
        List<String> seen = new ArrayList<>();
        boolean changed = false;
        for (int i = 0; i < 200; i++) {
            herd.fired(wave(i));
            String h = java.util.Arrays.toString(herd.habit());
            if (!seen.contains(h)) seen.add(h);
            changed |= herd.current() != 0;
        }
        assertTrue(changed);
        assertEquals(DriveHerd.SIZE, seen.size(), "with equal wealth every habit takes its turn: " + seen);
    }

    @Test
    @Tag("COLONY-12")
    @DisplayName("a shot pays the habit that was in force when it was fired: habits that get us hit lose their wealth and their turns")
    void costlyHabitsLoseTheirTurns() {
        DriveHerd herd = new DriveHerd();
        int gearedTurns = 0;
        for (int i = 0; i < 4000; i++) {
            double[] inForce = herd.habit();
            Wave w = wave(i);
            herd.fired(w);
            herd.settle(w, scattered(i) < (inForce[0] > 0 ? 0.20 : 0.05), Double.NaN, 0.0);
            if (i >= 3000 && inForce[0] > 0) gearedTurns++;
        }
        assertEquals(4000, herd.settled());
        assertTrue(herd.wealth(0) > 2.0, "the shipped drive, never geared, is rich: " + herd.wealth(0));
        assertTrue(gearedTurns < 250, "geared habits take few of the last thousand turns (nine of twelve at the start): " + gearedTurns);
        double total = 0;
        for (int i = 0; i < DriveHerd.SIZE; i++) total += herd.wealth(i);
        assertEquals(DriveHerd.SIZE, total, 1e-6, "wealth keeps a mean of 1");
    }

    @Test
    @Tag("COLONY-12")
    @DisplayName("the watch's chance counts for as much as it is trusted: at full trust the real outcome moves nothing, at none the chance moves nothing")
    void theWatchCountsAsFarAsItIsTrusted() {
        DriveHerd byChance = new DriveHerd();
        DriveHerd byOutcome = new DriveHerd();
        DriveHerd unknown = new DriveHerd();
        for (int i = 0; i < 40; i++) {
            Wave a = wave(i);
            byChance.fired(a);
            byChance.settle(a, i % 2 == 0, 0.08, 1.0);
            Wave b = wave(i);
            byOutcome.fired(b);
            byOutcome.settle(b, false, i % 2 == 0 ? 0.9 : 0.01, 0.0);
            Wave c = wave(i);
            unknown.settle(c, true, 0.5, 1.0);
        }
        for (int i = 0; i < DriveHerd.SIZE; i++) {
            assertEquals(1.0, byChance.wealth(i), 1e-9, "one chance for every shot: no habit gains");
            assertEquals(1.0, byOutcome.wealth(i), 1e-9, "one outcome for every shot: no habit gains");
        }
        assertEquals(0, unknown.settled(), "a wave no habit answers for pays nothing");
    }

    @Test
    @Tag("COLONY-13")
    @DisplayName("a round's start replaces the poorest tried habits with children of richer ones, never the shipped drive, and the same shots breed the same herd (RES-6)")
    void roundsBreedAndTheShippedDriveStays() {
        DriveHerd herd = new DriveHerd();
        DriveHerd twin = new DriveHerd();
        for (int i = 0; i < 6000; i++) {
            for (DriveHerd h : new DriveHerd[] {herd, twin}) {
                double[] inForce = h.habit();
                Wave w = wave(i);
                h.fired(w);
                h.settle(w, scattered(i) < (inForce[1] > 0 ? 0.20 : 0.05), Double.NaN, 0.0);
                if (i % 50 == 49) h.onRound();
            }
        }
        assertTrue(herd.born() > 3, "children born: " + herd.born());
        assertEquals(herd.report(), twin.report());
        assertTrue(herd.report().startsWith("HERD,120,6000,"), herd.report());
        String[] f = herd.report().split(",");
        assertTrue(Double.parseDouble(f[14]) < 0.06, "the wealth-weighted preference field has fallen from 0.14: " + f[14]);
        assertTrue(Integer.parseInt(f[5]) > 0, "the shipped drive is still there and still takes turns: " + herd.report());
    }

    @Test
    @Tag("COLONY-11")
    @Tag("COLONY-12")
    @DisplayName("in the surf: off unless set; on, their shot draws a habit and the shot's wave pays one when it passes us")
    void inTheSurf() {
        MoveController m = new MoveController(FIELD, new MovementPredictor(FIELD));
        assertNull(m.habit());
        List<String> lines = new ArrayList<>();
        m.setHerd(true, lines::add);
        assertNotNull(m.habit());
        for (int k = 0; k < 5; k++) {
            long t0 = 2 + 100L * k;
            m.addWave(wave(t0));
            m.updateFiringWave(t0, t0 + 1, 2.0, false);
            for (long t = t0; t < t0 + 60; t++) m.checkWaves(t, ME);
        }
        assertEquals(5, m.herd().settled(), "with no watch a plain miss is settled as it is");
        m.initRound();
        assertEquals(1, lines.size());
        assertTrue(lines.get(0).startsWith("HERD,0,5,"), lines.get(0));
        m.setHerd(false, null);
        assertNull(m.habit());
    }
}
