package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * BENCH-656: the path tree (TREE-1 to TREE-5) on the shipped danger and on the danger crowd with two banks,
 * on the 129 robots that lose most to the removal, beside master and its A/A copy (plans/pc-path-tree.queue).
 */
class PcPathTreePlanTest {

    private static final List<String> ARMS = List.of("t1", "ke", "kt", "kp", "kr", "rt", "rp");

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-656")
    @DisplayName("pc-path-tree: the tree on the shipped danger, and the crowd without the tree, with it and with its position factor on two banks, 129 robots, 3 seeds, against c and A/A; the reference bank is made on the PC and never committed")
    void treeCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-path-tree.queue"));
        String arms = Files.readString(Path.of("plans/pc-path-tree.arms"));
        assertEquals(9, rows("plans/pc-path-tree.arms").size(), "c, aa and seven arms");
        assertTrue(arms.contains("\nc | hadur117.Hadur 3.27.3 | ") && arms.contains("\naa | hadur117.Hadur 3.27.3aa | "), "the control and its copy");
        for (String a : ARMS) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur 3.27.3" + a + " | bisect/hadur117.Hadur_3.27.3" + a + ".jar"), "arm " + a);
        }

        // prep: both switches and the bank's marks are on master; our arms are built by their lines, the others by a swapped bank.
        assertTrue(queue.contains("grep -q \"MOV_TREE\" ../hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java"), "prep needs the tree's switch on master");
        assertTrue(queue.contains("grep -q \"MOV_ENGINE\" ../hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java"), "and the engine's");
        assertTrue(queue.contains("tools/sweep_cfg.py panel-removal-sweep.txt \"mov.tree=1\" ${W}/cfg-t1.txt"), "the tree alone");
        assertTrue(queue.contains("tools/sweep_cfg.py panel-removal-sweep.txt \"mov.engine=1,mov.tree=1\" ${W}/cfg-kt.txt"), "the crowd with the tree");
        assertTrue(queue.contains("tools/sweep_cfg.py panel-removal-sweep.txt \"mov.engine=1,mov.tree=2\" ${W}/cfg-kp.txt"), "and with the position factor");
        assertTrue(queue.contains("for a in t1 ke kt kp; do CONFIG=${W}/cfg-$a.txt CONFIG_SUFFIX=$a bash ./build-ablation.sh cfglist "), "our four arms hold nothing that is not ours");
        assertTrue(queue.indexOf("test -f opponents/kc.mega.BeepBoop_2.0.jar") < queue.indexOf("python3 tools/crowd_bank.py reference"), "the jar is there before the bank is read from it");
        assertTrue(queue.contains("CONFIG=${W}/cfg-ke.txt CONFIG_SUFFIX=k CROWD_BANK=${W}/bank-kr.txt BANK_SUFFIX=r bash ./build-ablation.sh cfglist,bank"), "kr");
        assertTrue(queue.contains("for t in t p; do CONFIG=${W}/cfg-k$t.txt CONFIG_SUFFIX=r CROWD_BANK=${W}/bank-kr.txt BANK_SUFFIX=$t bash ./build-ablation.sh cfglist,bank"), "rt and rp");
        assertTrue(queue.contains("would be dropped"), "prep fails when a line would be dropped");
        assertFalse(queue.contains("git add") || queue.contains("git commit"), "the card commits nothing itself");
        assertTrue(queue.contains("Commit nothing from ${W}/") && queue.contains("not in the repository"), "the header says the reference bank stays out of the repository");

        // The battles and their stops.
        assertTrue(queue.contains("--set panel-removal-sweep.txt --seeds 3 --seed-base 5420000 --arms plans/pc-path-tree.arms --out ${W}-screen"), "the screen");
        assertTrue(queue.contains("stop: skips 80 over 100 arms c aa"), "skip stop");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-path-tree.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);

        // The read: count rule, pooled, crossed and per robot.
        assertTrue(queue.contains("-v want=1161") && queue.contains("if (n[a] < 2) exit 1"), "2 of 3 battles in each of the 9 x 129 cells");
        assertTrue(queue.contains("multiarm.py ${W}-screen/arms.tsv --require-aa"), "each arm against master and the copy, pooled");
        assertTrue(queue.contains("matrix.py read ${W}-screen/arms.tsv --factors plans/matrix/path-tree.json --max-skips 80"), "the factors crossed");
        assertTrue(queue.contains("for t in t1 ke kt kp kr rt rp; do python3 tools/per_robot.py ${W}-screen/arms.tsv --arms $t"), "robot by robot");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-path-tree-results") && queue.contains("set ALERT = lgriffin") && queue.contains("Why it could win"));
        assertTrue(queue.contains("What cannot ship"), "the header names the arms that are not candidates");

        String factors = Files.readString(Path.of("plans/matrix/path-tree.json"));
        for (String a : ARMS) assertTrue(factors.contains("\"" + a + "\": ["), "cell " + a);
        assertEquals(129, rows("panel-removal-sweep.txt").size(), "the card's robots");
    }
}
