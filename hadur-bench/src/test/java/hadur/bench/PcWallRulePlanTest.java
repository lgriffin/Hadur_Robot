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

/** BENCH-669: the path mover's wall rule as one group switch, read on the PC in two stages (plans/pc-wall-rule.queue). */
class PcWallRulePlanTest {

    private static long role(List<String> panel, String role) {
        return panel.stream().filter(l -> l.split(" \\| ")[1].equals(role)).count();
    }

    @Test
    @Tag("BENCH-669")
    @DisplayName("pc-wall-rule: 101 robots under 90 and 30 ordinary ones, lines made from master, a pooled first stage and a fresh second stage")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-wall-rule.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-wall-rule.arms"));
        for (String a : List.of("c", "aa", "wr")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3wr.jar") && arms.contains("bisect/hadur117.Hadur_3.27.3aa.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("grep -q \"MOV_SEARCH\" ../hadur-core/src/main/java/hadur117/core/shieldmode/Knob.java"), "prep needs the switch on master");
        assertTrue(queue.contains("python3 tools/wall_rule.py cfg panel-wall-rule.txt ${W}/wr.cfg && ") && queue.contains("CONFIG=$(pwd)/${W}/wr.cfg CONFIG_SUFFIX=wr") && queue.contains("! grep -q \"would be dropped\" ${W}/build-wr.log"), "the arm is made from master's own settings");
        assertTrue(queue.contains("--set ${W}/scan.txt --seeds 16 --seed-base 5420000") && queue.contains("--set ${W}/ordinary.txt --seeds 8 --seed-base 5420000") && queue.contains("--set ${W}/doubt.txt --seeds 24 --seed-base 5421000"), "two stages on separate seeds");
        assertTrue(queue.contains("fault_check.py ${W}-scan") && queue.contains("fault_check.py ${W}-ordinary") && queue.contains("fault_check.py ${W}-doubt"), "a fault stops the read");
        assertTrue(queue.contains("if (n[a] < 14) exit 1") && queue.contains("if (n[a] < 7) exit 1") && queue.contains("if (n[a] < 22) exit 1"), "the count rules");
        assertTrue(queue.contains("wall_rule.py read ${W}/stage1.tsv panel-wall-rule.txt --stage2 ${W}-doubt/arms.tsv --host"), "the written rule is applied");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-wall-rule.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "ordinary", "pick", "doubt", "read")) assertTrue(queue.contains("  after: " + after + "\n"), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-wall-rule-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));

        List<String> panel = Files.readAllLines(Path.of("panel-wall-rule.txt")).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
        assertEquals(96, role(panel, "strong"));
        assertEquals(5, role(panel, "picked"));
        assertEquals(30, role(panel, "ordinary"));
        assertEquals(panel.size(), panel.stream().distinct().count(), "a robot once");
        assertTrue(queue.contains("watch: field=" + (role(panel, "strong") + role(panel, "picked")) + "\n") && queue.contains("watch: field=" + role(panel, "ordinary") + "\n"), "each step watches its own part of the panel");
    }
}
