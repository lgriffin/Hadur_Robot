package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.model.Wave;
import hadur117.core.physics.Rules;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * COUNTER-1 to COUNTER-5: the five counter-movements, each a switch on our own surf that is off unless a
 * robot's line sets it. One enemy wave is in the air, fired on tick 30 from 350 px north of us.
 */
class CounterMovesTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static SurfMover surf() {
        return new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
    }

    private static MoveController withWave() {
        MoveController moves = PlanPublishTest.moveController();
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        return moves;
    }

    private static RobotState now() {
        return PlanPublishTest.at(ME, 40);
    }

    /** One tick of the surf against the wave; returns the orders it wrote. */
    private static BotOrders drive(SurfMover surf, MoveController moves) {
        BotOrders.Builder orders = BotOrders.builder();
        surf.move(orders, now(), moves, SOURCE, 2);
        return orders.build();
    }

    /** One option's danger and leg on the wave alone, rated at {@code speed}. */
    private static double rate(SurfMover surf, MoveController moves, SurfMover.SurfOption option, double speed) {
        surf.rateAt(speed);
        RobotState s = now();
        return surf.checkDanger(s, moves, s, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
    }

    private static double centre(PlanInterval p) {
        return (p.low + p.high) / 2;
    }

    @Test
    @Tag("COUNTER-1")
    @DisplayName("unset, a wave is surfed by the three options; set, by stop points from the first wave on")
    void sidestepSurfsByStopPoints() {
        SurfMover plain = surf();
        assertFalse(plain.goToAlways());
        drive(plain, withWave());
        assertEquals(SurfMover.Mode.OPTIONS, plain.mode());
        assertNull(plain.goToPoint());

        SurfMover side = surf();
        side.setGoToAlways(true);
        drive(side, withWave());
        assertEquals(SurfMover.Mode.GO_TO, side.mode(), "no flavour step was taken, yet the first wave is go-to surfed");
        assertNotNull(side.goToPoint());
    }

    @Test
    @Tag("COUNTER-1")
    @DisplayName("the stop points offer many more ends than the three options do")
    void sidestepHasManyEnds() {
        SurfMover side = surf();
        List<Point2D.Double> ends = side.goToCandidates(now(), PlanPublishTest.firingWave(SOURCE, ME));
        assertTrue(ends.size() >= 9, "our own position and stop points along both orbits: " + ends.size());
        assertEquals(ME, ends.get(0));
    }

    private static SurfMover.GoToOption option(double x, double danger) {
        return new SurfMover.GoToOption(new Point2D.Double(x, 100), danger, null, null, null);
    }

    @Test
    @Tag("COUNTER-2")
    @DisplayName("the travel price scales each end's danger by its distance as a share of the farthest end's")
    void matadorPricesTravel() {
        List<SurfMover.GoToOption> ends = new ArrayList<>();
        ends.add(option(400, 2.0));
        ends.add(option(450, 2.0));
        ends.add(option(300, 2.0));
        List<SurfMover.GoToOption> near = SurfMover.travelPriced(ends, ME, 0.5);
        assertEquals(2.0, near.get(0).danger, 1e-12, "where we stand costs what it did");
        assertEquals(2.5, near.get(1).danger, 1e-12, "half way to the farthest: a quarter more");
        assertEquals(3.0, near.get(2).danger, 1e-12, "the farthest: half more");
        assertSame(ends.get(1).point, near.get(1).point, "same ends, same order");

        List<SurfMover.GoToOption> far = SurfMover.travelPriced(ends, ME, -0.5);
        assertEquals(2.0, far.get(0).danger, 1e-12);
        assertEquals(1.0, far.get(2).danger, 1e-12, "below 0 the farthest end is the cheapest");
    }

    @Test
    @Tag("COUNTER-2")
    @DisplayName("the travel price never goes below zero, and with nowhere to go it changes nothing")
    void matadorEdges() {
        List<SurfMover.GoToOption> ends = List.of(option(400, 2.0), option(200, 2.0));
        assertEquals(0.0, SurfMover.travelPriced(ends, ME, -3.0).get(1).danger, 0.0);
        List<SurfMover.GoToOption> here = List.of(option(400, 2.0));
        assertSame(here, SurfMover.travelPriced(here, ME, 0.5));
        assertEquals(0.0, surf().nearCost(), 0.0, "off unless set");
    }

    @Test
    @Tag("COUNTER-3")
    @DisplayName("a wave's field is fixed for the wave, stays within -1 to 1 and is smooth across its firing angles")
    void shuffleFieldIsFixedAndSmooth() {
        Wave w = PlanPublishTest.firingWave(SOURCE, ME);
        double mea = w.maxEscapeAngle();
        double lo = 1, hi = -1;
        for (int i = 0; i <= 200; i++) {
            double a = w.absBearing - mea + 2 * mea * i / 200;
            double v = MixField.at(w, a);
            assertEquals(v, MixField.at(w, a), 0.0, "the same wave and angle give the same value");
            assertTrue(v >= -1 && v <= 1);
            // At most two periods across the escape range: the slope is at most 2 pi / mea.
            assertTrue(Math.abs(MixField.at(w, a + 0.001) - v) <= 0.001 * 2 * Math.PI / mea + 1e-12);
            lo = Math.min(lo, v);
            hi = Math.max(hi, v);
        }
        assertTrue(lo < -0.9 && hi > 0.9, "at least one full period lies inside the escape range: " + lo + " to " + hi);
    }

    @Test
    @Tag("COUNTER-3")
    @DisplayName("two waves draw different fields, so the favoured end changes from wave to wave")
    void shuffleFieldDiffersByWave() {
        Wave first = PlanPublishTest.firingWave(SOURCE, ME);
        int differ = 0;
        for (long t = 31; t <= 60; t++) {
            Wave next = PlanPublishTest.firingWave(SOURCE, ME);
            next.fireTime = t;
            if (Math.abs(MixField.at(next, first.absBearing) - MixField.at(first, first.absBearing)) > 0.05) differ++;
        }
        assertTrue(differ >= 25, differ + " of 30 later waves value the same angle differently");
        Wave moved = PlanPublishTest.firingWave(new Point2D.Double(410, 450), ME);
        assertNotEquals(MixField.key(first), MixField.key(moved), "the source is part of the key, so rounds do not repeat");
    }

    @Test
    @Tag("COUNTER-3")
    @DisplayName("set, an option's danger is its plain danger times one plus the mix times the field where it meets the wave")
    void shuffleScalesTheDanger() {
        for (SurfMover.SurfOption option : SurfMover.SurfOption.values()) {
            MoveController moves = withWave();
            Wave w = moves.findSurfableWave(0, now());
            SurfMover plain = surf();
            double base = rate(plain, moves, option, Rules.MAX_VELOCITY);
            assertTrue(base > 0, option + " has a danger to scale");
            double angle = centre(plain.lastPlan().get(0));
            SurfMover mixed = surf();
            mixed.setMix(0.5);
            moves.clearNeighborCache();
            double got = rate(mixed, moves, option, Rules.MAX_VELOCITY);
            assertEquals(base * (1 + 0.5 * MixField.at(w, angle)), got, 1e-9 * base, option.toString());
            assertEquals(plain.lastPlan().get(0).danger, mixed.lastPlan().get(0).danger, 0.0,
                "the leg the gun reads keeps the plain danger");
        }
        assertEquals(0.0, surf().mix(), 0.0, "off unless set");
    }

    @Test
    @Tag("COUNTER-4")
    @DisplayName("an orbit rated at the second speed ends between the stop and the full-speed orbit; the stop is the same")
    void gearboxEndsBetween() {
        for (SurfMover.SurfOption side : new SurfMover.SurfOption[] {
                SurfMover.SurfOption.CLOCKWISE, SurfMover.SurfOption.COUNTER_CLOCKWISE}) {
            SurfMover surf = surf();
            MoveController moves = withWave();
            rate(surf, moves, SurfMover.SurfOption.STOP, Rules.MAX_VELOCITY);
            double stop = centre(surf.lastPlan().get(0));
            rate(surf, moves, SurfMover.SurfOption.STOP, 4.0);
            assertEquals(stop, centre(surf.lastPlan().get(0)), 0.0, "a stop has no cruise speed");
            rate(surf, moves, side, Rules.MAX_VELOCITY);
            // Offsets from the stop's end, so the bearing's wrap at pi (we stand due south of the source) is no matter.
            double full = Math.IEEEremainder(centre(surf.lastPlan().get(0)) - stop, 2 * Math.PI);
            rate(surf, moves, side, 4.0);
            double slow = Math.IEEEremainder(centre(surf.lastPlan().get(0)) - stop, 2 * Math.PI);
            assertEquals(Math.signum(full), Math.signum(slow), 0.0, side + " goes the same way round at either speed");
            assertTrue(Math.abs(slow) < Math.abs(full), side + ": " + slow + " inside " + full);
            // More than a body width (36 px at 350 px) from either: a real third end on each side.
            double gap = Math.min(Math.abs(slow), Math.abs(full) - Math.abs(slow));
            assertTrue(gap > 36.0 / 350, side + " by " + gap);
        }
    }

    @Test
    @Tag("COUNTER-4")
    @DisplayName("unset, the orbit is driven at full speed; set with nothing cheaper in between, the gear stays out")
    void gearboxStaysOutWithoutCause() {
        SurfMover plain = surf();
        BotOrders orders = drive(plain, withWave());
        assertEquals(0.0, plain.gear(), 0.0);
        assertEquals(Rules.MAX_VELOCITY, plain.cruiseSpeed(), 0.0);
        assertEquals(0, plain.gearTicks());

        // With nothing learned the views price the ends alike, so no slower orbit is 10% cheaper.
        SurfMover geared = surf();
        geared.setGear(4.0);
        BotOrders same = drive(geared, withWave());
        assertEquals(Rules.MAX_VELOCITY, geared.cruiseSpeed(), 0.0);
        assertEquals(0, geared.gearTicks());
        assertEquals(orders.maxVelocity(), same.maxVelocity(), 0.0);
        assertEquals(orders.bodyTurn(), same.bodyTurn(), 0.0, "and the drive is the one the plain surf gives");
    }

    @Test
    @Tag("COUNTER-5")
    @DisplayName("unset, the cap is the cruise speed; set, it lies in the band under it, fixed by the tick and new each round")
    void flutterCapsWithinTheBand() {
        SurfMover plain = surf();
        assertEquals(0.0, plain.flutter(), 0.0);
        assertEquals(Rules.MAX_VELOCITY, plain.flutterCap(40, Rules.MAX_VELOCITY), 0.0);

        SurfMover flutter = surf();
        flutter.setFlutter(1.0);
        double lo = 9, hi = 0;
        int moved = 0;
        for (long t = 1; t <= 200; t++) {
            double cap = flutter.flutterCap(t, Rules.MAX_VELOCITY);
            assertTrue(cap > 7.0 - 1e-12 && cap <= 8.0, "tick " + t + ": " + cap);
            assertEquals(cap, flutter.flutterCap(t, Rules.MAX_VELOCITY), 0.0, "the same tick gives the same cap");
            if (Math.abs(cap - flutter.flutterCap(t + 1, Rules.MAX_VELOCITY)) > 0.01) moved++;
            lo = Math.min(lo, cap);
            hi = Math.max(hi, cap);
        }
        assertTrue(lo < 7.1 && hi > 7.9, "the caps fill the band: " + lo + " to " + hi);
        assertTrue(moved > 180, "the cap changes from tick to tick: " + moved + " of 200");
        assertEquals(0.0, flutter.flutterCap(40, 0.0), 0.0, "a stop stays a stop");
        assertTrue(flutter.flutterCap(40, 1.2) >= 1.0, "never under 1 px a tick");

        double before = flutter.flutterCap(40, Rules.MAX_VELOCITY);
        flutter.initRound();
        assertNotEquals(before, flutter.flutterCap(40, Rules.MAX_VELOCITY), "a new round draws new caps for the same ticks");
    }

    @Test
    @Tag("COUNTER-5")
    @DisplayName("set, the surf drives at this tick's cap and rates each orbit as the capped drive will run it")
    void flutterPlansWhatItDrives() {
        SurfMover plain = surf();
        MoveController moves = withWave();
        BotOrders was = drive(plain, moves);
        rate(plain, moves, SurfMover.SurfOption.STOP, Rules.MAX_VELOCITY);
        double stop = centre(plain.lastPlan().get(0));
        rate(plain, moves, SurfMover.SurfOption.CLOCKWISE, Rules.MAX_VELOCITY);
        double full = Math.IEEEremainder(centre(plain.lastPlan().get(0)) - stop, 2 * Math.PI);

        SurfMover flutter = surf();
        flutter.setFlutter(1.0);
        MoveController same = withWave();
        BotOrders orders = drive(flutter, same);
        if (was.maxVelocity() > 0) {
            assertEquals(flutter.flutterCap(40, Rules.MAX_VELOCITY), orders.maxVelocity(), 0.0, "this tick's cap is the order");
        }
        // Still rating as the three-option surf does: the orbit's leg is the capped drive's, so it ends short of
        // the full-speed leg (every cap is under 8) and well past where a drive at the band's floor would end.
        rate(flutter, same, SurfMover.SurfOption.CLOCKWISE, Rules.MAX_VELOCITY);
        double capped = Math.IEEEremainder(centre(flutter.lastPlan().get(0)) - stop, 2 * Math.PI);
        rate(plain, moves, SurfMover.SurfOption.CLOCKWISE, 7.0);
        double floor = Math.IEEEremainder(centre(plain.lastPlan().get(0)) - stop, 2 * Math.PI);
        assertTrue(Math.abs(capped) < Math.abs(full), capped + " short of " + full);
        assertTrue(Math.abs(capped) > Math.abs(floor), capped + " past " + floor);
    }
}
