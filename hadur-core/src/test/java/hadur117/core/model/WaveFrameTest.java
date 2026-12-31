package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** WAVE-7: an enemy wave can take its frame from an earlier tick. */
class WaveFrameTest {
    private static final BattleField FIELD = new BattleField(800, 600);
    private static final MovementPredictor PREDICTOR = new MovementPredictor(FIELD);

    private static Wave wave(Point2D.Double source, Point2D.Double target, long time, double heading, double velocity) {
        Wave w = new Wave("enemy", source, target, 0, time, 1.9, heading, velocity, velocity < 0 ? -1 : 1, FIELD, PREDICTOR);
        w.setAccel(1).setDistance(source.distance(target)).setVchangeTime(time).setTargetEnergy(100 - time)
            .setSourceEnergy(90);
        w.setWallDistances();
        return w;
    }

    @Test
    @Tag("WAVE-7")
    @DisplayName("a wave framed from an earlier one measures from that wave's bearing and way round, and still leaves from its own place at its own tick and speed")
    void frame() {
        // We drive east at tick 29 and have turned back west by tick 30; the enemy sits to the south.
        Wave earlier = wave(new Point2D.Double(400, 100), new Point2D.Double(380, 400), 29, Math.PI / 2, 8);
        Wave later = wave(new Point2D.Double(404, 100), new Point2D.Double(386, 400), 30, Math.PI / 2, -2);
        double ownBearing = later.absBearing;
        assertNotEquals(earlier.orbitDirection, later.orbitDirection);

        later.frameFrom(earlier);

        assertEquals(earlier.absBearing, later.absBearing, 0);
        assertEquals(earlier.orbitDirection, later.orbitDirection);
        assertEquals(earlier.targetVelocity, later.targetVelocity, 0);
        assertEquals(earlier.targetDistance, later.targetDistance, 0);
        assertEquals(earlier.targetEnergy, later.targetEnergy, 0);
        assertEquals(0.0, later.guessFactor(earlier.absBearing), 1e-12, "the earlier bearing is guess factor zero");
        assertEquals(new Point2D.Double(404, 100), later.sourceLocation);
        assertEquals(30, later.fireTime);
        assertEquals(20 - 3 * 1.9, later.bulletSpeed(), 1e-12);
        assertEquals(ownBearing, later.asMade().absBearing, 0, "the wave as it was made keeps its own frame");
        assertEquals(-2, later.asMade().targetVelocity, 0);
    }

    @Test
    @Tag("WAVE-7")
    @DisplayName("a wave never framed is itself as made, and a frame is taken from the earlier wave as that one was made")
    void asMade() {
        Wave first = wave(new Point2D.Double(400, 100), new Point2D.Double(370, 400), 28, Math.PI / 2, 8);
        Wave second = wave(new Point2D.Double(400, 100), new Point2D.Double(378, 400), 29, Math.PI / 2, 8);
        Wave third = wave(new Point2D.Double(400, 100), new Point2D.Double(386, 400), 30, Math.PI / 2, 8);
        assertSame(first, first.asMade());
        double secondOwn = second.absBearing;
        second.frameFrom(first);
        third.frameFrom(second);
        assertEquals(secondOwn, third.absBearing, 0, "one tick back, not two");
    }
}
