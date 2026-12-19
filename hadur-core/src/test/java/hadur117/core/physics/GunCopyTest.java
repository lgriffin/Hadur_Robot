package hadur117.core.physics;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** COPY-2: the bred copy of the enemy's gun. */
class GunCopyTest {

    static final String HIST = "hist;ticks=1;bins=31;s_lat=1;s_dist=1;d_max=900;s_accel=1;s_since=1;s_wall=1;roll=0.0;smooth=1;lag=0";

    @Test
    @Tag("COPY-2")
    @DisplayName("a genome names its family and every gene; anything else is no copy")
    void parses() {
        assertEquals("hist", GunCopy.parse(HIST, 800, 600).family());
        assertNotNull(GunCopy.parse("knn;w_lat=1;w_adv=0;w_dist=1;w_accel=0;w_since=0;w_wall=0;k=5;width=0.1;ticks=0;cap=500;lag=1", 800, 600));
        assertEquals(2, GunCopy.parse("pm;round=2.0x2.0;longest=20;least=1;lag=2", 800, 600).lag());
        assertNull(GunCopy.parse("hist;bins=31", 800, 600), "genes missing");
        assertNull(GunCopy.parse("tree;depth=3", 800, 600), "no such family");
        assertNull(GunCopy.parse("hist;ticks", 800, 600));
        assertNull(GunCopy.parse(null, 800, 600));
        assertNull(GunCopy.parse("knn;w_lat=1;w_adv=0;w_dist=1;w_accel=0;w_since=0;w_wall=0;k=x;width=0.1;ticks=0;cap=500;lag=1", 800, 600),
            "a value that is not a number");
        assertNull(GunCopy.parse("pm;round=2.0;longest=20;least=1;lag=0", 800, 600), "a rounding with one value");
        assertNull(GunCopy.parse("pm;round=2.0x2.0;longest=2;least=5;lag=0", 800, 600), "least past longest");
        assertNull(GunCopy.parse(HIST.replace("lag=0", "lag="), 800, 600), "an empty value");
        assertNull(GunCopy.parse(HIST.replace("ticks=1", "ticks=3"), 800, 600));
    }

    @Test
    @Tag("COPY-2")
    @DisplayName("a histogram copy fed a steady orbit learns to lead it: its aim moves ahead of the bearing")
    void histogramLeadsAnOrbit() {
        GunCopy c = GunCopy.parse(HIST, 800, 600);
        double ex = 400, ey = 300, rad = 250;
        double ang = 0;
        for (int i = 0; i < 400; i++) {
            ang += 8 / rad;
            double x = ex + rad * Math.sin(ang), y = ey + rad * Math.cos(ang);
            c.observe(0, x, y, ang + Math.PI / 2, 8, ex, ey, i == 10 ? 2.0 : 0);
        }
        int last = c.size() - 1;
        double bearing = ang;
        double aim = c.aim(last, 2.0);
        double lead = Angles.normalRelativeAngle(aim - bearing);
        // Clockwise round the enemy: the wave finds us further round, so the aim leads by most of the escape.
        assertTrue(lead > 0.3 && lead < Math.asin(8 / 14.0) + 0.05, "lead " + lead);
    }

    @Test
    @Tag("COPY-2")
    @DisplayName("with no history the copy aims nowhere; with no waves learnt it aims head-on")
    void headOnFirst() {
        GunCopy c = GunCopy.parse(HIST, 800, 600);
        assertTrue(Double.isNaN(c.aim(0, 2.0)));
        c.observe(0, 400, 100, 0, 0, 400, 500, 0);
        assertEquals(Math.PI, Math.abs(c.aim(0, 2.0)), 1e-9);
    }

    /** Orbits {@code c}'s enemy clockwise for {@code n} ticks, reversing every {@code flip}, firing every 15th. */
    static double orbit(GunCopy c, int n, int flip, int round) {
        double ex = 400, ey = 300, rad = 250, ang = 0;
        double v = 8;
        for (int i = 0; i < n; i++) {
            if (flip > 0 && i % flip == 0 && i > 0) v = -v;
            ang += v / rad;
            double x = ex + rad * Math.sin(ang), y = ey + rad * Math.cos(ang);
            boolean fire = i % 15 == 0 && i > 0;
            c.observe(round, x, y, ang + Math.PI / 2, v, ex, ey, fire ? 2.0 : 0);
            if (fire) c.shot(c.size() - 2, 2.0);
        }
        return ang;
    }

    @Test
    @Tag("COPY-2")
    @DisplayName("a nearest-neighbour copy that learns from shots, and a sliced, forgetting histogram, both lead an orbit")
    void nearestNeighbourAndSlicedHistogram() {
        GunCopy knn = GunCopy.parse("knn;w_lat=1;w_adv=1;w_dist=1;w_accel=1;w_since=1;w_wall=1;k=5;width=0.1;ticks=0;cap=50;lag=1", 800, 600);
        GunCopy hist = GunCopy.parse("hist;ticks=0;bins=23;s_lat=3;s_dist=2;d_max=600;s_accel=3;s_since=2;s_wall=2;roll=0.1;smooth=0;lag=2", 800, 600);
        for (GunCopy c : new GunCopy[] {knn, hist}) {
            orbit(c, 300, 0, 0);
            double ang = orbit(c, 300, 0, 1);
            double lead = Angles.normalRelativeAngle(c.aim(c.size() - 1, 2.0) - ang);
            assertTrue(lead > 0.2, c.family() + " lead " + lead);
        }
    }

    @Test
    @Tag("COPY-2")
    @DisplayName("a pattern-matcher copy replays what followed the last match; with no match it aims head-on")
    void patternMatcher() {
        GunCopy pm = GunCopy.parse("pm;round=1.0x1.0;longest=20;least=2;lag=0", 800, 600);
        // A short history has nothing to match: head-on.
        pm.observe(0, 400, 100, 0, 8, 400, 500, 0);
        pm.observe(0, 400, 108, 0, 8, 400, 500, 0);
        assertEquals(Math.PI, Math.abs(pm.aim(1, 2.0)), 1e-6);
        GunCopy c = GunCopy.parse("pm;round=1.0x1.0;longest=20;least=2;lag=0", 800, 600);
        double ang = orbit(c, 400, 40, 0);
        double aim = c.aim(c.size() - 1, 2.0);
        assertTrue(!Double.isNaN(aim) && Math.abs(Angles.normalRelativeAngle(aim - ang)) < 1.0, "aim " + aim);
    }

    @Test
    @Tag("COPY-2")
    @DisplayName("out-of-range genes leave the copy off, in every family")
    void rangesChecked() {
        String knn = "knn;w_lat=1;w_adv=0;w_dist=1;w_accel=0;w_since=0;w_wall=0;k=5;width=0.1;ticks=0;cap=500;lag=1";
        String pm = "pm;round=2.0x2.0;longest=20;least=1;lag=0";
        String[] bad = {
            HIST.replace("bins=31", "bins=1"), HIST.replace("d_max=900", "d_max=0"), HIST.replace("roll=0.0", "roll=1"),
            HIST.replace("s_lat=1", "s_lat=17"), HIST.replace("lag=0", "lag=10"), HIST.replace("bins=31", "bins=-3"),
            HIST.replace("d_max=900", "d_max=Infinity"),
            knn.replace("k=5", "k=0"), knn.replace("cap=500", "cap=0"), knn.replace("width=0.1", "width=0"),
            pm.replace("round=2.0x2.0", "round=0x2.0"), pm.replace("round=2.0x2.0", "round=2.0x0"), pm.replace("least=1", "least=0"),
        };
        for (String g : bad) assertNull(GunCopy.parse(g, 800, 600), g);
    }

    @Test
    @Tag("COPY-2")
    @DisplayName("shots outside the history, or for a copy that does not learn from shots, are ignored")
    void shotsIgnored() {
        GunCopy ticks = GunCopy.parse(HIST, 800, 600);
        GunCopy pm = GunCopy.parse("pm;round=2.0x2.0;longest=20;least=1;lag=0", 800, 600);
        GunCopy shots = GunCopy.parse(HIST.replace("ticks=1", "ticks=0").replace("lag=0", "lag=2"), 800, 600);
        for (GunCopy c : new GunCopy[] {ticks, pm, shots}) {
            c.observe(0, 400, 100, 0, 8, 400, 500, 0);
            c.observe(1, 400, 108, 0, 8, 400, 500, 2.0);
            c.shot(-1, 2.0);
            c.shot(5, 2.0);
            c.shot(1, 2.0); // aimed two scans back: before the history, or in another round
            assertTrue(Double.isNaN(c.aim(7, 2.0)));
            assertTrue(!Double.isNaN(c.aim(1, 2.0)) || c.lag() > 1);
        }
    }

    @Test
    @Tag("COPY-2")
    @DisplayName("a shot seen late is learnt on the scan it reached us, among the scans already observed")
    void lateShotLearnt() {
        GunCopy c = GunCopy.parse(HIST.replace("ticks=1", "ticks=0"), 800, 600);
        double ex = 400, ey = 300;
        // Standing still 100 px away: a power-3 bullet (11 px a tick) reaches us within 10 scans.
        for (int i = 0; i < 30; i++) c.observe(0, 400, 400, 0, 0, ex, ey, 0);
        c.shot(2, 3.0);
        assertEquals(Math.PI - Math.PI, Angles.normalRelativeAngle(c.aim(29, 3.0)), 1e-9);
    }

    static final String PASS = "pass;k=100;near=11;lag=1";

    /**
     * Drives {@code c}'s target round the enemy at (400, 300), reversing every {@code flip} ticks with a real
     * brake, a real shot seen every 15th scan; every {@code spoilEvery}th shot is spoiled (0 for none).
     */
    static double passOrbit(GunCopy c, int n, int flip, int round, double rad, int spoilEvery) {
        double ex = 400, ey = 300, ang = 0, v = 0;
        int want = 1, shotNo = 0;
        for (int i = 0; i < n; i++) {
            if (flip > 0 && i % flip == 0 && i > 0) want = -want;
            v = v * want >= 0 ? want * Math.min(8, Math.abs(v) + 1) : (Math.abs(v) >= 2 ? v + 2 * want : want * (1 - Math.abs(v) / 2));
            ang += v / rad;
            double x = ex + rad * Math.sin(ang), y = ey + rad * Math.cos(ang);
            c.observe(round, x, y, ang + Math.PI / 2, v, ex, ey, 0);
            if (i % 15 == 0 && i > 1) {
                int at = c.size() - 2;
                c.shot(at, 0.1);
                if (spoilEvery > 0 && ++shotNo % spoilEvery == 0) c.spoil(at);
            }
            if (i % 20 == 0) c.ourShot();
        }
        return ang;
    }

    @Test
    @Tag("COPY-3")
    @DisplayName("the pass family parses with its three genes and nothing less")
    void passParses() {
        assertEquals("pass", GunCopy.parse(PASS, 800, 600).family());
        assertEquals(1, GunCopy.parse(PASS, 800, 600).lag());
        assertNull(GunCopy.parse("pass;k=100;lag=1", 800, 600), "near missing");
        assertNull(GunCopy.parse(PASS.replace("k=100", "k=0"), 800, 600));
        assertNull(GunCopy.parse(PASS.replace("near=11", "near=0"), 800, 600));
        assertNull(GunCopy.parse(PASS.replace("lag=1", "lag=10"), 800, 600));
    }

    @Test
    @Tag("COPY-3")
    @DisplayName("a pass copy says nothing until a real bullet has passed us, then aims inside the escape range")
    void passLearnsFromPasses() {
        GunCopy c = GunCopy.parse(PASS, 800, 600);
        assertTrue(Double.isNaN(c.aim(0, 0.1)), "no history");
        c.observe(0, 400, 100, 0, 0, 400, 300, 0);
        c.observe(0, 400, 100, 0, 0, 400, 300, 0);
        assertTrue(Double.isNaN(c.aim(1, 0.1)), "no pass learnt");
        c = GunCopy.parse(PASS, 800, 600);
        double ang = passOrbit(c, 900, 37, 0, 200, 0);
        double aim = c.aim(c.size() - 1, 0.1);
        assertTrue(!Double.isNaN(aim), "learnt");
        assertTrue(Math.abs(Angles.normalRelativeAngle(aim - ang)) < Math.asin(8 / 19.7) + 0.15, "aim " + aim + " at " + ang);
        // A second round keeps what was learnt and drops the waves in flight.
        ang = passOrbit(c, 200, 0, 1, 200, 0);
        assertTrue(!Double.isNaN(c.aim(c.size() - 1, 0.1)));
    }

    @Test
    @Tag("COPY-3")
    @DisplayName("a steady orbit teaches a pass copy to lead it the way we travel")
    void passLeadsAnOrbit() {
        GunCopy c = GunCopy.parse(PASS, 800, 600);
        double ang = passOrbit(c, 700, 0, 0, 200, 0);
        double lead = Angles.normalRelativeAngle(c.aim(c.size() - 1, 0.1) - ang);
        assertTrue(lead > 0.15, "lead " + lead);
    }

    @Test
    @Tag("COPY-3")
    @DisplayName("a bullet that hit us or met ours is spoiled: a pass copy fed only spoiled shots learns nothing")
    void passSpoiled() {
        GunCopy c = GunCopy.parse(PASS, 800, 600);
        passOrbit(c, 600, 37, 0, 200, 1);
        assertTrue(Double.isNaN(c.aim(c.size() - 1, 0.1)));
        // The other families take the calls and ignore them.
        GunCopy h = GunCopy.parse(HIST, 800, 600);
        h.ourShot();
        h.spoil(0);
        assertEquals(0, h.size());
    }

    @Test
    @Tag("COPY-3")
    @DisplayName("the room of a driven run: most in the open, less into a wall, less when it must first turn round")
    void passEscapeRoom() {
        PassCopy p = new PassCopy(800, 600, 100, 11);
        double speed = 19.7;
        double open = p.escape(400, 100, Math.PI / 2, 8, 400, 500, speed, -1);
        double turning = p.escape(400, 100, Math.PI / 2, 8, 400, 500, speed, 1);
        assertTrue(open > 0.3 && open < Math.asin(8 / speed) + 0.02, "open " + open);
        assertTrue(turning < open, "turning " + turning);
        // Along each wall, both ways, the run is bent along the wall and never leaves the field.
        double[][] at = {{40, 300, 400, 300}, {760, 300, 400, 300}, {400, 40, 400, 300}, {400, 560, 400, 300},
            {30, 30, 400, 300}, {770, 570, 400, 300}};
        for (double[] a : at) {
            for (int n = -1; n <= 1; n += 2) {
                for (double v : new double[] {8, -8, 0, 1, -3}) {
                    double e = p.escape(a[0], a[1], 0.3, v, a[2], a[3], speed, n);
                    assertTrue(e >= 0 && e < 1.2, "escape " + e);
                }
            }
        }
        assertTrue(p.escape(30, 300, 0, 8, 400, 300, 11, 1) < p.escape(200, 300, 0, 8, 400, 300, 11, 1) + 0.6);
    }

    @Test
    @Tag("COPY-3")
    @DisplayName("a pass copy keeps aiming near a wall, with a shot seen late, and with fewer passes than neighbours")
    void passEdges() {
        GunCopy c = GunCopy.parse("pass;k=3;near=2;lag=1", 800, 600);
        // A wide orbit that runs along the walls.
        passOrbit(c, 500, 23, 0, 270, 3);
        assertTrue(!Double.isNaN(c.aim(c.size() - 1, 2.0)));
        // A shot reported long after it left has already passed: it is learnt from the scans since.
        int before = c.size();
        passOrbit(c, 120, 0, 1, 150, 0);
        c.shot(before + 5, 3.0);
        c.shot(-3, 1.0);
        c.shot(before - 1, 1.0);
        assertTrue(!Double.isNaN(c.aim(c.size() - 1, 3.0)));
        assertTrue(Double.isNaN(c.aim(c.size() + 4, 1.0)), "a scan not seen yet");
    }

    @Test
    @Tag("COPY-3")
    @DisplayName("a pass copy keeps time by the engine tick: a missed scan does not change what a pass teaches")
    void passKeepsTimeAcrossAMissedScan() {
        GunCopy every = GunCopy.parse(PASS, 800, 600), gappy = GunCopy.parse(PASS, 800, 600);
        double ex = 400, ey = 300, rad = 200, ang = 0;
        for (int t = 0; t < 400; t++) {
            ang += 8 / rad;
            double x = ex + rad * Math.sin(ang), y = ey + rad * Math.cos(ang);
            boolean seen = t % 45 != 30;
            every.tick(t);
            every.observe(0, x, y, ang + Math.PI / 2, 8, ex, ey, 0);
            if (seen) {
                gappy.tick(t);
                gappy.observe(0, x, y, ang + Math.PI / 2, 8, ex, ey, 0);
            }
            if (t % 45 == 20) {
                every.shot(every.size() - 2, 0.1);
                gappy.shot(gappy.size() - 2, 0.1);
            }
        }
        double a = every.aim(every.size() - 1, 0.1), b = gappy.aim(gappy.size() - 1, 0.1);
        assertTrue(!Double.isNaN(a) && !Double.isNaN(b));
        assertEquals(0, Angles.normalRelativeAngle(a - b), 0.03, "the wave crossed while a scan was missed");
    }

    @Test
    @Tag("COPY-4")
    @DisplayName("the runner-up of the overlap search is the heaviest overlap away from the answer, none when every range is at it")
    void passRunnerUp() {
        double[][] two = {{-0.5, 1.0}, {-0.3, -1.0}, {0.2, 0.8}, {0.4, -0.8}};
        double[] r = PassCopy.runnerUp(two, -0.4);
        assertEquals(0.3, r[0], 0.011);
        assertEquals(0.8, r[1], 1e-9);
        // Ranges that overlap away from the answer add up.
        double[][] three = {{-0.5, 1.0}, {-0.3, -1.0}, {0.2, 0.5}, {0.3, 0.4}, {0.4, -0.5}, {0.6, -0.4}};
        double[] t = PassCopy.runnerUp(three, -0.4);
        assertEquals(0.35, t[0], 0.011);
        assertEquals(0.9, t[1], 1e-9);
        assertEquals(null, PassCopy.runnerUp(new double[][] {{-0.5, 1.0}, {-0.3, -1.0}}, -0.4));
    }

    @Test
    @Tag("COPY-4")
    @DisplayName("the alt gene adds a runner-up aim with at most half the belief and leaves the aim itself alone")
    void passAlt() {
        GunCopy plain = GunCopy.parse(PASS, 800, 600);
        GunCopy alt = GunCopy.parse(PASS + ";alt=1", 800, 600);
        passOrbit(plain, 900, 37, 0, 200, 0);
        passOrbit(alt, 900, 37, 0, 200, 0);
        double a = plain.aim(plain.size() - 1, 0.1), b = alt.aim(alt.size() - 1, 0.1);
        assertEquals(a, b, 1e-12);
        assertTrue(Double.isNaN(plain.altAim()));
        assertEquals(0, plain.altShare(), 0);
        int seen = 0;
        for (int i = alt.size() - 200; i < alt.size(); i++) {
            double aim = alt.aim(i, 0.1);
            double share = alt.altShare();
            assertTrue(share >= 0 && share <= 0.5, "share " + share);
            if (Double.isNaN(alt.altAim())) {
                assertEquals(0, share, 0);
            } else {
                seen++;
                assertTrue(share > 0 && !Double.isNaN(aim));
                assertTrue(Math.abs(Angles.normalRelativeAngle(alt.altAim() - aim)) > 1e-3);
            }
        }
        assertTrue(seen > 0, "a runner-up on a reversing orbit");
        // An aim that fails leaves no runner-up from the call before.
        assertTrue(Double.isNaN(alt.aim(alt.size() + 4, 0.1)));
        assertTrue(Double.isNaN(alt.altAim()));
        assertEquals(0, alt.altShare(), 0);
        // The other families have none.
        GunCopy h = GunCopy.parse(HIST, 800, 600);
        assertTrue(Double.isNaN(h.altAim()));
        assertEquals(0, h.altShare(), 0);
    }

    /** As {@link #passOrbit}, with the gun itself on a straight run that turns round every {@code gunFlip} scans. */
    static void passOrbitMovingGun(GunCopy c, int n, int flip, int gunFlip) {
        double ex = 200, ey = 300, ang = 0, v = 0, gv = 6;
        int want = 1;
        for (int i = 0; i < n; i++) {
            if (flip > 0 && i % flip == 0 && i > 0) want = -want;
            if (i % gunFlip == 0 && i > 0) gv = -gv;
            v = v * want >= 0 ? want * Math.min(8, Math.abs(v) + 1) : (Math.abs(v) >= 2 ? v + 2 * want : want * (1 - Math.abs(v) / 2));
            ang += v / 200;
            ex += gv;
            double x = ex + 200 * Math.sin(ang), y = ey + 200 * Math.cos(ang);
            c.observe(0, x, y, ang + Math.PI / 2, v, ex, ey, 0);
            if (i % 15 == 0 && i > 1) c.shot(c.size() - 2, 0.1);
            if (i % 20 == 0) c.ourShot();
        }
    }

    @Test
    @Tag("COPY-5")
    @DisplayName("the own gene is 0 or 1; off it leaves the aim alone, on it reads the gun's own run only when the gun moves")
    void passOwn() {
        assertNull(GunCopy.parse(PASS + ";own=2", 800, 600));
        assertNull(GunCopy.parse(PASS + ";own=x", 800, 600));
        assertNull(GunCopy.parse(PASS + ";own=", 800, 600));
        assertNotNull(GunCopy.parse(PASS + ";own=0", 800, 600));
        assertNotNull(GunCopy.parse(PASS + ";own=1;alt=2", 800, 600));
        // A gun that stands still has no run: the input is 0 and the aim is the plain copy's.
        GunCopy plain = GunCopy.parse(PASS, 800, 600), off = GunCopy.parse(PASS + ";own=0", 800, 600), on = GunCopy.parse(PASS + ";own=1", 800, 600);
        passOrbit(plain, 900, 37, 0, 200, 0);
        passOrbit(off, 900, 37, 0, 200, 0);
        passOrbit(on, 900, 37, 0, 200, 0);
        for (int i = plain.size() - 100; i < plain.size(); i++) {
            assertEquals(plain.aim(i, 0.1), off.aim(i, 0.1), 1e-12);
            assertEquals(plain.aim(i, 0.1), on.aim(i, 0.1), 1e-12);
        }
        // A gun on a run of its own: off still matches the plain copy, on picks other neighbours on some scans.
        GunCopy plain2 = GunCopy.parse(PASS, 800, 600), off2 = GunCopy.parse(PASS + ";own=0", 800, 600), on2 = GunCopy.parse(PASS + ";own=1", 800, 600);
        passOrbitMovingGun(plain2, 900, 37, 53);
        passOrbitMovingGun(off2, 900, 37, 53);
        passOrbitMovingGun(on2, 900, 37, 53);
        int differ = 0;
        for (int i = plain2.size() - 200; i < plain2.size(); i++) {
            double a = plain2.aim(i, 0.1), b = on2.aim(i, 0.1);
            assertEquals(a, off2.aim(i, 0.1), 1e-12);
            assertTrue(!Double.isNaN(b));
            if (Math.abs(Angles.normalRelativeAngle(a - b)) > 1e-6) differ++;
        }
        assertTrue(differ > 0, "the gun's run changes the neighbours on some scan");
    }

    @Test
    @Tag("COPY-4")
    @DisplayName("alt=<n> gives up to n runner-up aims, each clear of the others, with shares that leave the answer the rest; over 4 or under 0 is malformed")
    void passAlts() {
        assertNull(GunCopy.parse(PASS + ";alt=5", 800, 600));
        assertNull(GunCopy.parse(PASS + ";alt=-1", 800, 600));
        assertNull(GunCopy.parse(PASS + ";alt=x", 800, 600));
        assertNull(GunCopy.parse(PASS + ";alt=1.5", 800, 600), "a fraction is not rounded");
        assertNull(GunCopy.parse(PASS + ";alt=NaN", 800, 600));
        assertNull(GunCopy.parse(PASS + ";alt=", 800, 600));
        assertNotNull(GunCopy.parse(PASS + ";alt=4", 800, 600));
        assertNotNull(GunCopy.parse(PASS + ";alt=0", 800, 600));
        GunCopy one = GunCopy.parse(PASS + ";alt=1", 800, 600);
        GunCopy three = GunCopy.parse(PASS + ";alt=3", 800, 600);
        passOrbit(one, 900, 37, 0, 200, 0);
        passOrbit(three, 900, 37, 0, 200, 0);
        int most = 0;
        for (int i = three.size() - 200; i < three.size(); i++) {
            double a = one.aim(i, 0.1), b = three.aim(i, 0.1);
            assertEquals(a, b, 1e-12);
            double[] aims = three.altAims(), shares = three.altShares();
            assertEquals(aims.length, shares.length);
            assertTrue(aims.length <= 3);
            most = Math.max(most, aims.length);
            double sum = 0;
            for (int k = 0; k < aims.length; k++) {
                assertTrue(shares[k] > 0 && shares[k] <= 0.5, "share " + shares[k]);
                if (k > 0) assertTrue(shares[k] <= shares[k - 1] + 1e-12, "heaviest first");
                sum += shares[k];
            }
            assertTrue(sum < 1, "the answer keeps a share");
            if (aims.length > 0) {
                assertEquals(one.altAim(), aims[0], 1e-12, "the first runner-up is alt=1's");
                assertEquals(three.altAim(), aims[0], 0);
                assertEquals(three.altShare(), shares[0], 0);
            }
        }
        assertTrue(most >= 2, "more than one runner-up on a reversing orbit");
        assertEquals(0, GunCopy.parse(HIST, 800, 600).altAims().length);
        assertEquals(0, GunCopy.parse(HIST, 800, 600).altShares().length);
        // A third aim keeps clear of the first two.
        double[][] ev = {{-0.5, 1.0}, {-0.3, -1.0}, {0.2, 0.8}, {0.4, -0.8}, {0.7, 0.5}, {0.9, -0.5}};
        double[] r = PassCopy.runnerUp(ev, new double[] {-0.4, 0.3}, 2);
        assertEquals(0.8, r[0], 0.011);
        assertEquals(0.5, r[1], 1e-9);
        assertNull(PassCopy.runnerUp(ev, new double[] {-0.4, 0.3, 0.8}, 3));
    }
}
