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

/** BENCH-625: the new shield form on three robots (plans/pc-new-form.queue): c, its A/A copy and the line arm. */
class PcNewFormPlanTest {

    @Test
    @Tag("BENCH-625")
    @DisplayName("pc-new-form: three arms, three robots x 48 seeds from 4700000, live-match first, per-robot reads v c and v A/A, a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-new-form.queue"));
        String arms = Files.readString(Path.of("plans/pc-new-form.arms"));
        List<String> lineArms = List.of("nf");
        for (String a : List.of("c", "aa", "nf")) assertTrue(arms.contains("\n" + a + " | "), "arm " + a);
        assertTrue(queue.contains("--set panel-new-form.txt --seeds 48 --seed-base 4700000 --arms plans/pc-new-form.arms"));
        assertTrue(queue.contains("for a in nf") && queue.contains("SHIELD_ADD=plans/newform-add.txt SHIELD_FIRE=plans/newform-sf.txt") && queue.contains("CONFIG=plans/newform-$a-lines.txt") && queue.contains("build-ablation.sh slistadd,sfirelist,cfglist"));
        assertTrue(queue.contains("multiarm.py ${W}-scan/arms.tsv --require-aa") && queue.contains("arms-$a-vc.tsv") && queue.contains("arms-$a-vaa.tsv"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-new-form.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: livematch") && queue.contains("  after: scan") && queue.contains("  after: read"), "prep, scan, read, pr in a chain");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-new-form-results"));
        assertTrue(queue.contains("  stop: skips 60 over 24 arms nf"), "a skip stop that counts the line arm alone");
        assertTrue(!queue.contains("  stop: skips 60 over 24\n"), "no skip stop that counts the control arms");
        String pr = queue.lines().filter(l -> l.startsWith("pr |")).findFirst().orElse("");
        for (String a : lineArms) assertTrue(pr.contains("pc-new-form-per-robot-" + a + "-vc.tsv") && pr.contains("pc-new-form-per-robot-" + a + "-vaa.tsv"), "results PR lists arm " + a);
        assertTrue(!pr.contains("pk5") && !pr.contains("pk7"), "no other card files in the results PR");
        assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}mtsfnf.jar"), "prep checks the jar its suffix builds");
        for (String a : lineArms) assertTrue(arms.contains("bisect/hadur117.Hadur_3.27.3mtsfnf.jar"), "arms file names the jar prep builds for " + a);
        assertTrue(queue.contains("--set panel-new-form-cs.txt --seeds 48 --seed-base 4701000 --arms plans/pc-new-form-cs.arms") && queue.contains("CONFIG=plans/newform-cs-lines.txt CONFIG_SUFFIX=cs") && queue.contains("  stop: skips 60 over 24 arms cs") && queue.contains("  after: readcs"), "the close-fire read");
        assertEquals(2, Files.readAllLines(Path.of("plans/newform-cs-lines.txt")).stream().filter(l -> l.startsWith("shd.close-fire=80,shd.stay=2000 ")).count());
        assertTrue(Files.readString(Path.of("plans/pc-new-form-cs.arms")).contains("bisect/hadur117.Hadur_3.27.3cs.jar"));
        assertTrue(queue.contains("--set panel-new-form-x.txt --seeds 48 --seed-base 4702000 --arms plans/pc-new-form-x.arms") && queue.contains("SHIELD_FIRE=plans/newform-x-sf.txt SHIELD_FIRE_SUFFIX=xs CONFIG=plans/newform-x-lines.txt CONFIG_SUFFIX=xl bash ./build-ablation.sh sfirelist,cfglist") && queue.contains("  stop: skips 60 over 24 arms xf") && queue.contains("hold_read.py ${W}-x/arms.tsv --arm xf") && queue.contains("  after: scanx") && queue.contains("  after: readx") && pr.contains("pc-new-form-x-hold.md"), "own-form arm xf");
        assertTrue(Files.readString(Path.of("plans/pc-new-form-x.arms")).contains("bisect/hadur117.Hadur_3.27.3xsxl.jar"), "arms file names the jar prep builds for xf");
        List<String> xl = Files.readAllLines(Path.of("plans/newform-x-lines.txt"));
        List<String> xs = Files.readAllLines(Path.of("plans/newform-x-sf.txt"));
        String xpanel = Files.readString(Path.of("panel-new-form-x.txt"));
        assertEquals(6, xl.size());
        for (String l : xl) {
            String robot = l.substring(l.indexOf(' ') + 1);
            assertTrue(xs.contains(robot) && xpanel.contains("\n" + robot + " | "), "xf lists and panel carry " + robot);
        }
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long robots = Files.readString(Path.of("panel-new-form.txt")).lines().filter(l -> !l.isBlank() && !l.startsWith("#")).count();
        assertEquals(4, robots, "four robots");
        List<String> lines = new java.util.ArrayList<>(Files.readAllLines(Path.of("plans/newform-nf-lines.txt")));
        assertEquals(4, lines.stream().filter(l -> l.startsWith("shd.cross=1,mov.ref=0,mov.ref-aim=0 ")).count(), "a config line a robot");
        for (String f : List.of("plans/newform-add.txt", "plans/newform-sf.txt")) for (String l : Files.readAllLines(Path.of(f))) lines.add("list " + l);
        assertTrue(queue.contains("if (n[a] < 44) exit 1") && queue.contains("c == 12"), "the read needs 44 of 48 battles in each arm and robot cell");
        assertTrue(queue.contains("pc-new-form-skips.txt") && queue.contains("(limit 60: %s)") && pr.contains("pc-new-form-skips.txt"), "the read prints skips by arm against the limit of 60 into the results PR");
        String panel = Files.readString(Path.of("panel-new-form.txt"));
        for (String l : lines) assertTrue(panel.contains("\n" + l.substring(l.indexOf(' ') + 1) + " | "), "panel carries " + l);
    }
}
