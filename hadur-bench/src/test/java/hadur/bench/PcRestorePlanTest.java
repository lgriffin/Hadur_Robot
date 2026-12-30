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

/** BENCH-656: the rewrite's settings on the robots that had older lines, one stage (plans/pc-restore.queue). Draft: settings are PLACEHOLDER. */
class PcRestorePlanTest {

    @Test
    @Tag("BENCH-656")
    @DisplayName("pc-restore: each robot plays its form's settings v c and A/A on 4 seeds, groups are read, and prep refuses placeholder settings")
    void restoreCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-restore.queue"));
        String arms = Files.readString(Path.of("plans/pc-restore.arms"));
        for (String a : List.of("c", "aa", "n")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("\nn | hadur117.Hadur 3.27.3n | bisect/hadur117.Hadur_3.27.3n.jar"));
        assertTrue(queue.contains("--set panel-restore.txt --seeds 4 --seed-base 5000000 --arms plans/pc-restore.arms"), "one stage of 4 fresh seeds");
        assertTrue(queue.contains("restore_cfg.py panel-restore.txt plans/pc-restore.settings") && queue.contains("would be dropped"), "prep builds the arm and fails on a dropped line or a placeholder");
        assertTrue(queue.contains("stop: skips 80 over 200 arms c aa n"), "skip stop");
        assertTrue(queue.contains("group_read.py ${W}-scan/arms.tsv panel-restore.txt --arm n --control c --copy aa --max-skip-rise 5") && queue.contains("host_level.py ${W}-scan --control c"), "group read and the host level");
        assertTrue(queue.contains("if (n[a] < 3) exit 1") && queue.contains("want=$((3 * N))"), "3 of 4 battles a cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-restore.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-restore-results") && queue.contains("set ALERT = lgriffin") && queue.contains("Why it could win") && queue.contains("cap 6 h"));

        List<String> rows = Files.readAllLines(Path.of("panel-restore.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
        for (String r : rows) assertTrue(r.matches(".* \\| restore-(mover|pair|pairpower) \\| \\S+\\.jar"), "row " + r);
        assertTrue(queue.contains("watch: field=" + rows.size() + "\n"), "the watch field is the robot count; edit it when a robot is added");
        String settings = Files.readString(Path.of("plans/pc-restore.settings"));
        for (String f : List.of("mover", "pair", "pairpower")) assertTrue(settings.contains("\n" + f + " = "), "settings of " + f);
    }
}
