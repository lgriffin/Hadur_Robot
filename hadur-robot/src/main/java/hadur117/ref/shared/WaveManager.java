// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.shared;

import hadur117.ref.aim.wave.AimWaves;
import hadur117.ref.move.wave.MovementWave;
import hadur117.ref.move.wave.MovementWaves;
import hadur117.ref.wave.Bullet;
import hadur117.ref.wave.Wave;


/** Stores waves and tracks bullet shadows (https://robowiki.net/wiki/Bullet_Shadow). */
public class WaveManager {
  public final AimWaves aimWaves = new AimWaves();
  public final MovementWaves movementWaves = new MovementWaves();

  public void onRoundStart() {
    aimWaves.clear();
    movementWaves.clear();
  }

  public void onBulletHitBullet() {
    for (MovementWave w : movementWaves.getBulletWaves()) {
      w.shadows = new double[Wave.BINS.nBins];
      movementWaves.updatedShadowWaves.add(w);
      for (Bullet b : aimWaves.getBullets()) {
        movementWaves.addShadows(w, b);
      }
    }
  }

  public void onFire(Bullet b) {
    for (MovementWave w : movementWaves.getBulletWaves()) {
      movementWaves.addShadows(w, b);
    }
  }

  public void onEnemyFire(MovementWave w) {
    for (Bullet b : aimWaves.getBullets()) {
      movementWaves.addShadows(w, b);
    }
  }
}
