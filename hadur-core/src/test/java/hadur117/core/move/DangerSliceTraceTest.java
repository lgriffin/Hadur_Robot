package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-572: with the danger-slice trace on, the surf writes an SRD record of nine danger values across the picked interval; with it off, none. */
class DangerSliceTraceTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static List<String> run(boolean slices) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        List<String> out = new ArrayList<>();
        surf.setPlanTrace(out::add);
        surf.setPlanTraceDanger(slices);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        for (int t = 0; t < 3; t++) {
            surf.move(BotOrders.builder(), PlanPublishTest.at(ME, 40 + t), moves, SOURCE, 2);
        }
        return out;
    }

    @Test
    @Tag("BENCH-572")
    @DisplayName("SRD carries the tick, the wave, the interval and nine non-negative slice dangers; off, no SRD")
    void srdHasNineSlices() {
        assertTrue(run(false).stream().noneMatch(l -> l.startsWith("SRD,")));
        List<String> srd = run(true).stream().filter(l -> l.startsWith("SRD,")).toList();
        assertTrue(!srd.isEmpty(), "the surf wrote SRD records");
        for (String line : srd) {
            String[] f = line.split(",", -1);
            assertEquals(14, f.length, "SRD,time,fire,low,high,nine dangers");
            assertTrue(Double.parseDouble(f[4]) > Double.parseDouble(f[3]));
            for (int k = 5; k < 14; k++) assertTrue(Double.parseDouble(f[k]) >= 0);
        }
    }
}
