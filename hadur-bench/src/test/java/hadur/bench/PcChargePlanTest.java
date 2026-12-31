package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-666: the near drive as per-robot lines on 20 chargers, one stage on 24 seeds (plans/pc-charge.queue). */
class PcChargePlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-666")
    @DisplayName("pc-charge: one line a robot from plans/charge-lines.txt on 24 seeds v c and v A/A, a skip stop on the line arm, the 95% low ends read against both controls")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-charge.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-charge.arms"));
        for (String a : List.of("c", "aa", "nd")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3nd.jar") && arms.contains("bisect/hadur117.Hadur_3.27.3aa.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("CONFIG=plans/charge-lines.txt CONFIG_SUFFIX=nd bash ./build-ablation.sh cfglist > ${W}/build-nd.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-nd.log && test -f bisect/hadur117.Hadur_${V}nd.jar"), "prep builds the line jar and stops on a key the code does not know");
        assertTrue(queue.contains("grep -q \"MOV_BANK\"") && queue.contains("grep -q \"MOV_RAM_NEAR\"") && queue.contains("test -f ../hadur-core/src/main/java/hadur117/core/move/NearDrive.java"), "prep stops if the drive or the table is not in the committed code");
        assertTrue(queue.contains("--set panel-charge.txt --seeds 24 --seed-base 5370000 --arms plans/pc-charge.arms --out ${W}-scan"), "24 fresh seeds");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm nd --control c --copy aa --max-skips 60 --out ${OUT}/pc-charge-hold.md") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends are read");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-charge.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(1, queue.split("  stop: skips 60 over 24 arms nd\n", -1).length - 1, "a skip stop on the line arm alone");
        assertTrue(!queue.contains("mov.crowd-cap="), "no crowd cap");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-charge-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));

        List<String> panel = rows("panel-charge.txt");
        List<String> lines = rows("plans/charge-lines.txt");
        assertEquals(lines.size(), panel.size(), "one line a robot");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertTrue(queue.contains("  watch: field=" + panel.size() + "\n"), "the scan's field is the panel size");
        for (String l : panel) {
            String name = l.substring(0, l.indexOf(" | "));
            assertTrue(lines.stream().anyMatch(x -> x.endsWith(" " + name)), "line for " + name);
        }
        assertEquals(20, panel.size());
        assertTrue(queue.contains("tools/verdict.py ${OUT}/pc-charge-hold.md ${OUT}/pc-charge-host.md"), "a hold the host check rejects is not left as a hold");
        for (String x : lines) assertTrue(x.startsWith("mov.engine=2,mov.heat-wave=4,mov.shape=1,mov.shape-far=560,gun.span=3,mov.bank=1,mov.ram-near=120 "), "every line is the one tested: " + x);
        for (String out : List.of("wompi.Kowari", "kc.micro.rammer.MaxRisk", "mn.nano.perceptual.Impact", "maribo.FollowFire", "step.nanoPri")) assertTrue(panel.stream().noneMatch(l -> l.startsWith(out)), out + " read below master in every cloud run");
        Set<String> strong = rows("panel-strong.txt").stream().map(r -> r.split("\\|")[0].trim()).collect(Collectors.toSet());
        for (String l : panel) assertTrue(!strong.contains(l.split("\\|")[0].trim()), l + " is on pc-strong");
        // The robots shared with the two dodge cards are named in this card's header, with what happens to them.
        for (String other : List.of("panel-dodge.txt", "panel-dodge-wide.txt")) {
            for (String r : rows(other)) {
                String name = r.split("\\|")[0].trim();
                if (lines.stream().noneMatch(x -> x.endsWith(" " + name))) continue;
                String bare = name.substring(name.lastIndexOf('.', name.indexOf(' ')) + 1, name.indexOf(' '));
                assertTrue(queue.substring(0, queue.indexOf("set V = ")).contains(bare), name + " is on " + other + " and not named");
            }
        }
    }
}
