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

/** BENCH-621: the crossing shield with shield fire (and with idle aim) across the shield-listed robots, in two stages (plans/pc-cross-fire.queue). */
class PcCrossFirePlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-621")
    @DisplayName("pc-cross-fire: 112 robots on 6 seeds, a fixed pick rule, stage 2 on 24 fresh seeds v c and v A/A, a fixed default rule that counts losers")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-cross-fire.queue"));
        String arms = Files.readString(Path.of("plans/pc-cross-fire.arms"));
        for (String a : List.of("c", "aa", "cf")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.4cxf1.jar") && !arms.contains("\nci | "), "arms name the jar prep builds, no idle-aim arm");
        for (String b : List.of("build-ablation.sh aa", "CONFIG=plans/crossfire-lines.txt CONFIG_SUFFIX=cx SHIELD_FIRE=plans/crossfire-fire.txt SHIELD_FIRE_SUFFIX=f1 bash ./build-ablation.sh cfglist,sfirelist &&",
                "test -f bisect/hadur117.Hadur_${V}cxf1.jar")) {
            assertTrue(queue.contains(b), "prep: " + b);
        }
        assertTrue(queue.contains("--set panel-cross-fire.txt --seeds 6 --seed-base 4650000 --arms plans/pc-cross-fire.arms --out ${W}-screen"), "stage 1");
        assertTrue(queue.contains("--set ${W}/stage2.txt --seeds 24 --seed-base 4660000 --arms plans/pc-cross-fire.arms --out ${W}-scan"), "stage 2 on fresh seeds");
        assertTrue(queue.contains("stage_select.py ${W}-screen/arms.tsv --panel panel-cross-fire.txt --direct panel-cross-fire-direct.txt --control c --arm cf --seeds 6 --min-lead 2.0 --min-wins 5 --all-lead 1.0 --max 12")
            && queue.contains("--direct panel-cross-fire-direct.txt"), "the pick rule");
        assertTrue(queue.contains("# Per-robot bank rule, fixed here") && queue.contains("# Default rule over the group, fixed here") && queue.contains("none behind both by 8.0 or more")
            && queue.contains("TimXJ"), "the header states both rules and counts the losers");
        assertTrue(queue.contains("hold_read.py ${W}-scan/arms.tsv --all-arms --conf 0.95 --min-lead 1.0 --max-skips 60"), "a rejected gain prints no, never HOLD");
        assertTrue(queue.contains("pooled_read.py ${W}-screen/arms.tsv --arm cf --control c --copy aa") && queue.contains("pooled_read.py ${W}/controls.tsv --arm cf"), "pooled and controls reads");
        assertTrue(queue.contains("host_level.py ${W}-scan --control c"), "the opponent's skipped turns are read by arm");
        assertTrue(queue.contains("c == 336") && queue.contains("if (n[a] < 22) exit 1") && queue.contains("want=$((3 * N))"), "count rules for both stages");
        long stops = queue.lines().filter(l -> l.equals("  stop: skips 60 over 24 arms cf")).count();
        assertEquals(2, stops, "the skip stop counts the form arms in stage 1 and in stage 2");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-cross-fire.queue", queue), "BENCH-245 timing rule");
        for (String after : List.of("prep", "livematch", "screen", "select", "scan", "read")) assertTrue(queue.contains("  after: " + after), "chain after " + after);
        assertTrue(queue.contains("open_results_pr.sh claude/pc-cross-fire-results") && queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));

        List<String> panel = rows("panel-cross-fire.txt");
        assertEquals(112, panel.size(), "90 low robots, six cloud-screen robots and 16 controls");
        List<String> direct = rows("panel-cross-fire-direct.txt");
        assertEquals(3, direct.size(), "the three cloud-screen leads");
        Set<String> names = new HashSet<>();
        for (String l : panel) assertTrue(names.add(l.substring(0, l.indexOf(" | "))), "no robot twice: " + l);
        Set<String> all = new HashSet<>(names);
        for (String l : direct) assertTrue(all.add(l.substring(0, l.indexOf(" | "))), "a direct robot is not also in stage 1: " + l);
        List<String> lines = rows("plans/crossfire-lines.txt");
        assertEquals(115, lines.size());
        for (String l : lines) assertTrue(l.startsWith("shd.cross=1 ") && all.contains(l.substring("shd.cross=1 ".length())), "a line for a card robot: " + l);
        assertEquals(all, new HashSet<>(rows("plans/crossfire-fire.txt")), "shield fire on the same robots");
        List<String> controls = rows("panel-cross-fire-controls.txt");
        assertEquals(16, controls.size());
        for (String c : controls) assertTrue(names.contains(c), "a control is on the panel: " + c);
        String table = Files.readString(Path.of("../hadur-robot/src/main/java/hadur117/ShieldTableData.java"));
        // The seven the PC read held (PR #2996) carry the line since the bank (four more from pc-new-form and Princess from pc-three-fire); every other card robot must still not.
        Set<String> banked = Set.of("sL300.Mozart life", "ary.Help 1.0", "cf.star.Star2 1.23", "cx.micro.Smoke 0.96", "whind.Constitution 0.7.1", "wiki.nano.RaikoNano 1.1", "zeze2.OperatorZeze 1.05",
            "amk.ChumbaMini 0.2", "dmp.micro.Aurora 1.41", "rz.GlowBlowMelee 1.4", "stelo.MatchupWS 1.2c", "cx.Princess 1.0");
        for (String n : all) assertEquals(banked.contains(n), table.contains("shd.cross=1 " + n + "\""), "the crossing shield line only on the banked robots: " + n);
    }
}
