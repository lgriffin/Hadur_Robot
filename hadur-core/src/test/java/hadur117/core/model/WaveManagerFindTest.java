package hadur117.core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** The wave list's two searches against their plain definitions, on random lists of waves. */
class WaveManagerFindTest {

    private static final BattleField FIELD = new BattleField(800, 600);
    private static final MovementPredictor PREDICTOR = new MovementPredictor(FIELD);
    private static final double[] POWERS = {0.5, 1.0, 1.0005, 2.0};
    private static final String[] NAMES = {"a", "b"};

    private static Point2D.Double spot(Random r) {
        return new Point2D.Double(18 + r.nextDouble() * 764, 18 + r.nextDouble() * 564);
    }

    private static List<Wave> waves(Random r, WaveManager manager) {
        List<Wave> all = new ArrayList<>();
        for (int n = r.nextInt(12); n > 0; n--) {
            Wave w = new Wave(NAMES[r.nextInt(2)], spot(r), spot(r), 0, r.nextInt(50),
                POWERS[r.nextInt(4)], r.nextDouble() * 6.28, 4, 1, FIELD, PREDICTOR);
            w.firingWave = r.nextInt(3) > 0;
            w.altWave = r.nextInt(6) == 0;
            w.hitByBullet = r.nextInt(6) == 0;
            w.bulletHitBullet = r.nextInt(6) == 0;
            manager.addWave(w);
            all.add(w);
        }
        return all;
    }

    @Test
    @DisplayName("the closest wave is the one whose front is nearest the bullet, under 50 px, among those asked for")
    void closestWave() {
        int found = 0;
        for (int seed = 0; seed < 20_000; seed++) {
            Random r = new Random(seed);
            WaveManager manager = new WaveManager();
            List<Wave> all = waves(r, manager);
            Point2D.Double bullet = spot(r);
            boolean onlyFiring = r.nextBoolean();
            String name = new String[] {null, "", "a", "b"}[r.nextInt(4)];
            double power = r.nextBoolean() ? -1 : POWERS[r.nextInt(4)];
            Wave want = all.stream()
                .filter(w -> !w.altWave)
                .filter(w -> !onlyFiring || w.firingWave)
                .filter(w -> name == null || name.isEmpty() || w.botName.equals(name))
                .filter(w -> power == -1 || Math.abs(w.bulletPower() - power) < 0.001)
                .filter(w -> gap(w, bullet) < 50)
                .min(Comparator.comparingDouble(w -> gap(w, bullet))).orElse(null);
            assertSame(want, manager.findClosestWave(bullet, 60, onlyFiring, name, power), "seed " + seed);
            if (want != null) found++;
        }
        assertTrue(found > 1_000, "waves found: " + found);
    }

    private static double gap(Wave w, Point2D.Double at) {
        return Math.abs(w.sourceLocation.distance(at) - w.distanceTraveled(60));
    }

    @Test
    @DisplayName("the n-th surfable wave is the n-th with a live bullet that is short of the limit")
    void surfableWave() {
        int found = 0;
        for (int seed = 0; seed < 5_000; seed++) {
            Random r = new Random(seed);
            WaveManager manager = new WaveManager();
            List<Wave> all = waves(r, manager);
            RobotState me = RobotState.newBuilder().setLocation(spot(r)).setTime(60).build();
            Wave.WavePosition limit = r.nextBoolean() ? Wave.WavePosition.BREAKING_CENTER : Wave.WavePosition.GONE;
            List<Wave> want = all.stream()
                .filter(w -> w.firingWave && !w.hitByBullet && !w.bulletHitBullet)
                .filter(w -> w.checkWavePosition(me).getIndex() < limit.getIndex()).toList();
            for (int n = 0; n < 4; n++) {
                Wave got = manager.findSurfableWave(n, me, limit);
                assertSame(n < want.size() ? want.get(n) : null, got, "seed " + seed + " wave " + n);
                if (got != null) found++;
            }
            assertEquals(all.size(), manager.size());
        }
        assertTrue(found > 1_000, "waves found: " + found);
    }
}
