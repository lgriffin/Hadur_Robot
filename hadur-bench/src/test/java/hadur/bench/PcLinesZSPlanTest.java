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

/** BENCH-616: the reverse prior on the robots with no config line, in two stages (plans/pc-lines-zs.queue). */
class PcLinesZSPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-616")
    @DisplayName("pc-lines-zs: stage 1 screens 226 robots on 4 seeds, a fixed rule picks at most 30, stage 2 reads the picks and nine direct robots on 24 seeds v c and v A/A")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-lines-zs.queue"));
        String arms = Files.readString(Path.of("plans/pc-lines-zs.arms"));
        String s1 = Files.readString(Path.of("plans/pc-lines-zs-s1.arms"));
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(s1.contains("\nc | ") && s1.contains("\nln | ") && !s1.contains("\naa | "), "stage 1 runs master and the line arm only");
        assertTrue(queue.contains("--set panel-lines-zs.txt --seeds 4 --seed-base 4470000 --arms plans/pc-lines-zs-s1.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("--set ${W}/stage2.txt --seeds 24 --seed-base 4480000 --arms plans/pc-lines-zs.arms --out ${W}-scan"), "stage 2 on fresh seeds");
        assertTrue(queue.contains("stage_select.py ${W}-screen/arms.tsv --panel panel-lines-zs.txt --direct panel-lines-zs-direct.txt --control c --arm ln --seeds 4 --min-lead 1.0 --min-wins 3 --all-lead 0.5 --max 30 --out-set ${W}/stage2.txt"), "the selection rule is fixed in the card");
        assertTrue(queue.contains("# Selection rule, fixed here") && queue.contains("False holders to expect"), "the header states the rule and the false holders to expect");
        assertTrue(queue.contains("CONFIG=plans/lineszs-ln-lines.txt CONFIG_SUFFIX=zs bash ./build-ablation.sh cfglist") && queue.contains("test -f bisect/hadur117.Hadur_${V}zs.jar"), "prep builds and checks the line jar");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4zs.jar") && s1.contains("bisect/hadur117.Hadur_3.27.4zs.jar"), "arms files name the jar prep builds");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertTrue(queue.contains("host_level.py ${W}-scan --control c"), "the opponent's skipped turns are read by arm");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm ln --control c --copy aa --max-skips 60 --out ${OUT}/pc-lines-zs-hold.md"), "the read prints the 95% low ends against both controls for every stage-2 robot");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-lines-zs.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-lines-zs-results"));
        assertEquals(2, queue.split("  stop: skips 60 over 24 arms ln", -1).length - 1, "a skip stop on the line arm alone in both bench stages");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String f : List.of("pc-lines-zs-stage1.tsv", "pc-lines-zs-stage1-rounds.tsv.gz", "pc-lines-zs-hold.md", "pc-lines-zs-per-robot-ln-vc.tsv", "pc-lines-zs-per-robot-ln-vaa.tsv", "pc-lines-zs-skips.txt", "pc-lines-zs-host.md"))
            assertTrue(pr.contains(f), "results PR lists " + f);
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("c == want") && queue.contains("want=$((3 * N))"), "the read needs 22 of 24 battles in each arm and robot cell of stage 2");

        List<String> panel = rows("panel-lines-zs.txt");
        List<String> direct = rows("panel-lines-zs-direct.txt");
        assertEquals(226, panel.size(), "stage-1 robots");
        assertEquals(9, direct.size(), "direct robots");
        Set<String> names = panel.stream().map(l -> l.substring(0, l.indexOf(" | "))).collect(Collectors.toSet());
        assertEquals(226, names.size(), "no robot twice in stage 1");
        for (String l : direct) assertTrue(!names.contains(l.substring(0, l.indexOf(" | "))), "a direct robot is not screened again: " + l);
        List<String> lines = rows("plans/lineszs-ln-lines.txt");
        assertEquals(235, lines.size(), "one line a robot");
        for (String l : lines) assertTrue(l.startsWith("mov.rev-prior=8 "), l);
        Set<String> lined = lines.stream().map(l -> l.substring(l.indexOf(' ') + 1)).collect(Collectors.toSet());
        for (String l : panel) assertTrue(lined.contains(l.substring(0, l.indexOf(" | "))), "line for " + l);
        for (String l : direct) assertTrue(lined.contains(l.substring(0, l.indexOf(" | "))), "line for " + l);
    }
}
