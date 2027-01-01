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

/** BENCH-626: the new shield form on the shield-unlisted robots under 97, in two stages (plans/pc-new-form-screen.queue). */
class PcNewFormScreenPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-626")
    @DisplayName("pc-new-form-screen: one-seed stage 1 v c, a fixed pick rule, stage 2 on 24 fresh seeds v c and v A/A, lists on the same robots")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-new-form-screen.queue"));
        String arms = Files.readString(Path.of("plans/pc-new-form-screen.arms"));
        String arms1 = Files.readString(Path.of("plans/pc-new-form-screen1.arms"));
        for (String a : List.of("c", "aa", "nf")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        for (String a : List.of("c", "nf")) assertTrue(arms1.contains("\n" + a + " | "), "stage 1 arm " + a);
        assertTrue(!arms1.contains("\naa | "), "no copy in stage 1");
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4mtsfn2.jar") && arms1.contains("bisect/hadur117.Hadur_3.27.4mtsfn2.jar"), "arms name the jar prep builds");
        assertTrue(queue.contains("SHIELD_ADD=plans/newform2-add.txt SHIELD_FIRE=plans/newform2-sf.txt SHIELD_FIRE_SUFFIX=sf CONFIG=plans/newform2-nf-lines.txt CONFIG_SUFFIX=n2 bash ./build-ablation.sh slistadd,sfirelist,cfglist")
            && queue.contains("build-ablation.sh aa") && queue.contains("test -f bisect/hadur117.Hadur_${V}mtsfn2.jar"), "prep builds the arms from master");
        assertTrue(queue.contains("--set panel-new-form-screen.txt --seeds 1 --seed-base 4710000 --arms plans/pc-new-form-screen1.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("--set ${W}/stage2.txt --seeds 24 --seed-base 4711000 --arms plans/pc-new-form-screen.arms --out ${W}-scan"), "stage 2 on fresh seeds");
        assertTrue(queue.contains("stage_select.py ${W}-screen/arms.tsv --panel panel-new-form-screen.txt --control c --arm nf --seeds 1 --min-lead 3.0 --min-wins 1 --all-lead 99 --max 30"), "the pick rule");
        assertTrue(queue.contains("# Per-robot bank rule, fixed here") && queue.contains("hold_read.py ${W}-scan/arms.tsv --all-arms --conf 0.95 --min-lead 1.0 --max-skips 60"), "the bank rule");
        assertTrue(queue.contains("host_level.py ${W}-scan --control c") && queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "count rule and host read");
        assertEquals(1, queue.lines().filter(l -> l.equals("  stop: skips 60 over 24 arms nf")).count(), "the skip stop counts the new form arm");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-new-form-screen.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-new-form-screen-results") && queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));

        List<String> panel = rows("panel-new-form-screen.txt");
        Set<String> names = new HashSet<>();
        for (String l : panel) assertTrue(names.add(l.substring(0, l.indexOf(" | "))), "no robot twice: " + l);
        assertTrue(queue.contains("watch: field=" + panel.size()), "the stage 1 watch counts the panel");
        assertEquals(names, new HashSet<>(rows("plans/newform2-add.txt")), "shield list on the panel robots");
        assertEquals(names, new HashSet<>(rows("plans/newform2-sf.txt")), "shield fire on the panel robots");
        List<String> lines = rows("plans/newform2-nf-lines.txt");
        assertEquals(panel.size(), lines.size());
        for (String l : lines) assertTrue(l.startsWith("shd.cross=1 ") && names.contains(l.substring("shd.cross=1 ".length())), "a line for a panel robot: " + l);
        String table = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldListData.java"));
        // The three the PC read held (PR #3026) joined the list when they were banked, and FlowerBot left it again for the wall glide (PR #3516); every other panel robot must not be on it.
        Set<String> banked = Set.of("dev.kurtw.KurtBot 0.3", "demetrix.ForceMajeure 0.75", "hadur117.nano.Sanara 0.2", "grybgoofy.GoofyBot 0.10", "mld.jdc.nano.LittleBlackBook 1.0");
        for (String n : names) assertEquals(banked.contains(n), table.contains("\"" + n + "\""), "only the banked panel robots are on the shield list: " + n);
    }
}
