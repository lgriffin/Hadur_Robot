package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.pt;
import static hadur117.core.melee.Fixtures.scan;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.RobotState;
import hadur117.core.model.RobotStateLog;
import hadur117.core.world.EnemyInfo;
import hadur117.core.world.EnemyShot;
import hadur117.core.world.EnemyTracker;
import hadur117.core.world.Roster;
import java.awt.geom.Point2D;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** T7: the team safety guard last enemy (TMODE-47). */
class TeamGuardTest {

    private static final Point2D.Double ME = pt(500, 500);
    private static final long NOW = 100;

    private static List<Roster.Mate> mates(Point2D.Double... at) {
        List<String> names = new java.util.ArrayList<>();
        for (int i = 0; i < at.length; i++) names.add("m" + i);
        Roster r = new Roster(names, at.length + 2);
        r.newRound();
        for (int i = 0; i < at.length; i++) r.scanned("m" + i, at[i].x, at[i].y, 0, 0, NOW);
        return r.living(NOW);
    }

    /** One still enemy 200 px north of Hadur. */
    private static List<EnemyInfo> north(double energy) {
        EnemyTracker t = new EnemyTracker(Fixtures.field(1000, 1000));
        scan(t, "e 1.0", 500, 700, energy, NOW);
        return t.alive();
    }

    @Test
    @Tag("TMODE-47")
    @DisplayName("TMODE-47: under LAST, one enemy left by the filtered count draws the member to it at FINISH's floor; never with two left, a stale scan or low energy")
    void lastPull() {
        Set<TeamModes.Mode> last = EnumSet.of(TeamModes.Mode.HUNT, TeamModes.Mode.LAST);
        List<EnemyInfo> one = north(100);
        List<Roster.Mate> m = mates(pt(850, 150));
        TeamRisk.Pull p = TeamRisk.pull(ME, 100, 1, one, NOW, m, last);
        assertNotNull(p);
        assertEquals(one.get(0).location, p.at);
        assertEquals(TeamRisk.FINISH_FLOOR, p.floor, 0);
        TeamRisk.Pull hunt = TeamRisk.pull(ME, 100, 1, one, NOW, m, EnumSet.of(TeamModes.Mode.HUNT));
        assertFalse(hunt != null && hunt.floor == TeamRisk.FINISH_FLOOR && hunt.at.equals(one.get(0).location), "without LAST no finish pull");
        assertNull(TeamRisk.pull(ME, 100, 1, one, NOW + 1000, m, EnumSet.of(TeamModes.Mode.LAST)), "stale");
        assertNull(TeamRisk.pull(ME, 10, 1, one, NOW, m, EnumSet.of(TeamModes.Mode.LAST)), "low energy");
        assertNull(TeamRisk.pull(ME, 100, 2, one, NOW, m, EnumSet.of(TeamModes.Mode.LAST)), "two left");
    }

    @Test
    @Tag("TMODE-47")
    @DisplayName("TMODE-47: LAST is in the default and on every shipped entry (PR #790)")
    void shipped() {
        assertTrue(TeamModes.FORCE_LAST);
        assertTrue(TeamModes.DEFAULT.contains(TeamModes.Mode.LAST));
        for (Map.Entry<String, Set<TeamModes.Mode>> e : TeamModes.TABLE.entrySet()) {
            assertTrue(e.getValue().contains(TeamModes.Mode.LAST), e.getKey());
        }
    }

    @Test
    @Tag("TMODE-69")
    @DisplayName("TMODE-69: under HOLD the hunt place is 500 px from the prey in the first 400 ticks of a round and the usual place after; no change without HOLD")
    void openingHold() {
        Point2D.Double me = pt(500, 300);
        List<Roster.Mate> m = mates(pt(200, 300));
        Set<TeamModes.Mode> hold = EnumSet.of(TeamModes.Mode.HUNT, TeamModes.Mode.HOLD);
        Set<TeamModes.Mode> plain = EnumSet.of(TeamModes.Mode.HUNT);
        for (long now : new long[] {100, 399, 400, 900}) {
            EnemyTracker t = new EnemyTracker(Fixtures.field(1000, 1000));
            scan(t, "e 1.0", 500, 700, 100, now);
            List<EnemyInfo> prey = t.alive();
            TeamRisk.Pull h = TeamRisk.pull(me, 100, 2, prey, now, m, hold);
            TeamRisk.Pull p = TeamRisk.pull(me, 100, 2, prey, now, m, plain);
            assertNotNull(h);
            assertNotNull(p);
            if (now < TeamRisk.HOLD_TICKS) {
                assertEquals(TeamRisk.HOLD_RADIUS, h.at.distance(pt(500, 700)), 1.0, "held at " + now);
            } else {
                assertEquals(p.at, h.at, "after the opening HOLD changes nothing, tick " + now);
            }
            assertEquals(TeamRisk.HUNT_RADIUS, p.at.distance(pt(500, 700)), 1.0, "without HOLD the usual place at " + now);
        }
    }

    @Test
    @Tag("TMODE-70")
    @DisplayName("TMODE-70: under SPREAD two members sharing a prey sit OPEN_SPREAD apart in the first 400 ticks and PACK_SPREAD apart after; no change without SPREAD")
    void openingSpread() {
        Set<TeamModes.Mode> spread = EnumSet.of(TeamModes.Mode.HUNT, TeamModes.Mode.SPREAD);
        Set<TeamModes.Mode> plain = EnumSet.of(TeamModes.Mode.HUNT);
        Point2D.Double prey = pt(500, 700);
        for (long now : new long[] {100, 900}) {
            EnemyTracker t = new EnemyTracker(Fixtures.field(1000, 1000));
            scan(t, "e 1.0", 500, 700, 100, now);
            List<EnemyInfo> e = t.alive();
            Point2D.Double a = pt(450, 300);
            Point2D.Double b = pt(550, 300);
            TeamRisk.Pull pa = TeamRisk.pull(a, "a", 100, 2, e, now, mates(b), spread);
            TeamRisk.Pull pb = TeamRisk.pull(b, "b", 100, 2, e, now, mates(a), spread);
            TeamRisk.Pull qa = TeamRisk.pull(a, "a", 100, 2, e, now, mates(b), plain);
            TeamRisk.Pull qb = TeamRisk.pull(b, "b", 100, 2, e, now, mates(a), plain);
            double want = now < TeamRisk.HOLD_TICKS ? TeamRisk.OPEN_SPREAD : TeamRisk.PACK_SPREAD;
            assertEquals(want, angleBetween(prey, pa.at, pb.at), 0.02, "spread at " + now);
            assertEquals(TeamRisk.PACK_SPREAD, angleBetween(prey, qa.at, qb.at), 0.02, "plain spread at " + now);
        }
    }

    private static double angleBetween(Point2D.Double c, Point2D.Double p, Point2D.Double q) {
        double d = Math.atan2(p.x - c.x, p.y - c.y) - Math.atan2(q.x - c.x, q.y - c.y);
        return Math.abs(Math.atan2(Math.sin(d), Math.cos(d)));
    }

    @Test
    @Tag("TMODE-71")
    @DisplayName("TMODE-71: under FOCUS four members all take the one nearest prey in the first 400 ticks; later, and without FOCUS, the crowd factor sends the fourth to the other enemy")
    void openingFocus() {
        Set<TeamModes.Mode> focus = EnumSet.of(TeamModes.Mode.HUNT, TeamModes.Mode.FOCUS);
        Set<TeamModes.Mode> plain = EnumSet.of(TeamModes.Mode.HUNT);
        for (long now : new long[] {100, 900}) {
            EnemyTracker t = new EnemyTracker(Fixtures.field(1000, 1000));
            scan(t, "e 1.0", 300, 700, 100, now);
            scan(t, "e 2.0", 500, 700, 100, now);
            List<EnemyInfo> e = t.alive();
            List<Point2D.Double> pack = new java.util.ArrayList<>();
            for (int i = 0; i < 4; i++) pack.add(pt(280 + 10 * i, 300));
            int[] open = TeamRisk.huntAssign(pack, e, now, now < TeamRisk.HOLD_TICKS ? 4 : TeamRisk.HUNT_MAX_GROUP);
            int[] usual = TeamRisk.huntAssign(pack, e, now);
            if (now < TeamRisk.HOLD_TICKS) for (int m = 0; m < 4; m++) assertEquals(open[0], open[m], "focus: one prey at " + now + ", member " + m);
            if (now >= TeamRisk.HOLD_TICKS) assertEquals(usual[3], open[3]);
            assertTrue(usual[0] != usual[3], "without FOCUS the crowd factor sends the fourth member to the other enemy");
        }
    }

    @Test
    @Tag("TMODE-67")
    @DisplayName("TMODE-67: under BREAK a member with two enemies inside 250 px is drawn 220 px away from their centre, before the hunt place; never with one enemy near or without BREAK, and kept 60 px inside the walls")
    void breakOff() {
        EnemyTracker t = new EnemyTracker(Fixtures.field(1000, 1000));
        scan(t, "e 1.0", 500, 700, 100, NOW);
        scan(t, "e 2.0", 560, 700, 100, NOW);
        List<EnemyInfo> two = t.alive();
        List<Roster.Mate> m = mates(pt(850, 150));
        Set<TeamModes.Mode> brk = EnumSet.of(TeamModes.Mode.HUNT, TeamModes.Mode.BREAK);
        TeamRisk.Pull p = TeamRisk.pull(ME, 100, 2, two, NOW, m, brk);
        assertNotNull(p);
        assertTrue(p.at.y < ME.y, "away from the enemies");
        assertEquals(TeamRisk.BREAK_STEP, p.at.distance(ME), 1.0);
        TeamRisk.Pull hunt = TeamRisk.pull(ME, 100, 2, two, NOW, m, EnumSet.of(TeamModes.Mode.HUNT));
        assertFalse(hunt != null && hunt.at.y < ME.y && Math.abs(hunt.at.distance(ME) - TeamRisk.BREAK_STEP) < 1, "without BREAK no break-off");
        TeamRisk.Pull oneB = TeamRisk.pull(ME, 100, 1, north(100), NOW, m, brk);
        TeamRisk.Pull oneH = TeamRisk.pull(ME, 100, 1, north(100), NOW, m, EnumSet.of(TeamModes.Mode.HUNT));
        assertEquals(oneH == null, oneB == null, "one enemy near: BREAK changes nothing");
        if (oneH != null) assertEquals(oneH.at, oneB.at, "one enemy near: BREAK changes nothing");
        hadur117.core.physics.BattleField f = new hadur117.core.physics.BattleField(1000, 1000);
        EnemyTracker w = new EnemyTracker(Fixtures.field(1000, 1000));
        scan(w, "e 1.0", 480, 200, 100, NOW);
        scan(w, "e 2.0", 540, 200, 100, NOW);
        Point2D.Double nearWall = new Point2D.Double(500, 100);
        TeamRisk.Pull wall = TeamRisk.pull(nearWall, null, 100, 2, w.alive(), NOW, m, brk, f);
        assertNotNull(wall);
        assertEquals(TeamRisk.BREAK_MARGIN, wall.at.y, 1e-9, "the place that would cross the wall is kept 60 px inside it");
        TeamRisk.Pull free = TeamRisk.pull(nearWall, null, 100, 2, w.alive(), NOW, m, brk);
        assertTrue(free.at.y < TeamRisk.BREAK_MARGIN, "unclamped, the place lies past the wall");
        EnemyTracker sides = new EnemyTracker(Fixtures.field(1000, 1000));
        scan(sides, "e 1.0", 400, 300, 100, NOW);
        scan(sides, "e 2.0", 600, 300, 100, NOW);
        TeamRisk.Pull around = TeamRisk.pull(new Point2D.Double(500, 300), null, 100, 2, sides.alive(), NOW, m, brk, f);
        assertNotNull(around);
        assertEquals(TeamRisk.BREAK_STEP, around.at.distance(new Point2D.Double(500, 300)), 1.0, "enemies on both sides: still a place 220 px off");
    }
}
