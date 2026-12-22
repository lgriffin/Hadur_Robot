package hadur117.ref.move.models;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("REF-23")
class PrefixSearchTest {

  private static SymbolHistory history(Random random, int size, int alphabet) {
    SymbolHistory history = new SymbolHistory(30000);
    for (int i = 0; i < size; i++) {
      history.push(String.valueOf((char) random.nextInt(alphabet)));
    }
    return history;
  }

  private static String pattern(Random random, SymbolHistory history, int length, int alphabet) {
    StringBuilder pattern = new StringBuilder();
    // Mostly a real stretch of the history, so long prefixes do match; sometimes spoiled part way.
    int at = random.nextInt(history.length());
    int spoil = random.nextInt(3) == 0 ? random.nextInt(length + 1) : length;
    for (int i = 0; i < length; i++) {
      boolean real = i < spoil && at + i < history.length();
      pattern.append(real ? history.charAt(at + i) : (char) random.nextInt(alphabet));
    }
    return pattern.toString();
  }

  @Test
  @DisplayName("REF-23: one pass finds the same matches, in the same order, as a search for each length")
  void onePassMatchesTheSearchForEachLength() {
    Random random = new Random(24);
    PrefixSearch search = new PrefixSearch();
    int[] pos = new int[PrefixSearch.MAX_MATCHES];
    int[] len = new int[PrefixSearch.MAX_MATCHES];
    int[] wantPos = new int[PrefixSearch.MAX_MATCHES];
    int[] wantLen = new int[PrefixSearch.MAX_MATCHES];
    int withLong = 0;
    for (int run = 0; run < 3000; run++) {
      int alphabet = 2 + random.nextInt(run % 3 == 0 ? 3 : 40);
      int size = 65 + random.nextInt(run % 10 == 0 ? 4000 : 600);
      SymbolHistory history = history(random, size, alphabet);
      String pattern = pattern(random, history, random.nextInt(61), alphabet);
      int from = 64 + random.nextInt(run % 7 == 0 ? size : 80);
      int maxMatches = Math.min(PrefixSearch.MAX_MATCHES, size / 10);
      java.util.Arrays.fill(pos, -7);
      java.util.Arrays.fill(len, -7);
      java.util.Arrays.fill(wantPos, -7);
      java.util.Arrays.fill(wantLen, -7);
      int want = PrefixSearch.matchesBySearch(history, pattern, from, maxMatches, wantPos, wantLen);
      int got = search.matches(history, pattern, from, maxMatches, pos, len);
      String where = "run " + run;
      assertEquals(want, got, where);
      assertArrayEquals(wantPos, pos, where);
      assertArrayEquals(wantLen, len, where);
      if (got > 0 && len[0] >= 20) {
        withLong++;
      }
    }
    // The comparison must cover long matches, not only the empty-pattern tail.
    assertEquals(true, withLong > 300, "runs with a match of 20 or more symbols: " + withLong);
  }

  @Test
  @DisplayName("REF-23: a history at its full size and a pattern shorter than the longest length")
  void fullHistoryAndShortPattern() {
    Random random = new Random(25);
    SymbolHistory history = history(random, 30500, 6);
    PrefixSearch search = new PrefixSearch();
    int[] pos = new int[PrefixSearch.MAX_MATCHES];
    int[] len = new int[PrefixSearch.MAX_MATCHES];
    int[] wantPos = new int[PrefixSearch.MAX_MATCHES];
    int[] wantLen = new int[PrefixSearch.MAX_MATCHES];
    for (int length : new int[] {0, 1, 7, 39, 40, 41, 90}) {
      String pattern = pattern(random, history, length, 6);
      int want = PrefixSearch.matchesBySearch(history, pattern, 70, 10, wantPos, wantLen);
      int got = search.matches(history, pattern, 70, 10, pos, len);
      assertEquals(want, got, "length " + length);
      assertArrayEquals(wantPos, pos, "length " + length);
      assertArrayEquals(wantLen, len, "length " + length);
    }
  }
}
