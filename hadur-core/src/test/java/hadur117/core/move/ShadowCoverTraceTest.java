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

/** BENCH-399: with the plan trace on, the three-option surf writes an SRC record of each option's first-wave shadow cover after each SRF record. */
class ShadowCoverTraceTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);

    private static List<String> run(int ticks) {
        MoveController moves = PlanPublishTest.moveController();
        SurfMover surf = new SurfMover(PlanPublishTest.FIELD, PlanPublishTest.PREDICTOR);
        List<String> out = new ArrayList<>();
        surf.setPlanTrace(out::add);
        moves.addWave(PlanPublishTest.firingWave(SOURCE, ME));
        for (int t = 0; t < ticks; t++) {
            surf.move(BotOrders.builder(), PlanPublishTest.at(ME, 40 + t), moves, SOURCE, 2);
        }
        return out;
    }

    @Test
    @Tag("BENCH-399")
    @DisplayName("each SRF record is followed by an SRC record of six shares in [0, 1] for the same tick and wave")
    void srcFollowsSrf() {
        List<String> out = run(3);
        List<String> srf = out.stream().filter(l -> l.startsWith("SRF,")).toList();
        List<String> src = out.stream().filter(l -> l.startsWith("SRC,")).toList();
        assertTrue(!srf.isEmpty(), "the surf rated the wave");
        assertEquals(srf.size(), src.size());
        for (int i = 0; i < out.size(); i++) {
            if (out.get(i).startsWith("SRF,")) {
                assertTrue(i + 1 < out.size() && out.get(i + 1).startsWith("SRC,"), "SRC right after its SRF");
            }
        }
        for (int i = 0; i < src.size(); i++) {
            String[] f = src.get(i).split(",", -1);
            String[] g = srf.get(i).split(",", -1);
            assertEquals(9, f.length, "SRC,time,fire,three certain shares,three shadowed shares");
            assertEquals(g[1], f[1]);
            assertEquals(g[2], f[2]);
            for (int k = 3; k < 9; k++) {
                double v = Double.parseDouble(f[k]);
                assertTrue(v >= 0 && v <= 1, "share " + v);
            }
        }
    }
}
