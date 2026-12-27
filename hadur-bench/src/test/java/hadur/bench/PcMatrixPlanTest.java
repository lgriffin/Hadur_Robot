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

/** BENCH-596 and BENCH-597: the feature-matrix card and the matrix tool. */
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
    @Tag("BENCH-596")
    @DisplayName("pc-matrix: the five-switch fraction on the 52-robot pool and the leader panel, a read and a results PR")
    void poolCard() throws IOException {
        card("pc-matrix", "pool-r5", "panel-surfed-screen.txt", "--seeds 6 --seed-base 4500000");
        assertTrue(read("plans/pc-matrix.queue").contains("--set panel-dg40-top5.txt --seeds 8 --seed-base 4510000"));
    }

    @Test
    @Tag("BENCH-597")
    @DisplayName("matrix.py: gen writes arms, config files and a build script; read prints cells and aliased contrasts")
    void tool() throws IOException {
        String py = read("tools/matrix.py");
        assertTrue(py.contains("def gen(") && py.contains("def read(") && py.contains("not an interaction test"));
        assertTrue(read("plans/matrix/pool-r5.json").contains("\"cells\"") && read("plans/matrix/pool-r5.build.sh").contains("build-ablation.sh"));
    }
}
