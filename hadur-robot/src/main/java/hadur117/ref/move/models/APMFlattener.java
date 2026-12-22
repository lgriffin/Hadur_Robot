// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.move.models;

import hadur117.ref.game.GameState;
import hadur117.ref.wave.GFBins;
import hadur117.ref.wave.WaveWithFeatures;

/** Simulates simple https://robowiki.net/wiki/Symbolic_Pattern_Matching targeting. */
public class APMFlattener extends DangerModel {
  private static final int MAX_HISTORY_SIZE = 30000;
  private static final int MIN_TICKS_AHEAD = 64;

  // REF-21: one buffer; a new string of the whole history every turn was 39% of the memory the robot allocated.
  private final SymbolHistory history = new SymbolHistory(MAX_HISTORY_SIZE);
  private long gameTime;

  // REF-23: every pattern length answered by one pass over the history.
  private final PrefixSearch search = new PrefixSearch();
  private final int[] matchPos = new int[PrefixSearch.MAX_MATCHES];
  private final int[] matchLen = new int[PrefixSearch.MAX_MATCHES];

  private final GFBins bins;

  public APMFlattener(GFBins bins) {
    super("APMFlattener");
    this.bins = bins;
  }

  @Override
  public void onTurn(GameState gs) {
    gameTime = gs.gameTime;
    history.push(WaveWithFeatures.getPMSymbol(gs.enemyState, gs.myState));
  }

  @Override
  public double[] getDangers(WaveWithFeatures w) {
    double[] dangers = new double[bins.nBins];
    if (history.length() <= MIN_TICKS_AHEAD) {
      return dangers;
    }
    int maxMatches = Math.min(PrefixSearch.MAX_MATCHES, history.length() / 10);
    int from = MIN_TICKS_AHEAD + (int)(gameTime - w.fireTime);
    int found = search.matches(history, w.pattern, from, maxMatches, matchPos, matchLen);
    for (int m = 0; m < found; m++) {
      double offset = 0;
      double distanceRemaining = w.distance;
      int i = matchPos[m];
      do {
        offset += ((short)history.charAt(--i)) / w.distance;
      } while ((distanceRemaining -= w.speed) > 0 && i > 0);
      dangers[bins.getBin(w.getGF(w.prevAbsoluteBearing + offset - w.absoluteBearing))] +=
          matchLen[m] / (m + 1);
    }
    return dangers;
  }
}
