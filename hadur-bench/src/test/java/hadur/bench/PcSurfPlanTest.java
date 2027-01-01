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

/** BENCH-620: per-robot switches on four live surfers in two stages, and Pris at master (plans/pc-surf.queue). */
class PcSurfPlanTest {

    private static List<String> rows(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream().filter(l -> !l.isBlank() && !l.startsWith("#")).collect(Collectors.toList());
    }

    @Test
    @Tag("BENCH-620")
    @DisplayName("pc-surf: four robots, 21 robot-switch cells, stage 1 on 16 seeds, the best two a robot to stage 2 on 48 fresh seeds v c and v A/A, Pris at master and copy, rule fixed in the header")
    void twoStageCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-surf.queue"));
        List<String> robots = rows("panel-surf.txt");
        assertEquals(4, robots.size(), "four robots");
        int cells = 0;
        for (String l : robots) {
            String name = l.substring(0, l.indexOf(" | "));
            String key = switch (name) {
                case "oog.mega.saguaro.Saguaro 1.1.4" -> "saguaro";
                case "jk.mega.DrussGT 4.0.0" -> "drussgt";
                case "frst.Incognito 1.1" -> "incognito";
                case "cz.libors.Ogi v1" -> "ogi";
                default -> throw new AssertionError("unknown robot " + name);
            };
            List<String> arms = rows("plans/pc-surf-s1-" + key + ".arms");
            assertTrue(arms.get(0).startsWith("c | hadur117.Hadur 3.27.4 | "), "master first: " + key);
            assertTrue(arms.size() >= 5 && arms.size() <= 7 && arms.stream().noneMatch(a -> a.startsWith("aa | ")), "4 to 6 switches, no A/A copy in stage 1: " + key);
            cells += arms.size() - 1;
            assertTrue(queue.contains("--seeds 16 --seed-base 4640000 --arms plans/pc-surf-s1-" + key + ".arms"), "16 seeds from 4640000");
            assertTrue(queue.contains("s2" + key + " | (if [ -s ${W}/" + key + "-s2.arms ]; then cp ${W}/" + key + "-s2.arms ${W}/" + key + "-s2run.arms; else cp plans/pc-surf-ctl.arms ${W}/" + key + "-s2run.arms; fi) && ./bench-top20.sh ${C} ${P} --set ${W}/" + key + ".set --seeds 48 --seed-base 4650000 --arms ${W}/" + key + "-s2run.arms --out ${W}-s2-" + key), "stage 2 of " + key + " on fresh seeds, master and copy alone when no switch is picked");
            assertTrue(queue.contains("room_select.py ${W}-s1-" + key + "/arms.tsv --arms plans/pc-surf-s1-" + key + ".arms --control c --seeds 16 --min-pairs 14 --min-lead 0.5 --take 2 --out-arms ${W}/" + key + "-s2.arms"), "the selection rule is fixed in the card");
        }
        assertEquals(21, cells, "robot-switch cells");
        List<String> ctl = rows("plans/pc-surf-ctl.arms");
        assertEquals(List.of("c | hadur117.Hadur 3.27.4 | bisect/hadur117.Hadur_3.27.4.jar", "aa | hadur117.Hadur 3.27.4aa | bisect/hadur117.Hadur_3.27.4aa.jar"), ctl, "a robot with no pick still gets master and its copy on 48 seeds");
        assertTrue(queue.contains("room_select.py --count ${W}-s2-$r/arms.tsv --arms plans/pc-surf-ctl.arms --seeds 48 --min-ok 44") && queue.contains("multiarm.py ${W}-s2-$r/arms.tsv --require-aa --battle-sd 4 --out ${OUT}/pc-surf-$r-hold.md"), "a no-pick robot's master and copy read is counted and reported");
        assertTrue(queue.contains("--set panel-surf-pris.txt --seeds 12 --seed-base 4660000 --arms plans/pc-surf-pris.arms"), "Pris at master and copy, 12 seeds");
        assertTrue(queue.contains("# Selection rule, fixed here") && queue.contains("# Bank rule, fixed here for at most 8 tests") && queue.contains("two-sided 99% Student t"), "the header states both rules");
        assertTrue(queue.contains("hold_read.py ${W}-s2-$r/arms.tsv --all-arms --conf 0.99 --min-lead 1.0 --max-skips 60 --control c --copy aa"), "the read prints both low ends and the skips bar");
        assertTrue(queue.contains("room_select.py --count ${W}-s2-$r/arms.tsv --arms ${W}/$r-s2.arms --seeds 48 --min-ok 44"), "count check");
        assertTrue(queue.contains("over 24 arms c aa ?asf1") && queue.contains("tools/verdict.py ${OUT}/pc-surf-$r-hold.md ${OUT}/pc-surf-$r-host.md"), "stage-2 skip rule watches every switch arm it may hold, and a switch the host check rejects is no HOLD");
        assertTrue(queue.contains("host_level.py ${W}-s2-$r --control c"), "the opponent's skipped turns are read by arm");
        assertTrue(queue.contains("stop: skips 60 over 24 arms c aa") && !queue.contains("over 24 arms ac"), "stage-2 skip rule names arms every stage-2 file has");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-surf.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("  after: prep") && queue.contains("  after: pris") && queue.contains("open_results_pr.sh claude/pc-surf-results"));
        assertTrue(queue.contains("set ALERT = lgriffin") && queue.contains("Why it should win"));
    }
}
