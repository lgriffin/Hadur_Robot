package hadur117.ref.move.models;

/**
 * The last {@code max} symbols, newest first (index 0 is the newest), in a char buffer filled
 * downward: a push writes one char instead of copying the whole history, and the buffer is
 * shifted back up once every {@code max} pushes.
 */
final class SymbolHistory {
  private final int max;
  private final char[] buf;
  private int start;
  private int len;

  SymbolHistory(int max) {
    this.max = max;
    this.buf = new char[2 * max];
    this.start = buf.length;
  }

  int length() {
    return len;
  }

  char charAt(int i) {
    return buf[start + i];
  }

  void push(char c) {
    if (start == 0) {
      int keep = Math.min(len, max - 1);
      System.arraycopy(buf, 0, buf, buf.length - keep, keep);
      start = buf.length - keep;
      len = keep;
    }
    buf[--start] = c;
    len = Math.min(len + 1, max);
  }

  /** Same result as {@code history.indexOf(pattern.substring(0, plen), from)} on the String form. */
  int indexOf(String pattern, int plen, int from) {
    if (plen < 0) {
      throw new StringIndexOutOfBoundsException(plen);
    }
    if (from < 0) {
      from = 0;
    }
    if (plen == 0) {
      return Math.min(from, len);
    }
    int last = len - plen;
    char first = pattern.charAt(0);
    for (int i = from; i <= last; i++) {
      if (buf[start + i] != first) {
        continue;
      }
      int k = 1;
      while (k < plen && buf[start + i + k] == pattern.charAt(k)) {
        k++;
      }
      if (k == plen) {
        return i;
      }
    }
    return -1;
  }
}
