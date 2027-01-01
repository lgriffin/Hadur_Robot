package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-675: the pc-aps-check10 card (plans/pc-aps-check10.queue), master against the v3.27.3 release asset and its renamed copy over the 1 Jan field. */
class PcApsCheck10PlanTest {

    @Test
    @Tag("BENCH-675")
    @DisplayName("pc-aps-check10: the release asset by hash (c), its renamed copy (aa), master renamed (m) on the 1 Jan field, 2 fresh seeds, after the live-match check; check 9's stop rules; no own-tables step; a read against check 9; a results PR; on the PC run list between pc-wall-group and pc-wall-rule")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-aps-check10.queue"));
        String arms = Files.readString(Path.of("plans/pc-aps-check10.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur 3.27.3 | bisect/aps10/hadur117.Hadur_3.27.3.jar\n"), "c plays under the live name");
        assertTrue(arms.contains("\naa | hadur117.Hadur 3.27.3aa | bisect/aps10/hadur117.Hadur_3.27.3aa.jar\n"));
        assertTrue(arms.contains("\nm | hadur117.Hadur 3.27.3m | bisect/aps10/hadur117.Hadur_3.27.3m.jar\n"));
        String jars = Files.readString(Path.of("tools/aps10_jars.sh"));
        assertTrue(jars.contains("REL_SHA=1a36c08e53d2943345821534d620dfd3c8823e255b0f1f7ad7a921bb5da15219"), "the release asset is checked by its hash");
        assertTrue(jars.contains("D=bisect/aps10"), "its own folder, so check 9's jars stay as they were");
        assertTrue(jars.contains("git rev-parse HEAD > \"$D/m-commit.txt\""), "the commit m was built from is kept");
        assertTrue(jars.contains("hadur117/ref/ --lacks") && jars.contains("hadur117/ref/ --has"));
        assertTrue(queue.contains("(cd .. && mvn -q -DskipTests package) && bash tools/aps10_jars.sh &&"), "m is built from master when the card starts");
        assertTrue(queue.contains("./fetch-opponents.sh --set census-live-1jan.txt &&") && queue.contains("test -f opponents/e32.Omni_0.08.jar"),
            "every jar is fetched before the battles, the one new version included");
        assertTrue(queue.contains("--set census-live-1jan.txt --seeds 2 --seed-base 3940000 --arms plans/pc-aps-check10.arms --out ${W} "));
        assertTrue(queue.contains("--seed-base 23970 --arms plans/livematch.arms"));
        assertTrue(queue.contains("--shuffle-jobs\n  after: livematch\n"), "the field waits for the live-match check");
        for (String r : List.of("stop: fails 30", "stop: dead 8", "stop: stall 30m", "stop: aa after 20%",
                "stop: skips 200 over 400 arms c aa m", "stop: skips 80 over 400 rise 2 arms c aa m")) {
            assertTrue(queue.contains("  " + r + "\n"), r);
        }
        assertFalse(queue.contains("--bar"), "a measurement: no bar");
        assertFalse(queue.contains("own_tables_cfg") || queue.contains("\nown | "), "check 9 priced the borrowed tables; no own-tables step");
        assertTrue(queue.contains("multiarm.py") && queue.contains("per_robot.py") && queue.contains("aps_split.py")
            && queue.contains("--prior -0.335 --prior-label \"check 9") && queue.contains("--commit bisect/aps10/m-commit.txt"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-aps-check10.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-aps-check10-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long field = Files.readAllLines(Path.of("census-live-1jan.txt")).stream()
            .filter(l -> !l.startsWith("#") && !l.isBlank()).count();
        assertEquals(1219, field);
        assertTrue(queue.contains("watch: field=" + field + "\n"));
        String census = Files.readString(Path.of("census-live-1jan.txt"));
        assertTrue(census.contains("\nfnh.mega.DumDum 2.0 | ") && census.contains("\ne32.Omni 0.08 | ")
            && !census.contains("e32.Omni 0.07 |") && !census.contains("\nhadur117.Hadur "));
        assertTrue(Files.readString(Path.of("opponent-urls.txt")).contains("\ne32.Omni_0.08.jar https://"));
        List<String> run = Files.readAllLines(Path.of("plans/pc-run-list.txt")).stream()
            .filter(l -> !l.startsWith("#") && !l.isBlank()).map(l -> l.split(" ")[0]).toList();
        int i = run.indexOf("pc-aps-check10");
        assertTrue(i > 0 && run.get(i - 1).equals("pc-wall-group") && run.get(i + 1).equals("pc-wall-rule"), "runs after pc-wall-group, before pc-wall-rule");
    }
}
