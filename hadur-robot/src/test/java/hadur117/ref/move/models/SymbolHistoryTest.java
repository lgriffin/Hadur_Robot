package hadur117.ref.move.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** SymbolHistory must answer exactly as the prepend-a-String history it replaced. */
class SymbolHistoryTest {
  @Test
  void matchesTheStringHistoryThroughShiftsAndTrims() {
    int max = 300;
    SymbolHistory h = new SymbolHistory(max);
    String ref = "";
    Random r = new Random(7);
    for (int t = 0; t < 2500; t++) {
      char c = (char) ('a' + r.nextInt(3));
      h.push(c);
      ref = c + ref;
      if (ref.length() > max) {
        ref = ref.substring(0, max);
      }
      assertEquals(ref.length(), h.length());
      if (t % 7 == 0) {
        for (int j = 0; j < ref.length(); j += 17) {
          assertEquals(ref.charAt(j), h.charAt(j));
        }
        String pat = "" + (char) ('a' + r.nextInt(3)) + (char) ('a' + r.nextInt(3)) + (char) ('a' + r.nextInt(3))
            + (char) ('a' + r.nextInt(3));
        for (int plen = 0; plen <= 4; plen++) {
          int from = r.nextInt(ref.length() + 20);
          assertEquals(ref.indexOf(pat.substring(0, plen), from), h.indexOf(pat, plen, from),
              "t=" + t + " plen=" + plen + " from=" + from);
        }
      }
    }
  }
}
