package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-664: per-robot path-mover lines on strong robots, one stage on 24 seeds (plans/pc-strong.queue). */
class PcStrongPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-664")
    @DisplayName("pc-strong: one line a robot from plans/strong-lines.txt on 24 seeds v c and v A/A, a skip stop on the line arm, the 95% low ends read against both controls")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-strong.queue"));
        String arms = "\n" + Files.readString(Path.of("plans/pc-strong.arms"));
        for (String a : List.of("c", "aa", "sl")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3st.jar") && arms.contains("bisect/hadur117.Hadur_3.27.3aa.jar"), "arms file names the jars prep builds");
        assertTrue(queue.contains("CONFIG=plans/strong-lines.txt CONFIG_SUFFIX=s COPY_LIST=plans/strong-copies.txt COPY_SUFFIX=t bash ./build-ablation.sh cfglist,copylist > ${W}/build-sl.log 2>&1 && ! grep -q \"would be dropped\" ${W}/build-sl.log && test -f bisect/hadur117.Hadur_${V}st.jar"), "prep builds the line jar and stops on a key the code does not know");
        assertTrue(queue.contains("grep -q \"MOV_BANK\"") && queue.contains("test -f ../hadur-core/src/main/java/hadur117/core/move/PathMover.java"), "prep stops if the mover or the table is not in the committed code");
        assertTrue(queue.contains("--set panel-strong.txt --seeds 24 --seed-base 5300000 --arms plans/pc-strong.arms --out ${W}-scan"), "24 fresh seeds");
        assertTrue(queue.contains("read | python3 tools/fault_check.py ${W}-scan && "), "a fault stops the read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm sl --control c --copy aa --max-skips 60 --out ${OUT}/pc-strong-hold.md") && queue.contains("host_level.py ${W}-scan --control c"), "both low ends are read");
        assertTrue(queue.contains("python3 tools/verdict.py ${OUT}/pc-strong-hold.md ${OUT}/pc-strong-host.md && "), "a HOLD the host check rejected is published as NOT COUNTED");
        assertTrue(queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "22 of 24 battles in each cell");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-strong.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "gaff", "solo", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(2, queue.split("  stop: skips 60 over 24 arms sl\n", -1).length - 1, "a skip stop on the line arm alone, in each step");
        assertTrue(!queue.contains("mov.crowd-cap="), "no crowd cap");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-strong-results") && queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));

        List<String> first = rows("panel-strong.txt");
        List<String> second = rows("panel-strong-gaff.txt");
        List<String> solo = rows("panel-strong-solo.txt");
        List<String> panel = new java.util.ArrayList<>(first);
        panel.addAll(second);
        panel.addAll(solo);
        assertTrue(queue.contains("--set panel-strong-solo.txt --seeds 24 --seed-base 5302000 --arms plans/pc-strong.arms --out ${W}-solo") && queue.contains("fault_check.py ${W}-solo") && queue.contains("hold_read.py ${W}-solo/arms.tsv --arm sl --control c --copy aa --max-skips 60"), "the solo step on 24 seeds, read like the first");
        List<String> lines = rows("plans/strong-lines.txt");
        assertEquals(lines.size(), panel.size(), "one line a robot over all steps");
        List<String> group = rows("plans/strong-group-lines.txt");
        assertEquals(second.size(), group.size(), "one group line a second-step robot");
        for (String l : second) {
            String name = l.substring(0, l.indexOf(" | "));
            assertTrue(group.stream().anyMatch(x -> x.endsWith(" " + name)), "group line for " + name);
        }
        for (String c : rows("plans/strong-copies.txt")) assertTrue(panel.stream().anyMatch(p -> c.endsWith(" " + p.substring(0, p.indexOf(" | ")))), "a copy line names a panel robot: " + c);
        assertTrue(queue.contains("COPY_LIST=plans/strong-copies.txt COPY_SUFFIX=t bash ./build-ablation.sh cfglist,copylist") && queue.contains("CONFIG=plans/strong-group-lines.txt CONFIG_SUFFIX=sg bash ./build-ablation.sh cfglist"), "prep builds the copies into the line arm and the group arm");
        String garms = "\n" + Files.readString(Path.of("plans/pc-strong-gaff.arms"));
        for (String a : List.of("c", "aa", "sl", "sg")) assertTrue(garms.contains("\n" + a + " | "), "second-step arm " + a);
        assertTrue(queue.contains("--set panel-strong-gaff.txt --seeds 24 --seed-base 5301000 --arms plans/pc-strong-gaff.arms --out ${W}-gaff") && queue.contains("  watch: field=" + second.size() + "\n"), "second step on 24 seeds");
        assertTrue(queue.contains("--arm sl --control sg --copy aa"), "the line is read against the group setting");
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        assertTrue(queue.contains("  watch: field=" + first.size() + "\n"), "the scan's field is the panel size");
        for (String l : panel) {
            String name = l.substring(0, l.indexOf(" | "));
            assertTrue(lines.stream().anyMatch(x -> x.endsWith(" " + name)), "line for " + name);
        }
        for (String x : lines) {
            List<String> keys = List.of(x.substring(0, x.indexOf(' ')).split(","));
            boolean mover = keys.containsAll(List.of("mov.engine=2", "mov.heat-wave=4", "mov.shape=1", "mov.shape-far=560"));
            boolean crowd = keys.contains("mov.engine=1");
            assertTrue(keys.contains("mov.bank=1") && (mover || crowd), "every line carries the fitted table and the path mover or the crowd: " + x);
            assertTrue(keys.stream().noneMatch(k -> k.startsWith("mov.crowd-cap=")), "no crowd cap: " + x);
        }
        for (String other : List.of("panel-dodge.txt", "panel-dodge-wide.txt")) {
            if (!Files.exists(Path.of(other))) continue;
            List<String> o = rows(other).stream().map(r -> r.split("\\|")[0].trim()).toList();
            for (String l : panel) {
                String name = l.split("\\|")[0].trim();
                // pc-dodge (BENCH-661) has read; its robots may come here with another line. pc-dodge-wide is still to read.
                boolean known = other.equals("panel-dodge.txt") || (other.equals("panel-dodge-wide.txt") && name.equals("unarmedlad.nano.VirginSteele 2.2"));
                assertTrue(known || !o.contains(name), l + " is already on " + other);
            }
        }
    }
}
