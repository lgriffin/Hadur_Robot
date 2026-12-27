package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-597, BENCH-598, BENCH-601 and BENCH-602: the feature-matrix cards and the matrix tool. */
class PcMatrixPlanTest {

    private static String read(String f) throws IOException {
        return Files.readString(Path.of(f));
    }

    private static long arms(String f) throws IOException {
        return read(f).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
    }

    private static void card(String name, String json, String panel, String seeds) throws IOException {
        String queue = read("plans/" + name + ".queue");
        assertEquals(9, arms("plans/matrix/" + json + ".arms"), "master, its A/A copy and seven cells");
        assertTrue(queue.contains("--arms plans/matrix/" + json + ".arms"));
        assertTrue(queue.contains("--set " + panel) && queue.contains(seeds));
        assertTrue(queue.contains("bash plans/matrix/" + json + ".build.sh"), "prep builds every cell jar");
        assertTrue(queue.contains("tools/matrix.py read") && queue.contains("--factors plans/matrix/" + json + ".json"));
        assertTrue(queue.contains("open_results_pr.sh claude/" + name + "-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin") && queue.contains("set W = work/" + name));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations(name + ".queue", queue), "BENCH-245 timing rule");
    }

    @Test
    @Tag("BENCH-597")
    @DisplayName("pc-matrix: the five-switch fraction on the 52-robot pool and the leader panel, a read and a results PR")
    void poolCard() throws IOException {
        card("pc-matrix", "pool-r5", "panel-surfed-screen.txt", "--seeds 6 --seed-base 4500000");
        assertTrue(read("plans/pc-matrix.queue").contains("--set panel-dg40-top5.txt --seeds 8 --seed-base 4510000"));
    }

    @Test
    @Tag("BENCH-598")
    @DisplayName("matrix.py: gen writes arms, config files and a build script; read prints cells and aliased contrasts")
    void tool() throws IOException {
        String py = read("tools/matrix.py");
        assertTrue(py.contains("def gen(") && py.contains("def read(") && py.contains("not an interaction test"));
        assertTrue(read("plans/matrix/pool-r5.json").contains("\"cells\"") && read("plans/matrix/pool-r5.build.sh").contains("build-ablation.sh"));
    }

    @Test
    @Tag("BENCH-601")
    @DisplayName("pc-matrix-shield: the full 2^3 over cap, late exit and missed-shot exit on 24 shield-listed robots")
    void shieldCard() throws IOException {
        card("pc-matrix-shield", "shield-r3", "panel-matrix-shield.txt", "--seeds 8 --seed-base 4520000");
        assertEquals(24, read("panel-matrix-shield.txt").lines().filter(l -> l.contains("|")).count());
        assertTrue(read("plans/matrix/shield-r3-s7.cfg").startsWith("shd.cap=0.1,shd.late-exit=5,shd.late-by=14,shd.miss-exit=3 "));
    }

    @Test
    @Tag("BENCH-602")
    @DisplayName("pc-matrix-low: the five-switch fraction on the 27 no-line robots of the 70 to 85 band")
    void lowCard() throws IOException {
        card("pc-matrix-low", "low-r5", "panel-matrix-low.txt", "--seeds 8 --seed-base 4530000");
        assertEquals(27, read("panel-matrix-low.txt").lines().filter(l -> l.contains("|")).count());
    }
}
