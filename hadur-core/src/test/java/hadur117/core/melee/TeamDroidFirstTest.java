package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.field;
import static hadur117.core.melee.Fixtures.pt;
import static hadur117.core.melee.Fixtures.scan;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import hadur117.core.world.EnemyInfo;
import hadur117.core.world.EnemyTracker;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-78: NightmareTeam's droid is the first prey when the mode is on, and an enemy like any other when it is off. */
class TeamDroidFirstTest {

    private static List<EnemyInfo> pair() {
        EnemyTracker t = new EnemyTracker(field(1200, 1200));
        scan(t, "ustimaw.Nightmare 3.3 (1)", 600, 800, 100, 100);
        scan(t, "ustimaw.NigitmareDroid 3.3", 600, 200, 100, 100);
        return t.alive();
    }

    @Test
    @Tag("TMODE-78")
    @DisplayName("TMODE-78: the droid, farther off, takes the pack when its cost is cut, and not when it is left as any enemy's")
    void droidFirst() {
        List<EnemyInfo> two = pair();
        List<Point2D.Double> pack = new ArrayList<>();
        for (int i = 0; i < 5; i++) pack.add(pt(600, 600));
        int nightmare = two.get(0).name.contains("Droid") ? 1 : 0;
        int droid = 1 - nightmare;
        int[] plain = TeamRisk.huntAssign(pack, two, 100, TeamRisk.HUNT_MAX_GROUP, 1.0);
        int[] first = TeamRisk.huntAssign(pack, two, 100, TeamRisk.HUNT_MAX_GROUP, TeamRisk.DROID_PREY_COST);
        // The droid is 400 px off against the other's 200: plain play sends the first members to the nearer one.
        assertFalse(plain[0] == droid, "plain play starts on the nearer enemy");
        // Three take the droid (cost 67,600 against 102,400); a fourth would cost 108,160, so the last two take the other.
        assertArrayEquals(new int[] {droid, droid, droid, nightmare, nightmare}, first);
    }

    @Test
    @Tag("TMODE-78")
    @DisplayName("TMODE-78: with the droid and another enemy equally placed, three take the droid and two the other")
    void equalPlacementSplitsThreeAndTwo() {
        EnemyTracker t = new EnemyTracker(field(1200, 1200));
        scan(t, "ustimaw.Nightmare 3.3 (1)", 600, 800, 100, 100);
        scan(t, "ustimaw.NigitmareDroid 3.3", 800, 600, 100, 100);
        List<EnemyInfo> two = t.alive();
        List<Point2D.Double> pack = new ArrayList<>();
        for (int i = 0; i < 5; i++) pack.add(pt(600, 600));
        int droid = two.get(0).name.contains("Droid") ? 0 : 1;
        int[] first = TeamRisk.huntAssign(pack, two, 100, TeamRisk.HUNT_MAX_GROUP, TeamRisk.DROID_PREY_COST);
        int onDroid = 0;
        for (int p : first) if (p == droid) onDroid++;
        assertEquals(TeamRisk.HUNT_MAX_GROUP, onDroid);
    }

    @Test
    @Tag("TMODE-78")
    @DisplayName("TMODE-78: the mode is off in the shipped build")
    void offByDefault() {
        assertFalse(TeamModes.DROID_FIRST);
    }
}
