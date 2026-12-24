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

/** BENCH-508: SHIELD-35's close yield with SHIELD-60's 90 / 160 px gaps on SteloTestNano 1.0 (plans/pc-yield-stelo.queue): c, its A/A copy and one yield-and-line arm. */
class PcYieldSteloPlanTest {

    @Test
    @Tag("BENCH-508")
    @DisplayName("pc-yield-stelo: three arms, one robot x 24 seeds from 4330000, live-match first, per-robot reads v c and v A/A, a results PR")
    void yieldSteloCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-yield-stelo.queue"));
        String arms = Files.readString(Path.of("plans/pc-yield-stelo.arms"));
        for (String a : List.of("c", "aa", "yr")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-yield-stelo.txt --seeds 24 --seed-base 4330000 --arms plans/pc-yield-stelo.arms"));
        assertTrue(queue.contains("for a in yr; do SHIELD_YIELD=plans/ystelo-yield.txt CONFIG=plans/ystelo-$a-lines.txt CONFIG_SUFFIX=q$a bash ./build-ablation.sh syldlist,cfglist"), "one jar puts the robot on the close-yield list and carries the line");
        assertTrue(queue.contains("grep -q 'SHD_YIELD_NEAR(\"shd.yield-near\"'") && queue.contains("grep -q 'SHD_YIELD_BACK(\"shd.yield-back\"'")
            && queue.contains("grep -q '\"stelo.SteloTestNano 1.0\",' ../hadur-robot/src/main/java/hadur117/ShieldListData.java")
            && queue.contains("closeYields") && queue.contains("! grep -qE 'shd.yield-(near|back)[^ ]* stelo.SteloTestNano( [^\"]*)?\"'"),
            "prep checks master has SHIELD-60 and has not banked the yield or the line");
        assertTrue(queue.contains("n[$1 \"|\" $p]++") && queue.contains("split(\"c aa yr\", A, \" \")") && queue.contains("split(\"stelo.SteloTestNano 1.0\", R, \"|\")") && queue.contains("< 22) exit 1"), "read gate: 22 of 24 seeds an arm on the robot");
        assertTrue(queue.contains("over its %d battles (limit 60: %s)") && queue.contains("if (m >= 60) bad=1}; exit bad}") && !queue.contains("last 24 battles"), "read checks every arm's skipped turns (arms.tsv is sorted by arm, so a tail window would read one arm only)");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("pc-yield-stelo-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-yield-stelo.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-yield-stelo-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-yield-stelo-per-robot-yr-vc.tsv") && pr.contains("pc-yield-stelo-per-robot-yr-vaa.tsv"), "results PR lists arm yr");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}kyq$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1kyqyr.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("  stop: skips 60 over 24\n") && queue.contains("  stop: skips 60 over 24 arms yr"), "skip limits");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-yield-stelo.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        assertEquals(List.of("shd.yield-near=90,shd.yield-back=160 stelo.SteloTestNano 1.0"), Files.readAllLines(Path.of("plans/ystelo-yr-lines.txt")));
        assertEquals(List.of("stelo.SteloTestNano 1.0"), Files.readAllLines(Path.of("plans/ystelo-yield.txt")));
    }
}
