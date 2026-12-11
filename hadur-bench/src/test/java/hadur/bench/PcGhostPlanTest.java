package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-391: the wall-bump card (plans/pc-ghost.queue): the drive on BeepBoop 2.0 at two turn times and on the other three pairings 3.26 loses. */
class PcGhostPlanTest {

    @Test
    @Tag("BENCH-391")
    @DisplayName("pc-ghost: c, aa, g1 and g2 on BeepBoop, c, aa and g1t on the other three, paired against c and aa, a results PR")
    void ghostCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-ghost.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        for (String arms : List.of("pc-ghost-bb", "pc-ghost-three")) {
            String text = Files.readString(Path.of("plans/" + arms + ".arms"));
            assertTrue(text.contains("\nc | hadur117.Hadur " + version + " |") && text.contains("\naa | hadur117.Hadur " + version + "aa |"), arms);
        }
        assertTrue(Files.readString(Path.of("plans/pc-ghost-bb.arms")).contains("\ng2 | hadur117.Hadur " + version + "g2 |"));
        assertTrue(Files.readString(Path.of("plans/pc-ghost-three.arms")).contains("\ng1t | hadur117.Hadur " + version + "g1t |"));
        assertEquals("mov.ghost=1 kc.mega.BeepBoop 2.0\n", Files.readString(Path.of("plans/ghost-g1.txt")));
        assertEquals("mov.ghost=2 kc.mega.BeepBoop 2.0\n", Files.readString(Path.of("plans/ghost-g2.txt")));
        List<String> three = Files.readAllLines(Path.of("plans/ghost-g1t.txt"));
        assertEquals(3, three.size());
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String l : Files.readAllLines(Path.of("panel-ghost-three.txt"))) {
            if (l.isBlank() || l.startsWith("#")) continue;
            assertTrue(!broken.contains(l.split("\\|")[0].trim()), l + " loads on the bench engine (BENCH-267)");
        }
        assertTrue(queue.contains("--set livematch-bb.txt --seeds 48 --seed-base 830000 --arms plans/pc-ghost-bb.arms"));
        assertTrue(queue.contains("--set panel-ghost-three.txt --seeds 12 --seed-base 832000 --arms plans/pc-ghost-three.arms"));
        assertTrue(queue.contains("hadur117.Hadur_${V}aa.jar") || queue.contains("build-ablation.sh aa"), "the A/A jar is built in prep");
        assertTrue(queue.contains("--candidate $a --baseline $k") && queue.contains("--candidate g1t --baseline $k"), "paired against c and aa");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-ghost.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-ghost-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
