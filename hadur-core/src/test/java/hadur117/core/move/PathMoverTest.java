package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PathMoverTest {
    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static final RobotState ENEMY = RobotState.newBuilder().setLocation(SOURCE).setTime(31).build();

    @Test
    @Tag("CROWD-32")
    @DisplayName("the steering part is off until it is asked for, and off again at 0")
    void searchParts() {
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        assertTrue(!mover.searches(PathMover.SEARCH_STEER));
        mover.setSearch(PathMover.SEARCH_STEER);
        assertTrue(mover.searches(PathMover.SEARCH_STEER));
        mover.setSearch(0);
        assertTrue(!mover.searches(PathMover.SEARCH_STEER));
    }

    @Test
    @Tag("THIRD-LEG")
    @DisplayName("the searched third leg is off until it is asked for, and the steering part does not turn it on")
    void thirdLegSwitch() {
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        assertTrue(!mover.thirdLeg());
        mover.setSearch(PathMover.SEARCH_STEER);
        assertTrue(!mover.thirdLeg());
        mover.setThirdLeg(true);
        assertTrue(mover.thirdLeg());
        mover.setThirdLeg(false);
        assertTrue(!mover.thirdLeg());
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the speed rule along a line is the engine's: up by 1, down by 2, and through 0 in one tick")
    void speedRule() {
        assertEquals(8.0, PathMover.speedAfter(7.5, 1), 0.0);
        assertEquals(4.0, PathMover.speedAfter(6.0, 0), 0.0);
        assertEquals(0.0, PathMover.speedAfter(-1.0, 0), 0.0);
        assertEquals(6.0, PathMover.speedAfter(8.0, -1), 0.0);
        assertEquals(-0.5, PathMover.speedAfter(1.0, -1), 1e-12);
        assertEquals(-3.0, PathMover.speedAfter(-2.0, -1), 0.0);
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        // 20 ticks to cover 60 px and stop: the orders end braked, and the distance is within a few px.
        int[] orders = mover.timedOrders(0, 20, 60, 0);
        double v = 0;
        double x = 0;
        for (int o : orders) {
            v = PathMover.speedAfter(v, o);
            x += v;
        }
        assertEquals(20, orders.length);
        assertEquals(0.0, v, 1.0);
        assertEquals(60.0, x, 6.0);
        assertEquals(PathMover.weight(2, 12) * 0 + 0.01 * 2, PathMover.price(0, 2), 1e-12);
        assertTrue(PathMover.weight(3, 5) > PathMover.weight(1, 5) && PathMover.weight(1, 5) > PathMover.weight(1, 30));
        Point2D.Double at = new Point2D.Double(400, 300);
        double open = PathMover.orbitHeading(PlanPublishTest.FIELD, at, new Point2D.Double(400, 1000), 1, 1, 650, 160);
        double close = PathMover.orbitHeading(PlanPublishTest.FIELD, at, new Point2D.Double(400, 500), 1, 1, 650, 160);
        assertTrue(Math.abs(hadur117.core.physics.Angles.normalRelativeAngle(open - close)) > 0.3, "inside the wanted distance the orbit leans away");
        OrbitShape shape = new OrbitShape(PlanPublishTest.FIELD);
        RobotState mid = PlanPublishTest.at(at, 10);
        Point2D.Double foe = new Point2D.Double(400, 300 + 600);
        double own = shape.heading(mid, 1, foe, 1, false);
        shape.setFar(560);
        double nearer = shape.heading(mid, 1, foe, 1, false);
        shape.setFar(0);
        assertEquals(own, shape.heading(mid, 1, foe, 1, false), 0.0);
        assertTrue(Math.abs(hadur117.core.physics.Angles.normalRelativeAngle(own - nearer)) > 0.05, "at 600 px the shape leans away from 650 but not from 560");
    }

    private static MoveController world() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        moves.addWave(PlanPublishTest.firingWave(new Point2D.Double(700, 450), ME));
        return moves;
    }

    /** Drives the mover for {@code n} ticks by the engine's rules and returns the orders' speeds and kinds. */
    private static List<String> run(long seed, boolean spots, int n) {
        MoveController moves = world();
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        mover.setSeed(seed);
        mover.setSpots(spots);
        mover.setShape(!spots);
        mover.setParts(spots ? 0 : 15);
        List<String> out = new ArrayList<>();
        RobotState at = PlanPublishTest.at(ME, 31);
        for (int t = 0; t < n; t++) {
            BotOrders.Builder orders = BotOrders.builder();
            mover.move(orders, at, moves, ENEMY);
            out.add(mover.lastKind() + " " + mover.lastPrice());
            assertTrue(mover.lastPrice() > 0 && mover.priced() >= 3, "paths were priced at tick " + t);
            at = PlanPublishTest.PREDICTOR.nextLocation(at, 8.0, mover.heading(at, 1), false);
        }
        assertTrue(mover.stillShare() >= 0 && mover.stillShare() <= 1);
        return out;
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the path mover prices paths every tick, with waves in the air and with none, and the same seed repeats the same choices")
    void repeatable() {
        List<String> a = run(7, true, 60);
        assertEquals(a, run(7, true, 60), "the same seed gives the same choices");
        assertTrue(a.stream().anyMatch(s -> s.startsWith("KEPT")), "the kept plan is driven on some ticks: " + a);
        run(0, false, 60);
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the path mover lists every wave that can still touch us, nearest first, and publishes its plan on them")
    void wavesAndPlan() {
        MoveController moves = world();
        RobotState now = PlanPublishTest.at(ME, 40);
        List<Wave> air = moves.wavesInAir(now);
        assertEquals(2, air.size());
        assertEquals(SOURCE, air.get(0).sourceLocation, "the nearer wave first");
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        mover.setWallStick(160);
        mover.setWantedDistance(650);
        mover.move(BotOrders.builder(), now, moves, ENEMY);
        assertTrue(moves.lastPlanFor(air.get(0)) != null, "the plan covers the nearest wave");
        mover.reset();
        assertTrue(moves.wavesInAir(PlanPublishTest.at(ME, 200)).isEmpty(), "none once both have passed");
    }

    private static Wave wave(Point2D.Double source, Point2D.Double me, long fireTime, double power) {
        Wave w = new Wave("abc.Shadow 3.83c", source, me, 0, fireTime, power, 3 * Math.PI / 2, 8, 1,
            PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        w.setAccel(0).setDistance(me.distance(source)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        w.firingWave = true;
        return w;
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("leaving unsearched the first legs that cannot win chooses the same drive at the same price, tick after tick")
    void pruningKeepsTheChoice() {
        pruningKeepsTheChoice(false);
    }

    @Test
    @Tag("TIME-27")
    @DisplayName("with the third leg searched, taking up the cheapest path first chooses the same drive at the same price, tick after tick")
    void cheapestFirstKeepsTheChoice() {
        pruningKeepsTheChoice(true);
    }

    private static void pruningKeepsTheChoice(boolean thirdLeg) {
        for (long seed = 1; seed <= 6; seed++) {
            MoveController moves = PlanPublishTest.moveController();
            moves.setCrowd(true);
            PathMover pruned = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
            PathMover whole = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
            pruned.setSeed(seed);
            whole.setSeed(seed);
            whole.setPruning(false);
            pruned.setThirdLeg(thirdLeg);
            whole.setThirdLeg(thirdLeg);
            RobotState at = PlanPublishTest.at(new Point2D.Double(150 + 90 * seed, 120), 31);
            long fewer = 0;
            for (int t = 0; t < 220; t++) {
                // A new wave every 14 ticks, from a source that moves and at a power that changes.
                if (t % 14 == 0) {
                    Point2D.Double source = new Point2D.Double(250 + (t * 37 + seed * 61) % 300, 380 + (t * 13) % 150);
                    moves.addWave(wave(source, at.location, at.time, 0.6 + (t * 7 + seed) % 5 * 0.6));
                }
                BotOrders.Builder a = BotOrders.builder();
                BotOrders.Builder b = BotOrders.builder();
                pruned.move(a, at, moves, ENEMY);
                whole.move(b, at, moves, ENEMY);
                assertEquals(whole.lastKind(), pruned.lastKind(), "seed " + seed + " tick " + t);
                assertEquals(whole.lastPrice(), pruned.lastPrice(), 0.0, "seed " + seed + " tick " + t);
                assertEquals(b.build(), a.build(), "the orders at seed " + seed + " tick " + t);
                fewer += whole.priced() - pruned.priced();
                // Our real drive changes side now and then, so the states are not one smooth orbit.
                int side = (t / 23 + seed) % 2 == 0 ? 1 : -1;
                at = PlanPublishTest.PREDICTOR.nextLocation(at, t % 31 < 5 ? 0.0 : 8.0, pruned.heading(at, side), false);
            }
            assertTrue(fewer > 0, "some paths were left unpriced at seed " + seed);
            assertEquals(thirdLeg, pruned.cheapestFirst() > 0, "with the third leg, and only then, the cheapest path is taken up first at seed " + seed);
        }
    }

    @Test
    @Tag("TIME-27")
    @DisplayName("what a timed run misses by, summed up at once, is what the run played tick by tick misses by")
    void missIsThePlayedRuns() {
        java.util.Random random = new java.util.Random(27);
        for (int i = 0; i < 400_000; i++) {
            // Whole speeds, halves, the two ends and anything between: the rule turns at 0, at 2 and at 8.
            double v = i % 3 == 0 ? random.nextInt(17) - 8 : i % 3 == 1 ? (random.nextInt(33) - 16) / 2.0 : random.nextDouble() * 16 - 8;
            double x = random.nextDouble() * 400 - 200;
            double distance = random.nextDouble() * 400 - 200;
            double arrive = random.nextInt(17) - 8;
            int order = random.nextInt(3) - 1;
            int n = random.nextInt(51);
            double end = v;
            double gone = x;
            for (int t = 0; t < n; t++) {
                end = PathMover.speedAfter(end, order);
                gone += end;
            }
            assertEquals(3 * Math.abs(end - arrive) + Math.abs(gone - distance),
                PathMover.missOf(v, x, order, n, distance, arrive), 1e-9, "from " + v + " order " + order + " for " + n);
        }
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the speed rule along a line and a timed run's distance are the game's own, tick for tick")
    void timedRunsFollowTheGamesRules() {
        Point2D.Double mid = new Point2D.Double(400, 300);
        for (double v = -8; v <= 8; v += 0.25) {
            for (int order = -1; order <= 1; order++) {
                RobotState st = RobotState.newBuilder().setLocation(mid).setHeading(0).setVelocity(v).setTime(1).build();
                RobotState next = PlanPublishTest.PREDICTOR.nextLocation(st, order == 0 ? 0.0 : 8.0, order < 0 ? Math.PI : 0.0, false);
                assertEquals(next.velocity, PathMover.speedAfter(v, order), 1e-12, "from " + v + " order " + order);
            }
        }
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        // Every target a run of at most one change can reach exactly is reached to within the tie draw's 1 px.
        for (double along = -8; along <= 8; along += 2) {
            for (int run : new int[] {1, 2, 5, 9, 17, 30, 50}) {
                for (int first = -1; first <= 1; first++) {
                    for (int second = -1; second <= 1; second++) {
                        for (int change : new int[] {0, run / 3, run / 2, run}) {
                            double v = along;
                            double x = 0;
                            for (int t = 0; t < run; t++) {
                                v = PathMover.speedAfter(v, t < change ? first : second);
                                x += v;
                            }
                            mover.startDraws(run, first + 3 * second);
                            int[] orders = mover.timedOrders(along, run, x, v);
                            assertEquals(run, orders.length);
                            int changes = 0;
                            double v2 = along;
                            double x2 = 0;
                            // The same orders driven by the game's rules up a straight line from the bottom of a tall field.
                            MovementPredictor tall = new MovementPredictor(new BattleField(800, 5000));
                            RobotState st = RobotState.newBuilder().setLocation(new Point2D.Double(400, 2500))
                                .setHeading(0).setVelocity(along).setTime(0).build();
                            for (int t = 0; t < run; t++) {
                                if (t > 0 && orders[t] != orders[t - 1]) changes++;
                                v2 = PathMover.speedAfter(v2, orders[t]);
                                x2 += v2;
                                st = tall.nextLocation(st, orders[t] == 0 ? 0.0 : 8.0, orders[t] < 0 ? Math.PI : 0.0, false);
                            }
                            String what = "from " + along + " in " + run + " to " + x + " at " + v;
                            assertTrue(changes <= 1, "at most one change of order, " + what);
                            assertTrue(Math.abs(x2 - x) + 3 * Math.abs(v2 - v) <= 1.0, "the run arrives, " + what + ": " + x2 + " at " + v2);
                            assertEquals(x2, st.location.y - 2500, 1e-9, "the game covers the same distance, " + what);
                            assertEquals(v2, st.velocity, 1e-12, "and ends at the same speed, " + what);
                        }
                    }
                }
            }
        }
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("a run arrives stopped on half the draws and at full speed either way on a quarter each, and a run's draws do not hang on other runs")
    void arrivalDraws() {
        assertEquals(0.0, PathMover.arrival(0), 0.0);
        assertEquals(0.0, PathMover.arrival(1), 0.0);
        assertEquals(8.0, PathMover.arrival(2), 0.0);
        assertEquals(-8.0, PathMover.arrival(3), 0.0);
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        mover.setSeed(11);
        int[] count = new int[4];
        for (long time = 0; time < 1000; time++) {
            for (int key = 0; key < 14; key++) {
                mover.startDraws(time, key);
                count[mover.draw(4)]++;
            }
        }
        for (int c : count) assertEquals(3500, c, 200);
        mover.startDraws(40, 3);
        int once = mover.draw(1000);
        mover.startDraws(41, 0);
        mover.draw(1000);
        mover.startDraws(40, 3);
        assertEquals(once, mover.draw(1000), "the same tick and run draw the same");
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the part of a wave that has really crossed our body is left out of a path's price")
    void crossedPartIsLeftOut() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        Wave w = PlanPublishTest.firingWave(SOURCE, ME);
        moves.addWave(w);
        PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        mover.setParts(PathMover.LEAVE_CROSSED);
        Wave.Intersection gone = null;
        long tick = 31;
        // We stand still while the front comes over us.
        for (; tick < 80 && w.checkWavePosition(PlanPublishTest.at(ME, tick)) != Wave.WavePosition.GONE; tick++) {
            mover.move(BotOrders.builder(), PlanPublishTest.at(ME, tick), moves, ENEMY);
            assertTrue(gone == null || mover.crossed(w) != null, "once crossed, it stays crossed");
            if (mover.crossed(w) != null) {
                assertTrue(gone == null || mover.crossed(w).bandwidth >= gone.bandwidth, "and only grows");
                gone = mover.crossed(w);
            }
        }
        assertTrue(gone != null, "the front was on our body for more than a tick");
        double bearing = hadur117.core.physics.DiaUtils.absoluteBearing(SOURCE, ME);
        assertEquals(0.0, mover.mass(w, gone, 0), 0.0, "nothing is left in what has crossed");
        Wave.Intersection wider = new Wave.Intersection(gone.angle, gone.bandwidth + 0.05);
        double left = mover.mass(w, wider, 0);
        double all = moves.getDangerScore(w, wider, 0);
        double inside = moves.getDangerScore(w, gone, 0);
        assertEquals(all - inside, left, 1e-9, "what is left is the part outside it");
        Wave.Intersection apart = new Wave.Intersection(bearing + 1.0, 0.05);
        assertEquals(moves.getDangerScore(w, apart, 0), mover.mass(w, apart, 0), 1e-12, "angles it has not crossed keep their mass");
        // A wave that has not reached us has crossed nothing.
        mover.reset();
        MoveController fresh = PlanPublishTest.moveController();
        fresh.setCrowd(true);
        Wave far = PlanPublishTest.firingWave(SOURCE, ME);
        fresh.addWave(far);
        mover.move(BotOrders.builder(), PlanPublishTest.at(ME, 33), fresh, ENEMY);
        assertTrue(mover.crossed(far) == null);
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("with the present slice counted, a wave is crossed from the first tick its front is on our body")
    void presentSliceCountsAsCrossed() {
        Wave.Intersection[] first = new Wave.Intersection[2];
        long[] firstTick = new long[2];
        for (int pass = 0; pass < 2; pass++) {
            MoveController moves = PlanPublishTest.moveController();
            moves.setCrowd(true);
            Wave w = PlanPublishTest.firingWave(SOURCE, ME);
            moves.addWave(w);
            PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
            mover.setParts(PathMover.LEAVE_CROSSED | (pass == 1 ? PathMover.PRESENT_SLICE : 0));
            for (long tick = 31; tick < 80 && w.checkWavePosition(PlanPublishTest.at(ME, tick)) != Wave.WavePosition.GONE; tick++) {
                boolean onUs = w.checkWavePosition(PlanPublishTest.at(ME, tick)).isBreaking();
                mover.move(BotOrders.builder(), PlanPublishTest.at(ME, tick), moves, ENEMY);
                if (pass == 1) assertEquals(onUs, mover.crossed(w) != null, "crossed exactly while the front is on us");
                if (mover.crossed(w) != null && first[pass] == null) {
                    first[pass] = mover.crossed(w);
                    firstTick[pass] = tick;
                    if (pass == 1) assertEquals(0.0, mover.mass(w, first[pass], 0), 0.0, "the present slice carries no price");
                }
            }
            assertTrue(first[pass] != null, "the front was on our body");
        }
        assertEquals(firstTick[0] - 1, firstTick[1], "one tick sooner than without it");
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the crowd's running sum gives a stretch the same mass as the full read, with shadows on the wave and without")
    void windowIsTheMass() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        Wave w = PlanPublishTest.firingWave(SOURCE, ME);
        moves.addWave(w);
        double bearing = hadur117.core.physics.DiaUtils.absoluteBearing(SOURCE, ME);
        for (int pass = 0; pass < 2; pass++) {
            if (pass == 1) {
                List<double[]> certain = new ArrayList<>();
                certain.add(new double[] {bearing - 0.11, bearing - 0.07});
                List<double[]> possible = new ArrayList<>(certain);
                possible.add(new double[] {bearing + 0.02, bearing + 0.05});
                w.setShadows(certain, possible);
            }
            for (int k = -30; k <= 30; k++) {
                for (double half : new double[] {0.004, 0.03, 0.09}) {
                    double centre = bearing + k * 0.012;
                    double full = moves.getDangerScore(w, new Wave.Intersection(centre, half), 0);
                    assertEquals(full, moves.crowd().window(w, centre - half, centre + half), 1e-12,
                        "pass " + pass + " centre " + k + " half " + half);
                }
            }
        }
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("a shadow lying across the direction straight behind the wave covers nothing in front of it")
    void shadowAcrossTheBack() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        Wave w = PlanPublishTest.firingWave(SOURCE, ME);
        moves.addWave(w);
        double bearing = hadur117.core.physics.DiaUtils.absoluteBearing(SOURCE, ME);
        double open = moves.crowd().window(w, bearing - 0.05, bearing + 0.05);
        assertTrue(open > 0, "there is mass in front");
        List<double[]> behind = new ArrayList<>();
        behind.add(new double[] {bearing + Math.PI - 0.01, bearing + Math.PI + 0.01});
        w.setShadows(behind, behind);
        assertEquals(moves.getDangerScore(w, new Wave.Intersection(bearing, 0.05), 0),
            moves.crowd().window(w, bearing - 0.05, bearing + 0.05), 1e-12, "as the full read has it");
        assertEquals(open, moves.crowd().window(w, bearing - 0.05, bearing + 0.05), 1e-9, "nothing in front is covered");
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the running sum is the full read under shadows thrown anywhere round the wave, certain and possible")
    void windowIsTheMassUnderAnyShadows() {
        java.util.Random random = new java.util.Random(23);
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        double bearing = hadur117.core.physics.DiaUtils.absoluteBearing(SOURCE, ME);
        for (int form = 0; form < 60; form++) {
            Wave w = PlanPublishTest.firingWave(SOURCE, ME);
            moves.addWave(w);
            List<double[]> certain = new ArrayList<>();
            List<double[]> possible = new ArrayList<>();
            int n = 1 + random.nextInt(5);
            for (int i = 0; i < n; i++) {
                // Mostly in front, where they matter; some far round, some across the back.
                double off = i % 3 == 0 ? (random.nextDouble() - 0.5) * 6.6 : i % 3 == 1 ? Math.PI + (random.nextDouble() - 0.5) * 0.08
                    : (random.nextDouble() - 0.5) * 0.5;
                double[] shadow = {bearing + off, bearing + off + 0.002 + random.nextDouble() * 0.06};
                possible.add(shadow);
                if (random.nextBoolean()) certain.add(shadow);
            }
            w.setShadows(certain, possible);
            for (int k = -12; k <= 12; k++) {
                double centre = bearing + k * 0.03 + random.nextDouble() * 0.01;
                double half = 0.003 + random.nextDouble() * 0.08;
                assertEquals(moves.getDangerScore(w, new Wave.Intersection(centre, half), 0),
                    moves.crowd().window(w, centre - half, centre + half), 1e-12, "form " + form + " stretch " + k);
            }
        }
    }

    @Test
    @Tag("CROWD-17")
    @DisplayName("the last-tick bound is off unless set; the audit finds no changed choice without it and counts them with it")
    void boundAndAudit() {
        for (int pass = 0; pass < 2; pass++) {
            MoveController moves = PlanPublishTest.moveController();
            moves.setCrowd(true);
            PathMover mover = new PathMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
            mover.setSeed(5);
            mover.setAudit(true);
            mover.setBound(pass == 1);
            RobotState at = PlanPublishTest.at(new Point2D.Double(240, 120), 31);
            for (int t = 0; t < 160; t++) {
                if (t % 14 == 0) {
                    moves.addWave(wave(new Point2D.Double(250 + (t * 37) % 300, 380 + (t * 13) % 150), at.location, at.time,
                        0.6 + t % 5 * 0.6));
                }
                mover.move(BotOrders.builder(), at, moves, ENEMY);
                at = PlanPublishTest.PREDICTOR.nextLocation(at, 8.0, mover.heading(at, (t / 23) % 2 == 0 ? 1 : -1), false);
            }
            double[] audited = mover.audited();
            assertTrue(audited[0] > 100, "searches were audited");
            if (pass == 0) assertEquals(0.0, audited[1], 0.0, "without the bound the search is the whole search");
            else assertTrue(audited[1] <= audited[0] / 5, "with it few choices differ: " + audited[1] + " of " + audited[0]);
        }
    }
}
