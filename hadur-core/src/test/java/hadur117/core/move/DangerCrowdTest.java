package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

/** CROWD-1 to CROWD-7: the danger crowd's bins, inputs, members, weights, bank and distribution, and its price in the surf. */
class DangerCrowdTest {

    private static final BattleField FIELD = new BattleField(800, 600);
    private static final Point2D.Double ME = new Point2D.Double(400, 200);
    private static final Point2D.Double ENEMY = new Point2D.Double(400, 500);

    /** An enemy wave from 300 px north of us; {@code lateral} sets how fast we cross the line of fire. */
    private static Wave wave(long fireTime, double lateral) {
        Wave w = new Wave("abc.Shadow 3.83c", ENEMY, ME, 0, fireTime, 2.0, Math.PI / 2, lateral, 1, FIELD,
            new MovementPredictor(FIELD));
        w.setAccel(0).setDistance(ME.distance(ENEMY)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    private static CrowdMember.Knn member(String name, boolean bullets, double minRate) {
        return new CrowdMember.Knn(name, bullets, minRate, 1.0, 1.0, new int[] {CrowdInputs.FLIGHT, CrowdInputs.LATERAL},
            new double[] {1, 4}, 40, 1, 3, 6.0, 1000, false);
    }

    /** A member that always says one guess factor: a stand-in for a member that is right or wrong. */
    private static CrowdMember fixed(String name, double gf, double minRate) {
        return new CrowdMember(name, true, minRate, 1.0, 1.0) {
            @Override double[] say(Wave w, double[] in, DangerCrowd crowd) {
                double[] out = new double[crowd.bins().n];
                out[crowd.bins().bin(gf)] = 1;
                return out;
            }
            @Override void teach(double[] in, double guessFactor) { }
            @Override int size() { return 0; }
        };
    }

    @Test
    @Tag("CROWD-5")
    @DisplayName("the bins cover -1 to 1, count a bin by the part inside an interval, and smoothing keeps the shape's place")
    void bins() {
        CrowdBins bins = new CrowdBins(121);
        assertEquals(0, bins.bin(-1.0));
        assertEquals(120, bins.bin(1.0));
        assertEquals(60, bins.bin(0.0));
        assertEquals(0, bins.bin(-3.0), "outside the range falls in the end bin");
        double[] flat = new double[bins.n];
        java.util.Arrays.fill(flat, 1.0 / bins.n);
        assertEquals(1.0, bins.mass(flat, -1, 1), 1e-12);
        assertEquals(0.25, bins.mass(flat, -0.25, 0.25), 1e-12, "a quarter of the range holds a quarter of a flat one");
        assertEquals(bins.mass(flat, 0.1, 0.3), bins.mass(flat, 0.3, 0.1), 0.0, "either order");
        assertEquals(0.0, bins.mass(flat, 0.2, 0.2), 0.0);

        double[] spike = new double[bins.n];
        spike[bins.bin(0.5)] = 1;
        double[] spread = bins.smooth(spike, 12.0);
        assertEquals(spread[bins.bin(0.3)], bins.smoothedAt(spike, bins.bin(0.3), 12.0), 1e-12, "one bin of the same smoothing");
        CrowdBins.normalise(spread);
        int peak = 0;
        for (int i = 1; i < bins.n; i++) if (spread[i] > spread[peak]) peak = i;
        assertEquals(bins.bin(0.5), peak, "the peak stays where the spike was");
        assertTrue(bins.mass(spread, 0.4, 0.6) > 0.6 && bins.mass(spread, 0.4, 0.6) < 0.95,
            "most of it within a tenth of a guess factor, not all: " + bins.mass(spread, 0.4, 0.6));
        assertEquals(spread[peak - 3], spread[peak + 3], 1e-12, "the same either side");
        assertEquals(151, new CrowdBins(151).n, "as many bins as asked for");
    }

    @Test
    @Tag("CROWD-6")
    @DisplayName("the inputs read our last ticks: the timers stop at the first change, and the wave carries them")
    void inputs() {
        CrowdInputs ticks = new CrowdInputs();
        // 30 ticks at full speed, then brake for two ticks, then four ticks steady at 4.
        long t = 0;
        double x = 100;
        for (int i = 0; i < 30; i++) ticks.record(t++, x += 8, 300, 8);
        ticks.record(t++, x += 6, 300, 6);
        ticks.record(t++, x += 4, 300, 4);
        for (int i = 0; i < 4; i++) ticks.record(t++, x += 4, 300, 4);
        double[] raw = ticks.raw(17, 3, 0.25);
        assertEquals(0.0, raw[CrowdInputs.RAW_ACCEL], 1e-12, "steady now");
        assertEquals(4.0, raw[CrowdInputs.RAW_SPEED_CHANGE], 1e-12, "four ticks since the speed last changed");
        assertEquals(4.0, raw[CrowdInputs.RAW_BRAKE], 1e-12, "and since we last braked");
        assertEquals(36.0, raw[CrowdInputs.RAW_REVERSAL], 1e-12, "never reversed: every tick of the round so far");
        assertEquals(4 * 4 + 4 + 6 + 6 * 8, raw[CrowdInputs.RAW_MOVED_10], 1e-9,
            "twelve places back: four at 4, one at 4, one at 6, six at 8");
        assertEquals(17.0, raw[CrowdInputs.RAW_SHOTS], 0.0);
        // Reversing: the way we go is the newest tick's, and the timer counts from the flip.
        ticks.record(t++, x += 2, 300, 2);
        ticks.record(t++, x, 300, 0);
        ticks.record(t++, x -= 1, 300, -1);
        ticks.record(t++, x -= 2, 300, -2);
        raw = ticks.raw(17, 3, 0.25);
        assertEquals(2.0, raw[CrowdInputs.RAW_REVERSAL], 1e-12,
            "counted from the tick after we last went the old way: the tick we stood and the one we set off");
        assertEquals(0.0, raw[CrowdInputs.RAW_SPEED_CHANGE], 0.0, "the speed changed this tick");
        assertEquals(40.0, raw[CrowdInputs.RAW_BRAKE], 1e-12,
            "read against the way we go now, our speed has only ever risen: the whole round");
        // The same tick recorded again replaces it: had we held -1, the speed would not have changed.
        ticks.record(t - 1, x, 300, -1);
        raw = ticks.raw(17, 3, 0.25);
        assertEquals(0.0, raw[CrowdInputs.RAW_SPEED_CHANGE] - 1.0, 1e-12, "steady for one tick");
        assertEquals(2.0, raw[CrowdInputs.RAW_REVERSAL], 1e-12, "and the reversal is where it was");
        ticks.record(t - 1, x, 300, -2);
        raw = ticks.raw(17, 3, 0.25);
        assertEquals(1.0, raw[CrowdInputs.RAW_ACCEL], 1e-12, "speeding up the new way");

        Wave w = wave(40, 8);
        double[] bare = CrowdInputs.of(w, null);
        assertEquals(1.0, bare[CrowdInputs.ACCEL], 1e-12, "without our ticks nothing has changed");
        double[] in = CrowdInputs.of(w, raw);
        double flight = 300.0 / w.bulletSpeed();
        assertEquals(flight / 100, in[CrowdInputs.FLIGHT], 1e-12);
        assertEquals(1.0, in[CrowdInputs.SPEED], 1e-12);
        assertEquals(1.0, in[CrowdInputs.LATERAL], 1e-9, "square to the line of fire");
        assertEquals(0.5, in[CrowdInputs.ADVANCE], 1e-9, "neither closing nor leaving");
        assertEquals(1.5, in[CrowdInputs.ACCEL], 1e-12);
        assertEquals(2.0 / flight, in[CrowdInputs.REVERSAL], 1e-12);
        assertEquals(0.017, in[CrowdInputs.SHOTS], 1e-12);
        assertEquals(0.6, in[CrowdInputs.VIRTUALITY], 1e-12, "three ticks from a shot");
        w.firingWave = true;
        assertEquals(0.0, CrowdInputs.of(w, raw)[CrowdInputs.VIRTUALITY], 0.0, "a bullet's own wave");
        assertTrue(in[CrowdInputs.ESCAPE_AHEAD] > 0.5 && in[CrowdInputs.ESCAPE_AHEAD] <= 1.5);
        assertEquals(CrowdInputs.COUNT, CrowdInputs.NAMES.length);
        assertEquals(CrowdInputs.STICK_BEHIND, CrowdInputs.index("stick-behind"));
        assertEquals(-1, CrowdInputs.index("no-such-input"));
        ticks.newRound();
        assertEquals(0, ticks.kept());
    }

    @Test
    @Tag("CROWD-2")
    @DisplayName("a nearest-neighbour member puts its say where the bullets it was taught went in the situation asked about")
    void knnMemberLearnsBullets() {
        CrowdMember.Knn m = member("m", true, 0);
        DangerCrowd crowd = new DangerCrowd(List.of(m));
        CrowdBins bins = crowd.bins();
        assertNull(m.say(wave(1, 8), CrowdInputs.of(wave(1, 8), null), crowd), "nothing to say before it is taught");
        for (int i = 0; i < 30; i++) {
            m.teach(CrowdInputs.of(wave(i, 8), null), 0.6);     // crossing fast: the bullets went to 0.6
            m.teach(CrowdInputs.of(wave(i, 0), null), -0.2);    // standing: to -0.2
        }
        assertEquals(60, m.size());
        double[] fast = m.say(wave(100, 8), CrowdInputs.of(wave(100, 8), null), crowd);
        double[] still = m.say(wave(100, 0), CrowdInputs.of(wave(100, 0), null), crowd);
        assertNotNull(fast);
        assertTrue(fast[bins.bin(0.6)] > 5 * fast[bins.bin(-0.2)], "fast: the say is at 0.6");
        assertTrue(still[bins.bin(-0.2)] > 5 * still[bins.bin(0.6)], "still: at -0.2");
    }

    @Test
    @Tag("CROWD-2")
    @DisplayName("a member's memory keeps the newest outcomes and finds the nearest, by either distance")
    void store() {
        for (boolean cityBlock : new boolean[] {false, true}) {
            CrowdStore store = new CrowdStore(2, 4, cityBlock);
            for (int i = 0; i < 6; i++) store.add(new double[] {i, 0}, i / 10.0);   // 0 and 1 fall out
            assertEquals(4, store.size());
            double[] distances = new double[3];
            double[] found = new double[3];
            assertEquals(3, store.nearest(new double[] {3.2, 0}, 3, distances, found));
            assertEquals(0.3, found[0], 0.0, "nearest first");
            assertEquals(0.4, found[1], 0.0);
            assertEquals(0.2, found[2], 0.0);
            assertEquals(0.2, distances[0], 1e-12);
            assertEquals(2, store.nearest(new double[] {9, 0}, 2, distances, found));
            assertEquals(0.5, found[0], 0.0, "the oldest two are gone, the newest is nearest");
        }
        CrowdStore few = new CrowdStore(1, 10, true);
        few.add(new double[] {1}, 0.7);
        assertEquals(1, few.nearest(new double[] {0}, 5, new double[5], new double[5]), "fewer than asked for");
    }

    @Test
    @Tag("CROWD-2")
    @DisplayName("a neighbour member's remembered say of a wave is the say worked out afresh, whatever it learns between")
    void rememberedSayIsTheFreshSay() {
        java.util.Random random = new java.util.Random(11);
        for (int form = 0; form < 24; form++) {
            boolean cityBlock = form % 2 == 0;
            int cap = form % 3 == 0 ? 30 : 400;
            CrowdMember.Knn m = new CrowdMember.Knn("m", true, 0, 1.0, 1.0,
                new int[] {CrowdInputs.FLIGHT, CrowdInputs.LATERAL, CrowdInputs.ACCEL}, new double[] {1, 4, 2},
                12, 2, form % 4 == 0 ? 1 : 3, 6.0, cap, cityBlock);
            DangerCrowd crowd = new DangerCrowd(List.of(m));
            Wave[] waves = new Wave[6];
            double[][] ins = new double[waves.length][];
            for (int i = 0; i < waves.length; i++) {
                waves[i] = wave(10 + i, 0);
                ins[i] = point(random, form % 5 == 0);
            }
            for (int step = 0; step < 900; step++) {
                if (random.nextInt(3) == 0) {
                    m.teach(point(random, form % 5 == 0), random.nextDouble() * 2 - 1);
                } else {
                    int i = random.nextInt(waves.length);
                    if (random.nextInt(40) == 0) ins[i] = point(random, form % 5 == 0);
                    double[] said = m.say(waves[i], ins[i], crowd);
                    double[] fresh = m.sayPlain(ins[i], crowd);
                    assertArrayEquals(fresh, said, 0.0, "form " + form + " step " + step);
                    if (said != null) said[0] = -1;
                }
            }
        }
    }

    /** A random set of inputs; {@code coarse} for a few values only, so points tie. */
    private static double[] point(java.util.Random random, boolean coarse) {
        double[] in = new double[CrowdInputs.COUNT];
        for (int i = 0; i < in.length; i++) in[i] = coarse ? random.nextInt(3) : random.nextDouble();
        return in;
    }

    @Test
    @Tag("CROWD-9")
    @DisplayName("the pattern member's shared runs are what comparing every place tick by tick gives")
    void sharedRunsAreTheSlowCount() {
        java.util.Random random = new java.util.Random(5);
        for (int form = 0; form < 40; form++) {
            int n = 1 + random.nextInt(300);
            int values = 1 + form % 4;   // one value over and over, up to a few
            int[] line = new int[n + 3];
            for (int j = 0; j < line.length; j++) line[j] = random.nextInt(values);
            int[] out = new int[line.length];
            CrowdMember.Pattern.sharedRuns(line, n, out);
            for (int j = 0; j < n; j++) {
                int same = 0;
                while (j + same < n && line[same] == line[j + same]) same++;
                assertEquals(same, out[j], "place " + j + " of " + n);
            }
        }
    }

    @Test
    @Tag("CROWD-2")
    @DisplayName("bullets teach the bullet-taught members and crossings the flatteners, never the other way")
    void bulletsAndVisitsTeachTheirOwn() {
        CrowdMember.Knn shots = member("shots", true, 0);
        CrowdMember.Knn visits = member("visits", false, 0);
        DangerCrowd crowd = new DangerCrowd(List.of(shots, visits));
        for (int i = 0; i < 5; i++) crowd.onVisit(wave(i, 8), wave(i, 8).firingAngle(0.1));
        assertEquals(0, shots.size());
        assertEquals(5, visits.size());
        for (int i = 0; i < 3; i++) crowd.onBullet(wave(i, 8), wave(i, 8).firingAngle(0.4));
        assertEquals(3, shots.size());
        assertEquals(5, visits.size());
        assertEquals(3, crowd.bullets());
    }

    @Test
    @Tag("CROWD-3")
    @DisplayName("a member that had its say on the bullets seen outweighs one that did not; the first bullet is not counted")
    void weightsFollowTheBullets() {
        DangerCrowd crowd = new DangerCrowd(List.of(fixed("right", 0.5, 0), fixed("wrong", -0.5, 0)));
        Wave w = wave(1, 8);
        assertEquals(0.5, crowd.weight(0), 1e-12, "equal before any bullet");
        crowd.onBullet(w, w.firingAngle(0.5));
        assertEquals(0.5, crowd.weight(0), 1e-12, "and after the first, which is not counted");
        crowd.onBullet(w, w.firingAngle(0.5));
        assertEquals(1.0 + crowd.settings().floor, crowd.members().get(0).mean(crowd.settings().keep), 1e-9,
            "one bullet counted: the mean is that bullet's score in full");
        for (int i = 3; i < 12; i++) crowd.onBullet(w, w.firingAngle(0.5));
        assertTrue(crowd.weight(0) > 0.99, "ten bullets where it said: " + crowd.weight(0));
        assertEquals(1.0, crowd.weight(0) + crowd.weight(1), 1e-12);
        assertTrue(crowd.members().get(1).mean(crowd.settings().keep) < 0.01);
        // The distribution follows: nearly all of it where the proven member says.
        double[] dist = crowd.distribution(wave(50, 8));
        // The smoothing leaves 1 - exp(-12 x 0.15), about 83%, within 0.15 of a single spike.
        assertTrue(crowd.bins().mass(dist, 0.35, 0.65) > 0.8, "mass round 0.5: " + crowd.bins().mass(dist, 0.35, 0.65));

        // With a gain, what the smoothing gathers at the bullet's bin counts too: a near miss scores.
        DangerCrowd.Settings gained = new DangerCrowd.Settings();
        gained.gain = 2.0;
        DangerCrowd near = new DangerCrowd(gained, List.of(fixed("near", 0.3, 0)));
        DangerCrowd plain = new DangerCrowd(List.of(fixed("near", 0.3, 0)));
        for (int i = 0; i < 3; i++) {
            near.onBullet(w, w.firingAngle(0.5));
            plain.onBullet(w, w.firingAngle(0.5));
        }
        assertEquals(plain.settings().floor, plain.members().get(0).mean(0.95), 1e-9, "no say on the body: the floor");
        assertEquals(gained.floor + 2.0 * Math.exp(-12.0 * near.bins().width * (near.bins().bin(0.5) - near.bins().bin(0.3))),
            near.members().get(0).mean(0.95), 1e-9);
    }

    @Test
    @Tag("CROWD-4")
    @DisplayName("a member is on inside its hit-rate band, or once its share of the weight is well over an equal one")
    void bandsAndProof() {
        List<CrowdMember> members = new ArrayList<>();
        members.add(fixed("a", -0.5, 0));
        members.add(fixed("b", 0.0, 0));
        members.add(fixed("late", 0.5, 0.09));     // on from a hit rate of 9%
        DangerCrowd crowd = new DangerCrowd(members);
        assertEquals(0.0, crowd.hitRate(), 0.0);
        assertTrue(crowd.on(0) && crowd.on(1));
        assertFalse(crowd.on(2), "under its band before any shot");
        for (int i = 0; i < 100; i++) crowd.onPass(i < 3);
        assertEquals(0.03, crowd.hitRate(), 1e-12);
        assertEquals(0.84 * Math.sqrt(0.03 * 0.97 / 100), crowd.hitRateMargin(), 1e-12);
        assertFalse(crowd.on(2), "3% and its margin are under the band");
        for (int i = 0; i < 20; i++) crowd.onPass(i < 7);
        assertEquals(10.0 / 120, crowd.hitRate(), 1e-12);
        assertTrue(crowd.on(2), "the band is met within the rate's margin");

        // Out of band, but every bullet lands where it says: it proves itself and comes on.
        DangerCrowd cold = new DangerCrowd(List.of(fixed("a", -0.5, 0), fixed("b", 0.0, 0), fixed("late", 0.5, 0.09)));
        Wave w = wave(1, 8);
        assertFalse(cold.on(2));
        for (int i = 0; i < 12; i++) cold.onBullet(w, w.firingAngle(0.5));
        assertTrue(cold.on(2), "proven by the bullets");
        assertTrue(cold.weight(2) > 0.9);
    }

    @Test
    @Tag("CROWD-5")
    @DisplayName("the distribution sums to 1, is flat with nothing to go on, and is kept for a wave until a bullet is seen")
    void distribution() {
        DangerCrowd empty = new DangerCrowd(List.of(member("m", true, 0)));
        Wave w = wave(1, 8);
        double[] flat = empty.distribution(w);
        assertEquals(1.0 / empty.bins().n, flat[7], 1e-12);

        DangerCrowd crowd = new DangerCrowd(List.of(fixed("a", 0.5, 0), fixed("b", -0.5, 0)));
        double[] first = crowd.distribution(w);
        double sum = 0;
        for (double v : first) sum += v;
        assertEquals(1.0, sum, 1e-9);
        assertTrue(first == crowd.distribution(w), "the same array until something is learned");
        crowd.onBullet(wave(2, 8), wave(2, 8).firingAngle(0.5));
        crowd.onBullet(wave(3, 8), wave(3, 8).firingAngle(0.5));
        assertFalse(first == crowd.distribution(w), "a bullet seen: worked out again");
        assertTrue(crowd.bins().mass(crowd.distribution(w), 0.35, 0.65) > crowd.bins().mass(first, 0.35, 0.65));

        // A flattener has no say on a wave without a bullet where the bank says so.
        DangerCrowd.Settings s = new DangerCrowd.Settings();
        s.flattenIdle = false;
        CrowdMember.Knn visits = member("visits", false, 0);
        DangerCrowd picky = new DangerCrowd(s, List.of(visits));
        for (int i = 0; i < 9; i++) picky.onVisit(wave(i, 8), wave(i, 8).firingAngle(0.5));
        Wave idle = wave(20, 8);
        assertEquals(1.0 / picky.bins().n, picky.distribution(idle)[3], 1e-12, "idle wave: flat");
        Wave shot = wave(21, 8);
        shot.firingWave = true;
        assertTrue(picky.bins().mass(picky.distribution(shot), 0.35, 0.65) > 0.8, "a bullet's wave: the flattener speaks");
    }

    @Test
    @Tag("CROWD-5")
    @DisplayName("on the field-reach scale a guess factor is the angle over the escape angle the field leaves on its side")
    void reachScale() {
        DangerCrowd.Settings s = new DangerCrowd.Settings();
        s.reach = true;
        DangerCrowd crowd = new DangerCrowd(s, List.of(fixed("a", 0.5, 0)));
        // We are 200 px from the top wall with the enemy below: going either way the field cuts the escape short.
        Wave w = wave(1, 8);
        double[] in = crowd.inputs(w);
        double open = Math.asin(8.0 / w.bulletSpeed());
        double ahead = in[CrowdInputs.ESCAPE_AHEAD] * open;
        assertEquals(0.5, crowd.guessFactor(w, w.absBearing + w.orbitDirection * 0.5 * ahead), 1e-9);
        assertEquals(-0.5, crowd.guessFactor(w, w.absBearing - w.orbitDirection * 0.5 * in[CrowdInputs.ESCAPE_BEHIND] * open), 1e-9);
        assertEquals(DangerCrowd.EDGE, crowd.guessFactor(w, w.absBearing + w.orbitDirection * 3 * ahead), 0.0, "kept inside 1");
        DangerCrowd openScale = new DangerCrowd(List.of(fixed("a", 0.5, 0)));
        assertEquals(w.guessFactor(w.absBearing + 0.2), openScale.guessFactor(w, w.absBearing + 0.2), 0.0, "the open scale is the wave's own");
    }

    @Test
    @Tag("CROWD-7")
    @DisplayName("a bank's lines make the crowd: its settings, its members and their inputs; a line it cannot read is refused by name")
    void bank() {
        DangerCrowd ours = CrowdBank.ours();
        assertEquals(10, ours.members().size());
        assertEquals("head-on", ours.members().get(0).name);
        assertTrue(ours.members().get(3).taughtByBullets);
        assertFalse(ours.members().get(9).taughtByBullets, "the last two are flatteners");
        assertEquals(0.08, ours.members().get(9).minRate, 0.0);
        assertEquals(121, ours.bins().n);

        DangerCrowd made = CrowdBank.build(new String[] {
            "# a comment",
            "crowd settings bins=151 lambda=13 trust=0.9 renorm=1 keep=0.9 power=3 proven=2 floor=0.001 gain=2"
                + " body=1.4 scale=reach metric=block margin=1.5,1,30 idle=0",
            "aim hot band=0:0.5 factor=0.7 spread=20 centre=0.01 say=head-on@1:1,head-on@0:0.5",
            "here last band=0.05:1 mirror=0.25",
            "knn one taught=visits band=0.1:1 factor=2 k=50 least=5 over=10 cap=3000 fall=4 in=flight:2.5,stick-ahead:1",
        });
        DangerCrowd.Settings s = made.settings();
        assertEquals(151, made.bins().n);
        assertEquals(13.0, s.lambda, 0.0);
        assertEquals(0.9, s.trust, 0.0);
        assertTrue(s.renorm && s.reach && !s.flattenIdle);
        assertEquals(3.0, s.power, 0.0);
        assertEquals(2.0, s.gain, 0.0);
        assertEquals(1.4, s.body, 0.0, "the body's width in a score");
        assertEquals(1.0, CrowdBank.ours().settings().body, 0.0, "one robot wide unless the bank says");
        assertEquals(1.5, s.early, 0.0);
        assertEquals(30, s.lateFrom);
        assertEquals(3, made.members().size());
        assertEquals(0.5, made.members().get(0).maxRate, 0.0);
        assertEquals(0.7, made.members().get(0).multiplier, 0.0);
        assertTrue(made.members().get(1) instanceof CrowdMember.Here);
        assertFalse(made.members().get(2).taughtByBullets);
        assertEquals(2.0, made.members().get(2).multiplier, 0.0);

        for (String bad : new String[] {
            "knn x in=no-such-input:1", "knn x taught=bullets", "aim x say=sideways@1:1", "aim x say=head-on@7:1",
            "knn x in=flight:1 colour=red", "wave x", "crowd settings bins=many", "knn x in=flight:1 k=3 k=4", "aim x",
        }) {
            IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> CrowdBank.build(new String[] {bad}), bad);
            assertTrue(e.getMessage().contains(bad.split(" ")[1]), "the message names the line: " + e.getMessage());
        }
        assertThrows(IllegalArgumentException.class, () -> CrowdBank.build(new String[] {"crowd settings bins=121"}), "no member");
    }

    @Test
    @Tag("CROWD-1")
    @DisplayName("off, the surf's price is the views' own; on, it is the crowd's mass on the intersection, cut by the shadows")
    void priceInTheSurf() {
        MoveController plain = new MoveController(FIELD, new MovementPredictor(FIELD));
        MoveController crowded = new MoveController(FIELD, new MovementPredictor(FIELD));
        assertNull(plain.crowd());
        assertEquals(-1, plain.crowdBullets());
        crowded.setCrowd(true);
        assertNotNull(crowded.crowd());
        Wave w = wave(1, 8);
        Wave.Intersection at = new Wave.Intersection(w.firingAngle(0.5), 18.0 / 300);
        // Nothing learned: the crowd is flat, so the price is the intersection's share of the range.
        double width = (w.guessFactor(at.angle + at.bandwidth) - w.guessFactor(at.angle - at.bandwidth)) / 2;
        assertEquals(Math.abs(width), crowded.getDangerScore(w, at, 0), 1e-9);
        // Twenty bullets at 0.5 in this situation: the crowd's price there rises well above the flat share.
        for (int i = 0; i < 20; i++) {
            Wave hit = wave(i, 8);
            double angle = hit.firingAngle(0.5);
            crowded.logBulletHit(hit, new Point2D.Double(ENEMY.x + 280 * Math.sin(angle), ENEMY.y + 280 * Math.cos(angle)), 0, i + 30);
        }
        assertEquals(20, crowded.crowd().bullets());
        crowded.clearNeighborCache();
        double here = crowded.getDangerScore(wave(60, 8), at, 0);
        Wave away = wave(60, 8);
        double there = crowded.getDangerScore(away, new Wave.Intersection(away.firingAngle(-0.5), 18.0 / 300), 0);
        assertTrue(here > 0.5, "most of the distribution on the body at 0.5: " + here);
        assertTrue(there < 0.02, "and next to none at -0.5: " + there);

        // A shadow over half the body lets half the danger through; a bank's trust believes less of it.
        Wave shaded = wave(61, 8);
        List<double[]> half = List.of(new double[] {at.angle - at.bandwidth, at.angle, 0.0},
            new double[] {at.angle, at.angle + at.bandwidth, 1.0});
        List<double[]> whole = List.of(new double[] {at.angle - at.bandwidth, at.angle + at.bandwidth, 1.0});
        DangerCrowd crowd = crowded.crowd();
        assertTrue(crowd.mass(shaded, half) < crowd.mass(shaded, whole));
        DangerCrowd.Settings s = new DangerCrowd.Settings();
        s.trust = 0.5;
        DangerCrowd doubting = new DangerCrowd(s, List.of(fixed("a", 0.5, 0)));
        DangerCrowd trusting = new DangerCrowd(List.of(fixed("a", 0.5, 0)));
        assertEquals(doubting.mass(shaded, whole) - 0.5 * (doubting.mass(shaded, whole) - trusting.mass(shaded, half)),
            doubting.mass(shaded, half), 1e-12, "half the shadowed part still counts");
        // Scaled to what the shadows leave of the whole wave, an unshadowed wave's price is unchanged.
        DangerCrowd.Settings r = new DangerCrowd.Settings();
        r.renorm = true;
        DangerCrowd scaled = new DangerCrowd(r, List.of(fixed("a", 0.5, 0)));
        assertEquals(trusting.mass(shaded, whole), scaled.mass(shaded, whole), 1e-9);

        crowded.setCrowd(false);
        assertNull(crowded.crowd(), "off drops the crowd");
    }

    @Test
    @Tag("CROWD-6")
    @DisplayName("a waiting wave that turns out to be a real shot at the guessed power has its inputs and distribution worked out again")
    void waitingWaveBecomesAShot() {
        DangerCrowd crowd = new DangerCrowd(List.of(member("near", true, 0.0)));
        Wave w = wave(50, 8);
        w.firingWave = false;
        crowd.tag(w, new CrowdInputs().raw(4, 3, 0.0));
        assertEquals(0.6, crowd.inputs(w)[CrowdInputs.VIRTUALITY], 1e-12, "three ticks from a shot while it waits");
        double[] waiting = crowd.distribution(w);
        assertSame(waiting, crowd.distribution(w), "kept while nothing changes");
        double speed = w.bulletSpeed();
        w.firingWave = true;
        assertEquals(speed, w.bulletSpeed(), 0.0, "the shot came at the guessed power");
        assertEquals(0.0, crowd.inputs(w)[CrowdInputs.VIRTUALITY], 0.0, "a bullet's own wave");
        assertNotSame(waiting, crowd.distribution(w), "and its distribution is worked out again");
    }

    @Test
    @Tag("CROWD-5")
    @DisplayName("a crossing teaches the flatteners but leaves the distributions kept for waves in the air; the next bullet seen redoes them")
    void crossingLeavesKeptDistributions() {
        CrowdMember.Knn flattener = member("visits", false, 0.0);
        DangerCrowd crowd = new DangerCrowd(List.of(member("near", true, 0.0), flattener));
        Wave inAir = wave(60, 8);
        double[] kept = crowd.distribution(inAir);
        Wave crossed = wave(40, 8);
        crowd.onVisit(crossed, crossed.absBearing + 0.1);
        assertEquals(1, flattener.size(), "the flattener learned the crossing");
        assertSame(kept, crowd.distribution(inAir), "the wave in the air keeps its distribution");
        crowd.onBullet(crossed, crossed.absBearing + 0.1);
        assertNotSame(kept, crowd.distribution(inAir), "a bullet seen redoes it");
    }

    @Test
    @Tag("CROWD-6")
    @DisplayName("the enemy gun's heat the crowd is given follows the recorded shots: set by a shot's power, cooling each tick, never under 0")
    void heatFollowsTheShots() {
        hadur117.core.policy.EnemyGunHeat heat = new hadur117.core.policy.EnemyGunHeat(0.1);
        heat.newRound();
        assertEquals(30.0, heat.at(0) / 0.1, 1e-9, "a round starts 30 ticks from a shot");
        assertEquals(0.0, heat.at(31), 0.0, "cool by tick 30");
        heat.shot(40, 2.0);
        assertEquals(14.0, heat.at(40) / 0.1, 1e-9, "a power 2 shot heats the gun by 1.4");
        assertEquals(9.0, heat.at(45) / 0.1, 1e-9, "five ticks on, nine to go");
        assertEquals(0.0, heat.at(60), 0.0);
        // What the crowd keeps is the lesser of those ticks and one more than the ticks since the last shot.
        MoveController crowded = new MoveController(FIELD, new MovementPredictor(FIELD));
        crowded.setCrowd(true);
        Wave w = wave(3, 8);
        crowded.tagCrowd(w, 3, ME, 8, heat.at(45) / 0.1);
        assertEquals(4.0, crowded.crowd().raw(w)[CrowdInputs.RAW_VIRTUALITY], 1e-12, "no shot seen by the crowd yet: one more than the tick");
        crowded.tagCrowd(w, 3, ME, 8, 2.0);
        assertEquals(2.0, crowded.crowd().raw(w)[CrowdInputs.RAW_VIRTUALITY], 1e-12, "two ticks of heat left");
    }

    @Test
    @Tag("CROWD-6")
    @DisplayName("with the crowd on, the crowd keeps our last ticks and the enemy's shots for a wave made on a tick; off, nothing")
    void tagging() {
        MoveController plain = new MoveController(FIELD, new MovementPredictor(FIELD));
        Wave w = wave(5, 8);
        plain.tagCrowd(w, 5, ME, 8, 12);
        assertNull(plain.crowd(), "off: nothing is kept");
        MoveController crowded = new MoveController(FIELD, new MovementPredictor(FIELD));
        crowded.setCrowd(true);
        for (int t = 0; t < 6; t++) {
            w = wave(t, 8);
            crowded.tagCrowd(w, t, new Point2D.Double(400 + 8 * t, 200), 8, 12 - t);
        }
        double[] kept = crowded.crowd().raw(w);
        assertNotNull(kept);
        assertEquals(32.0, kept[CrowdInputs.RAW_MOVED_10], 1e-9, "read as the tick before stood: four ticks of 8 px");
        assertEquals(5.0, kept[CrowdInputs.RAW_VIRTUALITY], 1e-12, "no shot yet: the lesser of gun heat and ticks since the start, a tick ago");
        assertEquals(0.0, kept[CrowdInputs.RAW_HERE], 0.0, "no bullet in the air");
        assertEquals(32.0 / 80.0, crowded.crowd().inputs(w)[CrowdInputs.MOVED_10], 1e-12, "and the inputs read it");
        crowded.initRound();
        assertNull(crowded.crowd().raw(w), "a new round forgets the last one's waves");
    }

    private static Wave waveAt(Point2D.Double enemy, Point2D.Double me, double heading, double velocity, double power) {
        Wave w = new Wave("abc.Shadow 3.83c", enemy, me, 0, 10, power, heading, velocity, 1, FIELD,
            new MovementPredictor(FIELD));
        w.setAccel(0).setDistance(me.distance(enemy)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    @Test
    @Tag("CROWD-6")
    @DisplayName("what each input measures is fixed: our state is the earlier wave's, the bullet the later one's, and the orbit wall reads near, not room")
    void inputsLocked() {
        // The tick before: 300 px off, crossing at full speed. The shot's own wave: a tick on, slower, power 3.
        Wave state = waveAt(ENEMY, ME, Math.PI / 2, 8, 2.0);
        Wave shot = waveAt(ENEMY, new Point2D.Double(404, 200), Math.PI / 2, 4, 3.0);
        shot.firingWave = true;
        double[] raw = new double[CrowdInputs.RAW];
        raw[CrowdInputs.RAW_ACCEL] = -2;
        raw[CrowdInputs.RAW_SPEED_CHANGE] = 3;
        raw[CrowdInputs.RAW_REVERSAL] = 90;
        raw[CrowdInputs.RAW_BRAKE] = 12;
        raw[CrowdInputs.RAW_MOVED_10] = 60;
        raw[CrowdInputs.RAW_MOVED_20] = 120;
        raw[CrowdInputs.RAW_SHOTS] = 250;
        raw[CrowdInputs.RAW_VIRTUALITY] = 4;
        double[] in = CrowdInputs.of(state, shot, raw);
        assertEquals(CrowdInputs.COUNT, in.length);
        assertEquals(18, CrowdInputs.NAMES.length, "eighteen inputs, one name each");
        double flight = 300.0 / 11.0;
        assertEquals(flight / 100, in[CrowdInputs.FLIGHT], 1e-12, "the distance of the tick before at the shot's own bullet speed");
        assertEquals(1.0, in[CrowdInputs.SPEED], 1e-12, "the speed of the tick before, over 8");
        assertEquals(1.0, in[CrowdInputs.LATERAL], 1e-9, "its part across the line of fire, over 8");
        assertEquals(0.5, in[CrowdInputs.ADVANCE], 1e-9, "half when neither closing nor leaving");
        assertEquals(0.0, in[CrowdInputs.ACCEL], 1e-12, "2 plus the change over 2, never under 0");
        assertEquals(3.0 / flight, in[CrowdInputs.SPEED_CHANGE], 1e-12, "timers are ticks over the flight");
        assertEquals(70.0 / flight, in[CrowdInputs.REVERSAL], 1e-12, "and never more than 70 ticks");
        assertEquals(12.0 / flight, in[CrowdInputs.BRAKE], 1e-12);
        assertEquals(60.0 / 80, in[CrowdInputs.MOVED_10], 1e-12, "the short distance over 80 px");
        assertEquals(120.0 / 160, in[CrowdInputs.MOVED_20], 1e-12, "the long one over 160");
        assertEquals(0.25, in[CrowdInputs.SHOTS], 1e-12, "shots over 1,000");
        assertEquals(0.0, in[CrowdInputs.VIRTUALITY], 0.0, "a real shot's wave");
        shot.firingWave = false;
        assertEquals(4.0 / 5, CrowdInputs.of(state, shot, raw)[CrowdInputs.VIRTUALITY], 1e-12, "a waiting wave: ticks over 5");
        double[] walls = state.wallFeatures(shot.bulletSpeed());
        assertEquals(walls[0], in[CrowdInputs.ESCAPE_AHEAD], 0.0, "the walls of the tick before at the shot's speed");
        assertEquals(walls[1], in[CrowdInputs.ESCAPE_BEHIND], 0.0);
        assertEquals(walls[2], in[CrowdInputs.STICK_AHEAD], 0.0);
        assertEquals(walls[3], in[CrowdInputs.STICK_BEHIND], 0.0);
        assertArrayEquals(state.wallFeatures(), state.wallFeatures(state.bulletSpeed()), 0.0, "the wave's own walls are unchanged");

        // The orbit wall: open field three quarters of an escape angle round reads next to nothing ...
        assertTrue(in[CrowdInputs.ORBIT_AHEAD] < 0.001 && in[CrowdInputs.ORBIT_BEHIND] < 0.001,
            "open field: " + in[CrowdInputs.ORBIT_AHEAD] + " " + in[CrowdInputs.ORBIT_BEHIND]);
        // ... and in a corner, where the orbit leaves the field both ways, it reads full.
        Wave cornered = waveAt(new Point2D.Double(400, 300), new Point2D.Double(780, 580), Math.PI / 2, 8, 2.0);
        double[] tight = CrowdInputs.of(cornered, cornered, raw);
        assertEquals(1.0, tight[CrowdInputs.ORBIT_AHEAD], 1e-12, "walled in ahead");
        assertEquals(1.0, tight[CrowdInputs.ORBIT_BEHIND], 1e-12, "and behind");
        // Near the top wall: open the way that leads down the field, walled the other.
        double open = Math.asin(8.0 / 14.0);
        Wave side = waveAt(new Point2D.Double(400, 300), new Point2D.Double(700, 500), Math.PI / 2, 8, 2.0);
        double ahead = CrowdInputs.orbitWall(side, 1, open);
        double behind = CrowdInputs.orbitWall(side, -1, open);
        assertTrue(ahead < 0.001 && behind == 1.5, "open one way, walled the other: " + ahead + " " + behind);
        assertEquals(CrowdInputs.orbitWall(side, side.orbitDirection, open) / 1.5,
            CrowdInputs.of(side, side, raw)[CrowdInputs.ORBIT_AHEAD], 1e-12, "ahead is the way we orbit, over 1.5");
        assertEquals(0.0, CrowdInputs.orbitWall(new Wave("x", ENEMY, ME, 0, 1, 2.0, 0, 0, 1, null, null), 1, open), 0.0,
            "no field, no wall");
    }

    @Test
    @Tag("CROWD-8")
    @DisplayName("a member's opening factor counts while the enemy's bullets keep to the middle, and the first bullet off it ends that")
    void opening() {
        CrowdMember middle = fixed("middle", 0.0, 0);
        middle.opening = 2.0;
        DangerCrowd crowd = new DangerCrowd(List.of(middle, fixed("side", 0.6, 0)));
        Wave w = wave(1, 8);
        CrowdBins bins = crowd.bins();
        double before = bins.mass(crowd.distribution(w), -0.2, 0.2) / bins.mass(crowd.distribution(w), 0.4, 0.8);
        assertEquals(2.0, before, 0.03, "twice the other's say while it lasts");
        assertTrue(crowd.middling());
        crowd.onBullet(w, w.firingAngle(0.05));
        assertTrue(crowd.middling(), "a bullet at the middle changes nothing");
        crowd.onBullet(w, w.firingAngle(0.6));
        assertFalse(crowd.middling(), "one bullet off the middle ends the opening");
        Wave later = wave(2, 8);
        double[] d = crowd.distribution(later);
        double after = bins.mass(d, -0.2, 0.2) / bins.mass(d, 0.4, 0.8);
        middle.opening = 50.0;
        double[] again = crowd.distribution(wave(3, 8));
        assertEquals(after, bins.mass(again, -0.2, 0.2) / bins.mass(again, 0.4, 0.8), 1e-9, "and the factor no longer counts");

        DangerCrowd old = new DangerCrowd(List.of(fixed("middle", 0.0, 0), fixed("side", 0.6, 0)));
        for (int round = 0; round < 7; round++) old.onRound();
        old.onBullet(w, w.firingAngle(0.6));
        assertTrue(old.middling(), "from the bank's round on, one bullet off the middle is forgiven");
        old.onBullet(w, w.firingAngle(-0.6));
        assertFalse(old.middling(), "the second is not");
    }

    @Test
    @Tag("CROWD-9")
    @DisplayName("the pattern member finds where the run of ticks before a wave occurred before and says we go on as we went on then")
    void pattern() {
        CrowdMember.Pattern pattern = new CrowdMember.Pattern("pattern", 0, 1, 1.0, 64, 40, 10, 1000);
        DangerCrowd crowd = new DangerCrowd(List.of(pattern));
        Wave w = wave(400, 8);
        double[] raw = new double[CrowdInputs.RAW];
        crowd.tag(w, raw);
        assertNull(pattern.say(w, crowd.inputs(w), crowd), "nothing kept, nothing to say");
        // 25 ticks one way, 25 the other, over and over; fractions of a px are dropped.
        for (int t = 0; t < 400; t++) crowd.onTick(t % 50 < 25 ? 8.9 : -8.9);
        assertEquals(400, crowd.ticks());
        assertEquals(400, pattern.size());
        raw[CrowdInputs.RAW_TICK] = 400;
        raw[CrowdInputs.RAW_SPAN] = 71;
        double[] say = pattern.say(w, crowd.inputs(w), crowd);
        assertNotNull(say);
        // The wave is made as a spell the other way ends, so each earlier such place was followed by a
        // spell at +8: 22 ticks of flight at 14 px a tick over 300 px, 176 px across.
        int expected = crowd.bins().bin(crowd.guessFactor(w, w.absBearing + 176.0 / 300.0));
        double total = 0;
        for (int b = 0; b < say.length; b++) {
            total += say[b];
            if (b != expected) assertEquals(0.0, say[b], 0.0, "all of it at one place: bin " + b);
        }
        // Six places share the whole run of 40 (40, 20, 13, 10, 8, 6 in whole parts), then the nearest four
        // speak again for a run of 39 (5, 4, 4, 3).
        assertEquals(113.0, total, 0.0);
        raw[CrowdInputs.RAW_TICK] = 5000;
        raw[CrowdInputs.RAW_SPAN] = 71;
        assertNull(pattern.say(w, crowd.inputs(w), crowd), "a wave from ticks it does not hold");
        assertNull(pattern.say(wave(401, 8), crowd.inputs(w), crowd), "a wave it was told nothing of");
        pattern.teach(new double[CrowdInputs.COUNT], 0.3);
        assertEquals(400, pattern.size(), "crossings teach it nothing: it reads our ticks");
        // It keeps no more than its cap, and still answers from what it holds.
        for (int t = 400; t < 2400; t++) crowd.onTick(t % 50 < 25 ? 8 : -8);
        assertEquals(1000, pattern.size());
        raw[CrowdInputs.RAW_TICK] = 2400;
        raw[CrowdInputs.RAW_SPAN] = 71;
        assertNotNull(pattern.say(w, crowd.inputs(w), crowd));
        assertThrows(IllegalArgumentException.class, () -> new CrowdMember.Pattern("p", 0, 1, 1, 64, 40, 10, 100));

        DangerCrowd made = CrowdBank.build(new String[] {
            "crowd settings middle=0.2,3",
            "aim hot band=0:1 factor=0.5 open=2 spread=0 centre=0.01 say=head-on@1:2",
            "pattern pattern band=0.06:1 factor=0.5 ahead=64 longest=40 places=10 cap=30000",
        });
        assertEquals(0.2, made.settings().middle, 0.0);
        assertEquals(3, made.settings().middleRounds);
        assertEquals(2.0, made.members().get(0).opening, 0.0);
        assertEquals(1.0, made.members().get(1).opening, 0.0);
        assertFalse(made.members().get(1).taughtByBullets, "a flattener");
        assertThrows(IllegalArgumentException.class, () -> CrowdBank.build(new String[] {"crowd settings middle=0.2", "here h"}));
    }

    @Test
    @Tag("CROWD-10")
    @DisplayName("the crowd's own simple aims: walking on straight, stopping at a wall, turning on, at our mean speed, and the one-line rule")
    void ownAims() {
        // We are 200 px north of the shooter, heading east at 8.
        double[] s = {400, 300, Math.PI / 2, 8, 0, 8, 400, 100, 0};
        double walk = CrowdAims.angle(CrowdAims.WALK, s, 14, FIELD, 8);
        // 16 ticks are walked (16 x 14 = 224 falls short of the 233 px we are off by then; 17 x 14 does not): 128 px east.
        assertEquals(Math.atan2(128, 200), walk, 1e-12);
        assertEquals(walk, CrowdAims.angle(CrowdAims.WALK_STOP, s, 14, FIELD, 8), 0.0, "no wall in the way");
        assertEquals(walk, CrowdAims.angle(CrowdAims.ARC_STOP, s, 14, FIELD, 8), 0.0, "no turn: the same walk");
        assertEquals(0.0, CrowdAims.angle(CrowdAims.WALK_MEAN, s, 14, FIELD, 0), 1e-12, "a mean speed of nothing: where we stand");
        assertEquals(walk, CrowdAims.angle(CrowdAims.WALK_MEAN, s, 14, FIELD, 8), 0.0);
        assertEquals(Math.asin(8.0 / 13.0), CrowdAims.angle(CrowdAims.FIXED, s, 14, FIELD, 8), 1e-12, "square to the line at 8, over 13");
        // Next to the east wall the walk that stops ends at the wall; the plain one walks through it.
        double[] near = {760, 300, Math.PI / 2, 8, 0, 8, 400, 100, 0};
        assertEquals(Math.atan2(782 - 400, 200), CrowdAims.angle(CrowdAims.WALK_STOP, near, 14, FIELD, 8), 1e-12);
        assertTrue(CrowdAims.angle(CrowdAims.WALK, near, 14, FIELD, 8) > CrowdAims.angle(CrowdAims.WALK_STOP, near, 14, FIELD, 8));
        assertEquals(CrowdAims.angle(CrowdAims.WALK, near, 14, FIELD, 8), CrowdAims.angle(CrowdAims.WALK_STOP, near, 14, null, 8), 0.0,
            "no field, no wall");
        // Turning: a turn no robot at that speed can make is cut to the one it can (10 degrees less 0.75 a px of speed).
        double[] hard = {400, 300, Math.PI / 2, 8, 1.0, 8, 400, 100, 0};
        double[] most = {400, 300, Math.PI / 2, 8, Math.PI / 18 - 8 * Math.PI / 240, 8, 400, 100, 0};
        assertEquals(CrowdAims.angle(CrowdAims.ARC_STOP, most, 14, FIELD, 8), CrowdAims.angle(CrowdAims.ARC_STOP, hard, 14, FIELD, 8), 0.0);
        assertTrue(CrowdAims.angle(CrowdAims.ARC_STOP, most, 14, FIELD, 8) != walk, "and the turn bends the walk");

        // A bank names them like the core's aims, and the member speaks from the wave's states.
        DangerCrowd made = CrowdBank.build(new String[] {
            "aim walker spread=0 say=walk@1:1,walk-mean@1:1,linear@1:1",
        });
        Wave w = wave(5, 8);
        assertNull(made.members().get(0).say(w, made.inputs(w), made), "no states on the wave, nothing to say");
        w.aimStates = new double[][] {null, s};
        double[] raw = new double[CrowdInputs.RAW];
        raw[CrowdInputs.RAW_MEAN_SPEED] = 0;
        made.tag(w, raw);
        double[] say = made.members().get(0).say(w, made.inputs(w), made);
        assertNotNull(say);
        double all = 0;
        for (double v : say) all += v;
        assertEquals(3.0, all, 1e-9, "all three spoke, a share of 1 each: the wave has its states now");
        assertTrue(say[made.bins().bin(made.guessFactor(w, CrowdAims.angle(CrowdAims.WALK, s, w.bulletSpeed(), w.field(), 8)))] >= 1.0,
            "the walk at its own angle");
        assertTrue(say[made.bins().bin(made.guessFactor(w, CrowdAims.angle(CrowdAims.WALK_MEAN, s, w.bulletSpeed(), w.field(), 0)))] >= 1.0,
            "the mean-speed walk, at the mean the wave kept, where we stand");
        assertThrows(IllegalArgumentException.class, () -> CrowdBank.build(new String[] {"aim a say=stroll@1:1"}));

        // The mean speed and the span a wave keeps.
        CrowdInputs ticks = new CrowdInputs();
        for (int t = 0; t < 100; t++) ticks.record(t, 100 + 8 * t, 300, 8);
        double[] kept = ticks.raw(0, 0, 0);
        assertEquals(8.0, kept[CrowdInputs.RAW_MEAN_SPEED], 1e-9, "steady: the mean is the speed");
        assertEquals(71.0, kept[CrowdInputs.RAW_SPAN], 0.0, "nothing has changed all round: the longest span");
        ticks.record(100, 892, 300, -8);
        ticks.record(101, 886, 300, -6);
        kept = ticks.raw(0, 0, 0);
        assertEquals(32.0, kept[CrowdInputs.RAW_SPAN], 0.0, "all three changes just seen: the shortest span");
        assertTrue(kept[CrowdInputs.RAW_MEAN_SPEED] < 8 && kept[CrowdInputs.RAW_MEAN_SPEED] > 0, "the newest ticks count most, the old way still shows");
        CrowdInputs young = new CrowdInputs();
        young.record(0, 100, 100, 4);
        assertEquals(1.0, young.raw(0, 0, 0)[CrowdInputs.RAW_SPAN], 0.0, "no more than the round holds");
    }

    @Test
    @Tag("CROWD-11")
    @DisplayName("a plan's factor: nearer the enemy costs more, our room cut by a wall costs more (squared), the enemy's cut costs less")
    void planFactor() {
        java.awt.geom.Point2D.Double enemy = new java.awt.geom.Point2D.Double(400, 300);
        java.awt.geom.Point2D.Double start = new java.awt.geom.Point2D.Double(400, 500);
        // Open field either end, the same distance: e alone.
        assertEquals(Math.E, PlanFactor.factor(start, new java.awt.geom.Point2D.Double(400, 100), enemy, 14, FIELD), 1e-3);
        assertEquals(1.0, PlanFactor.room(enemy, start, 14, FIELD), 1e-3);
        // Ending nearer costs more, further less.
        assertTrue(PlanFactor.factor(start, new java.awt.geom.Point2D.Double(400, 400), enemy, 14, FIELD) > Math.E);
        assertTrue(PlanFactor.factor(start, new java.awt.geom.Point2D.Double(400, 560), enemy, 14, FIELD) < Math.E);
        // Ending in a corner: our room is cut, and the price rises by more than the distance gained takes off.
        java.awt.geom.Point2D.Double corner = new java.awt.geom.Point2D.Double(30, 570);
        double ours = PlanFactor.room(enemy, corner, 14, FIELD);
        assertTrue(ours < 0.8 && ours >= 0.03, "the corner leaves us a part of the room: " + ours);
        assertEquals(Math.exp(200 / corner.distance(enemy)) * PlanFactor.room(corner, enemy, 14, FIELD) / (ours * ours),
            PlanFactor.factor(start, corner, enemy, 14, FIELD), 1e-12);
        // An enemy in a corner has less room, which takes the price down.
        java.awt.geom.Point2D.Double cornered = new java.awt.geom.Point2D.Double(30, 30);
        java.awt.geom.Point2D.Double mid = new java.awt.geom.Point2D.Double(300, 300);
        assertTrue(PlanFactor.room(mid, cornered, 14, FIELD) < 1.0);
        assertTrue(PlanFactor.factor(mid, mid, cornered, 14, FIELD) < Math.E);
        // On top of the enemy, and a slow bullet: guarded.
        assertTrue(PlanFactor.factor(start, enemy, enemy, 8.0, FIELD) > 0);
        assertEquals(1.0, PlanFactor.room(enemy, enemy, 14, FIELD), 0.0);
        assertEquals(0.01, PlanFactor.FLOOR, 0.0);
    }

    @Test
    @DisplayName("CROWD-12: a store limit holds every knn member to it and leaves smaller caps alone")
    void storeLimit() {
        String[] bank = {
            "knn big taught=visits band=0:1 k=5 cap=300 in=flight:1,lateral:1",
            "knn small taught=visits band=0:1 k=5 cap=40 in=flight:1,lateral:1",
        };
        DangerCrowd capped = CrowdBank.build(bank, 100);
        DangerCrowd plain = CrowdBank.build(bank);
        for (DangerCrowd c : new DangerCrowd[] {capped, plain}) {
            for (int i = 0; i < 500; i++) {
                double[] in = new double[CrowdInputs.COUNT];
                in[CrowdInputs.FLIGHT] = i % 7;
                in[CrowdInputs.LATERAL] = i % 11;
                for (int m = 0; m < 2; m++) memberTeach(c, m, in, (i % 21) / 10.0 - 1);
            }
        }
        assertEquals(100, capped.held(0));
        assertEquals(40, capped.held(1));
        assertEquals(300, plain.held(0));
        assertEquals(40, plain.held(1));
    }

    @Test
    @DisplayName("CROWD-12: an enabled crowd keeps what it learned under the same limit and is made again when the limit changes")
    void limitChangeRemakes() {
        MoveController moves = new MoveController(FIELD, new MovementPredictor(FIELD));
        moves.setCrowd(true, 500);
        DangerCrowd first = moves.crowd();
        moves.setCrowd(true, 500);
        assertSame(first, moves.crowd());
        moves.setCrowd(true, 200);
        DangerCrowd second = moves.crowd();
        assertNotSame(first, second);
        moves.setCrowd(true, 0);
        assertNotSame(second, moves.crowd());
        DangerCrowd third = moves.crowd();
        moves.setCrowd(true);
        assertSame(third, moves.crowd());
        moves.setCrowd(false, 200);
        assertNull(moves.crowd());
    }

    @Test
    @Tag("CROWD-25")
    @DisplayName("a lesson from a bullet that met ours can count less than one that hit us, and a store nobody weighed says what it always did")
    void metLessonCounts() {
        CrowdStore store = new CrowdStore(1, 4, true);
        store.add(new double[] {0}, 0.1);
        assertFalse(store.counted());
        store.add(new double[] {1}, 0.2, 0.25);
        assertTrue(store.counted());
        double[] distances = new double[2];
        double[] found = new double[2];
        double[] heavy = new double[2];
        assertEquals(2, store.nearest(new double[] {0.9}, 2, distances, found, heavy));
        assertEquals(0.2, found[0], 0.0);
        assertEquals(0.25, heavy[0], 0.0, "the weighed point carries its count");
        assertEquals(1.0, heavy[1], 0.0, "a point filed before any was weighed counts 1");

        // Two crowds see the same two bullets in the same situation, one that hit us at 0.5 and one that met ours at -0.5.
        DangerCrowd plain = new DangerCrowd(List.of(twoNear()));
        DangerCrowd weighed = new DangerCrowd(List.of(twoNear()));
        weighed.setMet(0.25, 0);
        for (DangerCrowd c : List.of(plain, weighed)) {
            Wave hit = wave(1, 8);
            c.onBullet(hit, hit.firingAngle(0.5));
            Wave met = wave(1, 8);
            c.onBullet(met, met.firingAngle(-0.5), true);
        }
        Wave ask = wave(1, 8);
        CrowdBins bins = plain.bins();
        double[] even = plain.members().get(0).say(ask, plain.inputs(ask), plain);
        double[] less = weighed.members().get(0).say(ask, weighed.inputs(ask), weighed);
        assertEquals(even[bins.bin(0.5)], even[bins.bin(-0.5)], 1e-12, "unset, both lessons count the same");
        assertEquals(0.25 * less[bins.bin(0.5)], less[bins.bin(-0.5)], 1e-12, "set, the met bullet counts a quarter");
    }

    @Test
    @Tag("CROWD-25")
    @DisplayName("weighed by cover, a met bullet counts less where our shadows usually lie and more where they seldom do, within the cap")
    void metLessonByCover() {
        DangerCrowd crowd = new DangerCrowd(List.of(member("m", true, 0.0)));
        crowd.setMet(1.0, 3.0);
        assertEquals(1.0, crowd.metCount(0.6), 0.0, "nothing read yet: a plain lesson");
        // Every real wave we cross carries a shadow over guess factors 0.55 to 0.65.
        for (int i = 0; i < DangerCrowd.COVER_WAVES; i++) {
            Wave w = wave(i, 8);
            w.firingWave = true;
            double a = w.firingAngle(0.55);
            double b = w.firingAngle(0.65);
            w.setShadows(List.of(new double[] {Math.min(a, b), Math.max(a, b)}));
            crowd.onVisit(w, w.firingAngle(0.0));
        }
        double[] cover = crowd.cover();
        assertTrue(cover[6] > 0.3, "the shadow lies in the quarter from 0.5: " + cover[6]);
        assertEquals(0.0, cover[2], 0.0);
        assertEquals(1.0 / 3.0, crowd.metCount(0.6), 1e-12, "where the shadows lie the lesson is held to the least");
        assertEquals(3.0, crowd.metCount(-0.4), 1e-12, "where none lies it is held to the cap");
    }

    /** A member that always reads its two nearest lessons. */
    private static CrowdMember.Knn twoNear() {
        return new CrowdMember.Knn("m", true, 0.0, 1.0, 1.0, new int[] {CrowdInputs.FLIGHT, CrowdInputs.LATERAL},
            new double[] {1, 4}, 40, 2, 3, 6.0, 1000, false);
    }

    private static void memberTeach(DangerCrowd c, int m, double[] in, double gf) {
        c.teachMember(m, in, gf);
    }
}
