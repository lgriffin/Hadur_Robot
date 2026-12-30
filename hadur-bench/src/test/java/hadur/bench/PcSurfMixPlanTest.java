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

/** BENCH-654: nine own-surf settings together on every robot whose line lost a key, one stage on 8 seeds, pooled read (plans/pc-surf-mix.queue). */
class PcSurfMixPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-654")
    @DisplayName("pc-surf-mix: the nine-setting mix on every panel robot, 8 seeds v c and v A/A, own lines kept, a pooled read against both controls")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-surf-mix.queue"));
        String arms = Files.readString(Path.of("plans/pc-surf-mix.arms"));
        for (String a : List.of("c", "aa", "mx")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3mx.jar"), "arms file names the jar prep builds");
        assertTrue(queue.contains("--set panel-surf-mix.txt --seeds 8 --seed-base 4990000 --arms plans/pc-surf-mix.arms --out ${W}-scan"), "8 fresh seeds");
        assertTrue(queue.contains("CONFIG=plans/surf-mix-lines.txt CONFIG_SUFFIX=mx bash ./build-ablation.sh cfglist") && queue.contains("test -f bisect/hadur117.Hadur_${V}mx.jar"), "prep builds the mix jar");
        assertTrue(queue.contains("./fetch-opponents.sh --set panel-surf-mix.txt"), "prep fetches the panel");
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("host_level.py ${W}-scan --control c"), "pooled read against both controls");
        assertTrue(queue.contains("pooled_read.py ${W}-scan/arms.tsv --arm mx --control c --copy aa --min-pairs 6 --lose 2.0 --out ${OUT}/pc-surf-mix-pooled.md"), "the pooled rule is read");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --arm mx --control c --copy aa --max-skips 80 --out ${OUT}/pc-surf-mix-hold.md"), "per-robot low ends are read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-surf-mix.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-surf-mix-results"));
        assertEquals(1, queue.split("  stop: skips 80 over 100 arms mx", -1).length - 1, "a skip stop on the mix arm alone");
        assertTrue(queue.contains("Why it could win, and the odds") && queue.contains("set ALERT = lgriffin"));
        assertTrue(queue.contains("if (n[a] < 7) exit 1") && queue.contains("want=$((3 * N))"), "7 of 8 battles in each cell");

        List<String> mix = List.of("mov.dist-min=500", "mov.dist-max=800", "mov.wall-stick=120", "mov.decay=2.4", "mov.flat-at=8", "mov.close-cost=1.8", "mov.view-learn=1.5", "mov.wall-view=150", "mov.orbit-lead=15");
        List<String> panel = rows("panel-surf-mix.txt");
        List<String> lines = rows("plans/surf-mix-lines.txt");
        assertEquals(353, panel.size(), "the panel");
        assertEquals(panel.size(), lines.size(), "one line a robot");
        for (String p : panel) {
            String name = p.substring(0, p.indexOf(" | "));
            String line = lines.stream().filter(x -> x.endsWith(" " + name)).findFirst().orElse("");
            assertTrue(!line.isEmpty(), "line for " + name);
            List<String> kept = List.of(line.substring(0, line.indexOf(' ')).split(","));
            List<String> want = mix.stream().filter(k -> !(name.equals("abc.Shadow 3.83c") && k.startsWith("mov.flat-at="))
                    && !((name.equals("krzysiek.robbo2.Robbo 1.0.0") || name.equals("gf.Centaur.Centaur 0.6.7")) && k.startsWith("mov.dist-"))).collect(Collectors.toList());
            assertEquals(want, kept, "settings on " + name);
        }
    }
}
