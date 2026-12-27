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

/** BENCH-597, BENCH-598, BENCH-601, BENCH-603 and BENCH-608: the feature-matrix cards and the matrix tool. */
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
        // Every switch acts only on a shield-listed opponent and the late exit only on one with a crossing shield.
        java.nio.file.Path src = java.nio.file.Path.of("../hadur-robot/src/main/java/hadur117");
        String list = Files.readString(src.resolve("ShieldListData.java")).toLowerCase(java.util.Locale.ROOT);
        String table = Files.readString(src.resolve("ShieldTableData.java")).toLowerCase(java.util.Locale.ROOT);
        int crossing = 0;
        for (String l : read("panel-matrix-shield.txt").split("\\R")) {
            if (!l.contains("|")) continue;
            String name = l.split("\\|")[0].trim();
            String bare = name.substring(0, name.lastIndexOf(' ')).toLowerCase(java.util.Locale.ROOT);
            assertTrue(list.contains("\"" + bare + " "), name + " is on the shield list");
            if (table.contains("shd.cross=1 " + bare + " ") || table.contains("shd.cross=1,") && table.contains(" " + bare + " ")) crossing++;
        }
        assertTrue(crossing >= 16, "at least 16 panel robots carry a crossing shield, found " + crossing);
    }

    @Test
    @Tag("BENCH-603")
    @DisplayName("pc-matrix-low: the five-switch fraction on the 21 no-line robots of the 70 to 85 band")
    void lowCard() throws IOException {
        card("pc-matrix-low", "low-r5", "panel-matrix-low.txt", "--seeds 8 --seed-base 4530000");
        assertEquals(21, read("panel-matrix-low.txt").lines().filter(l -> l.contains("|")).count());
    }

    @Test
    @Tag("BENCH-608")
    @DisplayName("pc-matrix-lock: race start alone, own gun plus cover line and both, on the five live leaders, with a config line for every leader")
    void lockCard() throws IOException {
        String queue = read("plans/pc-matrix-lock.queue");
        assertEquals(5, arms("plans/matrix/lock.arms"), "master, its A/A copy and three arms");
        assertTrue(queue.contains("--arms plans/matrix/lock.arms") && queue.contains("--set panel-lock-leaders.txt --seeds 12 --seed-base 4540000"));
        assertTrue(queue.contains("per_robot.py") && queue.contains("open_results_pr.sh claude/pc-matrix-lock-results") && queue.contains("Why it should win"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-matrix-lock.queue", queue), "BENCH-245 timing rule");
        List<String> panel = read("panel-lock-leaders.txt").lines().filter(l -> l.contains("|") && !l.startsWith("#")).toList();
        assertEquals(5, panel.size());
        assertTrue(panel.stream().anyMatch(l -> l.startsWith("stelo.NeuroVortex 2.1 ")) && panel.stream().anyMatch(l -> l.startsWith("fnh.mega.DumDum 1.9 ")));
        assertTrue(queue.contains("tools/matrix.py read") && queue.contains("--factors plans/matrix/lock.json") && queue.contains("under 11 of 12 finished battles"));
        assertEquals(read("plans/matrix/lock-ox.cfg"), read("plans/matrix/lock-p3.cfg"), "cell p3 carries the same lines as ox");
        // The pc-matrix leader read ran with a config file that listed the pool robots only, so four of the five leaders had no line: every leader needs one here.
        List<String> cfg = read("plans/matrix/lock-ox.cfg").lines().filter(l -> !l.isBlank()).toList();
        for (String l : panel) {
            String robot = l.split(" \\| ")[0];
            String bare = robot.substring(0, robot.lastIndexOf(' '));
            assertTrue(cfg.stream().anyMatch(c -> c.endsWith(" " + bare) && c.startsWith("mov.ref-aim=0,gun.cover=3,gun.cover-keep=0.5 ")), "config line for " + bare);
        }
    }

    @Test
    @Tag("BENCH-611")
    @DisplayName("cloud script pins the live turn time by default; reports name another value; the matrix read refuses loaded arms; host_level prints the level table")
    void liveTurnTimeByDefault() throws IOException {
        assertTrue(read("bench-top20.sh").contains("CPU_CONSTANT=\"live\""));
        assertTrue(read("tools/matrix.py").contains("--max-skips") && read("tools/matrix.py").contains("--allow-skips"));
        assertTrue(read("tools/host_level.py").contains("our skipped turns a battle"));
    }

    @Test
    @Tag("BENCH-614")
    @DisplayName("host_level flags an arm whose opponent skips more turns per 1,000 ticks than the control's, and has its own test")
    void opponentSkipRule() throws IOException {
        assertTrue(read("tools/host_level.py").contains("NOT COUNTED") && read("tools/host_level.py").contains("--control"));
        assertTrue(read("tools/test_host_level.py").contains("starves_the_opponent"));
    }
}
