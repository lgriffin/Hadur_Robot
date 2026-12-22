package hadur117.ref.move.models;

/**
 * REF-23: the flattener's pattern matches in one pass over the history.
 *
 * <p>The search it replaces looked for the first 40 symbols of a wave's pattern, then the first 39,
 * and so on down, each time from the same start, until it had its matches: up to 40 passes over
 * 30,000 symbols for one query. A place where L symbols match is also a place where every shorter
 * prefix matches, so one pass that notes how many symbols match at each place gives every one of
 * those searches its answer. The matches come out in the same order with the same lengths.
 */
final class PrefixSearch {
  static final int MAX_LEN = 40;
  static final int MAX_MATCHES = 10;

  private final int[] count = new int[MAX_LEN + 1];
  private final int[] first = new int[(MAX_LEN + 1) * MAX_MATCHES];

  /**
   * Fills {@code pos} and {@code len} with the matches of {@code pattern} in {@code history} from
   * {@code from} on, longest prefix first and oldest-indexed place first within a length, the same
   * place again at each shorter length, and returns how many there are (never more than
   * {@code maxMatches}, which is at most {@link #MAX_MATCHES}).
   */
  int matches(SymbolHistory history, String pattern, int from, int maxMatches, int[] pos, int[] len) {
    int top = Math.min(MAX_LEN, pattern.length());
    int size = history.length();
    for (int l = 1; l <= top; l++) {
      count[l] = 0;
    }
    if (top > 0) {
      char head = pattern.charAt(0);
      // The shortest length that still lacks a match: a place that matches fewer symbols adds nothing.
      int open = 1;
      for (int p = Math.max(from, 0); p < size && open <= top; p++) {
        if (history.charAt(p) != head) {
          continue;
        }
        int limit = Math.min(top, size - p);
        int same = 1;
        while (same < limit && history.charAt(p + same) == pattern.charAt(same)) {
          same++;
        }
        for (int l = open; l <= same; l++) {
          if (count[l] < maxMatches) {
            first[l * MAX_MATCHES + count[l]++] = p;
          }
        }
        while (open <= top && count[open] >= maxMatches) {
          open++;
        }
      }
    }
    int n = 0;
    for (int l = top; l >= 1 && n < maxMatches; l--) {
      for (int k = 0; k < count[l] && n < maxMatches; k++) {
        pos[n] = first[l * MAX_MATCHES + k];
        len[n++] = l;
      }
    }
    // No symbol left to match: the empty pattern is found at every place up to the end of the history.
    for (int p = from; n < maxMatches && Math.min(p, size) > 0; p++) {
      pos[n] = Math.min(p, size);
      len[n++] = 0;
    }
    return n;
  }

  /** The search this class replaces, kept as the reference for its test. */
  static int matchesBySearch(
      SymbolHistory history, String pattern, int from, int maxMatches, int[] pos, int[] len) {
    int n = 0;
    int matchLen = Math.min(MAX_LEN, pattern.length());
    while (n < maxMatches && matchLen >= 0) {
      String prefix = pattern.substring(0, matchLen);
      int matchPos = from;
      while (n < maxMatches && (matchPos = history.indexOf(prefix, matchPos)) > 0) {
        pos[n] = matchPos;
        len[n++] = matchLen;
        matchPos++;
      }
      matchLen--;
    }
    return n;
  }
}
