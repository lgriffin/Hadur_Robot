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

/** BENCH-624: the crossing shield with shield fire on CigaretBH and Princess at the live and the half turn time (plans/pc-three-fire.queue). */
class PcThreeFirePlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-624")
    @DisplayName("pc-three-fire: c, A/A copy and cr on two robots at the live and the half turn time, 24 seeds, a fixed two-speed bank rule")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-three-fire.queue"));
        String arms = Files.readString(Path.of("plans/pc-three-fire.arms"));
        for (String a : List.of("c", "aa", "cr")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.1tcf3.jar"), "arms name the jar prep builds");
        assertTrue(queue.contains("CONFIG=plans/threefire-lines.txt CONFIG_SUFFIX=tc SHIELD_FIRE=plans/threefire-fire.txt SHIELD_FIRE_SUFFIX=f3 bash ./build-ablation.sh cfglist,sfirelist")
            && queue.contains("test -f bisect/hadur117.Hadur_${V}tcf3.jar") && queue.contains("build-ablation.sh aa"), "prep builds the arms from master");
        assertTrue(queue.contains("--cpu-constant live ${P} --set panel-three-fire-live.txt --seeds 24 --seed-base 4680000"), "live leg");
        assertTrue(queue.contains("--cpu-constant 1636206 ${P} --set panel-three-fire.txt --seeds 24 --seed-base 4681000"), "half leg");
        assertTrue(queue.contains("two_speed_read.py --live ${W}-live/arms.tsv --half ${W}-half/arms.tsv --arm cr"), "read");
        assertTrue(queue.contains("# Bank rule, fixed here") && queue.contains("set ALERT = lgriffin") && queue.contains("open_results_pr.sh claude/pc-three-fire-results"));
        assertTrue(!queue.contains("--cpu-constant 3272413"), "the card reads the live and the half turn time only");
        for (String after : List.of("prep", "live", "half", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertEquals(2, rows("panel-three-fire.txt").size());
        assertEquals(1, rows("panel-three-fire-live.txt").size());
        assertEquals(List.of("cx.CigaretBH 1.03", "cx.Princess 1.0"), rows("plans/threefire-fire.txt"));
        assertEquals(List.of("shd.cross=1 cx.Princess 1.0"), rows("plans/threefire-lines.txt"));
    }
}
