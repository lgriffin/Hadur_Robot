package hadur117.ref.move.models;

/**
 * REF-21: the pattern model's symbol history, newest first and capped, kept in one buffer. It answers as the
 * string it replaces did ({@code symbol + history}, cut to the cap), without a new string every turn.
 */
final class SymbolHistory {
  private final int cap;
  private final StringBuilder symbols;

  /** @param cap the most symbols kept; the oldest go first */
  SymbolHistory(int cap) {
    this.cap = cap;
    this.symbols = new StringBuilder(cap + 1);
  }

  /** Puts {@code symbol} in front of the history and drops what is over the cap from its end. */
  void push(String symbol) {
    symbols.insert(0, symbol);
    if (symbols.length() > cap) {
      symbols.setLength(cap);
    }
  }

  int length() {
    return symbols.length();
  }

  char charAt(int i) {
    return symbols.charAt(i);
  }

  /** As {@link String#indexOf(String, int)} on the history. */
  int indexOf(String pattern, int from) {
    return symbols.indexOf(pattern, from);
  }
}
