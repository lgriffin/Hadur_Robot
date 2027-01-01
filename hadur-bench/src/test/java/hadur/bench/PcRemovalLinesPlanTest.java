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

/** BENCH-649: existing switches confirmed on the cloud on the removal build, one stage on 24 seeds (plans/pc-removal-lines.queue). */
class PcRemovalLinesPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-649")
    @DisplayName("pc-removal-lines: the confirmed robots on 24 seeds v c and v A/A, a skip stop on the line arm, the 95% low ends read against both controls")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-removal-lines.queue"));
        String arms = Files.readString(Path.of("plans/pc-removal-lines.arms"));
        for (String a : List.of("c", "aa", "ln")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4mtrl.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("--set panel-removal-lines.txt --seeds 24 --seed-base 4950000 --arms plans/pc-removal-lines.arms --out ${W}-scan"), "24 fresh seeds");
        assertTrue(queue.contains("SHIELD_ADD=plans/removal-ln-shield.txt CONFIG=plans/removal-ln-lines.txt CONFIG_SUFFIX=rl bash ./build-ablation.sh slistadd,cfglist") && queue.contains("test -f bisect/hadur117.Hadur_${V}mtrl.jar"), "prep builds and checks the line jar");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("host_level.py ${W}-scan --control c"));
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm ln --control c --copy aa --max-skips 60 --out ${OUT}/pc-removal-lines-hold.md"), "both low ends are read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-removal-lines.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-removal-lines-results"));
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms ln", -1).length - 1, "a skip stop on the line arm alone");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");

        List<String> panel = rows("panel-removal-lines.txt");
        List<String> lines = rows("plans/removal-ln-lines.txt");
        List<String> shield = rows("plans/removal-ln-shield.txt");
        assertEquals(lines.size(), panel.size(), "one line a robot");
        for (String l : panel) {
            String name = l.substring(0, l.indexOf(" | "));
            assertTrue(lines.stream().anyMatch(x -> x.endsWith(" " + name)), "line for " + name);
        }
        for (String s : shield) assertTrue(panel.stream().anyMatch(p -> p.startsWith(s + " | ")), "shield robot is on the panel: " + s);
    }
}
