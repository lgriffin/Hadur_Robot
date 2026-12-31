package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertFalse;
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

/** BENCH-672: the PC card runner's list (plans/pc-run-list.txt); the runner itself is tested by test_pcrun.py. */
class PcRunListTest {

    @Test
    @Tag("BENCH-672")
    @DisplayName("every listed card is a plan on this branch, listed once")
    void listNamesRealCards() throws IOException {
        List<String> cards = Files.readAllLines(Path.of("plans/pc-run-list.txt")).stream()
            .map(l -> l.replaceAll("#.*", "").trim()).filter(l -> !l.isEmpty())
            .map(l -> l.split("\\s+")[0]).toList();
        assertFalse(cards.isEmpty(), "the PC has a card to run");
        Set<String> seen = new HashSet<>();
        for (String card : cards) {
            assertTrue(seen.add(card), card + " is listed twice");
            assertTrue(Files.isRegularFile(Path.of("plans/" + card + ".queue")), card + " has no plan");
        }
    }
}
