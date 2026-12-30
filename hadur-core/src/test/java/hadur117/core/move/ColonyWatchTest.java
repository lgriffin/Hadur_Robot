package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.colony.Cell;
import hadur117.core.colony.Colony;
import hadur117.core.colony.Genome;
import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** COLONY-8, COLONY-9, COLONY-10: the watch, the colony as a model of their gun, and the share of the price it earns. */
class ColonyWatchTest {

    private static final BattleField FIELD = new BattleField(800, 600);

    /** Where we stand in every test: 300 px south of the enemy. */
    private static final Point2D.Double ME = new Point2D.Double(400, 200);
    private static final Point2D.Double ENEMY = new Point2D.Double(400, 500);

    private static MoveController controller() {
        return new MoveController(FIELD, new MovementPredictor(FIELD));
    }

    /** An enemy wave from 300 px north of us, in one fixed situation, fired on {@code fireTime}. */
    private static Wave wave(long fireTime) {
        Wave w = new Wave("abc.Shadow 3.83c", ENEMY, ME, 0, fireTime, 2.0, Math.PI / 2, 8, 1, FIELD,
            new MovementPredictor(FIELD));
        w.setAccel(0).setDistance(ME.distance(ENEMY)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    /** Lets {@code count} waves fired a tick apart pass us while we stand still; returns the next free tick. */
    private static long pass(MoveController m, long from, int count) {
        long t = from;
        for (int i = 0; i < count; i++, t++) {
            m.addWave(wave(t));
            m.checkWaves(t, ME);
        }
        for (long end = t + 40; t < end; t++) m.checkWaves(t, ME);
        return t;
    }

    /** Reveals {@code count} enemy bullets, each on a wave of its own, fired at guess factor {@code gf}. */
    private static long reveal(MoveController m, long from, int count, double gf) {
        long t = from;
        for (int i = 0; i < count; i++, t++) {
            Wave w = wave(t);
            m.addWave(w);
            // The energy drop is seen on the next scan: the wave is marked as the bullet's and opened at its power.
            m.updateFiringWave(t, t + 1, 2.0, false);
            m.logBulletHit(w, DiaUtils.project(ENEMY, w.firingAngle(gf), 300), 0, t + 20);
        }
        return t;
    }

    /** The danger of the intersection centred on guess factor {@code gf}, one body wide. */
    private static double dangerAt(MoveController m, Wave w, double gf) {
        m.clearNeighborCache();
        return m.getDangerScore(w, new Wave.Intersection(w.firingAngle(gf), 18.0 / 300), 0);
    }

    @Test
    @Tag("COLONY-8")
    @DisplayName("with no line the watch does not exist and the danger is the views' own")
    void offByDefault() {
        MoveController plain = controller();
        MoveController zero = controller();
        zero.setColony(0, false, null);
        long t = pass(plain, 1, 200);
        pass(zero, 1, 200);
        assertNull(plain.watch());
        assertNull(zero.watch());
        assertEquals(0.0, zero.colonyCeiling(), 0.0);
        assertEquals(0, zero.colonyVisits());
        Wave w = wave(t);
        assertEquals(dangerAt(plain, w, 0.0), dangerAt(zero, w, 0.0), 0.0);
        assertEquals(dangerAt(plain, w, 0.8), dangerAt(zero, w, 0.8), 0.0);
    }

    @Test
    @Tag("COLONY-8")
    @DisplayName("our crossings teach the mirrors, their bullets teach the trackers and pay everyone: the price moves to where bullets land")
    void thePriceMovesToWhereTheirBulletsLand() {
        MoveController m = controller();
        m.setColony(1.0, true, null);
        long t = pass(m, 1, 300);
        assertEquals(150, m.colonyVisits(), "one wave in two that passed us is a rehearsal, bullet or not");
        assertEquals(0, m.watch().colony().truths());
        Wave w = wave(t);
        // Before any bullet is seen all cells count alike: the mirrors know we cross at guess factor 0 and hold a
        // part of their fire to follow that (a half to a sixteenth), the trackers know nothing.
        assertTrue(dangerAt(m, w, 0.0) > 2 * dangerAt(m, w, 0.8), "a gentle flattener: " + dangerAt(m, w, 0.0) + " v " + dangerAt(m, w, 0.8));
        t = reveal(m, t, 60, 0.8);
        assertEquals(60, m.watch().colony().truths());
        Wave after = wave(t);
        assertTrue(dangerAt(m, after, 0.8) > 3 * dangerAt(m, after, 0.0),
            "their bullets land at 0.8, not where we cross: " + dangerAt(m, after, 0.8) + " v " + dangerAt(m, after, 0.0));
    }

    /** A number in [0, 1) from a counter, with no pattern from one to the next (SplitMix64's finaliser). */
    private static double scattered(long i) {
        long z = (i + 1) * 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return ((z ^ (z >>> 31)) >>> 11) * 0x1.0p-53;
    }

    /** Half our width in guess factor in the watch's own tests. */
    private static final double HW = 0.06;

    /**
     * One enemy bullet through the watch as the surf reports it: its wave is made and found to carry a
     * bullet, then the bullet hits us if its line lies on the range we stand on, and the wave passes.
     *
     * @param at the guess factor we cross at
     * @param line the guess factor the bullet was fired at
     * @return whether it hit
     */
    private static boolean shot(ColonyWatch watch, long tick, double at, double line) {
        Wave w = wave(tick);
        w.firingWave = true;
        watch.tag(w);
        watch.retag(w);
        boolean hit = Math.abs(line - at) <= HW;
        if (hit) {
            w.hitByBullet = true;
            watch.bullet(w, line, HW, true);
        }
        watch.visit(w, at, HW);
        watch.passed(w, at, HW, hit, false);
        return hit;
    }

    /** The share of the watch's wealth its mirrors hold. */
    private static double mirrorShare(ColonyWatch watch) {
        double all = 0;
        double mirrors = 0;
        for (Cell c : watch.colony().richest()) {
            all += c.wealth();
            if (c.genome().diet() == Genome.REHEARSAL) mirrors += c.wealth();
        }
        return mirrors / all;
    }

    /** The watch's answer now for a wave made on {@code tick}, as mass on our width about {@code gf}. */
    private static double answerAt(ColonyWatch watch, long tick, double gf) {
        double[] answer = new double[watch.colony().bins()];
        watch.colony().believe(watch.inputs(wave(tick)), answer);
        return Colony.mass(answer, gf - HW, gf + HW);
    }

    @Test
    @Tag("COLONY-9")
    @DisplayName("the share is earned on every bullet: nothing before twenty, then as far as the watch tells the crossings that are hit from those that are not")
    void theShareIsEarnedOnEveryBullet() {
        ColonyWatch watch = new ColonyWatch(0.5, false);
        assertEquals(0.0, watch.share(), 0.0, "no bullet yet");
        int hits = 0;
        // Their gun fires three shots in ten at one spot and the rest anywhere; we cross there half the time.
        for (int i = 0; i < 600; i++) {
            double at = scattered(3L * i) < 0.5 ? -0.5 : 0.5;
            double line = scattered(3L * i + 1) < 0.3 ? -0.5 : -0.95 + 1.9 * scattered(3L * i + 2);
            if (shot(watch, 2L * i, at, line)) hits++;
            if (i + 1 == ColonyWatch.MIN_BULLETS - 1) assertEquals(0.0, watch.share(), 0.0, "nineteen bullets");
        }
        assertEquals(600, watch.bullets());
        assertEquals(hits, watch.lines());
        assertEquals(600 - hits, watch.misses());
        assertEquals(600 - hits, watch.colony().absences());
        assertTrue(watch.evidence() > 3.0, "standard errors ahead of the hit rate alone: " + watch.evidence());
        assertTrue(watch.share() > 0.45 && watch.share() <= 0.5, "share: " + watch.share());
        assertTrue(answerAt(watch, 1300, -0.5) > 4 * answerAt(watch, 1300, 0.5),
            "the spot their gun favours is the dear one: " + answerAt(watch, 1300, -0.5) + " v " + answerAt(watch, 1300, 0.5));
        int[] calls = watch.calls();
        assertTrue(calls[0] > 50 && calls[2] > 50, "bullets called dangerous and safe: " + calls[0] + ", " + calls[2]);
        assertEquals(0, calls[4] + calls[6], "no bullet of ours met one of theirs here: those are counted apart");
        assertEquals(0, watch.callsFar()[0] + watch.callsFar()[2], "every wave here was fired from 300 px: none counts as from far");
        assertTrue((double) calls[1] / calls[0] > 3.0 * calls[3] / calls[2],
            "hits when called dangerous " + calls[1] + " of " + calls[0] + ", when called safe " + calls[3] + " of " + calls[2]);
        ColonyWatch fixed = new ColonyWatch(0.5, true);
        assertEquals(0.5, fixed.share(), 0.0, "fixed: the ceiling from the first wave");
    }

    /**
     * Eight hundred bullets at a target that crosses at one spot four times in five, through a watch.
     *
     * @param follows the share of their shots fired at that spot; the rest are fired anywhere
     * @param missesTold whether the watch is told of the misses, or only of the hits
     */
    private static ColonyWatch habit(double follows, boolean missesTold) {
        ColonyWatch watch = new ColonyWatch(0.5, false);
        for (int i = 0; i < 800; i++) {
            double at = scattered(3L * i) < 0.8 ? 0.0 : 0.6;
            double line = scattered(3L * i + 1) < follows ? 0.0 : -0.95 + 1.9 * scattered(3L * i + 2);
            if (missesTold) {
                shot(watch, 2L * i, at, line);
                continue;
            }
            Wave w = wave(2L * i);
            w.firingWave = true;
            watch.tag(w);
            watch.retag(w);
            boolean hit = Math.abs(line - at) <= HW;
            if (hit) watch.bullet(w, line, HW, true);
            watch.visit(w, at, HW);
            if (hit) watch.passed(w, at, HW, true, false);
        }
        return watch;
    }

    @Test
    @Tag("COLONY-10")
    @DisplayName("a gun that fires at random earns our habits nothing: the answer on our usual spot stays near a flat guess, the mirrors' say falls, and the share stays low")
    void aRandomGunEarnsOurHabitsNothing() {
        ColonyWatch watch = habit(0.0, true);
        ColonyWatch hitsOnly = habit(0.0, false);
        // Their gun fires anywhere, so it hits us on our usual spot only because we are there.
        double flat = Colony.flat(-HW, HW);
        assertTrue(answerAt(hitsOnly, 1700, 0.0) > 4 * flat,
            "told of hits alone, the watch takes our usual spot for their aim: " + answerAt(hitsOnly, 1700, 0.0));
        assertTrue(answerAt(watch, 1700, 0.0) < 2 * flat, "told of the misses too, it does not: " + answerAt(watch, 1700, 0.0));
        assertTrue(watch.follows() < 0.03, "the share of their fire taken to follow our crossings, from about a ninth: " + watch.follows());
        assertTrue(watch.evidence() < 1.0, "no lead over the hit rate alone: " + watch.evidence());
        assertTrue(watch.share() < 0.25, "share: " + watch.share());
    }

    @Test
    @Tag("COLONY-10")
    @DisplayName("a gun that fires three shots in ten at our usual spot is read as one: that spot is the dear one, and the mirrors keep more of their say than against a random gun")
    void aGunThatFollowsOurHabitsIsRead() {
        ColonyWatch follower = habit(0.3, true);
        ColonyWatch random = habit(0.0, true);
        assertTrue(answerAt(follower, 1700, 0.0) > 3 * answerAt(follower, 1700, 0.6),
            "our usual spot against the other: " + answerAt(follower, 1700, 0.0) + " v " + answerAt(follower, 1700, 0.6));
        assertTrue(follower.follows() > 3 * random.follows(), "their fire taken to follow us: " + follower.follows() + " v " + random.follows());
        assertTrue(follower.evidence() > random.evidence(), follower.evidence() + " v " + random.evidence());
    }

    @Test
    @Tag("COLONY-8")
    @DisplayName("a gun that fires in a fixed rotation from where it last hit is read by the cells that sense the last hit")
    void aRotationFromTheLastHitIsRead() {
        MoveController m = controller();
        m.setColony(0.5, false, null);
        long t = 1;
        double bits = 0;
        double[] answer = new double[m.watch().colony().bins()];
        for (int i = 0; i < 80; i++) {
            // Each bullet lands a fixed step round from the one before: no input tells it but where the last one hit.
            double gf = -0.95 + 1.9 * ((i * 0.6180339887498949) % 1.0);
            if (i >= 60) {
                m.watch().colony().believe(m.watch().inputs(wave(t)), answer);
                bits += Math.log(Colony.mass(answer, gf - HW, gf + HW) / Colony.flat(gf - HW, gf + HW)) / Math.log(2.0) / 20;
            }
            t = reveal(m, t, 1, gf);
        }
        assertTrue(bits > 0.5, "bits a bullet above a flat guess over the last twenty: " + bits);
    }

    @Test
    @Tag("COLONY-10")
    @DisplayName("in the surf, a bullet's wave that passes us with no hit and no bullet of ours met is a miss for the watch, once; a bullet that hit us or met one of ours is not")
    void aBulletThatPassesUsUnseenIsAMiss() {
        MoveController m = controller();
        m.setColony(0.5, false, null);
        Wave missed = wave(2);
        m.addWave(missed);
        m.updateFiringWave(2, 3, 2.0, false);
        for (long t = 2; t < 60; t++) m.checkWaves(t, ME);
        assertEquals(1, m.watch().bullets());
        assertEquals(1, m.watch().misses());
        assertEquals(1, m.watch().colony().absences());
        assertEquals(0, m.watch().colony().truths());
        Wave hit = wave(100);
        m.addWave(hit);
        m.updateFiringWave(100, 101, 2.0, false);
        hit.hitByBullet = true;
        m.logBulletHit(hit, ME, 0, 121);
        for (long t = 100; t < 160; t++) m.checkWaves(t, ME);
        assertEquals(2, m.watch().bullets());
        assertEquals(1, m.watch().lines());
        assertEquals(1, m.watch().misses(), "the wave of a bullet that hit us is no miss when it passes");
        Wave met = wave(200);
        m.addWave(met);
        m.updateFiringWave(200, 201, 2.0, false);
        met.bulletHitBullet = true;
        m.learnInterceptViews(met, DiaUtils.project(ENEMY, met.firingAngle(0.4), 150), null, 0, 210);
        for (long t = 200; t < 260; t++) m.checkWaves(t, ME);
        assertEquals(3, m.watch().bullets(), "a bullet one of ours met joins the evidence when its wave passes us");
        assertEquals(2, m.watch().lines());
        assertEquals(1, m.watch().misses(), "and is no miss");
        assertEquals(1, m.watch().colony().absences());
        // An idle wave, one that carried no bullet, is a rehearsal and nothing more.
        Wave idle = wave(300);
        m.addWave(idle);
        for (long t = 300; t < 360; t++) m.checkWaves(t, ME);
        assertEquals(3, m.watch().bullets());
    }

    @Test
    @Tag("COLONY-8")
    @DisplayName("the watch itself: a crossing pays no wealth, a bullet does whether it hit or missed, and each round's start gives one line and turns the colony over")
    void crossingsRehearseBulletsPayAndRoundsTurnOver() {
        ColonyWatch watch = new ColonyWatch(1.0, true);
        for (int i = 0; i < 400; i++) {
            Wave w = wave(i);
            watch.tag(w);
            assertEquals(i % 2 == 0, watch.rehearses(w), "a wave made on an even tick is opened at once");
            watch.visit(w, 0.0, 0.06);
        }
        assertEquals(200, watch.visits());
        assertEquals(0, watch.colony().truths());
        double[] answer = new double[watch.colony().bins()];
        watch.colony().believe(watch.inputs(wave(401)), answer);
        assertTrue(Colony.mass(answer, -0.06, 0.06) > 1.8 * Colony.flat(-0.06, 0.06),
            "the mirrors learned where we cross, and hold a part of their fire to follow it: " + Colony.mass(answer, -0.06, 0.06));
        Wave shot = wave(401);
        watch.tag(shot);
        watch.retag(shot);
        watch.bullet(shot, 0.0, 0.06, true);
        assertEquals(1, watch.colony().truths());
        assertEquals(1, watch.lines());
        assertEquals(0, watch.bullets(), "a bullet joins the evidence when its wave passes us");
        watch.visit(shot, 0.0, 0.06);
        watch.passed(shot, 0.0, 0.06, true, false);
        assertEquals(1, watch.bullets());
        assertTrue(watch.evidence() > 0, "the bullet hit where the watch held it likelier than the hit rate says: " + watch.evidence());
        Wave wide = wave(403);
        watch.tag(wide);
        watch.retag(wide);
        watch.visit(wide, 0.0, 0.06);
        watch.passed(wide, 0.0, 0.06, false, false);
        watch.passed(wide, 0.0, 0.06, false, false);
        assertEquals(2, watch.bullets(), "a wave's miss is settled once");
        assertEquals(1, watch.misses());
        assertEquals(1, watch.colony().absences());
        assertEquals(1, watch.colony().truths());
        // A bullet one of ours met: its line is paid and learned when seen, and it joins the evidence when its
        // wave passes us, as the hit it would have been or the miss it would have been.
        Wave met = wave(405);
        watch.tag(met);
        watch.retag(met);
        watch.bullet(met, 0.5, 0.06, false);
        assertEquals(2, watch.colony().truths());
        assertEquals(2, watch.lines());
        assertEquals(2, watch.bullets(), "not in the evidence until we know where we crossed");
        watch.visit(met, 0.0, 0.06);
        watch.passed(met, 0.0, 0.06, false, true);
        assertEquals(3, watch.bullets());
        assertEquals(1, watch.misses(), "a met bullet is no miss");
        assertEquals(1, watch.colony().absences(), "and pays nothing as one");
        Wave unseen = wave(407);
        watch.tag(unseen);
        watch.retag(unseen);
        watch.visit(unseen, 0.0, 0.06);
        watch.passed(unseen, 0.0, 0.06, false, true);
        assertEquals(3, watch.bullets(), "a met bullet whose line never reached the watch says nothing");

        List<String> lines = new ArrayList<>();
        MoveController m = controller();
        m.setColony(0.5, true, lines::add);
        m.initRound();
        assertTrue(lines.isEmpty(), "nothing to report before a wave has passed");
        pass(m, 1, 50);
        m.initRound();
        assertEquals(1, lines.size());
        assertTrue(lines.get(0).startsWith("COLONY,mov,0,"), lines.get(0));
        assertEquals(1, m.watch().colony().round(), "the colony's second round start turned it over");
    }
}
