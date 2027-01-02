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

/** BENCH-679: the robots that fell since 3.27.3, master against the live release and its copy on 24 seeds (plans/pc-losses-jan2.queue). */
class PcLossesJan2PlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-679")
    @DisplayName("pc-losses-jan2: live, its copy and master on 24 seeds of the fallen panel, losses read with both high ends, nothing banked")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-losses-jan2.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-losses-jan2.arms"));
        for (String a : List.of("c", "aa", "m")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("bash tools/aps10_jars.sh bisect/losses-jan2 &&") && arms.contains("bisect/losses-jan2/hadur117.Hadur_3.27.3m.jar"), "the arms are the jars prep builds");
        assertTrue(Files.readString(Path.of("tools/aps10_jars.sh")).contains("D=bisect/aps10\n[ $# -eq 0 ] || D=$1"), "check 10 keeps its folder");
        assertTrue(queue.contains("--set panel-losses-jan2.txt --seeds 24 --seed-base 5900000 --arms plans/pc-losses-jan2.arms --out ${W}-scan"), "24 fresh seeds");
        try (var plans = Files.list(Path.of("plans"))) {
            for (Path other : plans.filter(p -> p.toString().endsWith(".queue") && !p.endsWith("pc-losses-jan2.queue")).collect(Collectors.toList())) {
                var m = java.util.regex.Pattern.compile("--seed-base (\\d+)").matcher(Files.readString(other));
                while (m.find()) assertTrue(Math.abs(Long.parseLong(m.group(1)) - 5900000L) > 1000, "seeds shared with " + other);
            }
        }
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm m --control c --copy aa --losers"), "losses against both");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-losses-jan2.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("nothing is banked") && queue.contains("It is not an APS check") && queue.contains("set ALERT = lgriffin"));

        List<String> panel = rows("panel-losses-jan2.txt");
        assertTrue(queue.contains("watch: field=" + panel.size() + "\n"), "the scan step watches the panel's size");
        assertEquals(panel.size(), panel.stream().map(l -> l.substring(0, l.indexOf(" | "))).distinct().count(), "each robot once");
        List<String> list = rows("plans/pc-run-list.txt");
        assertTrue(list.indexOf("pc-wall-rule") < list.indexOf("pc-losses-jan2"), "after pc-wall-rule");
    }
}
