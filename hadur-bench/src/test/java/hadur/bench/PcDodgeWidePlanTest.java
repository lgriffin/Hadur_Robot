package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-663: the new mover with the span gun as one arm on 151 ordinary robots, read as one pooled gain (plans/pc-dodge-wide.queue). */
class PcDodgeWidePlanTest {

    private static List<String> robots(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-663")
    @DisplayName("pc-dodge-wide: one arm (the new mover with gun.span=3) v c and A/A on 151 robots outside pc-removal-sweep, 8 seeds, one stage; the pooled read and the clear-loser list are fixed in the card")
    void wideCard() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-dodge-wide.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-dodge-wide.arms"));
        for (String a : List.of("c", "aa", "pw")) assertTrue(arms.contains("\n" + a + " | ") && arms.contains("bisect/hadur117.Hadur_3.27.4" + (a.equals("c") ? "" : a) + ".jar"), "arm " + a + " names the jar prep builds");
        assertEquals(1, queue.split("set FAR = 560\n", -1).length - 1, "the retreat range is set in one place");
        assertTrue(queue.contains("set LINE = mov.engine=2,gun.span=3,mov.heat-wave=4,mov.shape=1,mov.shape-far=${FAR}\nset BBSHA = 1d70c6aca1bc8021f1878c99d3d75537347dd2e35b120ae7effa9f5dba84e21b\n") && queue.contains("sweep_cfg.py panel-dodge-wide.txt \"${LINE}\" ${W}/cfg-pw.txt"), "prep lays LINE on every panel robot");
        assertTrue(!queue.contains("mov.crowd-cap="), "no crowd cap");
        assertTrue(queue.contains("tools/crowd_bank.py reference --jar opponents/kc.mega.BeepBoop_2.0.jar --out ${W}/bank.txt")
                && queue.contains("CONFIG=${W}/cfg-pw.txt CONFIG_SUFFIX=p CROWD_BANK=${W}/bank.txt BANK_SUFFIX=w bash ./build-ablation.sh cfglist,bank")
                && queue.contains("! grep -q \"would be dropped\" ${W}/build-pw.log")
                && queue.contains("python3 tools/bank_in_jar.py bisect/hadur117.Hadur_${V}pw.jar ${W}/bank.txt\n"), "the bank is made on the PC, built into the arm, and prep stops if the jar lacks it or a key is unknown");
        assertTrue(queue.contains("echo \"${BBSHA}  opponents/kc.mega.BeepBoop_2.0.jar\" | sha256sum -c -") && queue.indexOf("sha256sum -c -") < queue.indexOf("python3 tools/crowd_bank.py reference"), "BeepBoop's jar is pinned by checksum before the bank is made");
        assertTrue(queue.contains("--set panel-dodge-wide.txt --seeds 8 --seed-base 5240000 --arms plans/pc-dodge-wide.arms --out ${W}-panel"), "one stage on 8 seeds");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-panel && "), "a fault stops the read");
        assertTrue(queue.contains("if (n[a] < 7) exit 1") && queue.contains("want=$((3 * N))"), "7 of 8 battles in each cell");
        assertTrue(queue.contains("multiarm.py ${W}-panel/arms.tsv --require-aa --battle-sd 4 --out ${OUT}/pc-dodge-wide-field.md"), "the pooled read v the average of control and copy");
        assertTrue(queue.contains("hold_read.py ${W}-panel/arms.tsv --arm pw --control c --copy aa --max-skips 60 --losers --out ${OUT}/pc-dodge-wide-hold.md"), "the clear-loser list");
        assertTrue(queue.contains("The reading, fixed before the run:") && queue.contains("About 2 of 151 robots land there by chance"), "the reading and its chance count are stated");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-dodge-wide.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "panel", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 100 arms pw\n", -1).length - 1, "a skip stop on the new-mover arm");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-dodge-wide-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin") && queue.contains("Fault rule:"));
        List<String> panel = robots("panel-dodge-wide.txt");
        assertEquals(151, panel.size(), "the pool of 199 less the two random sets of 24");
        assertEquals(151, new HashSet<>(panel).size(), "no robot twice");
        Set<String> sweep = new HashSet<>(robots("panel-removal-sweep.txt"));
        assertTrue(panel.stream().noneMatch(sweep::contains), "no robot of pc-removal-sweep, so none of pc-dodge's");
        for (String early : List.of("agrach.RobotSlayer 1.0", "amc.ROBv203 1.0", "awesomeness.Elite 1.0", "benhorner.PureAggression 0.2.6", "dy.LevelOne 2.0"))
            assertTrue(!panel.contains(early), early + " was in a random set of the early read");
    }
}
