package hadur117.core.move;

import java.util.Arrays;

/**
 * TIME-23: robot states one after the other on plain numbers: a drive the path mover plays, or the part of
 * one that a wave's front is on. The mover plays thousands of states a tick and drops them all at its end,
 * so it keeps its tracks and fills them again.
 */
final class Track {

    double[] x = new double[48];
    double[] y = new double[48];
    double[] heading = new double[48];
    double[] velocity = new double[48];
    long[] time = new long[48];
    int n;

    Track clear() {
        n = 0;
        return this;
    }

    void add(double atX, double atY, double facing, double speed, long tick) {
        if (n == x.length) {
            x = Arrays.copyOf(x, 2 * n);
            y = Arrays.copyOf(y, 2 * n);
            heading = Arrays.copyOf(heading, 2 * n);
            velocity = Arrays.copyOf(velocity, 2 * n);
            time = Arrays.copyOf(time, 2 * n);
        }
        x[n] = atX;
        y[n] = atY;
        heading[n] = facing;
        velocity[n] = speed;
        time[n++] = tick;
    }

    /** Adds state {@code i} of another track. */
    void add(Track o, int i) {
        add(o.x[i], o.y[i], o.heading[i], o.velocity[i], o.time[i]);
    }

    /** Adds every state of another track. */
    void addAll(Track o) {
        for (int i = 0; i < o.n; i++) add(o, i);
    }
}
