package hadur117.core.move;

import hadur117.core.model.Wave;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * MOVE-111: a danger map over the guess factor where a move ends. It adds two densities, each a Gaussian of
 * {@link #BANDWIDTH} guess factor over the guess factors recorded in the nearest past states of this battle:
 * the "habit" (where we ended on every enemy wave that has broken, which is what a learner gun has seen of
 * us) and the "seen" shots (the guess factor of enemy bullets whose line we learned: hits on us and bullets
 * that met ours). A state is how we stood when the enemy fired: our speed square to its line, scans since
 * our last reversal, room to the wall ahead, acceleration, range and the bullet's power. Each density takes
 * the nearest {@code 1.5 * sqrt(n)} states, between {@link #MIN_NEAR} and {@link #MAX_NEAR}. The map has no
 * view weights and no warm-up: it prices from the second wave on.
 */
final class EndMap {
    /** Width of the Gaussian over a recorded guess factor. */
    static final double BANDWIDTH = 0.15;
    /** Fewest and most nearest states a density takes. */
    static final int MIN_NEAR = 6;
    static final int MAX_NEAR = 40;
    /** The oldest records are dropped past this many a store. */
    static final int CAP = 6000;
    /** Fewest records in a store for it to give a density. */
    static final int MIN_RECORDS = 3;
    /** The state's scale: what one unit of each feature is worth against the others. */
    private static final double[] SCALE = {8.0, 60.0, 1.5, 2.0, 400.0, 3.0};

    /** One store of states and the guess factor recorded in each. */
    private static final class Store {
        final List<double[]> states = new ArrayList<>();
        final List<Double> gfs = new ArrayList<>();

        void add(double[] state, double gf) {
            if (states.size() >= CAP) {
                states.remove(0);
                gfs.remove(0);
            }
            states.add(state);
            gfs.add(gf);
        }

        /** The guess factors recorded in the states nearest {@code at}, nearest {@code 1.5 * sqrt(n)} of them. */
        double[] nearest(double[] at) {
            int n = states.size();
            if (n < MIN_RECORDS) return new double[0];
            int k = Math.min(n, (int) Math.min(MAX_NEAR, Math.max(MIN_NEAR, 1.5 * Math.sqrt(n))));
            double[] bestD = new double[k];
            double[] bestG = new double[k];
            java.util.Arrays.fill(bestD, Double.POSITIVE_INFINITY);
            for (int i = 0; i < n; i++) {
                double[] s = states.get(i);
                double d = 0;
                for (int j = 0; j < at.length; j++) {
                    double x = s[j] - at[j];
                    d += x * x;
                }
                if (d >= bestD[k - 1]) continue;
                int p = k - 1;
                while (p > 0 && bestD[p - 1] > d) {
                    bestD[p] = bestD[p - 1];
                    bestG[p] = bestG[p - 1];
                    p--;
                }
                bestD[p] = d;
                bestG[p] = gfs.get(i);
            }
            return bestG;
        }
    }

    private final Store habit = new Store();
    private final Store seen = new Store();
    /** The nearest guess factors per wave, kept while the wave is surfed so each option's price reuses them. */
    private final Map<Wave, double[][]> near = new IdentityHashMap<>();
    private int nearAtHabit = -1;
    private int nearAtSeen = -1;

    /** The state of the wave's target when the enemy fired, scaled. */
    static double[] state(Wave w) {
        return new double[] {
            Math.abs(w.lateralVelocity()) / SCALE[0],
            Math.min(60, w.targetTicksSinceReversal) / SCALE[1],
            Math.min(1.5, w.targetWallDistance) / SCALE[2],
            w.targetAccel / SCALE[3],
            w.targetDistance / SCALE[4],
            w.bulletPower() / SCALE[5]};
    }

    /** Where we ended on a wave that has broken, whether or not it hit. */
    void addHabit(Wave w, double gf) {
        habit.add(state(w), gf);
        near.remove(w);
    }

    /** The guess factor of an enemy bullet whose line we learned: it hit us or met one of ours. */
    void addSeen(Wave w, double gf) {
        seen.add(state(w), gf);
    }

    /** The map's value at guess factor {@code gf} for {@code w}: habit density plus seen-shots density. */
    double density(Wave w, double gf) {
        if (habit.states.size() != nearAtHabit || seen.states.size() != nearAtSeen) {
            near.clear();
            nearAtHabit = habit.states.size();
            nearAtSeen = seen.states.size();
        }
        double[][] n = near.get(w);
        if (n == null) {
            double[] st = state(w);
            n = new double[][] {habit.nearest(st), seen.nearest(st)};
            near.put(w, n);
        }
        return mean(n[0], gf) + mean(n[1], gf);
    }

    private static double mean(double[] gfs, double gf) {
        if (gfs.length == 0) return 0;
        double s = 0;
        for (double g : gfs) {
            double z = (gf - g) / BANDWIDTH;
            s += Math.exp(-0.5 * z * z);
        }
        return s / gfs.length;
    }

    int habitSize() {
        return habit.states.size();
    }

    int seenSize() {
        return seen.states.size();
    }
}
