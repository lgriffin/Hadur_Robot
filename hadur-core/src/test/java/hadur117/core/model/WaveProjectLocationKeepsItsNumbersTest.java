package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.Test;

/**
 * Pins where {@code Wave.projectLocation} puts the target for a fixed set of waves. The expected points come from
 * the method before it was rewritten; the tolerance leaves room for last-digit differences in {@code Math.sin}.
 */
class WaveProjectLocationKeepsItsNumbersTest {
    // sourceX, sourceY, targetX, targetY, power, heading, velocity, velocity sign, firingX, firingY,
    // vectorX, vectorY, extra ticks, then expected x, y
    private static final double[][] ROWS = {
        {585.6, 225.3, 291.3, 567.2, 1.6, 5.849, -1.0, 1, 383.7, 78.6, 7.8, 6.9, 16, 867.2607930180473, 1883.8590161868115},
        {530.4, 241.8, 406.0, 107.3, 1.1, 3.575, -4.0, 1, 252.3, 29.1, -3.1, -2.3, 10, 367.20347804297694, 178.47394104613167},
        {34.7, 374.2, 403.5, 12.8, 2.4, 1.628, 2.0, -1, 708.7, 381.9, -0.6, 7.2, 10, -239.3048641594495, -3.8765288040318},
        {742.6, 365.9, 673.4, 313.3, 2.9, 4.499, 2.0, 1, 542.0, 167.7, 4.0, -4.8, 8, 884.822062670567, 584.2182744226068},
        {638.3, 78.2, 342.6, 166.9, 1.3, 1.886, 1.0, -1, 236.4, 111.0, -3.9, 0.0, 16, 317.2101714548716, 89.03494617963088},
        {36.4, 493.2, 353.3, 469.4, 2.6, 0.031, 1.0, 1, 718.3, 291.8, 5.5, -2.5, 1, 41.1086772384603, 339.0137354151131},
        {760.1, 328.9, 253.0, 33.3, 2.4, 2.065, 3.0, 1, 23.7, 5.9, -4.4, -7.1, 23, 44.56207537153665, 20.655571322554025},
        {569.3, 370.8, 199.7, 593.2, 2.9, 2.579, -5.0, -1, 276.6, 598.4, -4.6, -5.7, 25, 136.74424822874644, 54.846980765486705},
        {563.7, 10.9, 645.1, 447.2, 1.4, 2.863, 8.0, -1, 347.0, 550.2, 2.4, 4.9, 21, 528.1407008551146, 576.8341094910487},
        {220.9, 170.3, 381.3, 409.4, 2.1, 5.661, -7.0, 1, 276.7, 284.9, -1.2, -1.2, 14, 426.51157949353603, 401.9546605383182},
        {428.9, 395.9, 263.6, 128.8, 2.5, 2.238, -3.0, 1, 41.8, 306.0, 6.2, -0.6, 5, 364.5552723109951, 286.0514959948325},
        {311.0, 264.9, 258.9, 84.6, 1.7, 1.439, 6.0, 1, 530.7, 28.0, -5.7, 5.4, 17, 411.455854878267, -38.92311986976823},
    };

    @Test
    void sameProjectedPointsAsBefore() {
        BattleField field = new BattleField(800, 600);
        MovementPredictor predictor = new MovementPredictor(field);
        for (double[] r : ROWS) {
            Wave wave = new Wave("x", new Point2D.Double(r[0], r[1]), new Point2D.Double(r[2], r[3]), 0, 100, r[4],
                r[5], r[6], (int) r[7], field, predictor);
            Point2D.Double got = wave.projectLocation(new Point2D.Double(r[8], r[9]),
                new Point2D.Double(r[10], r[11]), (long) r[12]);
            assertEquals(r[13], got.x, 1e-9, "source " + r[0] + "," + r[1]);
            assertEquals(r[14], got.y, 1e-9, "source " + r[0] + "," + r[1]);
        }
    }
}
