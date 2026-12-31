package hadur117.core.gun;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.knn.KnnView;
import hadur117.core.model.TimestampedFiringAngle;
import hadur117.core.model.Wave;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** GUN-3, GUN-4: how the anti-surfer and hybrid guns turn remembered waves into one bearing. */
class TurnVotesTest {

    private static KnnView<TimestampedFiringAngle> view(double weight, double... guessFactors) {
        KnnView<TimestampedFiringAngle> v = new KnnView<TimestampedFiringAngle>("v", new AntiSurferFormula())
            .closest(50, 1).weighing(weight);
        for (double gf : guessFactors) {
            v.logWave(GunOpeningTest.wave(), new TimestampedFiringAngle(0, v.size(), gf, new Point2D.Double(0, 500)));
        }
        return v;
    }

    private static TurnVotes ballot(Wave w, boolean duel) {
        return new TurnVotes(w, w.sourceLocation, w.fireTime, GunOpeningTest.FIELD, duel);
    }

    /** The bearing of a guess factor on this target, and half a step of the grid of turns. */
    private static double at(Wave w, double gf) {
        return w.absBearing + gf * w.orbitDirection * w.preciseEscapeAngle(gf >= 0);
    }

    private static double halfStep(Wave w) {
        return w.escapeAngleRange() / (TurnVotes.TURNS - 1) / 2 + 1e-9;
    }

    @Test
    @Tag("GUN-3")
    @DisplayName("with no answer the shot is head-on; with one, it goes where that wave says")
    void headOnUntilAnswered() {
        Wave w = GunOpeningTest.wave();
        assertEquals(w.absBearing, ballot(w, true).winner(), 0.0);
        TurnVotes one = ballot(w, true);
        one.ask(view(1, 0.6));
        assertEquals(0, Math.IEEEremainder(one.winner() - at(w, 0.6), 2 * Math.PI), halfStep(w));
    }

    @Test
    @Tag("GUN-4")
    @DisplayName("votes from several views are pooled, each by its view's weight")
    void viewsArePooledByWeight() {
        Wave w = GunOpeningTest.wave();
        TurnVotes even = ballot(w, true);
        even.ask(view(1, 0.9, 0.9));
        even.ask(view(1, -0.9, -0.9, -0.9));
        assertEquals(0, Math.IEEEremainder(even.winner() - at(w, -0.9), 2 * Math.PI), halfStep(w));
        TurnVotes heavy = ballot(w, true);
        heavy.ask(view(2, 0.9, 0.9));
        heavy.ask(view(1, -0.9, -0.9, -0.9));
        assertEquals(0, Math.IEEEremainder(heavy.winner() - at(w, 0.9), 2 * Math.PI), halfStep(w));
    }

    @Test
    @Tag("GUN-3")
    @DisplayName("in a battle that began as a melee, a movement that leaves the field casts no vote")
    void movementsOffTheFieldDoNotCount() {
        Wave w = GunOpeningTest.wave();
        TurnVotes none = ballot(w, false);
        none.ask(view(1, 0.6));
        // Nothing backs any turn, so the first of them stands.
        double first = -w.preciseEscapeAngle(false);
        assertEquals(0, Math.IEEEremainder(none.winner() - (w.absBearing + first), 2 * Math.PI), 1e-9);
    }
}
