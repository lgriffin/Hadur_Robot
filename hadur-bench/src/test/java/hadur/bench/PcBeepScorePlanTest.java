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

/** BENCH-376: the BeepBoop gap pack (plans/pc-beep-score.queue): c, aa, a half fraction of the POW-22 knobs and two gap lengths on BeepBoop 2.0, 24 fresh seeds. */
class PcBeepScorePlanTest {

    @Test
    @Tag("BENCH-376")
    @DisplayName("pc-beep-score: eleven arms on BeepBoop only, one config line an arm, 24 seeds, a paired gate against c and aa, a results PR")
    void beepScoreCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-beep-score.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        String arms = Files.readString(Path.of("plans/pc-beep-score.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        List<String> labels = List.of("ad", "bd", "cd", "ab", "ac", "bc", "abcd", "g60", "g160");
        for (String a : labels) {
            assertTrue(arms.contains("\n" + a + " | hadur117.Hadur " + version + a + " |"), a);
            assertTrue(queue.contains(" " + a + " ") || queue.contains(" " + a + ";"), a + " is built in prep");
            String line = Files.readString(Path.of("plans/beepscore-" + a + ".txt")).trim();
            assertTrue(line.endsWith(" kc.mega.BeepBoop 2.0") && line.contains("pow.gap-"), a + ": " + line);
        }
        assertTrue(Files.readString(Path.of("plans/beepscore-g60.txt")).contains("pow.gap=60"));
        assertTrue(Files.readString(Path.of("plans/beepscore-g160.txt")).contains("pow.gap=160"));
        String design = Files.readString(Path.of("plans/pc-beep-score.design"));
        for (String a : List.of("c", "aa", "ad", "bd", "cd", "ab", "ac", "bc", "abcd")) assertTrue(design.contains("\n" + a + " "), a);
        assertTrue(queue.contains("--set livematch-bb.txt --seeds 24 --seed-base 800000 --arms plans/pc-beep-score.arms --out ${W}-scr "));
        assertTrue(queue.contains("multiarm.py ${W}-scr/arms.tsv --design plans/pc-beep-score.design") && queue.contains("arm_pair.py ${W}-scr/arms.tsv --candidate $a --baseline $k"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-beep-score.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-beep-score-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
