package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-652: one forced duel gun on each robot of a short list, one stage (plans/pc-gun-force-short.queue). */
class PcGunForceShortPlanTest {

    @Test
    @Tag("BENCH-652")
    @DisplayName("pc-gun-force-short: each listed robot plays its forced gun v c and A/A on 24 seeds, both low ends and the host check are read")
    void shortCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-gun-force-short.queue"));
        String arms = Files.readString(Path.of("plans/pc-gun-force-short.arms"));
        for (String a : List.of("c", "aa", "g")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("\ng | hadur117.Hadur 3.27.3g | bisect/hadur117.Hadur_3.27.3g.jar"));
        assertTrue(queue.contains("--set panel-gun-force-short.txt --seeds 24 --seed-base 4995000 --arms plans/pc-gun-force-short.arms"), "one stage of 24 fresh seeds");
        assertTrue(queue.contains("gun_cfg.py panel-gun-force-short.txt") && queue.contains("would be dropped"), "prep builds the forced arm and fails on a dropped line");
        assertTrue(queue.contains("stop: skips 80 over 24 arms c aa g"), "skip stop");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm g --control c --copy aa --max-skips 80") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends and the host level");
        assertTrue(queue.contains("verdict.py ${OUT}/pc-gun-force-short-hold.md ${OUT}/pc-gun-force-short-host.md"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles a cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-gun-force-short.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-gun-force-short-results") && queue.contains("set ALERT = lgriffin") && queue.contains("Why it could win"));

        List<String> rows = Files.readAllLines(Path.of("panel-gun-force-short.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
        assertTrue(rows.size() >= 1, "at least one robot");
        for (String r : rows) assertTrue(r.matches(".* \\| gun-force-[123] \\| \\S+\\.jar"), "row " + r);
        assertTrue(queue.contains("watch: field=" + rows.size() + "\n"), "the watch field is the robot count; edit it when a robot is added");
    }
}
