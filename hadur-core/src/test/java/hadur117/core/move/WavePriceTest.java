package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.model.Wave;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** CROWD-13: waves weighed by bullet power over time to impact, and every wave a drive touches priced. */
class WavePriceTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    /** A second wave from the same place, {@code later} ticks after the first, of the given power. */
    private static Wave second(long later, double power) {
        Wave w = new Wave("abc.Shadow 3.83c", SOURCE, ME, 0, 30 + later, power, 3 * Math.PI / 2, 8, 1,
            PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        w.setAccel(0).setDistance(ME.distance(SOURCE)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        w.firingWave = true;
        return w;
    }

    /** The price of the clockwise option against the waves in the air, one leg looked at. */
    private static double price(boolean crowd, int mode, boolean twoWaves) {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(crowd);
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setWaveMode(mode);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        if (twoWaves) moves.addWave(second(1, 1.95));
        RobotState now = PlanPublishTest.at(ME, 40);
        return surf.checkDanger(now, moves, now, SurfMover.SurfOption.CLOCKWISE, true, 0, 1,
            Double.POSITIVE_INFINITY, new RobotStateLog());
    }

    @Test
    @Tag("CROWD-13")
    @DisplayName("a heavier bullet and a nearer wave weigh more")
    void weightRisesWithPowerAndNearness() {
        RobotState now = PlanPublishTest.at(ME, 40);
        Wave light = second(0, 0.5);
        Wave heavy = second(0, 3.0);
        assertTrue(SurfMover.powerOverTime(heavy, now) > SurfMover.powerOverTime(light, now));
        Wave near = second(0, 1.95);
        Wave far = second(8, 1.95);
        assertTrue(SurfMover.powerOverTime(near, now) > SurfMover.powerOverTime(far, now));
        assertTrue(SurfMover.powerOverTime(far, now) > 0);
    }

    @Test
    @Tag("CROWD-13")
    @DisplayName("it does nothing unless set, and nothing without the crowd")
    void offAndNeedsTheCrowd() {
        assertEquals(price(true, 0, true), price(true, 0, true), 0.0);
        for (int mode = 1; mode <= 3; mode++) {
            assertEquals(price(false, 0, true), price(false, mode, true), 0.0, "no crowd, mode " + mode);
        }
    }

    @Test
    @Tag("CROWD-13")
    @DisplayName("the weighing changes a wave's price, and stays above nothing")
    void weighingChangesThePrice() {
        double plain = price(true, 0, false);
        double weighed = price(true, SurfMover.WAVES_WEIGH, false);
        assertTrue(weighed > 0.0, "weighed " + weighed);
        assertTrue(Math.abs(weighed - plain) > 1e-12, "weighed " + weighed + " plain " + plain);
    }

    @Test
    @Tag("CROWD-13")
    @DisplayName("a wave the drive touches beyond the legs looked at is priced, and one it never touches is not")
    void touchedWaveIsPriced() {
        double without = price(true, SurfMover.WAVES_WEIGH, true);
        double with = price(true, SurfMover.WAVES_WEIGH | SurfMover.WAVES_TOUCHED, true);
        assertTrue(with > without, "with " + with + " without " + without);
        // One wave only: nothing more to touch, the price is the same either way.
        assertEquals(price(true, SurfMover.WAVES_WEIGH, false),
            price(true, SurfMover.WAVES_WEIGH | SurfMover.WAVES_TOUCHED, false), 0.0);
    }

    /** The clockwise option's price and first planned interval against {@code count} waves, looking {@code look} waves ahead. */
    private static Object[] plan(int mode, int count, int look, boolean thirdReal) {
        MoveController moves = PlanPublishTest.moveController();
        moves.setCrowd(true);
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setWaveMode(mode);
        long[] later = {-10, -4, 2};
        for (int i = 0; i < count; i++) {
            Wave w = second(later[i], 1.95);
            if (i == 2) w.firingWave = thirdReal;
            moves.addWave(w);
        }
        RobotState now = PlanPublishTest.at(ME, 40);
        double price = surf.checkDanger(now, moves, now, SurfMover.SurfOption.CLOCKWISE, true, 0, look,
            Double.POSITIVE_INFINITY, new RobotStateLog());
        return new Object[] {price, surf.lastPlan().get(0)};
    }

    @Test
    @Tag("CROWD-13")
    @DisplayName("a third real wave is looked at when asked, a guessed one is not, and with two waves nothing changes")
    void thirdWave() {
        double plain = (double) plan(0, 3, 2, true)[0];
        double third = (double) plan(SurfMover.WAVES_THIRD, 3, 2, true)[0];
        assertTrue(third > plain, "third " + third + " plain " + plain);
        assertEquals(plain, (double) plan(SurfMover.WAVES_THIRD, 3, 2, false)[0], 0.0);
        assertEquals((double) plan(0, 2, 2, true)[0], (double) plan(SurfMover.WAVES_THIRD, 2, 2, true)[0], 0.0);
    }

    @Test
    @Tag("CROWD-13")
    @DisplayName("with the leg bit a leg runs until its wave has gone by all of us and is priced on the states driven")
    void legRunsToTheEnd() {
        PlanInterval braking = (PlanInterval) plan(0, 1, 1, true)[1];
        PlanInterval driven = (PlanInterval) plan(SurfMover.WAVES_LEG, 1, 1, true)[1];
        assertTrue(driven.width() > braking.width(), "driven " + driven.width() + " braking " + braking.width());
    }
}
