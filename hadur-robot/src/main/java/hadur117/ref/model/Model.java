// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.model;

import hadur117.ref.game.GameState;
import hadur117.ref.wave.WaveWithFeatures;

/** Base class for machine learning models. */
public abstract class Model {
  public final String name;

  public Model(String name) {
    this.name = name;
  }

  public void train(WaveWithFeatures w) {};

  public void onTurn(GameState gs) {};
}