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

/** BENCH-504: idle-path shield fire on Squirrel (plans/pc-squirrel-idle.queue): c, its A/A copy and one fire-and-line arm on one robot. */
class PcSquirrelIdlePlanTest {

    @Test
    @Tag("BENCH-504")
    @DisplayName("pc-squirrel-idle: three arms, one robot x 24 seeds from 4310000, live-match first, per-robot reads v c and v A/A, a results PR")
    void squirrelIdleCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-squirrel-idle.queue"));
        String arms = Files.readString(Path.of("plans/pc-squirrel-idle.arms"));
        for (String a : List.of("c", "aa", "si")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-squirrel-idle.txt --seeds 24 --seed-base 4310000 --arms plans/pc-squirrel-idle.arms"));
        assertTrue(queue.contains("for a in si; do SHIELD_FIRE=plans/sqidle-fire.txt CONFIG=plans/sqidle-$a-lines.txt CONFIG_SUFFIX=q$a bash ./build-ablation.sh sfirelist,cfglist"), "one jar puts Squirrel on the fire list and carries the line");
        assertTrue(queue.contains("grep -q 'SHD_FIRE_IDLE(\"shd.fire-idle\"'") && queue.contains("grep -q '\"bayen.nut.Squirrel 1.621\",' ../hadur-robot/src/main/java/hadur117/ShieldListData.java") && queue.contains("shieldFires") && queue.contains("! grep -qE 'shd.fire-idle[^ ]* bayen.nut.Squirrel( [^\"]*)?\"'"), "prep checks master has SHIELD-59 and has not banked the line");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("pc-squirrel-idle-skips.txt") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-squirrel-idle.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-squirrel-idle-results"));
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        assertTrue(pr.contains("pc-squirrel-idle-per-robot-si-vc.tsv") && pr.contains("pc-squirrel-idle-per-robot-si-vaa.tsv"), "results PR lists arm si");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}sfiq$a.jar"), "prep checks the jar its suffix builds");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1sfiqsi.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("  stop: skips 60 over 24\n") && queue.contains("  stop: skips 60 over 24 arms si"), "skip limits");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-squirrel-idle.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(1, robots, "one robot");
        assertEquals(List.of("shd.fire-idle=1 bayen.nut.Squirrel 1.621"), Files.readAllLines(Path.of("plans/sqidle-si-lines.txt")));
        assertEquals(List.of("bayen.nut.Squirrel 1.621"), Files.readAllLines(Path.of("plans/sqidle-fire.txt")));
    }
}
