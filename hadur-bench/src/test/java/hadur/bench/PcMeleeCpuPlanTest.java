package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-361 and BENCH-362: the pc-melee-cpu and pc-melee-scene-read cards are complete before they reach the PC. */
class PcMeleeCpuPlanTest {

    private static void chain(String queue, String prefix, String... steps) {
        for (int i = 1; i < steps.length; i++) {
            int at = queue.indexOf("\n" + steps[i] + " ");
            assertTrue(at >= 0, steps[i]);
            int next = queue.indexOf("\n" + prefix, at + 1);
            assertTrue(queue.substring(at, next < 0 ? queue.length() : next).contains("after: " + steps[i - 1]), steps[i]);
        }
    }

    @Test
    @Tag("BENCH-361")
    @DisplayName("master and its A/A copy fight the 46 census fields at the PC's CPU constant, at 2,660,000 ns and at 3,272,413 ns on the same seeds, are read paired, and the read goes out as a results PR")
    void cpuCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-cpu.queue"));
        chain(queue, "mc", "mcprep", "mcaa", "mcbb", "mcla", "mcha", "mcread", "mcpr");
        assertTrue(queue.contains("<robot.release>") && !queue.matches("(?s).*Hadur_3\\.\\d.*"), "the version comes from the pom");
        assertTrue(queue.contains("aa:aa:auto bb:bb:auto la:aa:2660000 ha:aa:3272413"), "the PC auto constant with its copy, a live-like one and the 1v1 pin");
        assertTrue(queue.contains("stop: fails 20") && queue.contains("stop: stall 30m") && queue.contains("watch: battles=184"));
        assertTrue(queue.contains("melee_s0.py screen \"$W\"-aa --base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm la=\"$W\"-la --arm ha=\"$W\"-ha"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-cpu-results") && queue.contains("What the result decides"));
        String args = Files.readString(Path.of("plans/melee-cpu.args"));
        assertTrue(args.contains("--seeds\n4\n") && args.contains("--seed-base\n3390\n") && args.contains("--rounds\n35\n")
            && args.contains("--cpu-constant\n@K@\n") && args.contains("bisect/hadur117.Hadur_@V@@J@.jar")
            && args.contains("--out\nwork/melee-cpu-@V@-@A@\n"));
        assertFalse(args.contains("--melee-trace"), "no trace: the arms are compared on their reports");
        assertTrue(Files.exists(Path.of("melee-census-317.txt")) && Files.exists(Path.of("tools/melee_s0.py")));
    }

    @Test
    @Tag("BENCH-362")
    @DisplayName("master fights the 46 census fields at 2 seeds with the melee trace on, the traces are read by melee_scene.py, and the read goes out as a results PR")
    void sceneReadCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-melee-scene-read.queue"));
        chain(queue, "msr", "msrprep", "msrtrace", "msrread", "msrpr");
        assertTrue(queue.contains("<robot.release>") && !queue.matches("(?s).*Hadur_3\\.\\d.*"), "the version comes from the pom");
        assertTrue(queue.contains("stop: fails 10") && queue.contains("stop: stall 30m"));
        assertTrue(queue.contains("python3 tools/melee_scene.py work/melee-scene-\"$V\" --ours hadur117.Hadur --out ${OUT}/melee-scene-read.md"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-scene-read-results") && queue.contains("What the result decides"));
        String args = Files.readString(Path.of("plans/melee-scene.args"));
        assertTrue(args.contains("--seeds\n2\n") && args.contains("--seed-base\n3394\n") && args.contains("--rounds\n35\n"));
        assertTrue(args.contains("--melee-trace\ntrue\n"), "the trace is on");
        assertFalse(args.contains("--baseline"), "one build: the card compares no builds");
        assertTrue(Files.exists(Path.of("melee-census-317.txt")) && Files.exists(Path.of("tools/melee_scene.py")));
    }
}
