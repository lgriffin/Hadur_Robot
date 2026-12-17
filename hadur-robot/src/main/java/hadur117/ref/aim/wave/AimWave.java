// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.aim.wave;

import hadur117.ref.wave.Bullet;
import hadur117.ref.wave.WaveWithFeatures;

/** One of our waves, used for collecting aiming data. */
public class AimWave extends WaveWithFeatures {
  public final Bullet bullet;

  public static class Builder extends WaveWithFeatures.Builder {
    private double gunHeading;
    public Builder gunHeading(double val) {gunHeading = val; return this;}
    @Override
    public AimWave build() {return new AimWave(this);}
  }

  private AimWave(Builder builder) {
    super(builder);
    bullet = hasBullet ? new Bullet(this, builder.gunHeading) : null;
  }
}
