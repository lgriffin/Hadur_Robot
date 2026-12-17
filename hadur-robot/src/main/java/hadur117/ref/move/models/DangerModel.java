// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.move.models;

import hadur117.ref.model.Model;
import hadur117.ref.wave.WaveWithFeatures;


/** Base class for a wave surfing model that assigns dangers to guessfactor bins. */
public abstract class DangerModel extends Model {
  public DangerModel(String name) {
    super(name);
  }

  public abstract double[] getDangers(WaveWithFeatures w);
}