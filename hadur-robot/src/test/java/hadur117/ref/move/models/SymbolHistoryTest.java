package hadur117.ref.move.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** REF-21: the one-buffer history answers as the prepended, cut string did. */
class SymbolHistoryTest {

    @Test
    @Tag("REF-21")
    @DisplayName("REF-21: every search and symbol matches the string built by prepending and cutting to the cap")
    void matchesThePrependedString() {
        Random rnd = new Random(3661002L);
        int cap = 300;
        SymbolHistory history = new SymbolHistory(cap);
        String want = "";
        for (int n = 0; n < 4 * cap; n++) {
            // Lateral speeds cast to a symbol, as the model makes them: negatives wrap to high code units.
            String symbol = String.valueOf((char) (int) Math.round(rnd.nextGaussian() * 3));
            history.push(symbol);
            want = symbol + want;
            if (want.length() > cap) want = want.substring(0, cap);
            assertEquals(want.length(), history.length());
            if (n % 7 == 0) {
                for (int i = 0; i < want.length(); i += 13) assertEquals(want.charAt(i), history.charAt(i));
                int at = rnd.nextInt(want.length());
                for (int len = 0; len <= 6; len++) {
                    String pattern = want.substring(at, Math.min(want.length(), at + len));
                    for (int from : new int[] {0, 1, at, at + 1, want.length() - 1, want.length(), want.length() + 5}) {
                        assertEquals(want.indexOf(pattern, from), history.indexOf(pattern, from),
                            "search of length " + len + " from " + from + " after " + (n + 1) + " symbols");
                    }
                }
            }
        }
        assertEquals(cap, history.length());
    }
}
