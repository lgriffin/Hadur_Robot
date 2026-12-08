package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** SHIELD-43: the second aim picker and the crossing-shot planner. */
class CrossShieldTest {

    @Test
    @Tag("SHIELD-43")
    @DisplayName("the aim picker trusts the base whose errors cluster, with the cluster's centre as its offset")
    void aimPickerFollowsTheDensestCluster() {
        CrossShield.Aim aim = new CrossShield.Aim();
        assertEquals(1.0, aim.predict(new double[] {1.0, 1.1, 1.2, 1.3}), 1e-12, "no data: the first base");
        for (int i = 0; i < 10; i++) {
            double[] base = {1.0 + 0.01 * i, 2.0 - 0.02 * i, 0.5 + 0.03 * i, 3.0};
            aim.learn(base, base[2] + 0.002);
        }
        double[] base = {0.2, 0.4, 0.6, 0.8};
        assertEquals(0.602, aim.predict(base), 1e-9, "the FIRE base and its offset");
        assertTrue(Double.isNaN(aim.predict(new double[] {Double.NaN, Double.NaN, Double.NaN, Double.NaN})));
    }

    @Test
    @Tag("SHIELD-43")
    @DisplayName("the planner's shot crosses the enemy bullet's path within the meeting turn, at no more than the enemy's power")
    void planCrossesTheBulletPath() {
        CrossShield.View v = view(100, 100);
        // An enemy 300 px north fired at tick 0, head-on at us, power 2.
        double sx = 400, sy = 600, ox = 400, oy = 300;
        double heading = Math.atan2(ox - sx, oy - sy);
        CrossShield.Shot shot = CrossShield.plan(sx, sy, 0, 2.0, heading, ox + 0.1, oy, false, v);
        assertNotNull(shot);
        assertTrue(shot.power <= 2.0 && shot.power >= 0.1, "power " + shot.power);
        assertTrue(shot.fireTime >= v.earliest && shot.fireTime <= v.earliest + CrossShield.FIRE_WINDOW);
        // Walk both bullets and check their paths cross in some turn.
        double ve = 20 - 3 * 2.0, vm = 20 - 3 * shot.power;
        boolean met = false;
        for (long t = shot.fireTime + 1; t < shot.fireTime + 60 && !met; t++) {
            double ax = sx + Math.sin(heading) * ve * (t - 1), ay = sy + Math.cos(heading) * ve * (t - 1);
            double bx = sx + Math.sin(heading) * ve * t, by = sy + Math.cos(heading) * ve * t;
            double cx = ox + 0.1 + Math.sin(shot.angle) * vm * (t - 1 - shot.fireTime);
            double cy = oy + Math.cos(shot.angle) * vm * (t - 1 - shot.fireTime);
            double dx = ox + 0.1 + Math.sin(shot.angle) * vm * (t - shot.fireTime);
            double dy = oy + Math.cos(shot.angle) * vm * (t - shot.fireTime);
            met = crosses(ax, ay, bx, by, cx, cy, dx, dy);
        }
        assertTrue(met, "the two paths cross");
    }

    @Test
    @Tag("SHIELD-43")
    @DisplayName("no plan with no energy, and a step aside never leaves the field")
    void limits() {
        CrossShield.View v = view(100, 0.1);
        assertNull(CrossShield.plan(400, 600, 0, 2.0, Math.PI, 400, 300, false, v));
        CrossShield.View w = view(100, 100);
        int s = CrossShield.stepSide(400, 600, Math.PI, 18.55, 300, Math.PI / 2, 0.1, -1, w);
        assertEquals(1, s, "at the left wall, facing east, the step away from the line would leave the field, so it goes the other way");
    }

    private static CrossShield.View view(double enemyEnergy, double energy) {
        CrossShield.View v = new CrossShield.View();
        v.now = 10;
        v.coolingRate = 0.1;
        v.gunHeading = 0;
        v.energy = energy;
        v.enemyEnergy = enemyEnergy;
        v.earliest = 11;
        v.enemyAim = 40;
        v.enemyPeriod = 14;
        v.readyBy = 45;
        v.fieldWidth = 800;
        v.fieldHeight = 600;
        return v;
    }

    private static boolean crosses(double ax, double ay, double bx, double by, double cx, double cy, double dx, double dy) {
        double d1 = cross(cx, cy, dx, dy, ax, ay), d2 = cross(cx, cy, dx, dy, bx, by);
        double d3 = cross(ax, ay, bx, by, cx, cy), d4 = cross(ax, ay, bx, by, dx, dy);
        return d1 * d2 < 0 && d3 * d4 < 0;
    }

    private static double cross(double ax, double ay, double bx, double by, double px, double py) {
        return (bx - ax) * (py - ay) - (by - ay) * (px - ax);
    }
}
