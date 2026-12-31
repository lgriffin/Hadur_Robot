package hadur117.core.knn;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.gun.AntiSurferFormula;
import hadur117.core.gun.GunFormula;
import hadur117.core.model.Wave;
import hadur117.core.move.FlattenerFormula;
import hadur117.core.move.MoveFormula;
import hadur117.core.move.SimpleFormula;
import hadur117.core.move.VisitFormula;
import hadur117.core.move.WallFormula;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** The scaled features every feature space is built from, and that the spaces agree on them. */
class WaveFeaturesTest {

    private static final BattleField FIELD = new BattleField(800, 600);

    /** Fired from straight below at power 2 (14 px/tick), 280 px away: a 20-tick flight. */
    private static Wave wave(double heading, double velocity) {
        return new Wave("target", new Point2D.Double(400, 100), new Point2D.Double(400, 380), 0, 50, 2.0,
            heading, velocity, velocity < 0 ? -1 : 1, FIELD, new MovementPredictor(FIELD))
            .setDistance(280).setEnemiesAlive(1);
    }

    @Test
    void flightIsAShareOf91Ticks() {
        assertEquals(20.0, WaveFeatures.flightTicks(wave(0, 8)), 1e-12);
        assertEquals(20.0 / 91.0, WaveFeatures.flight(wave(0, 8)), 1e-12);
        assertEquals(1.0, WaveFeatures.flight(wave(0, 8).setDistance(5000)), 0.0);
    }

    @Test
    void speedReadsTheSameForwardsAndBackwards() {
        assertEquals(1.0, WaveFeatures.speed(wave(0, 8)), 1e-12);
        assertEquals(1.0, WaveFeatures.speed(wave(0, -8)), 1e-12);
        assertEquals(0.1 / 8.1, WaveFeatures.speed(wave(0, 0)), 1e-12);
    }

    @Test
    void headingIsReadAgainstTheLineOfFire() {
        Wave across = wave(Math.PI / 2, 8);
        assertEquals(1.0, WaveFeatures.headingAcross(across), 1e-12);
        assertEquals(0.5, WaveFeatures.headingAway(across), 1e-12);
        assertEquals(1.0, WaveFeatures.speedAcross(across), 1e-12);
        Wave away = wave(0, 8);
        assertEquals(0.0, WaveFeatures.headingAcross(away), 1e-12);
        assertEquals(1.0, WaveFeatures.headingAway(away), 1e-12);
        assertEquals(0.0, WaveFeatures.headingAway(wave(0, -8)), 1e-12);
    }

    @Test
    void brakingCountsHalf() {
        assertEquals(0.0, WaveFeatures.acceleration(wave(0, 4).setAccel(-2)), 0.0);
        assertEquals(0.5, WaveFeatures.acceleration(wave(0, 4).setAccel(0)), 0.0);
        assertEquals(1.0, WaveFeatures.acceleration(wave(0, 4).setAccel(1)), 0.0);
    }

    @Test
    void timersAreSharesOfTheFlightUpToOne() {
        assertEquals(0.25, WaveFeatures.sinceSpeedChange(wave(0, 8).setVchangeTime(5)), 1e-12);
        assertEquals(1.0, WaveFeatures.sinceSpeedChange(wave(0, 8).setVchangeTime(40)), 0.0);
        assertEquals(0.5, WaveFeatures.sinceReversal(wave(0, 8).setTicksSinceReversal(10)), 1e-12);
    }

    @Test
    void aQuestionAboutOurNextShotIsNeverVirtual() {
        Wave w = wave(0, 8).setGunHeat(0.4);
        assertEquals(0.5, WaveFeatures.virtuality(w, false), 1e-12);
        assertEquals(0.0, WaveFeatures.virtuality(w, true), 0.0);
    }

    /** ADAPT-3: a stored sample is cut to a shorter space, so shared features must line up. */
    @Test
    void spacesThatShareStoredSamplesBeginAlike() {
        Wave w = wave(1.1, 5).setAccel(-1).setVchangeTime(3).setGunHeat(0.7).setDistanceLast8Ticks(31)
            .setDistanceLast20Ticks(77).setDistanceLast40Ticks(90);
        assertArrayEquals(Arrays.copyOf(new FlattenerFormula().dataPointFromWave(w), 9),
            new MoveFormula().dataPointFromWave(w), 0.0);
        assertArrayEquals(Arrays.copyOf(new GunFormula(1).dataPointFromWave(w), 9),
            Arrays.copyOf(new AntiSurferFormula().dataPointFromWave(w), 9), 0.0);
    }

    @Test
    void everyPointHasOneValuePerWeight() {
        DistanceFormula[] spaces = {new GunFormula(1), new GunFormula(1, 6, FIELD), new AntiSurferFormula(),
            new MoveFormula(), new FlattenerFormula(), new SimpleFormula(), new VisitFormula(), new WallFormula()};
        for (DistanceFormula space : spaces) {
            assertEquals(space.weights.length, space.dataPointFromWave(wave(1, 6), true).length,
                space.getClass().getSimpleName());
        }
    }
}
