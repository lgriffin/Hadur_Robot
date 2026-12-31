package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.model.Wave;
import hadur117.core.physics.DiaUtils;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class WindowBehindTest {
    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    @Test
    @Tag("CROWD-17")
    @DisplayName("the running sum reads a shadow across the back of the wave as the full read does, and never as the whole span between its ends")
    void shadowAcrossTheBack() {
        for (int shape = 0; shape < 3; shape++) {
            MoveController moves = PlanPublishTest.moveController();
            moves.setCrowd(true);
            Wave w = PlanPublishTest.firingWave(SOURCE, ME);
            moves.addWave(w);
            double b = DiaUtils.absoluteBearing(SOURCE, ME);
            List<double[]> certain = new ArrayList<>();
            // Ends just under +180 and just past -180 degrees from the wave's direction, written three ways.
            if (shape == 0) certain.add(new double[] {b + Math.PI - 0.05, b + Math.PI + 0.05});
            if (shape == 1) certain.add(new double[] {b + Math.PI - 0.05, b - Math.PI + 0.05});
            if (shape == 2) certain.add(new double[] {b - Math.PI - 0.05, b - Math.PI + 0.05});
            w.setShadows(certain, new ArrayList<>(certain));
            for (int k = -120; k <= 120; k++) {
                for (double half : new double[] {0.004, 0.03, 0.09, 0.25}) {
                    double centre = b + k * 0.006;
                    double full = moves.getDangerScore(w, new Wave.Intersection(centre, half), 0);
                    assertEquals(full, moves.crowd().window(w, centre - half, centre + half), 1e-9,
                        "shape " + shape + " centre " + k + " half " + half);
                }
            }
        }
    }
}
