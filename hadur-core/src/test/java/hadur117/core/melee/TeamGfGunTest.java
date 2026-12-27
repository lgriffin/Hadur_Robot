package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.Angles;
import hadur117.core.world.EnemyInfo;
import java.awt.geom.Point2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-81: the pooled guess-factor gun learns where its waves cross their targets. */
class TeamGfGunTest {

    private static final double[] ATTRS = {0.5, 0.25};

    private static EnemyInfo enemy(String name, double x, double y, double heading, double velocity, long scan) {
        EnemyInfo e = new EnemyInfo(name);
        e.location = new Point2D.Double(x, y);
        e.heading = heading;
        e.velocity = velocity;
        e.lastScanTime = scan;
        return e;
    }

    @Test
    @Tag("TMODE-81")
    @DisplayName("TMODE-81: waves at a target running sideways teach an aim ahead of it")
    void learnsTheLead() {
        TeamGfGun gun = new TeamGfGun();
        Point2D.Double from = new Point2D.Double(400, 100);
        EnemyInfo mate = enemy("b.Mate", 900, 900, 0, 0, 0);
        double power = 2;
        for (long t = 0; t < 260; t++) {
            double x = 400 + 4 * Math.sin(t / 400.0) * 400;
            EnemyInfo e = enemy("a.Runner", x, 500, Math.PI / 2, 8, t);
            List<EnemyInfo> alive = List.of(e, mate);
            gun.tick(t, alive);
            if (t < 120) gun.fired(from, t, power, e, ATTRS, alive);
        }
        assertTrue(gun.size() > TeamGfGun.K, "stored " + gun.size());
        assertEquals(gun.size(), gun.resolved());
        EnemyInfo e = enemy("a.Runner", 400, 500, Math.PI / 2, 8, 260);
        double aim = gun.aim(from, e, power, ATTRS, List.of(e, mate));
        double off = Angles.normalRelativeAngle(aim);
        assertTrue(off > 0 && off < 1.3 * TeamGfGun.mea(power), "aim offset " + off);

        gun.newRound();
        assertTrue(gun.size() > TeamGfGun.K, "learning stays for the battle");
    }

    @Test
    @Tag("TMODE-81")
    @DisplayName("TMODE-81: a teammate's view is followed like our own wave; stale waves expire")
    void teammateViewsAndExpiry() {
        TeamGfGun gun = new TeamGfGun();
        Point2D.Double from = new Point2D.Double(100, 100);
        float[] s = {0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.6f, 0.7f};
        gun.firedView("a.T", from, 0, 1, 0, 1, s);
        gun.firedView("a.T", from, 0, 0, 0, 1, s);
        gun.firedView("a.T", from, 0, 1, 0, 1, null);
        gun.firedView("a.Gone", from, 0, 1, 0, 1, s);
        for (long t = 0; t <= 40; t++) {
            gun.tick(t, List.of(enemy("a.T", 100, 300, 0, 0, t)));
        }
        assertEquals(1, gun.resolved());
        gun.tick(TeamGfGun.MAX_FLIGHT + 5, List.of());
        assertEquals(1, gun.size());
    }

    @Test
    @Tag("TMODE-81")
    @DisplayName("TMODE-81: no aim without attributes, a target or a full memory; the side input reads the nearest mate")
    void guards() {
        TeamGfGun gun = new TeamGfGun();
        Point2D.Double from = new Point2D.Double(400, 100);
        EnemyInfo e = enemy("a.T", 400, 500, Math.PI / 2, 8, 0);
        EnemyInfo unseen = new EnemyInfo("a.U");
        assertNull(TeamGfGun.situation(from, e, 2, null, List.of(e)));
        gun.fired(from, 0, 2, null, ATTRS, List.of(e));
        gun.fired(from, 0, 2, unseen, ATTRS, List.of(e));
        gun.fired(from, 0, 0, e, ATTRS, List.of(e));
        gun.fired(from, 0, 2, e, null, List.of(e));
        assertTrue(Double.isNaN(gun.aim(from, e, 2, ATTRS, List.of(e))));
        assertTrue(Double.isNaN(gun.aim(from, null, 2, ATTRS, List.of(e))));

        EnemyInfo ahead = enemy("b.M", 700, 500, 0, 0, 0);
        EnemyInfo behind = enemy("b.M", 100, 500, 0, 0, 0);
        float[] a = TeamGfGun.situation(from, e, 2, ATTRS, List.of(e, unseen, ahead));
        float[] b = TeamGfGun.situation(from, e, 2, ATTRS, List.of(e, behind));
        float[] none = TeamGfGun.situation(from, e, 2, ATTRS, List.of(e));
        int side = ATTRS.length + 4;
        assertTrue(a[side] > 0 && b[side] < 0, a[side] + " " + b[side]);
        assertEquals(0, none[side], 1e-9);
        assertEquals(-1, TeamGfGun.sign(from, enemy("a.L", 400, 500, -Math.PI / 2, 8, 0)), 1e-9);
    }

    @Test
    @Tag("TMODE-81")
    @DisplayName("TMODE-81: a learned peak past 1.2 is aimed at, not cut to the old search edge")
    void aimsPastTheOldEdge() {
        TeamGfGun gun = new TeamGfGun();
        Point2D.Double from = new Point2D.Double(400, 0);
        double power = 2;
        EnemyInfo still = enemy("a.T", 400, 400, 0, 0, 0);
        float[] s = TeamGfGun.situation(from, still, power, ATTRS, List.of(still));
        double hb = -1.4 * TeamGfGun.mea(power);
        for (long t = 0; t < 120; t++) {
            if (t < 80) gun.firedView("a.T", from, t, power, hb, 1, s);
            gun.tick(t, List.of(enemy("a.T", 400, 400, 0, 0, t)));
        }
        assertEquals(80, gun.size());
        double off = Angles.normalRelativeAngle(gun.aim(from, still, power, ATTRS, List.of(still)));
        double gf = off / TeamGfGun.mea(power);
        assertTrue(gf > 1.3 && gf < 1.5, "guess factor " + gf);
    }
}
