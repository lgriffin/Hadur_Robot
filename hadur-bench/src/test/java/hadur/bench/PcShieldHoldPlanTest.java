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

/** BENCH-370: the shield hold read (plans/pc-shield-hold.queue): master alone on the shield robots at three CPU constants, same seeds. */
class PcShieldHoldPlanTest {

    @Test
    @Tag("BENCH-370")
    @DisplayName("pc-shield-hold: master on the shield panel at three CPU constants, same seeds, a held-share read, a results PR")
    void shieldHoldCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-shield-hold.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        long panel = Files.readAllLines(Path.of("panel-shield-hold.txt")).stream()
            .filter(l -> !l.startsWith("#") && l.contains(" | ")).count();
        for (String step : List.of("pin", "mid", "tight")) {
            assertTrue(queue.contains("\n" + step + " | ./bench-top20.sh ${C} --cpu-constant "), step);
        }
        assertEquals(3, queue.split("--seeds 6 --seed-base 770000 --arms plans/pc-shield-hold.arms", -1).length - 1, "same seeds at each constant");
        assertTrue(queue.contains("--cpu-constant 3272413") && queue.contains("--cpu-constant 2660000") && queue.contains("--cpu-constant 1500000"));
        assertEquals(3, queue.split("watch: field=" + panel + "\n", -1).length - 1, "the watch counts the panel's robots");
        assertTrue(queue.contains("tools/shield_hold.py ${OUT}/pc-shield-hold.tsv pin=${W}-pin/arms.tsv mid=${W}-mid/arms.tsv tight=${W}-tight/arms.tsv"));
        assertTrue(queue.contains("aajar | ") && queue.contains("build-ablation.sh aa"), "the A/A jar is built");
        assertEquals(2, Files.readAllLines(Path.of("plans/pc-shield-hold.arms")).stream().filter(l -> l.contains(" | ")).count(), "a multi-arm run needs two arms");
        assertTrue(queue.contains("livematch | ./bench-top20.sh ${C} --cpu-constant live ${P}") && queue.contains("tools/live_match.py"), "the live-match check runs at live");
        for (String step : List.of("pin", "mid", "tight")) assertTrue(queue.contains("stop: dead 8") && queue.contains("\n  after: " + (step.equals("pin") ? "aajar" : step.equals("mid") ? "pin" : "mid") + "\n"), step + " waits");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-shield-hold-results"));
        assertTrue(queue.contains("--arm aa") && queue.contains("pc-shield-hold-aa.tsv ${OUT}/pc-shield-hold-aa.md"), "the A/A noise floor is read and published");
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
