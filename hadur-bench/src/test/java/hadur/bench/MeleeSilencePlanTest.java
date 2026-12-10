package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-366: the pc-melee-silence probe (MEND-8, MEND-9) is complete before it reaches the PC. */
class MeleeSilencePlanTest {

    private static final Path QUEUE = Path.of("plans/pc-melee-silence.queue");
    private static final List<String> SURVIVORS = List.of("aaa.r.ScalarR", "cb.fire.Firestarter",
        "jk.melee.Neuromancer", "cz.libors.Ogi", "voidious.Diamond", "justin.DemonicRage", "positive.Portia",
        "abc.Shadow", "ags.Glacier");

    @Test
    @Tag("BENCH-366")
    @DisplayName("the steps chain from prep through every arm to a results PR, on the version the pom names")
    void stepsChain() throws IOException {
        String queue = Files.readString(QUEUE);
        String[] steps = {"slprep", "slaa", "slbb", "slqh", "slqr", "slread", "slpr"};
        for (int i = 1; i < steps.length; i++) {
            int at = queue.indexOf("\n" + steps[i] + " ");
            assertTrue(at >= 0, steps[i]);
            int end = queue.indexOf("\n", queue.indexOf("\n", at + 1) + 1);
            assertTrue(queue.substring(at, end < 0 ? queue.length() : end).contains("after: " + steps[i - 1]),
                steps[i] + " after " + steps[i - 1]);
        }
        assertTrue(queue.contains("<robot.release>"), "the version comes from the pom");
        assertFalse(queue.matches("(?s).*Hadur_3\\.\\d.*"), "no robot version is hard-coded");
        for (String a : List.of("aa", "bb", "mquiet", "mquietfar")) {
            assertTrue(queue.contains("bash ./build-ablation.sh " + a + " "), a + " is built");
        }
        assertTrue(queue.contains("echo \"$V\" > work/melee-silence.version")
            && queue.contains("V=$(cat work/melee-silence.version)"));
        assertTrue(queue.contains("C=${MELEE_WORKERS}"));
        assertTrue(queue.contains("open_results_pr.sh claude/pc-melee-silence-results"));
    }

    @Test
    @Tag("BENCH-366")
    @DisplayName("every arm step declares its stop rules")
    void stopRules() throws IOException {
        String queue = Files.readString(QUEUE);
        for (String step : List.of("slaa", "slbb", "slqh", "slqr")) {
            int at = queue.indexOf("\n" + step + " ");
            int next = queue.indexOf("\nsl", at + 1);
            String body = queue.substring(at, next);
            for (String rule : List.of("watch: battles=96", "stop: fails 20", "stop: stall 30m")) {
                assertTrue(body.contains(rule), step + " " + rule);
            }
            assertFalse(body.contains("stop: dead"), step);
            String arm = step.substring(2);
            assertTrue(body.contains("; test -s ${OUT}/melee-silence-" + arm + ".md"), step + " passes on a written report");
        }
    }

    @Test
    @Tag("BENCH-366")
    @DisplayName("every arm runs alone on the eight fields at 12 fresh seeds, at the width and CPU constant prep fixed")
    void args() throws IOException {
        String args = Files.readString(Path.of("plans/melee-silence.args"));
        assertTrue(args.contains("--suite\nmelee-silence-8.txt\n"));
        assertTrue(args.contains("--seeds\n12\n") && args.contains("--seed-base\n3400\n"));
        assertTrue(args.contains("--parallel\n@C@\n") && args.contains("--cpu-constant\n@K@\n"));
        assertFalse(args.contains("--baseline"));
        // Prep fixes the CPU constant for all four arms, so a card resumed under another host profile
        // cannot fight its later arms at another turn time.
        String queue = Files.readString(QUEUE);
        assertTrue(queue.contains("K=$HADUR_BENCH_CPU_CONSTANT && { test -n \"$K\" || { echo \"no CPU constant in the host profile"));
        assertFalse(queue.contains("K=auto"), "an arm left to calibrate would settle its own constant");
        assertTrue(queue.contains("-e \"s/@C@/$C/g\" -e \"s/@K@/$K/g\" plans/melee-silence.args"));
        assertFalse(queue.contains("${HADUR_BENCH_CPU_CONSTANT}"), "the plan reader refuses a ${...} it does not offer");
    }

    @Test
    @Tag("BENCH-366")
    @DisplayName("the eight fields are census fields, and between them they hold the other nine of the top ten")
    void fields() throws IOException {
        List<String> census = Files.readAllLines(Path.of("melee-census-317.txt"));
        List<String> suite = Files.readAllLines(Path.of("melee-silence-8.txt")).stream()
            .filter(line -> !line.startsWith("#") && !line.isBlank()).toList();
        assertEquals(8, suite.size());
        StringBuilder robots = new StringBuilder();
        for (String line : suite) {
            assertTrue(census.contains(line), line + " is a census field, so its battles pair with the census's");
            String set = line.substring(line.indexOf("--set ") + 6).split(" ")[0];
            robots.append(Files.readString(Path.of(set)));
        }
        String queue = Files.readString(QUEUE);
        for (String survivor : SURVIVORS) {
            assertTrue(robots.indexOf("\n" + survivor + " ") >= 0, survivor + " is in one of the eight fields");
            assertTrue(queue.contains(survivor), survivor + " is read by name");
        }
    }

    @Test
    @Tag("BENCH-366")
    @DisplayName("the read pairs the arms on the eight fields and lists the final duels by survivor and build")
    void read() throws IOException {
        String queue = Files.readString(QUEUE);
        assertTrue(queue.contains("screen \"$W\"-aa --base2 \"$W\"-bb --arm bb=\"$W\"-bb --arm qh=\"$W\"-qh"
            + " --arm qr=\"$W\"-qr --census melee-silence-8.txt --seeds 12 "));
        assertTrue(queue.contains("python3 tools/melee_silence.py --arm aa=${OUT}/melee-silence-aa.md"
            + " --arm bb=${OUT}/melee-silence-bb.md --arm qh=${OUT}/melee-silence-qh.md"
            + " --arm qr=${OUT}/melee-silence-qr.md --survivors "));
        assertTrue(queue.contains("--out ${OUT}/melee-silence-duels.md"));
        assertTrue(Files.exists(Path.of("tools/melee_silence.py")));
    }

    @Test
    @Tag("BENCH-366")
    @DisplayName("the qh and qr arms switch on MEND-8 and MEND-9, both off on master")
    void ablation() throws IOException {
        String script = Files.readString(Path.of("build-ablation.sh"));
        String hold = "\"public static final boolean FINAL_DUEL_HOLD = false;\" \"public static final boolean FINAL_DUEL_HOLD = true;\"";
        String far = "\"public static final boolean FINAL_DUEL_HOLD_FAR = false;\" \"public static final boolean FINAL_DUEL_HOLD_FAR = true;\"";
        assertTrue(script.contains(hold) && script.contains(far));
        assertTrue(script.contains("version=\"${version}qh\"") && script.contains("version=\"${version}qr\""));
        String policy = Files.readString(Path.of("../hadur-core/src/main/java/hadur117/core/policy/PowerPolicy.java"));
        assertTrue(policy.contains("public static final boolean FINAL_DUEL_HOLD = false;"));
        assertTrue(policy.contains("public static final boolean FINAL_DUEL_HOLD_FAR = false;"));
    }
}
