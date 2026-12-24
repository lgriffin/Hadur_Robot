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

/** BENCH-499: shield pre-aim on GrubbmGrb and Vespa (plans/pc-preaim.queue): c, its A/A copy and one line arm on two robots. */
class PcPreAimPlanTest {

    @Test
    @Tag("BENCH-499")
    @DisplayName("pc-preaim: three arms, two robots x 24 seeds from 4290000, live-match first, per-robot reads v c and v A/A, a results PR")
    void preAimCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-preaim.queue"));
        String arms = Files.readString(Path.of("plans/pc-preaim.arms"));
        for (String a : List.of("c", "aa", "pa")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-preaim.txt --seeds 24 --seed-base 4290000 --arms plans/pc-preaim.arms"));
        assertTrue(queue.contains("for a in pa") && queue.contains("plans/preaim-$a-lines.txt") && queue.contains("CONFIG_SUFFIX=q$a"));
        assertTrue(queue.contains("SHD_PRE_AIM(\"shd.pre-aim\"") && Files.exists(Path.of("../hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java")), "prep checks master has SHIELD-58");
        assertTrue(queue.contains("n[$1 \"|\" $p]++") && queue.contains("split(\"c aa pa\", A, \" \")") && queue.contains("split(\"gh.GrubbmGrb 1.2.4|robar.nano.Vespa 0.95\", R, \"|\")") && queue.contains("< 22) exit 1"), "read gate: 22 of 24 seeds an arm on each robot");
        assertTrue(queue.contains("! grep -qE 'shd.pre-aim[^ ]* (gh.GrubbmGrb 1.2.4|robar.nano.Vespa 0.95)'"), "prep stops only on a pre-aim line for these two robots");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("pc-preaim-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-preaim.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-preaim-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-preaim-per-robot-pa-vc.tsv") && pr.contains("pc-preaim-per-robot-pa-vaa.tsv"), "results PR lists arm pa");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}q$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1qpa.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("  stop: skips 60 over 24\n") && queue.contains("  stop: skips 60 over 24 arms pa"), "skip limits");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-preaim.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(2, robots, "two robots");
        List<String> lines = Files.readAllLines(Path.of("plans/preaim-pa-lines.txt"));
        assertEquals(List.of("shd.pre-aim=2,shd.edge=0.5 gh.GrubbmGrb 1.2.4", "shd.pre-aim=3,shd.edge=0.5 robar.nano.Vespa 0.95"), lines);
    }
}
