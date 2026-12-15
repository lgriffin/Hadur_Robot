package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** SHIELD-42: the cheapest shot that truly crosses an enemy bullet. We stand at (400, 100); the enemy fires from (400, 500). */
class CrossShotTest {

    private static final double X = 400, Y = 100;

    private static CrossShot.Limits limits(CrossShot.Flight b, long now) {
        CrossShot.Limits lim = new CrossShot.Limits();
        lim.now = now;
        lim.earliest = now + 1;
        lim.lastTurn = ShieldGeometry.lastTurnBeforeContact(b.ox, b.oy, b.time, b.speed, X, Y);
        lim.gunHeading = 0;
        lim.minPower = 0.1;
        lim.maxPower = 3.0;
        lim.affordable = 3.0;
        lim.coolingRate = 0.1;
        lim.coolBy = Long.MAX_VALUE;
        return lim;
    }

    /** A power 2 bullet fired at tick 10 that passes {@code miss} px east of our centre. */
    private static CrossShot.Flight bullet(double miss) {
        return new CrossShot.Flight(400, 500, 10, 14, Math.PI - Math.atan2(miss, 400));
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a bullet passing 1 px beside us is met from where we stand, at the least power, and the shot truly crosses")
    void meetsANearMissFromHome() {
        CrossShot.Flight b = bullet(1.0);
        CrossShot.Limits lim = limits(b, 11);
        CrossShot.Shot s = CrossShot.best(b, X, Y, lim);
        assertNotNull(s);
        assertEquals(0.1, s.power, 1e-12, "the cheapest speed that overlaps");
        assertTrue(s.forgiven > CrossShot.FORGIVEN_ENOUGH);
        assertTrue(CrossShot.crosses(b, X, Y, s.fireTime, s.angle, s.power, lim.lastTurn));
        assertTrue(CrossShot.crosses(b, X, Y, s.fireTime, s.angle + 0.9 * s.forgiven, s.power, lim.lastTurn),
            "inside the forgiven error it still crosses");
        assertTrue(CrossShot.crosses(b, X, Y, s.fireTime, s.angle - 0.9 * s.forgiven, s.power, lim.lastTurn));
        assertFalse(CrossShot.crosses(b, X, Y, s.fireTime, s.angle + 0.01, s.power, lim.lastTurn),
            "a shot beside the bullet does not");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("a bullet dead on our centre cannot be crossed from its own line; a step of 0.1 px aside can")
    void collinearNeedsTheStep() {
        CrossShot.Flight b = bullet(0);
        CrossShot.Limits lim = limits(b, 11);
        assertNull(CrossShot.best(b, X, Y, lim));
        CrossShot.Shot s = CrossShot.best(b, X + 0.1, Y, lim);
        assertNotNull(s);
        assertTrue(CrossShot.crosses(b, X + 0.1, Y, s.fireTime, s.angle, s.power, lim.lastTurn));
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("every planned shot covers at least 8 px of the enemy's piece in the meeting turn, slowing the bullet when the fastest would step over it")
    void slowsToOverlap() {
        CrossShot.Flight b = bullet(1.0);
        boolean slowed = false;
        for (long f = 12; f <= 20; f++) {
            CrossShot.Limits lim = limits(b, f - 1);
            lim.earliest = f;
            lim.blockedFrom = f + 1; // this tick only
            lim.blockedTo = f + CrossShot.LOOK_AHEAD;
            CrossShot.Shot s = CrossShot.best(b, X, Y, lim);
            if (s == null) continue;
            assertEquals(f, s.fireTime);
            double v = 20 - 3 * s.power;
            long n = s.meetTurn - f;
            double far = Math.hypot(400 + b.dx * 14 * (s.meetTurn - 1 - 10) - X, 500 + b.dy * 14 * (s.meetTurn - 1 - 10) - Y);
            double near = Math.hypot(400 + b.dx * 14 * (s.meetTurn - 10) - X, 500 + b.dy * 14 * (s.meetTurn - 10) - Y);
            double overlap = Math.min(far, v * n) - Math.max(near, v * (n - 1));
            assertTrue(overlap >= CrossShot.MIN_OVERLAP - 0.01, "overlap " + overlap + " at fire tick " + f);
            assertTrue(CrossShot.crosses(b, X, Y, f, s.angle, s.power, lim.lastTurn));
            if (s.power > 0.1 + 1e-9) slowed = true;
        }
        assertTrue(slowed, "some fire tick needs a slower bullet than 19.7");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("the score prefers an affordable shot and one that leaves the gun cool in time, and charges for power and delay")
    void scoreTerms() {
        CrossShot.Limits lim = new CrossShot.Limits();
        lim.now = 100;
        lim.coolingRate = 0.1;
        lim.affordable = 0.5;
        lim.coolBy = 100 + 2 + 11; // a 0.1 shot two ticks from now is cool again just in time
        double base = CrossShot.score(1e-5, 0.1, 2, lim);
        assertEquals(1 + 0.5 + 0.5 - 0.05 * 0.1 - 0.004 * 2, base, 1e-12);
        assertEquals(base - 0.5 - 0.5 - 0.05 * 0.9, CrossShot.score(1e-5, 1.0, 2, lim), 1e-12, "dearer than affordable, and its hotter gun is not cool in time");
        assertEquals(base - 0.5 - 0.004, CrossShot.score(1e-5, 0.1, 3, lim), 1e-12, "a tick later misses the cool-by tick");
        assertEquals(base - 0.5, CrossShot.score(2.5e-6, 0.1, 2, lim), 1e-12, "half the forgiveness, half the first term");
    }

    @Test
    @Tag("SHIELD-42")
    @DisplayName("no meeting is planned within 30 px of us, in a blocked tick, or beyond the gun's turn")
    void limitsAreKept() {
        CrossShot.Flight b = bullet(1.0);
        CrossShot.Limits lim = limits(b, 11);
        lim.earliest = lim.lastTurn - 2;
        CrossShot.Shot late = CrossShot.best(b, X, Y, lim);
        if (late != null) {
            double reach = (20 - 3 * late.power) * (late.meetTurn - late.fireTime - 0.5);
            assertTrue(reach >= CrossShot.MIN_REACH - 20, "a late shot still meets away from us");
        }
        lim = limits(b, 11);
        lim.blockedFrom = 12;
        lim.blockedTo = 100;
        assertNull(CrossShot.best(b, X, Y, lim), "every tick blocked");
        lim = limits(b, 11);
        lim.gunHeading = Math.PI; // 180 degrees away: 9 ticks of turning
        CrossShot.Shot turned = CrossShot.best(b, X, Y, lim);
        assertTrue(turned == null || turned.fireTime - 11 >= 9);
    }
    @Test
    @Tag("SHIELD-50")
    @DisplayName("with earliestFirst the shot goes at the first tick that has any crossing, never later than the scored pick")
    void earliestFirstTakesTheFirstTick() {
        CrossShot.Flight b = bullet(1.0);
        CrossShot.Limits lim = limits(b, 11);
        CrossShot.Shot scored = CrossShot.best(b, X, Y, lim);
        assertNotNull(scored);
        long first = -1;
        for (long f = lim.earliest; f < lim.lastTurn && first < 0; f++) {
            CrossShot.Limits one = limits(b, 11);
            one.earliest = f;
            one.blockedFrom = f + 1;
            one.blockedTo = Long.MAX_VALUE;
            if (CrossShot.best(b, X, Y, one) != null) first = f;
        }
        lim.earliestFirst = true;
        CrossShot.Shot early = CrossShot.best(b, X, Y, lim);
        assertNotNull(early);
        assertEquals(first, early.fireTime, "the first tick with a crossing");
        assertTrue(early.fireTime <= scored.fireTime);
        assertTrue(CrossShot.crosses(b, X, Y, early.fireTime, early.angle, early.power, lim.lastTurn));
    }

    @Test
    @Tag("SHIELD-50")
    @DisplayName("with earliestFirst a later start tick still finds its crossing, and none is found where there is none")
    void earliestFirstKeepsTheLimits() {
        CrossShot.Flight b = bullet(1.0);
        CrossShot.Limits lim = limits(b, 11);
        lim.earliestFirst = true;
        lim.earliest = 14;
        CrossShot.Shot s = CrossShot.best(b, X, Y, lim);
        assertNotNull(s);
        assertTrue(s.fireTime >= 14);
        CrossShot.Limits dead = limits(bullet(0), 11);
        dead.earliestFirst = true;
        assertNull(CrossShot.best(bullet(0), X, Y, dead), "a bullet on our centre line has no crossing from here");
    }
}
