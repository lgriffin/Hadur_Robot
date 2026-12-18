package hadur117.ref.aim;

import hadur117.ref.move.wave.MovementWave;
import hadur117.ref.wave.Bullet;
import hadur117.ref.wave.Wave;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * REF-4: scores aim guess factors by the shadow their bullet casts on the intervals Hadur's own surf plans to
 * occupy, in place of the ported mover's plan. Each record is {@code {fireTime, power, low, high}} with the bearing
 * interval in absolute radians, matched to a ported movement wave by fire time (within 2 ticks) and power.
 */
public final class ExternalShadows {
    private static final double MAX_EXTRA = 0.5;

    private final Supplier<List<MovementWave>> waves;
    private double[][] records = new double[0][];

    public ExternalShadows(Supplier<List<MovementWave>> waves) {
        this.waves = waves;
    }

    /** The plan of this tick; null or empty for none. */
    public void set(double[][] plan) {
        records = plan == null ? new double[0][] : plan;
    }

    private MovementWave match(double[] r) {
        for (MovementWave mw : waves.get()) {
            if (mw.hasBullet && !mw.didHit && Math.abs(mw.fireTime - (long) r[0]) <= 2
                && Math.abs(mw.power - r[1]) < 0.011) return mw;
        }
        return null;
    }

    /** Guess factors whose bullet shadows the middle of each planned interval. */
    public List<Double> helpfulGFs(Wave w) {
        List<Double> gfs = new ArrayList<>();
        for (double[] r : records) {
            MovementWave mw = match(r);
            if (mw == null || r[3] < r[2]) continue;
            w.trackPreciseShadows = true;
            w.shadow = null;
            w.addBulletShadows(new Bullet(mw, (r[2] + r[3]) / 2));
            if (w.shadow != null) {
                double gf = w.getGF(w.shadow.middle());
                if (Math.abs(gf) < 0.99) gfs.add(gf);
            }
            w.trackPreciseShadows = false;
        }
        return gfs;
    }

    /** A danger per guess factor, 1 for no cover of any planned interval down to {@code 1 - MAX_EXTRA} each. */
    public List<Double> dangers(List<Double> gfs, Wave w) {
        List<MovementWave> hit = new ArrayList<>();
        List<int[]> bins = new ArrayList<>();
        for (double[] r : records) {
            MovementWave mw = match(r);
            if (mw == null || r[3] < r[2]) continue;
            hit.add(mw);
            double g1 = mw.getGF(r[2] - mw.absoluteBearing);
            double g2 = mw.getGF(r[3] - mw.absoluteBearing);
            int b1 = Wave.BINS.getBin(Math.min(g1, g2));
            int b2 = Wave.BINS.getBin(Math.max(g1, g2));
            bins.add(new int[] {b1, b2});
        }
        List<Double> out = new ArrayList<>();
        for (double gf : gfs) {
            Bullet bullet = new Bullet(w, w.getBearing(gf));
            double danger = 1;
            for (int i = 0; i < hit.size(); i++) {
                MovementWave mw = hit.get(i);
                double[] s = mw.shadows.clone();
                mw.addBulletShadows(bullet, s);
                int b1 = Math.max(0, bins.get(i)[0]);
                int b2 = Math.min(s.length - 1, bins.get(i)[1]);
                if (b2 < b1) continue;
                double cover = 0;
                for (int b = b1; b <= b2; b++) cover += s[b];
                cover /= (b2 - b1 + 1);
                danger *= 1 - MAX_EXTRA * Math.min(1, cover);
            }
            out.add(danger);
        }
        return out;
    }
}
