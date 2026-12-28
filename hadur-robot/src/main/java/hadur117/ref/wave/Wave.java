// Ported from BeepBoop 2.0 by Kevin Clark (https://robowiki.net/wiki/BeepBoop); credit: package-info.java of hadur117.ref.
package hadur117.ref.wave;

import hadur117.ref.game.BotState;
import hadur117.ref.game.Physics;
import hadur117.ref.game.PredictState;
import hadur117.ref.utils.Geom;
import hadur117.ref.utils.MathUtils;
import hadur117.ref.utils.Painter;
import hadur117.ref.utils.Range;

import java.awt.Color;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import hadur117.ref.utils.FastTrig;

/** Represents the possible locations of a bullet (see https://robowiki.net/wiki/Waves). */
public class Wave {
  public static final int MIDAIR = 0, BREAKING = 1, WILL_PASS_THIS_TICK = 2, PASSED = 3;
  public static final GFBins BINS = new GFBins(151);

  public final Point2D.Double source;
  public final long fireTime;
  public final double power;
  public final double speed;
  public final double absoluteBearing;
  public final int orbitDirection;
  public final double[] maePrecise;

  public int ticksUntilBreak;
  public double radius;
  public boolean hasBullet;
  public boolean didHit;
  public boolean didCollide;

  public double hitOffset = 1000;
  public Range visitOffsetRange = new Range();
  public boolean trackPreciseShadows;
  public double[] shadows;
  public Range shadow;

  public static class Builder {
    public List<BotState> myHistory;
    public List<BotState> enemyHistory;
    public double power;
    public boolean hasBullet = true;
    public boolean trackPreciseShadows = false;
    public int lastOrbitDirection = 1;

    public Builder myHistory(List<BotState> val) {myHistory = val; return this;}
    public Builder enemyHistory(List<BotState> val) {enemyHistory = val; return this;}
    public Builder power(double val) {power = val; return this;}
    public Builder hasBullet(boolean val) {hasBullet = val; return this;}
    public Builder trackPreciseShadows(boolean val) {trackPreciseShadows = val; return this;}
    public Builder lastOrbitDirection(int val) {lastOrbitDirection = val; return this;}
    public Wave build() {return new Wave(this);}
  }

  public Wave(Builder builder) {
    BotState myState = builder.myHistory.get(0);
    this.source = myState.location;
    this.fireTime = myState.gameTime;
    this.power = builder.power;
    this.speed = Physics.bulletSpeed(builder.power);
    this.hasBullet = builder.hasBullet;
    this.trackPreciseShadows = builder.trackPreciseShadows;
    this.didHit = false;
    this.didCollide = false;

    BotState enemyState = builder.enemyHistory.get(Math.min(1, builder.enemyHistory.size() - 1));
    int moveDirection = 0;
    for (int i = 1; i < builder.enemyHistory.size(); i++) {
      if (moveDirection == 0) {
        moveDirection = (int)Math.signum(builder.enemyHistory.get(i).velocity);
      } else {
        break;
      }
    }
    absoluteBearing = Geom.absoluteBearingPrecise(myState.location, enemyState.location);
    orbitDirection = moveDirection == 0 ? builder.lastOrbitDirection : Geom.orbitDirection(
        absoluteBearing, enemyState.heading, moveDirection);
    maePrecise = Geom.inFieldMaxEscapeAngles(myState.location, enemyState.location, speed);
    shadows = new double[BINS.nBins];
  }

  public int update(BotState enemyState) {
    ticksUntilBreak = getTicksUntilBreak(enemyState);
    radius = (enemyState.gameTime - fireTime) * speed;

    Foam foam = getFoam(enemyState);
    if (foam.status == BREAKING || foam.status == WILL_PASS_THIS_TICK) {
      visitOffsetRange.merge(foam.hitOffsetRange);
    }
    if (foam.status >= WILL_PASS_THIS_TICK && hitOffset > 100) {
      hitOffset = visitOffsetRange.middle();
    }
    return foam.status;
  }

  public double getGF(Point2D.Double location) {
    return getGF(Geom.offset(source, location, absoluteBearing));
  }

  public double getGF(double offset) {
    offset = FastTrig.normalRelativeAngle(offset);
    offset /= offset < 0 ? maePrecise[0] : maePrecise[1];
    offset *= orbitDirection;
    return MathUtils.clip(offset, -0.99999, 0.99999);
  }

  public Range getGFRange(Range offsetRange) {
    double GF1 = getGF(offsetRange.start);
    double GF2 = getGF(offsetRange.end);
    return Range.fromUnsorted(GF1, GF2);
  }

  public double hitGF() {
    return getGF(hitOffset);
  }

  public Range hitGFRange() {
   return getGFRange(visitOffsetRange);
  }

  public double getOffset(double GF) {
    GF *= orbitDirection;
    GF *= GF < 0 ? maePrecise[0] : maePrecise[1];
    return GF;
  }

  public double getBearing(double GF) {
    return absoluteBearing + getOffset(GF);
  }

  public void paintTick(Color color, double offset) {
    paintBearing(color, absoluteBearing + offset, radius - speed / 2, radius);
  }

  public void paintBearing(Color color, double bearing, double start, double stop) {
    Painter.THIS_TICK.addLine(color, Geom.project(source, bearing, start),
        Geom.project(source, bearing, stop));
  }

  // https://robowiki.net/wiki/Bullet_Shadow/Correct
  private boolean[] addBulletShadowsForTime(Bullet b, long gameTime, double[] s) {
    boolean bulletPassed = true;
    double[] newShadows = null;
    for (int bulletOffset = -1; bulletOffset <= 0; bulletOffset++) {
      for (int waveOffset = -1; waveOffset <= 0; waveOffset++) {
        if (bulletOffset == -1 && waveOffset == -1) {
          continue;
        }
        if (trackPreciseShadows && (bulletOffset != 0 || waveOffset != 0)) {
          continue;
        }
        if (gameTime - b.fireTime + bulletOffset <= 0 ||
            gameTime - fireTime + waveOffset <= 0) {
          bulletPassed = false;
          continue;
        }

        Point2D.Double bStart = b.getLocation(gameTime + bulletOffset);
        Point2D.Double bEnd = b.getLocation(gameTime + 1 + bulletOffset);
        double startDistance = bStart.distance(source);
        double endDistance = bEnd.distance(source);
        double startRadius = (gameTime - fireTime + waveOffset) * speed;
        double endRadius = (gameTime - fireTime + 1 + waveOffset) * speed;
        if (startDistance < startRadius || endDistance > startDistance) {
          continue;
        }
        bulletPassed = false;
        if (endDistance > endRadius) {
          continue;
        }

        Point2D.Double shadowStart, shadowEnd;
        if (startDistance <= endRadius) {
          shadowStart = bStart;
        } else {
          shadowStart = Geom.circleLineSegIntercept(bStart, bEnd, source, endRadius);
        }
        if (endDistance >= startRadius) {
          shadowEnd = bEnd;
        } else {
          shadowEnd = Geom.circleLineSegIntercept(bStart, bEnd, source, startRadius);
        }
        if (trackPreciseShadows) {
          shadow = Range.fromUnsorted(Geom.offsetPrecise(source, shadowStart, absoluteBearing),
                                      Geom.offsetPrecise(source, shadowEnd, absoluteBearing));
        }
        Range GFRange = getGFRange(new Range(
            Geom.offset(source, shadowStart, absoluteBearing),
            Geom.offset(source, shadowEnd, absoluteBearing)));
        if (GFRange.start < 0.999 || GFRange.end > -0.999) {
          if (newShadows == null) {
            newShadows = new double[BINS.nBins];
          }
          for (int bin = BINS.getBin(GFRange.start); bin <= BINS.getBin(GFRange.end); bin++) {
            if (waveOffset == bulletOffset) {
              newShadows[bin] += (1 - newShadows[bin]) * BINS.binWeight(GFRange, bin);
            } else {
              newShadows[bin] += 0.5 * BINS.binWeight(GFRange, bin);
            }
          }
        }
      }
    }

    if (newShadows != null) {
      for (int bin = 0; bin < newShadows.length; bin++) {
        if (newShadows[bin] > 0) {
          s[bin] += (1 - s[bin]) * newShadows[bin];
        }
      }
    }

    return new boolean[] {bulletPassed, newShadows == null};
  }

  public boolean addBulletShadows(Bullet b, double[] s) {
    boolean shadowsChanged = false;
    for (long time = Math.max(b.fireTime, fireTime); ; time++) {
      boolean[] result = addBulletShadowsForTime(b, time, s);
      shadowsChanged |= result[1];
      if (result[0]) {
        return shadowsChanged;
      }
    }
  }

  public boolean addBulletShadows(Bullet b) {
    return addBulletShadows(b, shadows);
  }

  public int getTicksUntilBreak(PredictState state) {
    int closeTicks = (int)(Geom.getMinDistanceToBot(source, state.location) / speed);
    return closeTicks - (int)(state.gameTime - fireTime);
  }

  public int getTicksUntilPasses(PredictState state) {
    return getTicksUntilPasses(state.location, state.gameTime);
  }

  public int getTicksUntilPasses(Point2D.Double location, long time) {
    int passTicks = 1 + (int)(Geom.getMaxDistanceToBot(source, location) / speed);
    return passTicks - (int)(time - fireTime);
  }

  // https://robowiki.net/wiki/Waves/Precise_Intersection
  // various early exits for efficiency
  // The arithmetic and the order of every step are those of the version that built a Point2D for each corner and
  // intercept and an array for each pair of intercepts; the results are the same bit for bit (WaveFoamTest), but
  // no object is made on the way, which is what the garbage collector's pauses were counting.
  private static final double[] SCRATCH_X = new double[24];
  private static final double[] SCRATCH_Y = new double[24];
  private static final Foam FOAM_MIDAIR = new Foam(MIDAIR, null);
  private static final Foam FOAM_PASSED = new Foam(PASSED, null);

  public Foam getFoam(PredictState state) {
    return foam(source, fireTime, speed, absoluteBearing, state);
  }

  /** The intersection of the wave with a bot at {@code state}, from the wave's own numbers (a test seam). */
  static Foam foam(Point2D.Double source, long fireTime, double speed, double absoluteBearing, PredictState state) {
    double radius = (state.gameTime - fireTime) * speed;
    double nextRadius = radius + speed;
    double distance = state.location.distance(source);

    if (radius <= 0) {
      return FOAM_MIDAIR;
    }
    if (nextRadius < distance - Geom.MAX_BOT_HALF_WIDTH) {
      return FOAM_MIDAIR;
    }
    if (radius > distance + Geom.MAX_BOT_HALF_WIDTH) {
      return FOAM_PASSED;
    }

    double radiusSq0 = MathUtils.sqr(radius);
    double radiusSq1 = MathUtils.sqr(nextRadius);
    double yLo = state.location.y - 18;
    double yHi = state.location.y + 18;
    double xLo = state.location.x - 18;
    double xHi = state.location.x + 18;
    double[] ix = SCRATCH_X;
    double[] iy = SCRATCH_Y;
    int n = 0;
    double maxCornerDistanceSq = 0;

    for (int i = 0; i < 2; i++) {
      double cx = i == 0 ? xLo : xHi;
      for (int j = 0; j < 2; j++) {
        double cy = j == 0 ? yLo : yHi;
        double dx = source.x - cx;
        double dy = source.y - cy;
        double cornerDistance = dx * dx + dy * dy;
        if (cornerDistance >= radiusSq0 && cornerDistance <= radiusSq1) {
          ix[n] = cx;
          iy[n] = cy;
          n++;
        }
        if (cornerDistance > maxCornerDistanceSq) {
          maxCornerDistanceSq = cornerDistance;
        }
      }
    }

    if (radius > Math.sqrt(maxCornerDistanceSq)) {
      return FOAM_PASSED;
    }

    for (int beforeTick = 0; beforeTick < 2; beforeTick++) {
      double radiusSq = beforeTick == 0 ? radiusSq0 : radiusSq1;
      for (int k = 0; k < 2; k++) {
        double y = k == 0 ? yLo : yHi;
        double root = radiusSq - MathUtils.sqr(y - source.y);
        if (root >= 0) {
          root = Math.sqrt(root);
          double x1 = source.x + root;
          if (MathUtils.inBounds(x1, xLo, xHi)) {
            ix[n] = x1;
            iy[n] = y;
            n++;
          }
          double x2 = source.x - root;
          if (MathUtils.inBounds(x2, xLo, xHi)) {
            ix[n] = x2;
            iy[n] = y;
            n++;
          }
        }
      }
      for (int k = 0; k < 2; k++) {
        double x = k == 0 ? xLo : xHi;
        double root = radiusSq - MathUtils.sqr(x - source.x);
        if (root >= 0) {
          root = Math.sqrt(root);
          double y1 = source.y + root;
          if (MathUtils.inBounds(y1, yLo, yHi)) {
            ix[n] = x;
            iy[n] = y1;
            n++;
          }
          double y2 = source.y - root;
          if (MathUtils.inBounds(y2, yLo, yHi)) {
            ix[n] = x;
            iy[n] = y2;
            n++;
          }
        }
      }
    }

    if (n == 0) {
      return FOAM_MIDAIR;
    }

    Range range = new Range();
    for (int i = 0; i < n; i++) {
      range.update(Geom.offset(source, ix[i], iy[i], absoluteBearing));
    }
    return new Foam(nextRadius > Math.sqrt(maxCornerDistanceSq) ?
        WILL_PASS_THIS_TICK: BREAKING, range);
  }

  public static class Foam {
    public final int status;
    public final Range hitOffsetRange;

    public Foam(int status, Range hitOffsetRange) {
      this.status = status;
      this.hitOffsetRange = hitOffsetRange;
    }
  }
}
