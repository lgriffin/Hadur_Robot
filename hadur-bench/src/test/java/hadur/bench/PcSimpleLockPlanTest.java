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

/** BENCH-313: the pc-simplelock card (plans/pc-simplelock.queue), MOVE-91's simple-gun lock over the live field. */
class PcSimpleLockPlanTest {

    @Test
    @Tag("BENCH-313")
    @DisplayName("pc-simplelock: c, aa and sk on the live field, 2 fresh seeds, after the live-match check; stop rules; a gate; a results PR")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-simplelock.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-simplelock.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " | bisect/hadur117.Hadur_" + version + ".jar\n"));
        for (String[] a : new String[][] {{"aa", "aa"}, {"sk", "sk"}}) {
            assertTrue(arms.contains("\n" + a[0] + " | hadur117.Hadur " + version + a[1] + " | bisect/hadur117.Hadur_"
                + version + a[1] + ".jar"), a[0]);
            assertTrue(queue.contains("test -f bisect/hadur117.Hadur_${V}" + a[1] + ".jar") || a[0].equals("aa"), a[0] + " built");
        }
        assertTrue(queue.contains("bash ./build-ablation.sh slock &&"));
        assertTrue(queue.contains("--set census-live.txt --seeds 2 --seed-base 133000 --arms plans/pc-simplelock.arms --out ${W} "));
        assertTrue(queue.contains("--shuffle-jobs\n  after: livematch\n"), "the field waits for the live-match check");
        for (String r : List.of("stop: fails 30", "stop: dead 8", "stop: stall 30m", "stop: aa after 20%",
                "stop: futility sk below 0.02 after 30%", "stop: skips 60 over 200 arms c aa")) {
            assertTrue(queue.contains("  " + r + "\n"), r);
        }
        assertTrue(queue.contains("--arm sk --panel census-live.txt --field 1217 --bar 0.02"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-simplelock.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-simplelock-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        String build = Files.readString(Path.of("build-ablation.sh"));
        assertTrue(build.contains("static final boolean SIMPLE_LOCK = true;"), "the ablation turns MOVE-91 on");
    }
}
