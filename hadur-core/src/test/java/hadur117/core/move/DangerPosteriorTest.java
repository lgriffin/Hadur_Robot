package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DangerPosteriorTest {

    @Test
    void emptyEstimateIsFlatAndUnconfident() {
        DangerPosterior p = new DangerPosterior(1.0);
        double m = p.mass(5, 300, -0.1, 0.1);
        assertEquals(0.2 / 2.8, m, 0.03);
        assertEquals(0, p.confidence(5, 300), 1e-9);
    }

    @Test
    void hitsPullMassTowardTheirAngle() {
        DangerPosterior p = new DangerPosterior(1.0);
        for (int i = 0; i < 10; i++) p.update(5, 300, true, 0.5, 0, 0);
        assertTrue(p.mass(5, 300, 0.4, 0.6) > 0.5);
        assertTrue(p.confidence(5, 300) > 0.7);
    }

    @Test
    void missesMoveMassOffTheirWindow() {
        DangerPosterior p = new DangerPosterior(1.0);
        double before = p.mass(5, 300, -0.1, 0.1);
        for (int i = 0; i < 20; i++) p.update(5, 300, false, 0, -0.1, 0.1);
        assertTrue(p.mass(5, 300, -0.1, 0.1) < before * 0.7);
    }

    @Test
    void anInactiveCellFadesAsOtherWavesArrive() {
        DangerPosterior p = new DangerPosterior(0.9);
        for (int i = 0; i < 10; i++) p.update(5, 300, true, 0.5, 0, 0);
        double before = p.confidence(5, 300);
        for (int i = 0; i < 30; i++) p.update(-5, 500, true, -0.5, 0, 0);
        assertTrue(p.confidence(5, 300) < before * 0.5);
    }

    @Test
    void aHitBeyondTheOldEdgeKeepsItsAngle() {
        DangerPosterior p = new DangerPosterior(1.0);
        for (int i = 0; i < 10; i++) p.update(5, 300, true, -1.4, 0, 0);
        assertTrue(p.mass(5, 300, -1.5, -1.3) > 0.5);
    }
}
