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

/** MOVE-93 bench read: the all-paths trace prints one PLA record per family path the first tick a wave is surfed, and none after. */
class PlanTraceAllTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static List<String> run(boolean all, int ticks) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        surf.setPlanMode(SurfMover.PLAN_ON);
        List<String> out = new ArrayList<>();
        surf.setPlanTrace(out::add);
        surf.setPlanTraceAll(all);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        for (int t = 0; t < ticks; t++) {
            surf.move(BotOrders.builder(), PlanPublishTest.at(ME, 40 + t), moves, SOURCE, 2);
        }
        return out;
    }

    @Test
    @Tag("BENCH-397")
    @DisplayName("the all-paths trace is off unless asked and writes each path of the family once per wave")
    void onePerPathPerWave() {
        assertTrue(run(false, 3).stream().noneMatch(l -> l.startsWith("PLA,")));
        List<String> pla = run(true, 3).stream().filter(l -> l.startsWith("PLA,")).toList();
        assertTrue(pla.size() >= 2, "a family has at least the two steady paths, got " + pla.size());
        assertEquals(pla.size(), pla.stream().distinct().count(), "no path twice");
        assertEquals(pla.size(), run(true, 1).stream().filter(l -> l.startsWith("PLA,")).count(),
            "later ticks add none");
        assertEquals(8, pla.get(0).split(",", -1).length, "PLA,time,fire,side,flips,price,low,high");
    }
}
