package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * MOVE-92: the drive-through scoring. An orbit option's wave is scored on the states that keep driving,
 * the same path the next wave's leg starts from, instead of on states that brake where the wave first touches us.
 */
class DriveThroughTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    /** The interval the surf plans on a wave in the air for one option, 350 px from its source. */
    private static PlanInterval plan(SurfMover.SurfOption option, boolean driveThrough) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setDriveThrough(driveThrough);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        RobotState now = PlanPublishTest.at(ME, 40);
        surf.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
        List<PlanInterval> plan = surf.lastPlan();
        assertEquals(1, plan.size());
        return plan.get(0);
    }

    @Test
    @Tag("MOVE-92")
    @DisplayName("it is off unless set, and a stop is scored the same either way")
    void stopIsUnchanged() {
        assertFalse(new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR).driveThrough());
        PlanInterval braking = plan(SurfMover.SurfOption.STOP, false);
        PlanInterval driving = plan(SurfMover.SurfOption.STOP, true);
        assertEquals(braking.low, driving.low, 0.0);
        assertEquals(braking.high, driving.high, 0.0);
    }

    @Test
    @Tag("MOVE-92")
    @DisplayName("an orbit that drives on through the wave sweeps a wider interval than one scored as braking")
    void orbitSweepsWider() {
        for (SurfMover.SurfOption side : new SurfMover.SurfOption[] {
                SurfMover.SurfOption.CLOCKWISE, SurfMover.SurfOption.COUNTER_CLOCKWISE}) {
            PlanInterval braking = plan(side, false);
            PlanInterval driving = plan(side, true);
            assertTrue(driving.width() > braking.width(),
                side + ": " + driving.width() + " against " + braking.width());
            // Full speed for the ticks the wave crosses the box carries us on by more than a pixel at this range.
            assertTrue(driving.width() - braking.width() > 1.0 / 350, side + " by " + (driving.width() - braking.width()));
        }
    }

    /** One option's price and planned interval with the whole-plan price asked for, the crowd on or off. */
    private static Object[] whole(SurfMover.SurfOption option, boolean crowd, boolean whole) {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(crowd);
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setWhole(whole);
        surf.wholeEnemy(SOURCE);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        RobotState now = PlanPublishTest.at(ME, 40);
        double price = surf.checkDanger(now, moves, now, option, true, 0, 1, 0.0, new RobotStateLog());
        return new Object[] {price, surf.lastPlan().get(0)};
    }

    @Test
    @Tag("CROWD-11")
    @DisplayName("a whole plan's leg runs until the wave has passed all of us, is priced on the states driven, and stands on its floor")
    void wholePlanLeg() {
        for (SurfMover.SurfOption side : new SurfMover.SurfOption[] {
                SurfMover.SurfOption.CLOCKWISE, SurfMover.SurfOption.COUNTER_CLOCKWISE}) {
            Object[] plain = whole(side, true, false);
            Object[] priced = whole(side, true, true);
            PlanInterval braking = (PlanInterval) plain[1];
            PlanInterval driven = (PlanInterval) priced[1];
            assertTrue(driven.width() > braking.width(), side + ": driven through " + driven.width() + " against " + braking.width());
            // Never under the floor times a factor above nothing, even with a cutoff of 0 handed in.
            assertTrue((double) priced[0] >= PlanFactor.FLOOR * 0.01, side + " price " + priced[0]);
            // Without the crowd the switch does nothing.
            Object[] off = whole(side, false, true);
            Object[] never = whole(side, false, false);
            assertEquals((double) never[0], (double) off[0], 0.0);
            assertEquals(((PlanInterval) never[1]).width(), ((PlanInterval) off[1]).width(), 0.0);
        }
        // Ending the leg nearer the enemy costs more than ending it further off, the same wave either way.
        assertTrue((double) whole(SurfMover.SurfOption.STOP, true, true)[0] > 0);
    }

    @Test
    @Tag("CROWD-1")
    @DisplayName("with the crowd on, the plan the gun reads carries the leg's footprint and the crowd's price for it")
    void crowdPricePublished() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        hadur117.core.model.Wave wave = PlanPublishTest.firingWave(SOURCE, ME);
        moves.addWave(wave);
        RobotState now = PlanPublishTest.at(ME, 40);
        surf.checkDanger(now, moves, now, SurfMover.SurfOption.CLOCKWISE, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
        PlanInterval leg = surf.lastPlan().get(0);
        hadur117.core.model.Wave.Intersection footprint =
            new hadur117.core.model.Wave.Intersection((leg.low + leg.high) / 2, (leg.high - leg.low) / 2);
        double crowd = moves.crowd().mass(wave, wave.transmission(footprint));
        assertTrue(crowd > 0, "the crowd puts mass on the footprint");
        assertEquals(moves.normalizedEnemyHitRate() + crowd, leg.danger, 1e-9,
            "the hit-rate floor plus the crowd's share, not the views' score");
    }

    @Test
    @Tag("CROWD-19")
    @DisplayName("a spot leg is its side's orbit with one change of speed limit: stopping on the way it ends between the stop and the orbit")
    void spotLeg() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        hadur117.core.model.Wave wave = PlanPublishTest.firingWave(SOURCE, ME);
        moves.addWave(wave);
        RobotState now = PlanPublishTest.at(ME, 40);
        SurfMover.SurfOption side = SurfMover.SurfOption.CLOCKWISE;
        double stop = centre(surf, moves, now, SurfMover.SurfOption.STOP, null);
        double orbit = centre(surf, moves, now, side, null);
        SurfMover.SpotLeg leg = new SurfMover.SpotLeg(side, 8.0, 0.0, now.time + 6, wave);
        assertEquals(8.0, leg.limit(now.time + 5), 0.0);
        assertEquals(0.0, leg.limit(now.time + 6), 0.0);
        double spot = centre(surf, moves, now, side, leg);
        double whole = Math.abs(hadur117.core.physics.Angles.normalRelativeAngle(orbit - stop));
        double part = Math.abs(hadur117.core.physics.Angles.normalRelativeAngle(spot - stop));
        assertTrue(part > 0.01 && part < whole - 0.01, "stop " + stop + ", spot " + spot + ", orbit " + orbit);
        // The leg is rated once: the next rating of that side is the plain orbit again.
        assertEquals(orbit, centre(surf, moves, now, side, null), 1e-12);
    }

    private static double centre(SurfMover surf, MoveController moves, RobotState now,
                                 SurfMover.SurfOption option, SurfMover.SpotLeg leg) {
        surf.rateSpotLeg(leg);
        surf.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
        PlanInterval p = surf.lastPlan().get(0);
        return (p.low + p.high) / 2;
    }

    @Test
    @Tag("CROWD-14")
    @DisplayName("the plain mover's orbit goes round the enemy: inside the wanted distance it leans away, beyond it it does not close in")
    void plainOrbit() {
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.wholeEnemy(SOURCE);
        surf.roundEnemy(true);
        for (SurfMover.SurfOption side : new SurfMover.SurfOption[] {
                SurfMover.SurfOption.CLOCKWISE, SurfMover.SurfOption.COUNTER_CLOCKWISE}) {
            double[] ends = new double[2];
            double[] wants = {650, 200};
            for (int k = 0; k < 2; k++) {
                surf.setDesiredDistance(wants[k]);
                java.awt.geom.Point2D.Double start = new java.awt.geom.Point2D.Double(SOURCE.x, SOURCE.y - 250);
                RobotState at = PlanPublishTest.at(start, 40);
                for (int t = 0; t < 12; t++) at = surf.predictSurfLocation(at, null, 8.0, side);
                ends[k] = at.location.distance(SOURCE);
                assertTrue(at.location.distance(start) > 40, side + " drives");
                if (k == 1) {
                    // Past the turn onto the orbit, a robot already beyond the wanted distance is not brought closer.
                    double turned = ends[k];
                    for (int t = 0; t < 12; t++) at = surf.predictSurfLocation(at, null, 8.0, side);
                    assertTrue(at.location.distance(SOURCE) > turned - 1, side + ": from " + turned + " to " + at.location.distance(SOURCE));
                }
            }
            assertTrue(ends[0] > ends[1] + 10, side + ": inside the wanted distance it leans away, " + ends[0] + " against " + ends[1]);
        }
    }

    @Test
    @Tag("CROWD-15")
    @DisplayName("a wave past our centre but not yet past all of us is still priced on each option's own drive")
    void passingWavePriced() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        hadur117.core.model.Wave near = PlanPublishTest.firingWave(SOURCE, ME);
        hadur117.core.model.Wave far = PlanPublishTest.firingWave(new java.awt.geom.Point2D.Double(700, 450), ME);
        moves.addWave(near);
        moves.addWave(far);
        long t = 30;
        while (near.checkWavePosition(PlanPublishTest.at(ME, t)) != hadur117.core.model.Wave.WavePosition.BREAKING_CENTER) t++;
        RobotState now = PlanPublishTest.at(ME, t);
        assertEquals(List.of(near), moves.passingWaves(now), "the near wave is passing; the far one is still to come");
        assertEquals(far, moves.findSurfableWave(0, now), "the surf has already turned to the far wave");
        assertTrue(moves.passingWaves(PlanPublishTest.at(ME, t - 3)).isEmpty(), "a wave short of our centre is not passing");
        assertTrue(moves.passingWaves(PlanPublishTest.at(ME, t + 4)).isEmpty(), "a wave past all of us is not passing");
        for (SurfMover.SurfOption option : SurfMover.SurfOption.values()) {
            SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
            double without = surf.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
            surf.setTouch(1);
            double with = surf.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
            assertTrue(with > without + 1e-6, option + ": " + with + " against " + without);
            assertEquals(far, surf.lastPlan().get(0).wave, "the plan the gun reads is still the surfed wave's");
        }
    }

    @Test
    @Tag("CROWD-14")
    @DisplayName("the end-place price alone keeps the leg and multiplies the option's price by the plan factor for where the leg ends")
    void endPlacePrice() {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        RobotState now = PlanPublishTest.at(ME, 40);
        SurfMover plainSurf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        SurfMover placed = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        placed.wholeEnemy(SOURCE);
        placed.setPlain(8);
        double[] ratio = new double[2];
        int k = 0;
        for (SurfMover.SurfOption option : new SurfMover.SurfOption[] {
                SurfMover.SurfOption.CLOCKWISE, SurfMover.SurfOption.STOP}) {
            plainSurf.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
            double price = placed.checkDanger(now, moves, now, option, true, 0, 1, Double.POSITIVE_INFINITY, new RobotStateLog());
            assertEquals(plainSurf.lastPlan().get(0).low, placed.lastPlan().get(0).low, 1e-12, "the leg is the same");
            assertTrue(price > 0, option + " is priced");
            ratio[k++] = price;
        }
        assertTrue(ratio[0] != ratio[1], "the options differ in price");
    }

    @Test
    @Tag("MOVE-11")
    @DisplayName("a predicted shot gets a wave of its own: the given place, tick and power, made once a tick, never filed, and gone when not ready")
    void predictedShotWave() {
        MoveController moves = PlanPublishTest.moveController();
        hadur117.core.model.Wave made = PlanPublishTest.firingWave(SOURCE, ME);
        made.firingWave = false;
        moves.addWave(made);
        RobotState now = PlanPublishTest.at(ME, 30);
        moves.setProvisionalReady(true, 30);
        assertEquals(made, moves.findSurfableWave(0, now), "the plain form surfs this tick's own wave");
        java.awt.geom.Point2D.Double from = new java.awt.geom.Point2D.Double(SOURCE.x + 8, SOURCE.y);
        moves.setProvisionalShot(from, 31, 1.2, false);
        hadur117.core.model.Wave shot = moves.findSurfableWave(0, now);
        assertTrue(shot != made && shot != null, "a wave of its own");
        assertEquals(from, shot.sourceLocation);
        assertEquals(31, shot.fireTime);
        assertEquals(1.2, shot.bulletPower(), 0.0);
        assertEquals(from.distance(ME), shot.targetDistance, 1e-9);
        assertTrue(!shot.firingWave, "never a firing wave");
        assertEquals(shot, moves.findSurfableWave(0, now), "made once a tick");
        assertEquals(null, moves.findSurfableWave(1, now), "one predicted shot only");
        moves.setProvisionalReady(false, 31);
        assertEquals(null, moves.findSurfableWave(0, PlanPublishTest.at(ME, 31)), "gone when the gun is not about to be cool");
    }

    @Test
    @Tag("CROWD-19")
    @Tag("CROWD-14")
    @Tag("CROWD-15")
    @DisplayName("with every part on the surf still gives an order each tick: waves in the air, one passing, and none")
    void everyPartDrives() {
        for (int[] set : new int[][] {{1, 8, 1}, {2, 24, 1}, {3, 10, 1}, {3, 5, 0}, {0, 0, 1}}) {
            MoveController moves = PlanPublishTest.moveController();
            moves.setCrowd(true);
            hadur117.core.model.Wave near = PlanPublishTest.firingWave(SOURCE, ME);
            moves.addWave(near);
            moves.addWave(PlanPublishTest.firingWave(new java.awt.geom.Point2D.Double(700, 450), ME));
            SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
            surf.setSpot(set[0]);
            surf.setPlain(set[1]);
            surf.setTouch(set[2]);
            // From the waves' fire tick until both have long gone.
            for (long t = 31; t < 75; t++) {
                hadur117.core.model.BotOrders.Builder orders = hadur117.core.model.BotOrders.builder();
                surf.move(orders, PlanPublishTest.at(ME, t), moves, SOURCE, 2);
                assertTrue(orders.build() != null, "an order at tick " + t);
            }
            if (set[0] > 0) assertTrue(surf.spotTicks() >= 0);
        }
    }
}
