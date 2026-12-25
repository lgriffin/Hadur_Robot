package hadur117.core.melee;

import static hadur117.core.melee.Fixtures.field;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.physics.BattleField;
import java.awt.geom.Point2D;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** MGUN-35: the opponent's own recent speed and turning as attributes. */
class EnemyHistorySeqTest {

    private final BattleField field = field(1000, 1000);
    private final double[] base = {0.1, 0.2, 0.3, 0.4, 0.5};
    private final List<Point2D.Double> crowd = Collections.singletonList(new Point2D.Double(100, 100));

    @Test
    @Tag("MGUN-35")
    @DisplayName("speed and turn per tick at the scans in force now and 4, 8 and 12 ticks ago")
    void sequenceFromScans() {
        EnemyHistory h = new EnemyHistory();
        // Scans every 4 ticks, speed rising 2, 4, 6 and turning 2 degrees a tick from the second on.
        h.onScan(0, 500, 500, 0, 2, 300, 0, field, crowd);
        h.onScan(4, 500, 508, Math.toRadians(8), 4, 300, 0, field, crowd);
        h.onScan(8, 500, 524, Math.toRadians(16), 6, 300, 0, field, crowd);
        double[] a = h.withSequence(base, 12, Math.toRadians(24), -8, false);
        assertEquals(5 + EnemyHistory.SEQ_DIMENSIONS, a.length);
        for (int i = 0; i < 5; i++) assertEquals(base[i], a[i], 1e-12);
        assertEquals(1.0, a[5], 1e-9);           // |speed| now 8, of 8
        assertEquals(0.2, a[6], 1e-9);           // 2 degrees a tick, of 10
        assertEquals(6 / 8.0, a[7], 1e-9);       // 4 ticks ago: the scan at 8
        assertEquals(0.2, a[8], 1e-9);
        assertEquals(4 / 8.0, a[9], 1e-9);       // 8 ticks ago: the scan at 4
        assertEquals(0.2, a[10], 1e-9);
        assertEquals(2 / 8.0, a[11], 1e-9);      // 12 ticks ago: the scan at 0, no scan before it
        assertEquals(0, a[12], 1e-9);
    }

    @Test
    @Tag("MGUN-35")
    @DisplayName("on a team, or before any scan is in force, the sequence attributes are 0")
    void zeroWithoutHistory() {
        EnemyHistory h = new EnemyHistory();
        double[] team = h.withSequence(base, 12, 0, 8, true);
        for (int i = 5; i < team.length; i++) assertEquals(0, team[i], 1e-12);
        double[] alone = h.withSequence(base, 12, 0, 8, false);
        assertEquals(1.0, alone[5], 1e-12);
        for (int i = 6; i < alone.length; i++) assertEquals(0, alone[i], 1e-12);
    }

    @Test
    @Tag("MGUN-35")
    @DisplayName("on on master since pc-melee-fast")
    void onOnMaster() {
        assertTrue(EnemyHistory.SEQ_AIM);
    }
}
