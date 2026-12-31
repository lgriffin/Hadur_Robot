package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.Wave;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * TREE-1 to TREE-5: the path tree. Enemy waves are fired from 350 px north of us; prices are set by the
 * test, so each case says what the tree does with a danger estimate and nothing about the estimate.
 */
class PathTreeTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static RobotState now() {
        return PlanPublishTest.at(ME, 40);
    }

    private static PathTree tree(int waves, double margin, boolean position) {
        return new PathTree(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR, d -> 0.0, 160, waves, margin,
            position, 7L);
    }

    private static List<Wave> waves(int n) {
        List<Wave> out = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Wave w = PlanPublishTest.firingWave(SOURCE, ME);
            w.fireTime -= 4L * (n - 1 - i);
            out.add(w);
        }
        return out;
    }

    /** Prices a crossing by where it ends: cheap east of {@code x} when {@code east}, else cheap west. */
    private static PathTree.Pricer side(double x, boolean east) {
        return new PathTree.Pricer() {
            @Override
            public double crossing(int i, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
                return spot(i, passed);
            }

            @Override
            public double spot(int i, Point2D.Double at) {
                return (at.x > x) == east ? 0.1 : 1.0;
            }
        };
    }

    /** Cheap only in a band of x. */
    private static PathTree.Pricer band(double from, double to) {
        return new PathTree.Pricer() {
            @Override
            public double crossing(int i, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
                return spot(i, passed);
            }

            @Override
            public double spot(int i, Point2D.Double at) {
                return at.x >= from && at.x <= to ? 0.05 : 1.0;
            }
        };
    }

    private static final PathTree.Pricer FLAT = new PathTree.Pricer() {
        @Override
        public double crossing(int i, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
            return 0.5;
        }

        @Override
        public double spot(int i, Point2D.Double at) {
            return 0.5;
        }
    };

    @Test
    @Tag("TREE-1")
    @DisplayName("the first tick driven is toward the side the wave is cheap on, either way")
    void drivesTowardTheCheapSide() {
        PathTree.Step a = tree(1, 0, false).search(now(), waves(1), SOURCE, side(ME.x + 20, true));
        PathTree.Step b = tree(1, 0, false).search(now(), waves(1), SOURCE, side(ME.x - 20, false));
        assertEquals(8.0, a.speed, 0.0);
        assertEquals(8.0, b.speed, 0.0);
        assertEquals(-a.side, b.side, "the two cheap sides are opposite orbits");
    }

    @Test
    @Tag("TREE-1")
    @DisplayName("where standing still is the only cheap place, the tree brakes and keeps its side")
    void brakesWhereStayingIsCheap() {
        PathTree.Step s = tree(1, 0, false).search(now(), waves(1), SOURCE, band(ME.x - 6, ME.x + 6));
        assertEquals(0.0, s.speed, 0.0);
        assertTrue(s.side == 1 || s.side == -1);
    }

    @Test
    @Tag("TREE-2")
    @DisplayName("a cheap spot part of the way round an orbit is reached by a timed leg no plain drive ends on")
    void timedLegReachesAMiddleSpot() {
        // Cheap only 12 to 40 px east: a full orbit ends about 55 px east, past it, and a brake never gets there.
        PathTree.Pricer p = band(ME.x + 12, ME.x + 40);
        boolean found = false;
        for (long seed = 1; seed <= 6 && !found; seed++) {
            PathTree t = new PathTree(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR, d -> 0.0, 160, 1, 0, false, seed);
            RobotState s = now();
            for (int tick = 0; tick < 60; tick++) {
                List<Wave> ws = waves(1);
                if (ws.get(0).checkWavePosition(s) != Wave.WavePosition.MIDAIR) break;
                PathTree.Step step = t.search(s, ws, SOURCE, p);
                s = PlanPublishTest.PREDICTOR.nextLocation(s, step.speed, t.heading(s, step.side), false);
            }
            found = p.spot(0, s.location) < 0.1;
        }
        assertTrue(found, "driving the tree's first tick each turn ends inside the band");
        // With the timed legs off the same band is out of reach: only orbits and a brake are tried.
        PathTree plain = tree(1, 0, false);
        plain.setTimedLegs(false);
        plain.search(now(), waves(1), SOURCE, p);
        assertTrue(plain.evaluated() <= 4, "the plan's leg, two orbits and the brake at most");
        // Wide, each orbit gets a timed leg for every way of arriving, so more legs are run and the band is found at once.
        PathTree wide = tree(1, 0, false);
        wide.setWide(true);
        wide.search(now(), waves(1), SOURCE, p);
        assertTrue(wide.evaluated() > plain.evaluated());
        assertTrue(wide.bestPrice() < plain.bestPrice(), "a timed leg ends in the band, no plain drive does");
    }

    @Test
    @Tag("TREE-1")
    @DisplayName("a wave far off is still run to its crossing: its legs are priced, not left at nothing")
    void farWaveIsRunToItsCrossing() {
        // 950 px from the source: the wave takes about 67 ticks to arrive.
        Point2D.Double far = new Point2D.Double(400, 1400);
        Wave w = PlanPublishTest.firingWave(far, ME);
        w.fireTime = 40;
        int[] priced = {0};
        PathTree.Pricer count = new PathTree.Pricer() {
            @Override
            public double crossing(int i, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
                priced[0]++;
                return 0.5;
            }

            @Override
            public double spot(int i, Point2D.Double at) {
                return 0.5;
            }
        };
        PathTree t = tree(1, 0, false);
        t.search(now(), List.of(w), far, count);
        assertTrue(priced[0] >= 3, "both orbits and the brake reach the crossing");
        assertTrue(t.path().size() > 60, "the chosen path runs until the wave has passed");
    }

    @Test
    @Tag("TREE-3")
    @DisplayName("with three waves the third is priced coarsely and the first two by legs")
    void thirdWaveIsCoarse() {
        PathTree two = tree(2, 0, false);
        two.search(now(), waves(2), SOURCE, FLAT);
        PathTree three = tree(3, 0, false);
        PathTree.Step s = three.search(now(), waves(3), SOURCE, FLAT);
        assertNotNull(s);
        assertTrue(three.evaluated() > two.evaluated(), "the coarse wave costs runs of its own");
        // A tree told to look at one wave ignores the others.
        PathTree one = tree(1, 0, false);
        one.search(now(), waves(3), SOURCE, FLAT);
        assertTrue(one.evaluated() <= 8, "one level: at most the plan, two orbits, a brake and two timed legs");
    }

    @Test
    @Tag("TREE-3")
    @DisplayName("the second search drops branches on what the later waves cost at their cheapest in the first")
    void boundDropsBranches() {
        // Seven ticks sooner, so the first wave leaves time to reach either side.
        RobotState early = PlanPublishTest.at(ME, 33);
        PathTree t = tree(3, 0, false);
        List<Wave> ws = waves(3);
        t.search(early, ws, SOURCE, side(ME.x + 20, true));
        t.search(early, ws, SOURCE, side(ME.x + 20, true));
        assertTrue(t.pruned() > 0, "branches dropped");
    }

    @Test
    @Tag("TREE-4")
    @DisplayName("the position factor is 1 for holding the range in open field, above 1 closing in or nearing a wall")
    void positionFactor() {
        PathTree t = tree(1, 0, true);
        t.search(now(), waves(1), SOURCE, FLAT);
        Point2D.Double mid = new Point2D.Double(400, 200);
        double hold = t.positionFactor(mid, new Point2D.Double(400, 200), 14.0);
        double closer = t.positionFactor(mid, new Point2D.Double(400, 300), 14.0);
        double farther = t.positionFactor(new Point2D.Double(400, 300), mid, 14.0);
        assertTrue(closer > hold, "closing in costs more");
        assertTrue(farther < closer, "backing off costs less than closing in");
        double corner = t.positionFactor(mid, new Point2D.Double(30, 30), 14.0);
        double open = t.positionFactor(mid, new Point2D.Double(400, 30), 14.0);
        assertTrue(corner > open, "a corner leaves us less room than open field at a like range");
    }

    @Test
    @Tag("TREE-4")
    @DisplayName("with flat prices the factor alone picks the path: the tree does not close on the enemy")
    void factorRanksWhenPricesAreFlat() {
        PathTree t = new PathTree(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR, d -> 0.6, 160, 1, 0, true, 7L);
        PathTree.Step step = t.search(now(), waves(1), SOURCE, FLAT);
        // Leaning 0.6 rad toward the enemy, any orbit closes in; only the brake holds the range.
        assertEquals(0.0, step.speed, 0.0, "the brake holds the range, both orbits lean in");
    }

    @Test
    @Tag("TREE-5")
    @DisplayName("the last plan is kept until another path undercuts it by the margin")
    void marginKeepsThePlan() {
        PathTree sticky = tree(1, 0.5, false);
        List<Wave> ws = waves(1);
        PathTree.Step first = sticky.search(now(), ws, SOURCE, side(ME.x + 20, true));
        // Now the other side is a little cheaper, but not by half.
        PathTree.Pricer nudge = new PathTree.Pricer() {
            @Override
            public double crossing(int i, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
                return spot(i, passed);
            }

            @Override
            public double spot(int i, Point2D.Double at) {
                return at.x > ME.x + 20 ? 0.5 : at.x < ME.x - 20 ? 0.4 : 1.0;
            }
        };
        assertEquals(first.side, sticky.search(now(), ws, SOURCE, nudge).side, "kept");
        PathTree loose = tree(1, 0, false);
        loose.search(now(), ws, SOURCE, side(ME.x + 20, true));
        assertEquals(-first.side, loose.search(now(), ws, SOURCE, nudge).side, "with no margin the cheaper path wins");
        sticky.reset();
        assertEquals(-first.side, sticky.search(now(), ws, SOURCE, nudge).side, "and a reset forgets the plan");
    }

    @Test
    @Tag("TREE-2")
    @DisplayName("a leg moved a tick on changes drive a tick sooner, and a plain leg equals a timed one that never changes")
    void legs() {
        PathTree.Leg timed = new PathTree.Leg(1, 2, 0);
        assertEquals(1, timed.sideAt(1));
        assertEquals(0, timed.sideAt(2));
        assertEquals(1, timed.advanced().turn);
        assertTrue(timed.advanced().advanced().same(PathTree.Leg.plain(0)));
        assertTrue(new PathTree.Leg(1, 5, 1).same(PathTree.Leg.plain(1)));
        assertFalse(timed.same(PathTree.Leg.plain(1)));
        assertFalse(PathTree.Leg.plain(1).same(timed));
        assertFalse(timed.same(new PathTree.Leg(1, 3, 0)));
        assertEquals(12.0, PathTree.coast(8.0), 1e-9, "6 + 4 + 2 px to stop from full speed");
        assertEquals(0.0, PathTree.coast(0.0), 0.0);
        assertEquals(1 + 2 + 3, PathTree.reach(0.0, 3), 1e-9);
        assertEquals(-2 + 0 + 1, PathTree.reach(-4.0, 3), 1e-9, "braking first when moving the other way");
    }

    @Test
    @Tag("TREE-1")
    @DisplayName("mov.tree drives the surf with a wave in the air, falls back with none, and off leaves the surf alone")
    void wiredIntoTheSurf() {
        SurfMover plain = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        SurfMover on = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        on.setPathTree(1, 3, 0.0, false, false);
        assertEquals(0, on.treeEvaluated());
        MoveController moves = PlanPublishTest.moveController();
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        BotOrders.Builder a = BotOrders.builder();
        on.move(a, now(), moves, SOURCE, 2);
        assertTrue(on.treeEvaluated() > 0, "the tree ran");
        assertNotNull(a.build());
        BotOrders.Builder b = BotOrders.builder();
        plain.move(b, now(), moves, SOURCE, 2);
        assertEquals(0, plain.treeEvaluated());
        // TREE-5: the chosen path is handed on for the tick it was chosen on, and only then.
        assertFalse(on.treePath(40).isEmpty(), "the path of this tick");
        assertEquals(41, on.treePath(40).get(0).time, "from the next tick on");
        assertTrue(on.treePath(41).isEmpty(), "not for another tick");
        assertTrue(plain.treePath(40).isEmpty(), "and nothing while the tree is off");
        on.initRound();
        assertTrue(on.treePath(40).isEmpty(), "a new round forgets it");
        // The position factor's mode prices without the surf's own distance terms and still drives.
        SurfMover two = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        two.setPathTree(2, 2, 0.05, true, true);
        two.move(BotOrders.builder(), now(), moves, SOURCE, 2);
        assertTrue(two.treeEvaluated() > 0);
        // Short of time (TIME-1) the tree stands down for the three options.
        SurfMover late = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        late.setPathTree(1, 3, 0.0, false, false);
        late.move(BotOrders.builder(), now(), moves, SOURCE, 1, false);
        assertEquals(0, late.treeEvaluated());
        // No wave: the tree does not drive.
        SurfMover idle = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        idle.setPathTree(1, 3, 0.0, false, false);
        idle.move(BotOrders.builder(), now(), PlanPublishTest.moveController(), SOURCE, 2);
        assertEquals(0, idle.treeEvaluated());
    }

    private static Wave atCentre() {
        // Fired so that its next move passes our centre, 350 px off, while its ring does not yet hold our box.
        Wave w = PlanPublishTest.firingWave(SOURCE, ME);
        w.fireTime = 41 - (long) Math.ceil(350.0 / w.bulletSpeed());
        return w;
    }

    @Test
    @Tag("TREE-6")
    @DisplayName("a leg budget stops a search that holds a path, and fresh draws still give an order")
    void budgetAndFreshDraws() {
        PathTree free = tree(2, 0, false);
        free.search(now(), waves(2), SOURCE, band(ME.x + 30, ME.x + 60));
        PathTree capped = tree(2, 0, false);
        capped.setFresh(true, 4);
        PathTree.Step s = capped.search(now(), waves(2), SOURCE, band(ME.x + 30, ME.x + 60));
        assertTrue(s.speed == 0.0 || s.speed == 8.0);
        assertTrue(capped.evaluated() <= free.evaluated(), "the budget never adds legs");
        assertTrue(capped.evaluated() <= 4 + 12, "past the budget no further node is opened");
    }

    @Test
    @Tag("TREE-7")
    @DisplayName("the range-set orbit opens the range on both sides inside 650 px; the surf's lean of nothing holds it")
    void orbitLean() {
        Point2D.Double enemy = new Point2D.Double(400, 500);
        RobotState me = PlanPublishTest.at(new Point2D.Double(400, 300), 40);
        double away = Math.atan2(me.location.x - enemy.x, me.location.y - enemy.y);
        PathTree t = tree(1, 0, false);
        t.setOrbit(2);
        t.search(me, waves(1), enemy, FLAT);
        assertTrue(Math.cos(t.heading(me, 1) - away) > 0.3, "clockwise leans away");
        assertTrue(Math.cos(t.heading(me, -1) - away) > 0.3, "counter-clockwise leans away");
        t.setOrbit(1);
        assertEquals(0.0, Math.cos(t.heading(me, 1) - away), 1e-9, "the surf's lean, here none, keeps the range");
    }

    @Test
    @Tag("TREE-8")
    @DisplayName("the coarse wave's price is scaled by its wave weight when asked")
    void coarseWaveWeighted() {
        PathTree.Pricer light = new PathTree.Pricer() {
            @Override
            public double crossing(int i, List<RobotState> crossing, Point2D.Double start, Point2D.Double passed) {
                return 0.5;
            }

            @Override
            public double spot(int i, Point2D.Double at) {
                return 0.5;
            }

            @Override
            public double weight(int i) {
                return 0.0;
            }
        };
        PathTree plain = tree(3, 0, false);
        plain.search(now(), waves(3), SOURCE, light);
        PathTree weighted = tree(3, 0, false);
        weighted.setWeighted(true);
        weighted.search(now(), waves(3), SOURCE, light);
        assertTrue(weighted.bestPrice() < plain.bestPrice(), "a weight of nothing takes the third wave out of the price");
    }

    @Test
    @Tag("TREE-9")
    @DisplayName("the leg from where we stand drives out on its side and turns back before the wave comes")
    void awayAndBackLeg() {
        PathTree.Leg leg = PathTree.awayAndBack(0.0, 1, 24);
        assertEquals(1, leg.sideAt(0));
        assertEquals(-1, leg.sideAt(23));
    }

    @Test
    @Tag("TREE-10")
    @DisplayName("a wave at our centre is still searched, and the place priced is where the next wave's leg ends")
    void waveAtOurCentreIsSearched() {
        PathTree lone = tree(2, 0, true);
        lone.search(now(), List.of(atCentre()), SOURCE, FLAT);
        assertTrue(lone.path().size() >= 5, "a lone passing wave's leg runs on, so its end differs between paths");
        List<Wave> two = new ArrayList<>();
        two.add(atCentre());
        two.addAll(waves(1));
        PathTree both = tree(2, 0, true);
        PathTree.Step s = both.search(now(), two, SOURCE, FLAT);
        assertNotNull(s);
        assertTrue(both.path().size() > 8, "the path goes on through the wave still coming");
        // With flat prices the factor alone ranks: taken at the later leg's end, it keeps us off the enemy.
        RobotState end = both.path().get(both.path().size() - 1);
        assertTrue(end.location.distance(SOURCE) >= ME.distance(SOURCE) - 20.0);
    }
}
