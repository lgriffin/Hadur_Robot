package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.DiaUtils;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-63: the span gun, its memory, its shape and its bank. */
class SpanGunTest {

    private static final String SMALL_BANK = String.join("\n",
        "# two readings, no net",
        "space plain falloff -1.0 near 2 8 per 2 cap 50",
        "use plain speed 1 0 1",
        "use plain flight 1 0 1");

    @Test
    @Tag("GUN-63")
    @DisplayName("the memory's search finds what looking at every point finds, nearest first, as the ring fills and turns over")
    void memorySearchIsThePlainSearch() {
        Random r = new Random(19);
        for (int form = 0; form < 4; form++) {
            int width = form < 2 ? 2 : 9;
            SpanMemory m = new SpanMemory(width, 300);
            int most = 40;
            int[] slots = new int[most];
            double[] gaps = new double[most];
            java.util.List<double[]> all = new java.util.ArrayList<>();
            double[] q = new double[width];
            for (int step = 0; step < 1000; step++) {
                double[] p = new double[width];
                // Whole numbers that repeat on the odd forms: equal distances must settle the same way.
                for (int d = 0; d < width; d++) p[d] = form % 2 == 1 ? r.nextInt(3) : r.nextGaussian();
                m.keep(p, step, step + 1);
                if (step < 300) all.add(p);
                else all.set(step % 300, p);
                // Questions that drift like the gun's from tick to tick, with a jump now and then.
                for (int d = 0; d < width; d++) q[d] = step % 37 == 0 ? r.nextGaussian() * 2 : q[d] + r.nextGaussian() * 0.05;
                if (form % 2 == 1) for (int d = 0; d < width; d++) q[d] = Math.rint(q[d]);
                int want = Math.min(most, Math.max(1, m.size() / 5));
                int n = m.nearest(q, want, slots, gaps);
                // Every point, by its distance in floats' precision, the lower slot first of two as near.
                Integer[] order = new Integer[all.size()];
                double[] far = new double[all.size()];
                for (int i = 0; i < order.length; i++) {
                    order[i] = i;
                    for (int d = 0; d < width; d++) far[i] += Math.abs((float) all.get(i)[d] - q[d]);
                }
                java.util.Arrays.sort(order, java.util.Comparator.comparingDouble(i -> far[i]));
                assertEquals(want, n);
                for (int i = 0; i < n; i++) {
                    assertEquals(order[i].intValue(), slots[i], "point " + i + " at step " + step);
                    assertEquals(far[order[i]], gaps[i], 0.0, "as near at step " + step);
                }
            }
        }
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("the memory's nearest points are the ones a full scan by city-block distance finds, and the oldest point is dropped at the cap")
    void memoryFindsTheNearest() {
        Random r = new Random(7);
        SpanMemory m = new SpanMemory(3, 200);
        double[][] pts = new double[260][3];
        for (int i = 0; i < 260; i++) {
            for (int d = 0; d < 3; d++) pts[i][d] = r.nextDouble();
            m.keep(pts[i], i, i + 0.5);
        }
        assertEquals(200, m.size());
        double[] q = {0.3, 0.6, 0.1};
        int[] slots = new int[10];
        double[] gaps = new double[10];
        int n = m.nearest(q, 10, slots, gaps);
        assertEquals(10, n);
        double worstKept = 0;
        List<Double> keptSpans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            worstKept = Math.max(worstKept, gaps[i]);
            keptSpans.add(m.from(slots[i]));
        }
        int nearer = 0;
        for (int i = 60; i < 260; i++) {
            double d = 0;
            for (int k = 0; k < 3; k++) d += Math.abs((float) pts[i][k] - q[k]);
            if (d < worstKept - 1e-9) {
                nearer++;
                assertTrue(keptSpans.contains((double) (float) i), "point " + i + " is nearer than the worst kept and must be kept");
            }
        }
        assertEquals(9, nearer, "exactly nine live points are nearer than the worst of ten");
        for (double from : keptSpans) assertTrue(from >= 60, "the first sixty points were overwritten");
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("the shape's best guess factor is the middle of the deepest stretch, the wider of two as deep, and depth is the covered share of the weight")
    void shapeFindsTheDeepestStretch() {
        double[] from = {-0.5, -0.2, 0.0, 0.6};
        double[] to = {0.1, 0.3, 0.2, 0.9};
        double[] weight = {1, 1, 2, 1};
        SpanShape s = SpanShape.of(from, to, weight, 4);
        assertNotNull(s);
        assertEquals(0.05, s.best(), 1e-12, "spans 0, 1 and 2 all cover 0.0 to 0.1");
        assertEquals(0.8, s.bestDepth(), 1e-12);
        assertEquals(0.8, s.depthAt(0.05), 1e-12);
        assertEquals(0.2, s.depthAt(-0.4), 1e-12);
        assertEquals(0.2, s.depthAt(0.7), 1e-12);
        assertEquals(0.0, s.depthAt(0.5), 1e-12);
        assertEquals(0.0, s.depthAt(-0.9), 1e-12);

        SpanShape tie = SpanShape.of(new double[] {-0.4, 0.2}, new double[] {-0.3, 0.6}, new double[] {1, 1}, 2);
        assertEquals(0.4, tie.best(), 1e-12, "of two stretches as deep the wider is aimed at");
        assertNull(SpanShape.of(from, to, weight, 0));
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("the shipped bank reads, has a plain and a dodger space, and the dodger aims only while the hit rate is low")
    void shippedBankReads() {
        SpanBank bank = SpanBank.parse(SpanBankText.LINES);
        assertEquals(List.of("plain", "dodger"), bank.names());
        assertEquals("dodger", bank.pickName());
        assertTrue(bank.picks(0, 0), "no shots yet: the rate may be low");
        assertTrue(bank.picks(10, 100), "10% is under the line");
        assertTrue(!bank.picks(40, 200), "20% over 200 shots is clear of it");
        double[] readings = new double[SpanInputs.NAMES.length];
        for (int i = 0; i < readings.length; i++) readings[i] = 0.1 * (i % 7);
        for (String name : bank.names()) {
            for (double c : bank.open(name).place(readings)) assertTrue(Double.isFinite(c), name);
        }
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("a bank line that cannot be read, an unknown reading, a net that does not fit and a missing space are refused")
    void badBanksAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> SpanBank.parse("# nothing"));
        assertThrows(IllegalArgumentException.class, () -> SpanBank.parse("space a\nuse a nosuch 1 0 1"));
        assertThrows(IllegalArgumentException.class, () -> SpanBank.parse("space a"));
        assertThrows(IllegalArgumentException.class, () -> SpanBank.parse("space a\nuse a speed 1 0 1\nnet a 0 1 2\nnet a 0 1 2"));
        assertThrows(IllegalArgumentException.class, () -> SpanBank.parse("space a\nuse a speed 1 0 1\nnet a 0 1 2"));
        assertThrows(IllegalArgumentException.class, () -> SpanBank.parse("space a\nuse a speed 1 0 1\npick b below 0.1"));
        assertThrows(IllegalArgumentException.class, () -> SpanBank.parse("space a near 0 5\nuse a speed 1 0 1"));
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("a net multiplies each coordinate by its answer for the situation")
    void netReweighsCoordinates() {
        SpanBank bank = SpanBank.parse(String.join("\n",
            "space a falloff -1 near 1 4 per 1 cap 10",
            "use a speed 2 0 1",
            "use a flight 1 0 1",
            "net a 0 1 0 -1",
            "net a 0 0 1 0",
            "net a 1 1 0",
            "net a 1 0 3",
            "net a 1 5 5"));
        double[] readings = new double[SpanInputs.NAMES.length];
        readings[SpanInputs.indexOf("speed")] = 0.5 - 1e-4;
        readings[SpanInputs.indexOf("flight")] = 0.25 - 1e-4;
        double[] at = bank.open("a").place(readings);
        // coordinates (1, 0.25); layer 0 gives (1, 0.25, -1) cut to (1, 0.25, 0); layer 1 gives (1, 0.75).
        assertEquals(1.0, at[0], 1e-9);
        assertEquals(0.25 * 0.75, at[1], 1e-9);
    }

    private static Wave wave(long time, double enemyHeading, boolean real) {
        Wave w = new Wave("some.Bot 1.0", GunOpeningTest.ME, GunOpeningTest.ENEMY, 0, time, 2.0,
            enemyHeading, 8.0, 1, GunOpeningTest.FIELD, GunOpeningTest.PREDICTOR);
        w.setDistance(GunOpeningTest.ME.distance(GunOpeningTest.ENEMY)).setTargetEnergy(100);
        w.firingWave = real;
        return w;
    }

    private static Wave.Intersection hitAt(Wave w, double gf) {
        double bearing = w.absBearing + SpanGun.bearingOffset(w, gf);
        return new Wave.Intersection(bearing, 0.02);
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("the gun fires straight at the target while empty, then at the guess factor its like situations hit at, and counts its shots")
    void gunLearnsWhereTheTargetGoes() {
        SpanGun gun = new SpanGun(SpanBank.parse(SMALL_BANK));
        Wave query = wave(500, 0.3, false);
        Point2D.Double next = GunOpeningTest.ME;
        double line = Angles.normalAbsoluteAngle(DiaUtils.absoluteBearing(next, GunOpeningTest.ENEMY));
        assertEquals(line, gun.aim(query, next), 1e-12, "an empty memory aims at the target");
        for (int i = 0; i < 30; i++) {
            Wave w = wave(10 + i, 0.3, i % 5 == 0);
            if (w.firingWave) gun.shot(w);
            gun.learn(w, hitAt(w, 0.6));
        }
        assertEquals(30, gun.size());
        assertEquals(6, gun.tally()[1], "six real bullets resolved");
        double want = Angles.normalAbsoluteAngle(line + SpanGun.bearingOffset(query, 0.6));
        assertEquals(want, gun.aim(query, next), 1e-3);
        assertEquals("plain", gun.lastSpace());
        assertEquals(1.0, gun.lastDepth(), 1e-9, "every recalled span covers the aim");

        Wave dead = wave(900, 0.3, false);
        dead.setTargetEnergy(0);
        gun.learn(dead, hitAt(dead, -0.5));
        assertEquals(30, gun.size(), "a wave at a disabled target teaches nothing");
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("a hit goes to the earliest open bullet of its power, and a missed bullet is closed so a later hit is not given to it")
    void outcomesGoToTheRightBullet() {
        SpanGun gun = new SpanGun(SpanBank.parse(SMALL_BANK));
        Wave first = wave(10, 0.3, true);
        Wave second = wave(25, 0.3, true);
        gun.shot(first);
        gun.shot(second);
        gun.bulletMissed(2.0);
        gun.bulletHit(2.0);
        assertEquals(1, gun.tally()[0]);
        gun.bulletMet(1.3);
        assertEquals(1, gun.tally()[0], "a bullet of a power never fired changes nothing");
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("with the switch off the controller's aim is unchanged and no span gun is made; on, a duel aims with it and logs SPAN; a melee ignores it")
    void switchGatesTheGun() {
        GunController off = new GunController(GunOpeningTest.FIELD, 1);
        GunController on = new GunController(GunOpeningTest.FIELD, 1);
        on.setSpan(1);
        assertTrue(on.spanOn() && !off.spanOn());
        GunController melee = new GunController(GunOpeningTest.FIELD, 3);
        melee.setSpan(1);
        assertTrue(!melee.spanOn(), "duels only");

        List<String> log = new ArrayList<>();
        on.setGateLog(log::add);
        for (int i = 0; i < 40; i++) {
            Wave w = wave(10 + i, 0.3, false);
            List<RobotState> states = new ArrayList<>();
            long arrival = w.fireTime + (long) Math.floor(w.targetDistance / w.bulletSpeed());
            for (long t = arrival - 2; t <= arrival + 2; t++) {
                states.add(RobotState.newBuilder().setLocation(GunOpeningTest.ENEMY).setTime(t).build());
            }
            on.onWaveBreak(w, states);
            off.onWaveBreak(w, states);
        }
        Wave query = wave(500, 0.3, false);
        double head = Angles.normalAbsoluteAngle(DiaUtils.absoluteBearing(GunOpeningTest.ME, GunOpeningTest.ENEMY));
        for (int i = 0; i < 100; i++) {
            assertEquals(0.0, Angles.normalRelativeAngle(on.aim(query, GunOpeningTest.ME, 500) - head), 0.05,
                "the target stood still, so the spans sit on the line");
        }
        assertTrue(log.stream().anyMatch(l -> l.startsWith("SPAN,")), "the SPAN line is written every hundredth aim");
    }

    @Test
    @Tag("TIME-25")
    @DisplayName("with the span gun on the other guns are neither fired nor taught, and its aim is the same whatever they hold")
    void otherGunsRest() {
        GunController on = new GunController(GunOpeningTest.FIELD, 1);
        GunController late = new GunController(GunOpeningTest.FIELD, 1);
        SpanGun alone = new SpanGun(SpanBank.parse(SpanBankText.LINES));
        on.setSpan(1);
        for (int i = 0; i < 40; i++) {
            Wave w = wave(10 + i, 0.3, true);
            List<RobotState> states = new ArrayList<>();
            long arrival = w.fireTime + (long) Math.floor(w.targetDistance / w.bulletSpeed());
            for (long t = arrival - 2; t <= arrival + 2; t++) {
                states.add(RobotState.newBuilder().setLocation(GunOpeningTest.ENEMY).setTime(t).build());
            }
            on.fireVirtualBullets(w, GunOpeningTest.ME, w.fireTime);
            on.onWaveBreak(w, states);
            late.fireVirtualBullets(w, GunOpeningTest.ME, w.fireTime);
            late.onWaveBreak(w, states);
            alone.learn(w, w.preciseIntersection(states));
        }
        assertEquals(0.0, on.virtualGunScores(wave(1, 0.3, true).botName)[0], 0.0, "no main gun wave scored");
        assertEquals(40.0, late.virtualGunScores(wave(1, 0.3, true).botName)[0], 0.0, "each scored without the span gun");
        on.getOrCreateViews(wave(1, 0.3, true).botName).values().forEach(v -> assertEquals(0, v.size(), v.name));
        Wave query = wave(500, 0.3, false);
        assertEquals(alone.aim(query, GunOpeningTest.ME), on.aim(query, GunOpeningTest.ME, 500), 0.0);
    }

    @Test
    @Tag("GUN-65")
    @DisplayName("the shape offers its deepest stretches deepest first and apart, and the lean follows the two guns' expected damage within its bounds")
    void shapeOffersItsDeepStretches() {
        double[] from = {-0.5, -0.45, 0.30, 0.70};
        double[] to = {-0.3, -0.25, 0.40, 0.80};
        double[] weight = {2, 2, 3, 1};
        SpanShape s = SpanShape.of(from, to, weight, 4);
        double[] tops = s.tops(3, 0.08);
        assertEquals(3, tops.length);
        assertEquals(s.best(), tops[0], 1e-12, "the fired stretch is first");
        assertEquals(-0.375, tops[0], 1e-9);
        assertEquals(0.35, tops[1], 1e-9, "the next deepest");
        assertEquals(-0.475, tops[2], 1e-9, "then a shoulder of the first, far enough from its middle to count");
        assertEquals(1, s.tops(1, 0.08).length);
        assertEquals(0.30, s.stretch(0.35)[0], 1e-12);
        assertEquals(0.40, s.stretch(0.35)[1], 1e-12);
        assertEquals(-0.45, s.stretch(-0.375)[0], 1e-12, "the deepest stretch is where the two spans overlap");
        assertEquals(2.0, s.stretch(2.0)[0], 1e-12);

        assertEquals(1.0, SpanGun.coverLean(0.1, 4, 0.1, 4), 1e-12);
        assertEquals(1.0, SpanGun.coverLean(0, 4, 0.1, 4), 1e-12, "nothing to compare");
        assertEquals(Math.sqrt(2), SpanGun.coverLean(0.2, 4, 0.1, 4), 1e-12);
        assertEquals(1.6, SpanGun.coverLean(0.9, 16, 0.05, 1), 1e-12);
        assertEquals(0.7, SpanGun.coverLean(0.02, 1, 0.3, 16), 1e-12);
    }

    /** A shadow term whose one covering angle saves {@code saved} and nothing else saves anything. */
    private static ShadowValue cover(double angle, double saved) {
        return new ShadowValue() {
            @Override public boolean active() {
                return true;
            }

            @Override public double ceiling(double power) {
                return saved;
            }

            @Override public double avoided(double a, double power) {
                return Math.abs(Angles.normalRelativeAngle(a - angle)) < 1e-6 ? saved : 0;
            }

            @Override public double[] coverAngles(double power) {
                return new double[] {angle};
            }
        };
    }

    @Test
    @Tag("GUN-65")
    @DisplayName("with gun.span-cover a span shot goes to a covering angle only when what it saves is worth more than the hit given up, and without the switch never")
    void coverIsWeighedAgainstTheHit() {
        GunController gun = new GunController(GunOpeningTest.FIELD, 1);
        gun.setSpan(1);
        List<String> log = new ArrayList<>();
        gun.setGateLog(log::add);
        for (int i = 0; i < 40; i++) {
            Wave w = wave(10 + i, 0.3, false);
            List<RobotState> states = new ArrayList<>();
            long arrival = w.fireTime + (long) Math.floor(w.targetDistance / w.bulletSpeed());
            for (long t = arrival - 2; t <= arrival + 2; t++) {
                states.add(RobotState.newBuilder().setLocation(GunOpeningTest.ENEMY).setTime(t).build());
            }
            gun.onWaveBreak(w, states);
        }
        Wave query = wave(500, 0.3, false);
        double base = gun.aim(query, GunOpeningTest.ME, 500);
        double aside = Angles.normalAbsoluteAngle(base + 0.4);
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-12, "the switch is off");
        gun.setSpanCover(true);
        assertEquals(aside, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-9,
            "the cover is worth more than any hit");
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 0.01)), 1e-12,
            "the cover is worth less than the hit given up");
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, null), 1e-12, "no plan, no change");
        gun.setSpanKeep(0.5);
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-12,
            "an angle that keeps no hit chance is not fired for its cover once a share must be kept");
        gun.setSpanKeep(0);
        gun.setSpanLean(0.001);
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-12,
            "a lean towards the hit keeps the gun's own angle");
        gun.setSpanLean(1.0);
        // With the trade on, the hit chance is divided by the danger left on the plan.
        double far = Angles.normalAbsoluteAngle(base + 0.004);
        gun.setSpanTrade(1.0);
        double traded = gun.aim(query, GunOpeningTest.ME, 500, cover(far, 0.01));
        assertEquals(far, traded, 1e-9, "all the plan's danger gone at the same hit chance");
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 0.01)), 1e-12,
            "no hit chance at all is never worth firing");
        gun.setSpanTrade(0);
        for (int i = 0; i < 100; i++) gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50));
        assertTrue(log.stream().anyMatch(l -> l.startsWith("SPANC,")), "the SPANC line counts the covered aims");
        assertEquals(SpanGun.PRIOR_RATE, gun.spanHitRate("nobody 1.0"), 1e-12);
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("gun.span-cap lowers each space's memory cap and never raises one")
    void capLowersTheMemory() {
        String capped = SpanBank.capped(SMALL_BANK, 20);
        assertTrue(capped.contains("cap 20"), capped);
        assertTrue(SpanBank.capped(SMALL_BANK, 9000).contains("cap 50"), "a cap under the limit is kept");
        SpanGun gun = new SpanGun(SpanBank.parse(capped));
        for (int i = 0; i < 30; i++) {
            Wave w = wave(10 + i, 0.3, false);
            gun.learn(w, hitAt(w, 0.6));
        }
        assertEquals(20, gun.size());
        assertTrue(SpanBank.capped(SpanBankText.LINES, 12000).contains("cap 12000"));
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("the plain bank is one space with every reading at one weight and no second space to pick")
    void plainBankHasNoFittedNumber() {
        SpanBank bank = SpanBank.parse(SpanBankText.EVEN_LINES);
        assertEquals(List.of("even"), new ArrayList<>(bank.names()));
        assertTrue(bank.pickName() == null && !bank.picks(0, 100));
        for (String line : SpanBankText.EVEN_LINES.split("\n")) {
            if (line.startsWith("use ")) assertTrue(line.endsWith(" 1 0 1"), line);
        }
    }

    @Test
    @Tag("GUN-64")
    @DisplayName("the bank fitted on our own battles reads as one space with no net and no pick line")
    void ownBankReads() {
        SpanBank bank = SpanBank.parse(SpanBankText.OWN_LINES);
        assertEquals(List.of("own"), bank.names());
        assertNull(bank.pickName());
        assertNotNull(bank.open("own"));
    }

    /** A starting memory that always scores one guess factor best. */
    private static SpanStart always(double gf) {
        String zero = "" + SpanStart.SIGNS.charAt(45);
        String[] lines = new String[1 + SpanStart.ANGLES];
        lines[0] = "reads speed 0 1";
        for (int i = 0; i < SpanStart.ANGLES; i++) {
            boolean here = i == (int) Math.round((gf + 1) * 50);
            lines[1 + i] = "row 0 1 " + zero + (here ? "" + SpanStart.SIGNS.charAt(46) : zero);
        }
        return SpanStart.parse(lines);
    }

    /** One real shot at a target that ends at {@code went}: aimed, fired, passed. Returns the guess factor aimed at. */
    private static double play(SpanGun gun, long time, double went) {
        Wave w = wave(time, 0.3, true);
        double turn = Angles.normalRelativeAngle(gun.aim(w, GunOpeningTest.ME) - w.absBearing) * w.orbitDirection;
        gun.shot(w);
        gun.learn(w, hitAt(w, went));
        return turn / w.preciseEscapeAngle(turn >= 0);
    }

    @Test
    @Tag("GUN-67")
    @DisplayName("a starting memory aims from the first shot, and without the comparison it always does")
    void startAims() {
        SpanGun gun = new SpanGun(SpanBank.parse(SMALL_BANK), always(-0.4), 0);
        for (int i = 0; i < 20; i++) assertEquals(-0.4, play(gun, 10 + 30 * i, 0.6), 1e-6);
        assertEquals("start", gun.lastSpace());
        assertEquals(20, gun.size(), "the gun's own memories still fill");
    }

    @Test
    @Tag("GUN-67")
    @DisplayName("with the comparison, the aim that would have hit with more of the latest shots is fired, both ways")
    void theBetterAimIsFired() {
        SpanGun gun = new SpanGun(SpanBank.parse(SMALL_BANK), always(-0.4), 5);
        assertEquals(-0.4, play(gun, 10, 0.6), 1e-6, "level so far: the starting memory aims");
        double last = 0;
        for (int i = 1; i < 20; i++) last = play(gun, 10 + 30 * i, 0.6);
        assertEquals(0.6, last, 0.05, "the gun's own memories know where it goes, the starting memory does not");
        assertEquals("plain", gun.lastSpace());
        assertEquals(1.0, gun.lastDepth(), 1e-9, "every recalled span covers the aim");

        Wave dead = wave(900, 0.3, false);
        dead.setTargetEnergy(0);
        gun.learn(dead, hitAt(dead, -0.5));
        assertEquals(30, gun.size(), "a wave at a disabled target teaches nothing");
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("a hit goes to the earliest open bullet of its power, and a missed bullet is closed so a later hit is not given to it")
    void outcomesGoToTheRightBullet() {
        SpanGun gun = new SpanGun(SpanBank.parse(SMALL_BANK));
        Wave first = wave(10, 0.3, true);
        Wave second = wave(25, 0.3, true);
        gun.shot(first);
        gun.shot(second);
        gun.bulletMissed(2.0);
        gun.bulletHit(2.0);
        assertEquals(1, gun.tally()[0]);
        gun.bulletMet(1.3);
        assertEquals(1, gun.tally()[0], "a bullet of a power never fired changes nothing");
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("with the switch off the controller's aim is unchanged and no span gun is made; on, a duel aims with it and logs SPAN; a melee ignores it")
    void switchGatesTheGun() {
        GunController off = new GunController(GunOpeningTest.FIELD, 1);
        GunController on = new GunController(GunOpeningTest.FIELD, 1);
        on.setSpan(1);
        assertTrue(on.spanOn() && !off.spanOn());
        GunController melee = new GunController(GunOpeningTest.FIELD, 3);
        melee.setSpan(1);
        assertTrue(!melee.spanOn(), "duels only");

        List<String> log = new ArrayList<>();
        on.setGateLog(log::add);
        for (int i = 0; i < 40; i++) {
            Wave w = wave(10 + i, 0.3, false);
            List<RobotState> states = new ArrayList<>();
            long arrival = w.fireTime + (long) Math.floor(w.targetDistance / w.bulletSpeed());
            for (long t = arrival - 2; t <= arrival + 2; t++) {
                states.add(RobotState.newBuilder().setLocation(GunOpeningTest.ENEMY).setTime(t).build());
            }
            on.onWaveBreak(w, states);
            off.onWaveBreak(w, states);
        }
        Wave query = wave(500, 0.3, false);
        double head = Angles.normalAbsoluteAngle(DiaUtils.absoluteBearing(GunOpeningTest.ME, GunOpeningTest.ENEMY));
        for (int i = 0; i < 100; i++) {
            assertEquals(0.0, Angles.normalRelativeAngle(on.aim(query, GunOpeningTest.ME, 500) - head), 0.05,
                "the target stood still, so the spans sit on the line");
        }
        assertTrue(log.stream().anyMatch(l -> l.startsWith("SPAN,")), "the SPAN line is written every hundredth aim");
    }

    @Test
    @Tag("TIME-25")
    @DisplayName("with the span gun on the other guns are neither fired nor taught, and its aim is the same whatever they hold")
    void otherGunsRest() {
        GunController on = new GunController(GunOpeningTest.FIELD, 1);
        GunController late = new GunController(GunOpeningTest.FIELD, 1);
        SpanGun alone = new SpanGun(SpanBank.parse(SpanBankText.LINES));
        on.setSpan(1);
        for (int i = 0; i < 40; i++) {
            Wave w = wave(10 + i, 0.3, true);
            List<RobotState> states = new ArrayList<>();
            long arrival = w.fireTime + (long) Math.floor(w.targetDistance / w.bulletSpeed());
            for (long t = arrival - 2; t <= arrival + 2; t++) {
                states.add(RobotState.newBuilder().setLocation(GunOpeningTest.ENEMY).setTime(t).build());
            }
            on.fireVirtualBullets(w, GunOpeningTest.ME, w.fireTime);
            on.onWaveBreak(w, states);
            late.fireVirtualBullets(w, GunOpeningTest.ME, w.fireTime);
            late.onWaveBreak(w, states);
            alone.learn(w, w.preciseIntersection(states));
        }
        assertEquals(0.0, on.virtualGunScores(wave(1, 0.3, true).botName)[0], 0.0, "no main gun wave scored");
        assertEquals(40.0, late.virtualGunScores(wave(1, 0.3, true).botName)[0], 0.0, "each scored without the span gun");
        on.getOrCreateViews(wave(1, 0.3, true).botName).values().forEach(v -> assertEquals(0, v.size(), v.name));
        Wave query = wave(500, 0.3, false);
        assertEquals(alone.aim(query, GunOpeningTest.ME), on.aim(query, GunOpeningTest.ME, 500), 0.0);
    }

    @Test
    @Tag("GUN-65")
    @DisplayName("the shape offers its deepest stretches deepest first and apart, and the lean follows the two guns' expected damage within its bounds")
    void shapeOffersItsDeepStretches() {
        double[] from = {-0.5, -0.45, 0.30, 0.70};
        double[] to = {-0.3, -0.25, 0.40, 0.80};
        double[] weight = {2, 2, 3, 1};
        SpanShape s = SpanShape.of(from, to, weight, 4);
        double[] tops = s.tops(3, 0.08);
        assertEquals(3, tops.length);
        assertEquals(s.best(), tops[0], 1e-12, "the fired stretch is first");
        assertEquals(-0.375, tops[0], 1e-9);
        assertEquals(0.35, tops[1], 1e-9, "the next deepest");
        assertEquals(-0.475, tops[2], 1e-9, "then a shoulder of the first, far enough from its middle to count");
        assertEquals(1, s.tops(1, 0.08).length);
        assertEquals(0.30, s.stretch(0.35)[0], 1e-12);
        assertEquals(0.40, s.stretch(0.35)[1], 1e-12);
        assertEquals(-0.45, s.stretch(-0.375)[0], 1e-12, "the deepest stretch is where the two spans overlap");
        assertEquals(2.0, s.stretch(2.0)[0], 1e-12);

        assertEquals(1.0, SpanGun.coverLean(0.1, 4, 0.1, 4), 1e-12);
        assertEquals(1.0, SpanGun.coverLean(0, 4, 0.1, 4), 1e-12, "nothing to compare");
        assertEquals(Math.sqrt(2), SpanGun.coverLean(0.2, 4, 0.1, 4), 1e-12);
        assertEquals(1.6, SpanGun.coverLean(0.9, 16, 0.05, 1), 1e-12);
        assertEquals(0.7, SpanGun.coverLean(0.02, 1, 0.3, 16), 1e-12);
    }

    /** A shadow term whose one covering angle saves {@code saved} and nothing else saves anything. */
    private static ShadowValue cover(double angle, double saved) {
        return new ShadowValue() {
            @Override public boolean active() {
                return true;
            }

            @Override public double ceiling(double power) {
                return saved;
            }

            @Override public double avoided(double a, double power) {
                return Math.abs(Angles.normalRelativeAngle(a - angle)) < 1e-6 ? saved : 0;
            }

            @Override public double[] coverAngles(double power) {
                return new double[] {angle};
            }
        };
    }

    @Test
    @Tag("GUN-65")
    @DisplayName("with gun.span-cover a span shot goes to a covering angle only when what it saves is worth more than the hit given up, and without the switch never")
    void coverIsWeighedAgainstTheHit() {
        GunController gun = new GunController(GunOpeningTest.FIELD, 1);
        gun.setSpan(1);
        List<String> log = new ArrayList<>();
        gun.setGateLog(log::add);
        for (int i = 0; i < 40; i++) {
            Wave w = wave(10 + i, 0.3, false);
            List<RobotState> states = new ArrayList<>();
            long arrival = w.fireTime + (long) Math.floor(w.targetDistance / w.bulletSpeed());
            for (long t = arrival - 2; t <= arrival + 2; t++) {
                states.add(RobotState.newBuilder().setLocation(GunOpeningTest.ENEMY).setTime(t).build());
            }
            gun.onWaveBreak(w, states);
        }
        Wave query = wave(500, 0.3, false);
        double base = gun.aim(query, GunOpeningTest.ME, 500);
        double aside = Angles.normalAbsoluteAngle(base + 0.4);
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-12, "the switch is off");
        gun.setSpanCover(true);
        assertEquals(aside, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-9,
            "the cover is worth more than any hit");
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 0.01)), 1e-12,
            "the cover is worth less than the hit given up");
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, null), 1e-12, "no plan, no change");
        gun.setSpanKeep(0.5);
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-12,
            "an angle that keeps no hit chance is not fired for its cover once a share must be kept");
        gun.setSpanKeep(0);
        gun.setSpanLean(0.001);
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50)), 1e-12,
            "a lean towards the hit keeps the gun's own angle");
        gun.setSpanLean(1.0);
        // With the trade on, the hit chance is divided by the danger left on the plan.
        double far = Angles.normalAbsoluteAngle(base + 0.004);
        gun.setSpanTrade(1.0);
        double traded = gun.aim(query, GunOpeningTest.ME, 500, cover(far, 0.01));
        assertEquals(far, traded, 1e-9, "all the plan's danger gone at the same hit chance");
        assertEquals(base, gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 0.01)), 1e-12,
            "no hit chance at all is never worth firing");
        gun.setSpanTrade(0);
        for (int i = 0; i < 100; i++) gun.aim(query, GunOpeningTest.ME, 500, cover(aside, 50));
        assertTrue(log.stream().anyMatch(l -> l.startsWith("SPANC,")), "the SPANC line counts the covered aims");
        assertEquals(SpanGun.PRIOR_RATE, gun.spanHitRate("nobody 1.0"), 1e-12);
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("gun.span-cap lowers each space's memory cap and never raises one")
    void capLowersTheMemory() {
        String capped = SpanBank.capped(SMALL_BANK, 20);
        assertTrue(capped.contains("cap 20"), capped);
        assertTrue(SpanBank.capped(SMALL_BANK, 9000).contains("cap 50"), "a cap under the limit is kept");
        SpanGun gun = new SpanGun(SpanBank.parse(capped));
        for (int i = 0; i < 30; i++) {
            Wave w = wave(10 + i, 0.3, false);
            gun.learn(w, hitAt(w, 0.6));
        }
        assertEquals(20, gun.size());
        assertTrue(SpanBank.capped(SpanBankText.LINES, 12000).contains("cap 12000"));
    }

    @Test
    @Tag("GUN-63")
    @DisplayName("the plain bank is one space with every reading at one weight and no second space to pick")
    void plainBankHasNoFittedNumber() {
        SpanBank bank = SpanBank.parse(SpanBankText.EVEN_LINES);
        assertEquals(List.of("even"), new ArrayList<>(bank.names()));
        assertTrue(bank.pickName() == null && !bank.picks(0, 100));
        for (String line : SpanBankText.EVEN_LINES.split("\n")) {
            if (line.startsWith("use ")) assertTrue(line.endsWith(" 1 0 1"), line);
        }
    }

    @Test
    @Tag("GUN-64")
    @DisplayName("the bank fitted on our own battles reads as one space with no net and no pick line")
    void ownBankReads() {
        SpanBank bank = SpanBank.parse(SpanBankText.OWN_LINES);
        assertEquals(List.of("own"), bank.names());
        assertNull(bank.pickName());
        assertNotNull(bank.open("own"));
    }

    /** A starting memory that always scores one guess factor best. */
    private static SpanStart always(double gf) {
        String zero = "" + SpanStart.SIGNS.charAt(45);
        String[] lines = new String[1 + SpanStart.ANGLES];
        lines[0] = "reads speed 0 1";
        for (int i = 0; i < SpanStart.ANGLES; i++) {
            boolean here = i == (int) Math.round((gf + 1) * 50);
            lines[1 + i] = "row 0 1 " + zero + (here ? "" + SpanStart.SIGNS.charAt(46) : zero);
        }
        return SpanStart.parse(lines);
    }

    /** One real shot at a target that ends at {@code went}: aimed, fired, passed. Returns the guess factor aimed at. */
    private static double play(SpanGun gun, long time, double went) {
        Wave w = wave(time, 0.3, true);
        double turn = Angles.normalRelativeAngle(gun.aim(w, GunOpeningTest.ME) - w.absBearing) * w.orbitDirection;
        gun.shot(w);
        gun.learn(w, hitAt(w, went));
        return turn / w.preciseEscapeAngle(turn >= 0);
    }

    @Test
    @Tag("GUN-67")
    @DisplayName("a starting memory aims from the first shot, and without the comparison it always does")
    void startAims() {
        SpanGun gun = new SpanGun(SpanBank.parse(SMALL_BANK), always(-0.4), 0);
        for (int i = 0; i < 20; i++) assertEquals(-0.4, play(gun, 10 + 30 * i, 0.6), 1e-6);
        assertEquals("start", gun.lastSpace());
        assertEquals(20, gun.size(), "the gun's own memories still fill");
    }

    @Test
    @Tag("GUN-67")
    @DisplayName("with the comparison, the aim that would have hit with more of the latest shots is fired, both ways")
    void theBetterAimIsFired() {
        SpanGun gun = new SpanGun(SpanBank.parse(SMALL_BANK), always(-0.4), 5);
        for (int i = 0; i < 10; i++) assertEquals(-0.4, play(gun, 10 + 30 * i, -0.4), 1e-6);
        double last = 0;
        for (int i = 10; i < 40; i++) last = play(gun, 10 + 30 * i, 0.6);
        assertEquals(0.6, last, 0.05, "the target left the starting memory's angle, the gun's own memories followed");
        assertEquals("plain", gun.lastSpace());
        assertTrue(gun.rates()[1] > gun.rates()[0]);
        for (int i = 20; i < 28; i++) last = play(gun, 10 + 30 * i, -0.4);
        assertEquals(-0.4, last, 1e-6, "the target moved to the starting memory's angle: that aims");
    }
}
