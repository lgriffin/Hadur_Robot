package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

/** BENCH-646: the close yield at 90/160 on shield robots hit at close range through the round, in two stages (plans/pc-yield-close.queue). */
class PcYieldClosePlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-646")
    @DisplayName("pc-yield-close: stage 1 screens 151 robots on 8 seeds, a fixed rule picks at most 30, stage 2 reads the picks and one direct robot on 24 seeds v c and v A/A")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-yield-close.queue"));
        String arms = Files.readString(Path.of("plans/pc-yield-close.arms"));
        String s1 = Files.readString(Path.of("plans/pc-yield-close-s1.arms"));
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(s1.contains("\nc | ") && s1.contains("\nln | ") && !s1.contains("\naa | "), "stage 1 runs master and the line arm only");
        assertTrue(queue.contains("--set panel-yield-close.txt --seeds 8 --seed-base 4960000 --arms plans/pc-yield-close-s1.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("--set ${W}/stage2.txt --seeds 24 --seed-base 4961000 --arms plans/pc-yield-close.arms --out ${W}-scan"), "stage 2 on fresh seeds");
        assertTrue(queue.contains("stage_select.py ${W}-screen/arms.tsv --panel panel-yield-close.txt --direct panel-yield-close-direct.txt --control c --arm ln --seeds 8 --min-lead 0.7 --min-wins 5 --all-lead 0.5 --max 30 --out-set ${W}/stage2.txt"), "the selection rule is fixed in the card");
        assertTrue(queue.contains("# Selection rule, fixed here") && queue.contains("False holders to expect"), "the header states the rule and the false holders to expect");
        assertTrue(queue.contains("SHIELD_YIELD=plans/yclose-yield.txt CONFIG=plans/yclose-ln-lines.txt CONFIG_SUFFIX=yc bash ./build-ablation.sh syldlist,cfglist") && queue.contains("test -f bisect/hadur117.Hadur_${V}kyyc.jar"), "prep builds and checks the line jar");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3kyyc.jar") && s1.contains("bisect/hadur117.Hadur_3.27.3kyyc.jar"), "arms files name the jar prep builds");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertTrue(queue.contains("host_level.py ${W}-scan --control c"), "the opponent's skipped turns are read by arm");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm ln --control c --copy aa --max-skips 60 --out ${OUT}/pc-yield-close-hold.md"), "the read prints the 95% low ends against both controls for every stage-2 robot");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-yield-close.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-yield-close-results"));
        assertEquals(2, queue.split("  stop: skips 60 over 24 arms ln", -1).length - 1, "a skip stop on the line arm alone in both bench stages");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String f : List.of("pc-yield-close-stage1.tsv", "pc-yield-close-stage1-rounds.tsv.gz", "pc-yield-close-hold.md", "pc-yield-close-per-robot-ln-vc.tsv", "pc-yield-close-per-robot-ln-vaa.tsv", "pc-yield-close-skips.txt", "pc-yield-close-host.md"))
            assertTrue(pr.contains(f), "results PR lists " + f);
        assertTrue(queue.contains("Close yield at 90/160 on shield robots hit at close range through the round") && !queue.contains("hit at round starts:"), "the results PR carries this card's own title");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == want") && queue.contains("want=$((3 * N))"), "the read needs 22 of 24 battles in each arm and robot cell of stage 2");

        List<String> panel = rows("panel-yield-close.txt");
        assertEquals(151, panel.size(), "stage-1 robots");
        Set<String> names = panel.stream().map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toSet());
        assertEquals(151, names.size(), "no robot twice in stage 1");
        List<String> direct = rows("panel-yield-close-direct.txt");
        assertEquals(1, direct.size(), "direct robots");
        for (String l : direct) assertTrue(!names.contains(l.substring(0, l.indexOf(" | "))), "a direct robot is not screened again: " + l);
        List<String> lines = rows("plans/yclose-ln-lines.txt");
        assertEquals(152, lines.size(), "one line a robot");
        for (String l : lines) assertTrue(l.contains("shd.yield-near=90,shd.yield-back=160 "), l);
        Set<String> lined = lines.stream().map(l -> l.substring(l.indexOf(' ') + 1)).collect(Collectors.toSet());
        for (String l : direct) assertTrue(lined.contains(l.substring(0, l.indexOf(" | "))), "line for " + l);
        assertEquals(lined, Set.copyOf(rows("plans/yclose-yield.txt")), "the close-yield list holds the same robots as the lines");
        for (String l : panel) assertTrue(lined.contains(l.substring(0, l.indexOf(" | "))), "line for " + l);
    }
}
