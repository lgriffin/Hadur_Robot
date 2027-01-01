package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * BENCH-655: the danger crowd (CROWD-1 to CROWD-7) with four banks on the 129 robots that lose most to the
 * removal, beside master and its A/A copy, and master's truth logs for the fit (plans/pc-crowd-bank.queue).
 */
class PcCrowdBankPlanTest {

    private static final List<String> BANK_ARMS = List.of("ke", "kr", "ks", "km");

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-655")
    @DisplayName("pc-crowd-bank: the engine with our bank, the reference bank and the two crossed ones on 129 robots, 3 seeds, against c and A/A; the reference bank is made on the PC and never committed; master's truth logs are kept for the fit")
    void bankCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-crowd-bank.queue"));
        String arms = Files.readString(Path.of("plans/pc-crowd-bank.arms"));
        assertEquals(6, rows("plans/pc-crowd-bank.arms").size(), "c, aa and the four banks");
        assertTrue(arms.contains("\nc | hadur117.Hadur 3.27.4 | ") && arms.contains("\naa | hadur117.Hadur 3.27.4aa | "), "the control and its copy");
        for (String a : BANK_ARMS) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur 3.27.4" + a + " | bisect/hadur117.Hadur_3.27.4" + a + ".jar"), "arm " + a);
        }
        assertEquals(List.of("c | hadur117.Hadur 3.27.4 | bisect/hadur117.Hadur_3.27.4.jar", "aa | hadur117.Hadur 3.27.4aa | bisect/hadur117.Hadur_3.27.4aa.jar"), rows("plans/pc-crowd-bank-logs.arms"), "the logs step runs master and its copy: a multi-arm run needs two arms");

        // prep: the switch and the bank's marks are on master, our bank is built by its line, the others by a swapped bank.
        assertTrue(queue.contains("grep -q \"MOV_ENGINE\" ../hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java"), "prep needs the switch on master");
        assertTrue(queue.contains("grep -q \"BANK-BEGIN\" ../hadur-core/src/main/java/hadur117/core/move/CrowdBank.java"), "prep needs the bank's marks");
        assertTrue(queue.contains("tools/sweep_cfg.py panel-removal-sweep.txt \"mov.engine=1\" ${W}/cfg-ke.txt"), "one line on every robot");
        assertTrue(queue.contains("CONFIG=${W}/cfg-ke.txt CONFIG_SUFFIX=ke bash ./build-ablation.sh cfglist "), "ke is our bank as committed");
        assertTrue(queue.contains("test -f opponents/kc.mega.BeepBoop_2.0.jar && ") && queue.indexOf("test -f opponents/kc.mega.BeepBoop_2.0.jar")
            < queue.indexOf("python3 tools/crowd_bank.py reference"), "the jar is there before the bank is read from it");
        assertTrue(queue.contains("tools/crowd_bank.py reference --jar opponents/kc.mega.BeepBoop_2.0.jar --out ${W}/bank-kr.txt"), "the reference bank is made in the work folder");
        assertTrue(queue.contains("--settings reference --members ours --out ${W}/bank-ks.txt") && queue.contains("--settings ours --members reference --out ${W}/bank-km.txt"), "the two crossed banks");
        assertTrue(queue.contains("for t in r s m; do CONFIG=${W}/cfg-ke.txt CONFIG_SUFFIX=k CROWD_BANK=${W}/bank-k$t.txt BANK_SUFFIX=$t bash ./build-ablation.sh cfglist,bank"), "kr, ks and km are built with a swapped bank");
        assertTrue(queue.contains("would be dropped"), "prep fails when a line would be dropped");
        assertFalse(queue.contains("git add") || queue.contains("git commit"), "the card commits nothing itself");
        assertTrue(queue.contains("Commit nothing from ${W}/") && queue.contains("not in the repository"), "the header says the reference bank stays out of the repository");

        // The battles and their stops.
        assertTrue(queue.contains("--set panel-removal-sweep.txt --seeds 3 --seed-base 4997000 --arms plans/pc-crowd-bank.arms --out ${W}-screen"), "the screen");
        assertTrue(queue.contains("${C} ${PL} --set panel-removal-sweep.txt --seeds 2 --seed-base 4998000 --arms plans/pc-crowd-bank-logs.arms --out ${W}-logs"), "the logs step");
        assertTrue(queue.contains("set P = --parallel 16 --no-truth-log --failed-ok") && queue.contains("set PL = --parallel 16 --failed-ok"), "truth logs only where they are wanted");
        assertTrue(queue.split("stop: skips 80 over 100 arms c aa\n", -1).length == 3, "skip stops on the screen and on the logs");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-crowd-bank.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "logs", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);

        // The read: count rule, pooled, crossed and per robot.
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-screen ${W}-logs && "), "no read of a run with a faulted battle");
        assertTrue(queue.contains("-v want=774") && queue.contains("if (n[a] < 2) exit 1"), "2 of 3 battles in each of the 6 x 129 cells");
        assertTrue(queue.contains("multiarm.py ${W}-screen/arms.tsv --require-aa"), "each arm against master and the copy, pooled");
        assertTrue(queue.contains("matrix.py read ${W}-screen/arms.tsv --factors plans/matrix/crowd-bank.json --max-skips 80"), "the two halves crossed");
        assertTrue(queue.contains("for t in ke kr ks km; do python3 tools/per_robot.py ${W}-screen/arms.tsv --arms $t"), "robot by robot");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-crowd-bank-results") && queue.contains("set ALERT = lgriffin") && queue.contains("Why it could win"));
        assertTrue(queue.contains("What cannot ship"), "the header says no arm is a candidate line");

        // The matrix file names the card's cells.
        String factors = Files.readString(Path.of("plans/matrix/crowd-bank.json"));
        for (String a : BANK_ARMS) assertTrue(factors.contains("\"" + a + "\": ["), "cell " + a);
        assertTrue(factors.contains("\"line\": \"mov.engine=1\""), "the engine's line");

        List<String> panel = rows("panel-removal-sweep.txt");
        assertEquals(129, panel.size(), "the card's robots");
        Set<String> names = panel.stream().map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toSet());
        assertEquals(129, names.size(), "no robot twice");
    }
}
