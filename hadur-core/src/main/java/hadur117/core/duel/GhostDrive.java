package hadur117.core.duel;

import hadur117.core.physics.Angles;

/**
 * GHOST-1: the wall-bump drive, a movement and gun routine of its own for the opponents a config line
 * gives {@code mov.ghost}. It stands near a wall, runs at it for four ticks and fires one shot at the end
 * of the run, when its speed is exactly 4 and it is under two pixels from touching the wall. The shot
 * goes out at power 1.59 and the top speed drops to 2 on the same tick, so the wall is met at speed 2,
 * which costs no energy. An observer that credits a robot seen at speed 4 with a wall hit at speed 5
 * (1.5 energy) is left with an energy drop of 0.09, under the smallest legal bullet, and reads no shot.
 *
 * <p>The run starts from {@link #START} px short of contact: speeds 1, 2, 3 and 4 cover 10 px, which
 * leaves 0.8 px at the shot. The routine backs off after each shot to the start again, and starts a run
 * only while its gun will be cool by the end of the run.</p>
 */
final class GhostDrive {

    /** The power of the shot at the end of a run. */
    static final double POWER = 1.59;
    /** Where a run starts, px short of contact with the wall (10 px of run-up and 0.8 px to spare). */
    static final double START = 10.8;
    /** The smallest and largest gap to contact at which the shot goes, px. */
    static final double GAP_MIN = 0.05;
    static final double GAP_MAX = 1.95;
    /** Ticks of a run: the shot goes on the observation after this many ticks of speed. */
    static final int RUN = 4;
    /** The distance from a wall to the centre of a robot touching it, px. */
    static final double HALF = 18;
    /** The top speed on the tick of the shot. */
    static final double SHOT_SPEED = 2;
    private static final double TOP_SPEED = 8;
    private static final double TURN_TOLERANCE = 0.02;
    private static final double STILL = 0.01;

    /** What the drive reads each tick. */
    static final class Situation {
        final double x;
        final double y;
        final double heading;
        final double velocity;
        final double energy;
        final double gunHeat;
        final double coolingRate;
        final double gunHeading;
        final double gunTurnRemaining;
        final double aimAngle;
        final boolean mayFire;
        final double fieldWidth;
        final double fieldHeight;

        Situation(double x, double y, double heading, double velocity, double energy, double gunHeat, double coolingRate, double gunHeading, double gunTurnRemaining, double aimAngle, boolean mayFire, double fieldWidth, double fieldHeight) {
            this.x = x;
            this.y = y;
            this.heading = heading;
            this.velocity = velocity;
            this.energy = energy;
            this.gunHeat = gunHeat;
            this.coolingRate = coolingRate;
            this.gunHeading = gunHeading;
            this.gunTurnRemaining = gunTurnRemaining;
            this.aimAngle = aimAngle;
            this.mayFire = mayFire;
            this.fieldWidth = fieldWidth;
            this.fieldHeight = fieldHeight;
        }

        double x() {
            return x;
        }

        double y() {
            return y;
        }

        double heading() {
            return heading;
        }

        double velocity() {
            return velocity;
        }

        double energy() {
            return energy;
        }

        double gunHeat() {
            return gunHeat;
        }

        double coolingRate() {
            return coolingRate;
        }

        double gunHeading() {
            return gunHeading;
        }

        double gunTurnRemaining() {
            return gunTurnRemaining;
        }

        double aimAngle() {
            return aimAngle;
        }

        boolean mayFire() {
            return mayFire;
        }

        double fieldWidth() {
            return fieldWidth;
        }

        double fieldHeight() {
            return fieldHeight;
        }
    }

    /** What the drive orders: body turn and gun turn in radians, a distance, a top speed, a power (0 for none). */
    static final class Command {
        final double bodyTurn;
        final double ahead;
        final double maxVelocity;
        final double gunTurn;
        final double firePower;

        Command(double bodyTurn, double ahead, double maxVelocity, double gunTurn, double firePower) {
            this.bodyTurn = bodyTurn;
            this.ahead = ahead;
            this.maxVelocity = maxVelocity;
            this.gunTurn = gunTurn;
            this.firePower = firePower;
        }

        double bodyTurn() {
            return bodyTurn;
        }

        double ahead() {
            return ahead;
        }

        double maxVelocity() {
            return maxVelocity;
        }

        double gunTurn() {
            return gunTurn;
        }

        double firePower() {
            return firePower;
        }
    }

    private int wall = -1;
    private boolean reverse;
    private int run;

    /** A new round: no run and no wall chosen. */
    void reset() {
        wall = -1;
        run = 0;
        reverse = false;
    }

    /** The ticks of the run so far (0 when no run is on). */
    int run() {
        return run;
    }

    /** The command for this tick. */
    Command tick(Situation s) {
        double gunTurn = Angles.normalRelativeAngle(s.aimAngle() - s.gunHeading());
        double speed = Math.abs(s.velocity());
        if (wall < 0 || (run == 0 && speed < STILL)) wall = nearestWall(s);
        double gap = gap(s);
        double dir = reverse ? -1 : 1;
        if (run > 0) {
            if (run < RUN && Math.abs(speed - run) < 1e-6) {
                run++;
                return new Command(0, dir * 1000, TOP_SPEED, gunTurn, 0);
            }
            boolean shot = run == RUN && Math.abs(speed - RUN) < 1e-6 && gap >= GAP_MIN && gap <= GAP_MAX
                && s.gunHeat() == 0 && Math.abs(s.gunTurnRemaining()) < Math.toRadians(0.05)
                && s.energy() > POWER + 1 && s.mayFire();
            run = 0;
            // The wall is met at speed 2 whether or not the shot goes: a hit at speed 5 would cost 1.5.
            return new Command(0, dir * 1000, SHOT_SPEED, gunTurn, shot ? POWER : 0);
        }
        double wallHeading = wall * Math.PI / 2;
        double turn = Angles.normalRelativeAngle(wallHeading - s.heading());
        reverse = Math.abs(turn) > Math.PI / 2;
        if (reverse) turn = Angles.normalRelativeAngle(wallHeading + Math.PI - s.heading());
        dir = reverse ? -1 : 1;
        if (Math.abs(turn) > TURN_TOLERANCE) return new Command(turn, 0, TOP_SPEED, gunTurn, 0);
        double delta = gap - START;
        if (Math.abs(delta) > STILL * 2) return new Command(0, dir * delta, TOP_SPEED, gunTurn, 0);
        if (speed > STILL) return new Command(0, 0, TOP_SPEED, gunTurn, 0);
        if (s.gunHeat() <= RUN * s.coolingRate() + 1e-9 && s.energy() > POWER + 1 && s.mayFire()) {
            run = 1;
            return new Command(0, dir * 1000, TOP_SPEED, gunTurn, 0);
        }
        return new Command(0, 0, TOP_SPEED, gunTurn, 0);
    }

    /** The gap from the chosen wall to contact, px. */
    private double gap(Situation s) {
        switch (wall) {
            case 0: return s.fieldHeight() - HALF - s.y();
            case 1: return s.fieldWidth() - HALF - s.x();
            case 2: return s.y() - HALF;
            default: return s.x() - HALF;
        }
    }

    /** The wall a body facing heading {@code n * 90} degrees runs at: 0 north, 1 east, 2 south, 3 west; the nearest. */
    private int nearestWall(Situation s) {
        double[] gaps = {s.fieldHeight() - HALF - s.y(), s.fieldWidth() - HALF - s.x(), s.y() - HALF, s.x() - HALF};
        int best = 0;
        for (int i = 1; i < 4; i++) if (gaps[i] < gaps[best]) best = i;
        return best;
    }
}
