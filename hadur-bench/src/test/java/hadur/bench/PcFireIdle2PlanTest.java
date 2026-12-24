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

/** BENCH-507: idle-path shield fire on Cigaret 1.31, GrubbmGrb 1.2.4 and Hubris 2.4 (plans/pc-fire-idle2.queue): c, its A/A copy and one fire-and-line arm on three robots. */
class PcFireIdle2PlanTest {

    @Test
    @Tag("BENCH-507")
    @DisplayName("pc-fire-idle2: three arms, three robots x 24 seeds from 4320000, live-match first, per-robot reads v c and v A/A, a results PR")
    void fireIdle2CardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-fire-idle2.queue"));
        String arms = Files.readString(Path.of("plans/pc-fire-idle2.arms"));
        for (String a : List.of("c", "aa", "fi")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-fire-idle2.txt --seeds 24 --seed-base 4320000 --arms plans/pc-fire-idle2.arms"));
        assertTrue(queue.contains("for a in fi; do SHIELD_FIRE=plans/fidle2-fire.txt CONFIG=plans/fidle2-$a-lines.txt CONFIG_SUFFIX=q$a bash ./build-ablation.sh sfirelist,cfglist"), "one jar puts the three robots on the fire list and carries the lines");
        assertTrue(queue.contains("grep -q 'SHD_FIRE_IDLE(\"shd.fire-idle\"'") && queue.contains("grep -q '\"cx.mini.Cigaret 1.31\",' ../hadur-robot/src/main/java/hadur117/ShieldListData.java && grep -q '\"gh.GrubbmGrb 1.2.4\",'") && queue.contains("grep -q '\"pedersen.Hubris 2.4\",'") && queue.contains("for b in cx.mini.Cigaret gh.GrubbmGrb pedersen.Hubris; do") && queue.contains("shieldFires") && queue.contains("! grep -qE \"shd.fire-idle[^ ]* $b( [^\\\"]*)?\\\"\""), "prep checks master has SHIELD-59 and has not banked any of the three lines");
        assertTrue(queue.contains("n[$1 \"|\" $p]++") && queue.contains("split(\"c aa fi\", A, \" \")") && queue.contains("split(\"cx.mini.Cigaret 1.31|gh.GrubbmGrb 1.2.4|pedersen.Hubris 2.4\", R, \"|\")") && queue.contains("< 22) exit 1"), "read gate: 22 of 24 seeds an arm on each robot");
        assertTrue(queue.contains("over its %d battles (limit 60: %s)") && queue.contains("if (m >= 60) bad=1}; exit bad}") && !queue.contains("last 24 battles"), "read checks every arm's skipped turns (arms.tsv is sorted by arm, so a tail window would read one arm only)");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("pc-fire-idle2-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-fire-idle2.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-fire-idle2-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-fire-idle2-per-robot-fi-vc.tsv") && pr.contains("pc-fire-idle2-per-robot-fi-vaa.tsv"), "results PR lists arm fi");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}sfiq$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1sfiqfi.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("  stop: skips 60 over 24\n") && queue.contains("  stop: skips 60 over 24 arms fi"), "skip limits");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-fire-idle2.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(3, robots, "three robots");
        assertEquals(List.of("shd.fire-idle=1 cx.mini.Cigaret 1.31", "shd.fire-idle=1 gh.GrubbmGrb 1.2.4", "shd.fire-idle=1 pedersen.Hubris 2.4"), Files.readAllLines(Path.of("plans/fidle2-fi-lines.txt")));
        assertEquals(List.of("cx.mini.Cigaret 1.31", "gh.GrubbmGrb 1.2.4", "pedersen.Hubris 2.4"), Files.readAllLines(Path.of("plans/fidle2-fire.txt")));
    }
}
