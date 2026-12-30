package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.MovementPredictor;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** VISIT-1, VISIT-2: the surf's view of our own crossings of every enemy wave. */
class VisitViewTest {

    private static final BattleField FIELD = new BattleField(800, 600);

    /** Where we stand in every test: 300 px south of the enemy. */
    private static final Point2D.Double ME = new Point2D.Double(400, 200);

    private static MoveController controller() {
        return new MoveController(FIELD, new MovementPredictor(FIELD));
    }

    /** An enemy wave from 300 px north of us, in one fixed situation, fired on {@code fireTime}. */
    private static Wave wave(long fireTime) {
        Point2D.Double enemy = new Point2D.Double(400, 500);
        Wave w = new Wave("abc.Shadow 3.83c", enemy, ME, 0, fireTime, 2.0, Math.PI / 2, 8, 1, FIELD,
            new MovementPredictor(FIELD));
        w.setAccel(0).setDistance(ME.distance(enemy)).setVchangeTime(10).setTargetEnergy(100)
            .setSourceEnergy(100).setGunHeat(0).setEnemiesAlive(1).setLastBulletFiredTime(0);
        w.setWallDistances();
        return w;
    }

    /** Lets {@code count} waves fired a tick apart pass us while we stand still; returns the next free tick. */
    private static long pass(MoveController m, long from, int count, boolean bullets) {
        long t = from;
        for (int i = 0; i < count; i++, t++) {
            Wave w = wave(t);
            w.firingWave = bullets;
            m.addWave(w);
            m.checkWaves(t, ME);
        }
        for (long end = t + 40; t < end; t++) m.checkWaves(t, ME);
        return t;
    }

    /** The danger of the intersection centred on guess factor {@code gf}, one body wide. */
    private static double dangerAt(MoveController m, Wave w, double gf) {
        m.clearNeighborCache();
        return m.getDangerScore(w, new Wave.Intersection(w.firingAngle(gf), 18.0 / 300), 0);
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("with no line the view does not exist: nothing is filed and the danger is the views' own")
    void offByDefault() {
        MoveController plain = controller();
        MoveController zero = controller();
        zero.setVisitView(0, true);
        long t = pass(plain, 1, 200, false);
        pass(zero, 1, 200, false);
        assertEquals(0, plain.visitCount());
        assertEquals(0, zero.visitCount(), "a share of 0 builds no view");
        Wave w = wave(t);
        assertEquals(dangerAt(plain, w, 0.0), dangerAt(zero, w, 0.0), 0.0);
        assertEquals(dangerAt(plain, w, 0.8), dangerAt(zero, w, 0.8), 0.0);
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("once the view holds its minimum, its density is high where we have crossed and near zero where we have not")
    void densityFollowsOurCrossings() {
        MoveController all = controller();
        all.setVisitView(1.0, true);
        long t = pass(all, 1, MoveController.VISIT_MIN + 50, false);
        assertTrue(all.visitCount() >= MoveController.VISIT_MIN, "crossings filed: " + all.visitCount());
        Wave w = wave(t);
        // We stood still, so every crossing sits at guess factor 0, and at share 1 only the view speaks. No
        // view holds data, so its density comes on the fallback's scale: divided back, it is the density.
        double here = dangerAt(all, w, 0.0) / MoveController.DEFAULT_WEIGHT_SUM;
        double away = dangerAt(all, w, 0.8) / MoveController.DEFAULT_WEIGHT_SUM;
        assertTrue(here > 0.9 && here <= 1.0 + 1e-9, "a body-wide window on our habit holds nearly all of it: " + here);
        assertTrue(away < 0.01, "an angle we never cross: " + away);
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("the danger is the other views' score times 1 less the share plus the share times the view's density, on the fallback's scale while no view holds data")
    void shareMixesTheTwo() {
        MoveController plain = controller();
        MoveController half = controller();
        MoveController all = controller();
        half.setVisitView(0.5, true);
        all.setVisitView(1.0, true);
        long t = pass(plain, 1, MoveController.VISIT_MIN + 50, false);
        pass(half, 1, MoveController.VISIT_MIN + 50, false);
        pass(all, 1, MoveController.VISIT_MIN + 50, false);
        Wave w = wave(t);
        for (double gf : new double[] {0.0, 0.3, 0.8}) {
            assertEquals(0.5 * dangerAt(plain, w, gf) + 0.5 * dangerAt(all, w, gf), dangerAt(half, w, gf), 1e-9,
                "guess factor " + gf);
        }
        // No view holds data here, so the mix is on the fallback: head-on at weight 3 plus 0.85 of the escape
        // angle at weight 1, a score up to 4 kernels high. We stood still, so every crossing is at guess factor
        // 0 and the view's density there is one kernel, a: the fallback's two reads give a, and the view at a
        // share of 1 is 4 a, the size of the fallback, not a.
        double a = (3 * dangerAt(plain, w, 0.0) - dangerAt(plain, w, 0.85)) / 8;
        assertEquals(MoveController.DEFAULT_WEIGHT_SUM * a, dangerAt(all, w, 0.0), 1e-6, "the density on the fallback's scale");
        assertEquals(4.0, MoveController.DEFAULT_WEIGHT_SUM, 0.0);
        all.setVisitView(7, true);
        assertEquals(1.0, all.visitShare(), 0.0, "the share is held at 1");
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("below its minimum the view files crossings but leaves the danger alone")
    void waitsForItsMinimum() {
        MoveController plain = controller();
        MoveController visit = controller();
        visit.setVisitView(0.5, true);
        long t = pass(plain, 1, MoveController.VISIT_MIN - 20, false);
        pass(visit, 1, MoveController.VISIT_MIN - 20, false);
        assertTrue(visit.visitCount() > 0 && visit.visitCount() < MoveController.VISIT_MIN);
        Wave w = wave(t);
        assertEquals(dangerAt(plain, w, 0.0), dangerAt(visit, w, 0.0), 0.0);
    }

    @Test
    @Tag("VISIT-2")
    @DisplayName("every wave teaches the view; with the shots-only line only a bullet's wave does")
    void everyWaveOrBulletsOnly() {
        MoveController every = controller();
        MoveController shots = controller();
        every.setVisitView(0.5, true);
        shots.setVisitView(0.5, false);
        long t = pass(every, 1, 60, false);
        pass(shots, 1, 60, false);
        assertEquals(60, every.visitCount(), "a wave with no bullet is filed");
        assertEquals(0, shots.visitCount(), "shots only: a wave with no bullet is not");
        pass(every, t, 5, true);
        pass(shots, t, 5, true);
        assertEquals(65, every.visitCount(), "a bullet's wave is filed once");
        assertEquals(5, shots.visitCount());
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("turned off, the view drops what it held and files nothing until it is on again")
    void offDropsTheView() {
        MoveController m = controller();
        m.setVisitView(0.5, true);
        long t = pass(m, 1, 60, false);
        assertEquals(60, m.visitCount());
        m.setVisitView(0, true);
        assertEquals(0, m.visitCount(), "a share of 0 drops the crossings");
        t = pass(m, t, 20, false);
        assertEquals(0, m.visitCount(), "and none is filed while it is off");
        m.setVisitView(0.5, true);
        pass(m, t, 5, false);
        assertEquals(5, m.visitCount(), "on again, it starts from nothing");
    }

    /** {@code w} with the aim states of a target standing still, so the simple aims have angles on it. */
    private static Wave aimed(Wave w) {
        double[] still = {ME.x, ME.y, 0, 0, 0, 0, w.sourceLocation.x, w.sourceLocation.y, 0};
        w.aimStates = new double[][] {still, still, still};
        w.targetDistance = 300;
        return w;
    }

    /** The danger at guess factor 0.5 after one hit there and enough crossings at 0, at {@code share}; {@code members} null for none. */
    private static double afterAHit(double share, AimMembers members) {
        MoveController m = controller();
        if (members != null) m.setAimMembers(members);
        m.setVisitView(share, true);
        Wave hit = aimed(wave(1));
        double angle = hit.firingAngle(0.5);
        m.logBulletHit(hit, new Point2D.Double(hit.sourceLocation.x + 280 * Math.sin(angle),
            hit.sourceLocation.y + 280 * Math.cos(angle)), 0, 30);
        long t = pass(m, 40, MoveController.VISIT_MIN + 50, false);
        return dangerAt(m, aimed(wave(t)), 0.5);
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("with hit data the share mixes the views' score, under the aim members: the aims keep their weight at any share")
    void mixSitsUnderTheAimMembers() {
        double[] bare = {afterAHit(0, null), afterAHit(0.5, null), afterAHit(1, null)};
        AimMembers members = new AimMembers();
        double[] membered = {afterAHit(0, members), afterAHit(0.5, new AimMembers()), afterAHit(1, new AimMembers())};
        assertTrue(bare[0] > 0.9, "the hit at 0.5 is what the views price there: " + bare[0]);
        assertTrue(bare[2] < bare[0] / 2, "at share 1 the views' score is the visit density, and we never crossed at 0.5: " + bare[2]);
        assertEquals((bare[0] + bare[2]) / 2, bare[1], 1e-9, "the views' score is the stated mix");
        assertEquals((membered[0] + membered[2]) / 2, membered[1], 1e-9, "and the members' mean keeps it linear in the share");
        // The members weigh the views' score with the simple aims, so the same change of share moves the danger
        // by the views' weight among the members, not by all of it: the share is the views' share.
        double all = 0;
        for (int i = 0; i < AimMembers.MEMBERS; i++) all += members.weight(i);
        double ratio = (membered[2] - membered[0]) / (bare[2] - bare[0]);
        assertEquals(members.weight(0) / all, ratio, 1e-9);
        assertTrue(ratio < 0.95, "the aims hold real weight in this case: " + ratio);
    }
}
