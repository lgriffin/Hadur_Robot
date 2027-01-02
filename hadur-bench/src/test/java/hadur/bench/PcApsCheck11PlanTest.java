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

/** BENCH-691: the pc-aps-check11 card (plans/pc-aps-check11.queue), master against the v3.27.4 release asset and its renamed copy over the 2 Jan field. */
class PcApsCheck11PlanTest {

    @Test
    @Tag("BENCH-691")
    @DisplayName("pc-aps-check11: the release asset by hash (c), its renamed copy (aa), master renamed (m) on the 2 Jan field, 2 fresh seeds, after the live-match check; check 10's stop rules; no own-tables step; a read against check 10 with skipped turns and faults; a results PR; on the PC run list just above pc-ram-aims")
    void cardIsComplete() throws IOException {
        String queue = Files.readString(Path.of("plans/pc-aps-check11.queue"));
        String arms = Files.readString(Path.of("plans/pc-aps-check11.arms"));
        assertTrue(arms.contains("\nc | hadur117.Hadur 3.27.4 | bisect/aps11/hadur117.Hadur_3.27.4.jar\n"), "c plays under the live name");
        assertTrue(arms.contains("\naa | hadur117.Hadur 3.27.4aa | bisect/aps11/hadur117.Hadur_3.27.4aa.jar\n"));
        assertTrue(arms.contains("\nm | hadur117.Hadur 3.27.4m | bisect/aps11/hadur117.Hadur_3.27.4m.jar\n"));
        String jars = Files.readString(Path.of("tools/aps11_jars.sh"));
        assertTrue(jars.contains("REL_SHA=8d62b4cfcb6033ae0fd9f77e61d4d0be3f718641c70e849f86970c938f531450"), "the release asset is checked by its hash");
        assertTrue(jars.contains("D=bisect/aps11"), "its own folder, so check 10's jars stay as they were");
        assertTrue(jars.contains("git rev-parse HEAD > \"$D/m-commit.txt\""), "the commit m was built from is kept");
        assertTrue(jars.contains("hadur117/core/knn/KdTree --lacks") && jars.contains("hadur117/core/knn/KdTree --has"));
        assertTrue(queue.contains("(cd .. && mvn -q -DskipTests package) && bash tools/aps11_jars.sh &&"), "m is built from master when the card starts");
        assertTrue(queue.contains("./fetch-opponents.sh --set census-live-2jan.txt &&") && queue.contains("test -f opponents/stelo.EtudeNano_1.1.jar"),
            "every jar is fetched before the battles, the one new version included");
        assertTrue(queue.contains("--set census-live-2jan.txt --seeds 2 --seed-base 3950000 --arms plans/pc-aps-check11.arms --out ${W} "));
        assertTrue(queue.contains("--seed-base 23980 --arms plans/livematch.arms"));
        assertTrue(queue.contains("--shuffle-jobs\n  after: livematch\n"), "the field waits for the live-match check");
        for (String r : List.of("stop: fails 30", "stop: dead 8", "stop: stall 30m", "stop: aa after 20%",
                "stop: skips 200 over 400 arms c aa m", "stop: skips 80 over 400 rise 2 arms c aa m")) {
            assertTrue(queue.contains("  " + r + "\n"), r);
        }
        assertFalse(queue.contains("--bar"), "a measurement: no bar");
        assertFalse(queue.contains("own_tables_cfg") || queue.contains("\nown | "), "no own-tables step");
        assertTrue(queue.contains("multiarm.py") && queue.contains("per_robot.py") && queue.contains("aps_split.py")
            && queue.contains("--prior 0.135 --prior-label \"check 10") && queue.contains("--commit bisect/aps11/m-commit.txt"));
        assertEquals(List.of(), PcLiveMatchPlanTest.violations("pc-aps-check11.queue", queue), "BENCH-245 timing rule");
        assertTrue(queue.contains("open_results_pr.sh claude/pc-aps-check11-results"));
        assertTrue(queue.contains("Why it should win") && queue.contains("set ALERT = lgriffin"));
        long field = Files.readAllLines(Path.of("census-live-2jan.txt")).stream()
            .filter(l -> !l.startsWith("#") && !l.isBlank()).count();
        assertEquals(1219, field);
        assertTrue(queue.contains("watch: field=" + field + "\n"));
        String census = Files.readString(Path.of("census-live-2jan.txt"));
        assertTrue(census.contains("\nfnh.mega.DumDum 2.0 | ") && census.contains("\nstelo.EtudeNano 1.1 | ")
            && !census.contains("stelo.EtudeNano 1.0 |") && !census.contains("\nhadur117.Hadur "));
        assertTrue(Files.readString(Path.of("opponent-urls.txt")).contains("\nstelo.EtudeNano_1.1.jar https://"));
        List<String> run = Files.readAllLines(Path.of("plans/pc-run-list.txt")).stream()
            .filter(l -> !l.startsWith("#") && !l.isBlank()).map(l -> l.split(" ")[0]).toList();
        int i = run.indexOf("pc-aps-check11");
        assertTrue(i > 0 && run.get(i + 1).equals("pc-knn-growth") && run.get(i + 2).equals("pc-ram-aims"),
            "plays before pc-ram-aims, with the alone-on-the-PC timing card pc-knn-growth right after it");
        assertTrue(queue.contains("git fetch -q origin tag v3.27.4 && git rev-parse -q --verify \"v3.27.4^{commit}\""), "the split's tag is on no branch");
        assertTrue(queue.contains("tools/skip_rate.py ${W} --out") && queue.contains("tools/fault_check.py ${W} >") && queue.contains("|| test $? -eq 1)"),
            "Hadak is on trial: skipped turns by arm and faults are read, a fault does not stop the read");
    }
}
