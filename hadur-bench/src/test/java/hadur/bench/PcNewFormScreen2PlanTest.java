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

/** BENCH-629: the second pass of the new-form screen, on the robots the first pass left behind (plans/pc-new-form-screen2.queue). */
class PcNewFormScreen2PlanTest {

    @Test
    @Tag("BENCH-629")
    @DisplayName("pc-new-form-screen2: stops without the first card's table, 6 fresh seeds stage 1 with a 5-of-6 pick rule, stage 2 on 24 fresh seeds v c and v A/A")
    void secondPassIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-new-form-screen2.queue"));
        String first = Files.readString(Path.of("plans/pc-new-form-screen.queue"));
        assertTrue(queue.contains("tools/screen2_set.py ${OUT}/pc-new-form-screen-stage1.tsv --panel panel-new-form-screen.txt --floor -8 --out ${W}/stage1.txt && test -s ${W}/stage1.txt"), "reads the first card's table and stops before building");
        assertTrue(queue.indexOf("screen2_set.py") < queue.indexOf("mvn -q -DskipTests package"), "the guard runs before the build");
        assertTrue(queue.contains("--set ${W}/stage1.txt --seeds 6 --seed-base 4750000 --arms plans/pc-new-form-screen1.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("--set ${W}/stage2.txt --seeds 24 --seed-base 4751000 --arms plans/pc-new-form-screen.arms --out ${W}-scan"), "stage 2 on fresh seeds");
        assertTrue(queue.contains("stage_select.py ${W}-screen/arms.tsv --panel ${W}/stage1.txt --control c --arm nf --seeds 6 --min-lead 1.0 --min-wins 5 --all-lead 99 --max 30"), "the pick rule");
        assertTrue(first.contains("--seed-base 4710000") && first.contains("--seed-base 4711000") && !first.contains("4750000") && !first.contains("4751000"), "seeds differ from the first card");
        assertTrue(queue.contains("# Per-robot bank rule, fixed here") && queue.contains("hold_read.py ${W}-scan/arms.tsv --all-arms --conf 0.95 --min-lead 1.0 --max-skips 60"), "the bank rule");
        assertTrue(queue.contains("host_level.py ${W}-scan --control c") && queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "count rule and host read");
        assertEquals(1, queue.lines().filter(l -> l.equals("  stop: skips 60 over 24 arms nf")).count(), "the skip stop counts the new form arm");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-new-form-screen2.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-new-form-screen2-results") && queue.contains("set ALERT = lgriffin"));
        assertTrue(!queue.contains("pc-new-form-screen-livematch") && !queue.contains("work/pc-new-form-screen ") && !queue.contains("/pc-new-form-screen-hold"), "no output of the first card is reused");
    }
}
