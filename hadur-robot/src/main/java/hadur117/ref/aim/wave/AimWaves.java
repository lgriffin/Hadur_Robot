// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.aim.wave;

import hadur117.ref.wave.Bullet;
import hadur117.ref.wave.Waves;

import java.util.List;
import java.util.stream.Collectors;

/** Our bot's active waves. */
public class AimWaves extends Waves<AimWave> {
  public List<Bullet> getBullets() {
    return getBulletWaves().stream().map(w -> w.bullet).collect(Collectors.toList());
  }
}