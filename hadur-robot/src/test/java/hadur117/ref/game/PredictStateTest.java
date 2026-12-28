package hadur117.ref.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import hadur117.ref.utils.Geom;
import java.awt.geom.Point2D;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The state is its own point; a step gives the same numbers as the two-object code did. */
class PredictStateTest {
  @Test
  void nextStateMatchesTheProjectedPointBitForBit() {
    Random r = new Random(20261228L);
    for (int i = 0; i < 200_000; i++) {
      Point2D.Double p = new Point2D.Double(r.nextDouble() * 1000 - 100, r.nextDouble() * 1000 - 100);
      PredictState s = new PredictState(p, (r.nextDouble() - 0.5) * 20, (r.nextDouble() - 0.5) * 16,
          r.nextInt(5000));
      double turn = (r.nextDouble() - 0.5) * 2;
      int dir = r.nextInt(3) - 1;
      double nextVelocity = Physics.nextVelocity(s.velocity, dir);
      double nextHeading = s.heading + Physics.turnIncrement(turn, s.velocity);
      Point2D.Double old = Geom.project(s.location, nextHeading, nextVelocity);
      PredictState n = s.getNextState(dir, turn);
      assertEquals(Double.doubleToLongBits(old.x), Double.doubleToLongBits(n.location.x));
      assertEquals(Double.doubleToLongBits(old.y), Double.doubleToLongBits(n.location.y));
      assertEquals(Double.doubleToLongBits(nextHeading), Double.doubleToLongBits(n.heading));
      assertEquals(nextVelocity, n.velocity, 0.0);
      assertEquals(s.gameTime + 1, n.gameTime);
      assertSame(n, n.location);
    }
  }
}
