package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-375: the four-pairing read (plans/pc-four-read.queue): master on the four it loses to and three new or thin robots, then two reference robots played whole, read by tools/duel_ledger.py. */
class PcFourReadPlanTest {

    private static List<String> names(String file) throws IOException {
        return Files.readAllLines(Path.of(file)).stream()
            .filter(l -> !l.isBlank() && !l.startsWith("#")).map(l -> l.split("\\|")[0].trim()).toList();
    }

    @Test
    @Tag("BENCH-375")
    @DisplayName("pc-four-read: c on seven robots, Incognito v BeepBoop, DrussGT v Incognito, truth logs on, a ledger read, a results PR")
    void fourReadCardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-four-read.queue"));
        String version = Files.readString(Path.of("../hadur-robot/pom.xml"))
            .replaceAll("(?s).*<robot.release>(.*?)</robot.release>.*", "$1");
        assertTrue(queue.contains("set V = " + version + "\n"), "the card builds the current release");
        List<String> panel = names("panel-four-read.txt");
        assertEquals(7, panel.size());
        assertEquals(panel.size(), new HashSet<>(panel).size(), "no robot twice");
        Set<String> broken = Broken.names(Path.of(Broken.FILE));
        for (String n : panel) assertTrue(!broken.contains(n), n + " loads on the bench engine (BENCH-267)");
        String arms = Files.readString(Path.of("plans/pc-four-read.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur " + version + " |") && arms.contains("\naa | hadur117.Hadur " + version + "aa |"));
        assertTrue(queue.contains("hadur117.Hadur_${V}aa.jar"), "the A/A jar is built in prep");
        assertTrue(Files.readString(Path.of("plans/pc-four-read-inc.arms")).contains("\ninc | frst.Incognito 1.1 |"));
        assertTrue(Files.readString(Path.of("plans/pc-four-read-dg.arms")).contains("\ndg | jk.mega.DrussGT 3.1.20 |"));
        assertTrue(queue.contains("--set panel-four-read.txt --seeds 24 --seed-base 790000 --arms plans/pc-four-read.arms --out ${W}-read "), "24 seeds of c on the seven");
        assertTrue(queue.contains("--set livematch-bb.txt --seeds 12 --seed-base 791000 --arms plans/pc-four-read-inc.arms"), "Incognito v BeepBoop");
        assertTrue(queue.contains("--set panel-four-inc.txt --seeds 12 --seed-base 792000 --arms plans/pc-four-read-dg.arms"), "DrussGT v Incognito");
        assertTrue(!queue.contains("--no-truth-log --set panel-four") && !queue.contains("--no-truth-log --set livematch-bb"), "truth logs stay on");
        assertTrue(queue.contains("tools/duel_ledger.py ${W}-$k"), "the ledger read");
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-four-read.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-four-read-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
    }
}
