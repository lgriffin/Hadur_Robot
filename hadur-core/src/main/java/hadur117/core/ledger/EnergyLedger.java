package hadur117.core.ledger;

import hadur117.core.physics.Rules;
import java.util.Arrays;

/**
 * Explains the enemy's energy changes between two scans, so that only a drop the enemy
 * spent on a bullet becomes a wave (WAVE-1, WAVE-2).
 *
 * <p>Between scans the enemy's energy moves for four reasons besides firing: our bullets
 * hit it, its bullets hit us (it gains 3 × power), it hits a wall, or the robots collide.
 * The events for the first two and the last arrive in the same tick as the scan that
 * shows their effect, and are processed before it, so they are held here until the scan.
 * Wall hits have no event; they show as the enemy's velocity dropping to zero faster
 * than it can brake, next to a wall.</p>
 *
 * <p>1.20 read every raw drop in [0.1, 3.0] as a shot. Drops the ledger explains away
 * are counted as phantom waves; drops it recovers from outside that range as hidden
 * shots.</p>
 *
 * <p>WAVE-3: a shot found on the same interval as an inferred wall hit ({@link #wallDamage})
 * splits one unexplained drop between the two by a heuristic, not a certain read, so
 * {@link Reading#uncertain()} flags it and its power is clamped to the nearest legal bullet
 * power. {@code HadurCore} carries the flag onto the movement wave it becomes, and
 * {@code SurfMover} halves such a wave's danger rather than trusting it like a clean one.</p>
 *
 * <p>WAVE-6: a drop a little over 3.0 from a robot that stops dead at a wall is a power-3 shot fired on the touch
 * ({@link #wallTouch}); it becomes a wave of power 3 and is not flagged uncertain.</p>
 *
 * <p>Where it sits in the tick: {@code HadurCore} feeds it {@link #ourBulletHit},
 * {@link #enemyBulletHitUs} and {@link #robotsCollided} from the tick's events, then calls
 * {@link #scan} with the duel opponent's scan. A {@link Reading} whose {@link Reading#shot()}
 * is true becomes the enemy's firing wave at power {@link Reading#corrected()}, and also
 * heats the enemy's gun in the END-1 estimate. {@link #newRound()} clears it at each round's
 * start and when a melee ends and the duel's tracking starts again.</p>
 *
 * <p>The sign convention is the drop's: a positive {@code raw} or {@code corrected} value
 * is energy the enemy lost. All energies are in the engine's energy points. The ledger may
 * depend only on the engine's rules ({@link Rules}), so nothing the gun or the movement
 * thinks can change which drops become waves ({@code ArchitectureTest.ledgerIsLeaf}). It
 * holds a fixed handful of fields, so nothing in it grows over a battle.</p>
 */
public final class EnergyLedger {

    /** WAVE-2's lower bound: the weakest bullet, 0.1 energy. */
    public static final double MIN_SHOT = Rules.MIN_BULLET_POWER;
    /** WAVE-2's upper bound: the strongest bullet, 3.0 energy. */
    public static final double MAX_SHOT = Rules.MAX_BULLET_POWER;
    /** A robot touching a wall has its centre half a robot (18 px) from it; allow for scan rounding. */
    static final double WALL_MARGIN = 18 + 1.0;

    /**
     * One scan's reading. {@code corrected} is the part of the drop spent on a bullet.
     *
     * <p>{@code phantom} and {@code hidden} compare the ledger with 1.20's rule (every raw
     * drop in [0.1, 3.0] is a shot): a phantom is a drop 1.20 would have surfed that the
     * ledger explained away; a hidden shot is one the ledger found that 1.20 would have
     * missed. The core counts both in the round statistics.</p>
     */
    public static final class Reading {
        private final double raw;
        private final double corrected;
        private final double wallDamage;
        private final boolean shot;
        private final boolean phantom;
        private final boolean hidden;
        private final boolean uncertain;
        private final double guess;

        /**
         * A reading as {@link EnergyLedger#scan} makes it.
         *
         * @param raw the energy lost since the last scan, as read
         * @param corrected the loss left once hits, refunds, collisions and wall damage are taken out
         * @param wallDamage the wall damage inferred for this interval, or 0
         * @param shot whether {@code corrected} is a bullet's power (WAVE-2)
         * @param phantom whether {@code raw} looked like a shot but {@code corrected} is not
         * @param hidden whether {@code corrected} is a shot but {@code raw} did not look like one
         * @param uncertain WAVE-3: whether a wall hit was inferred on the same interval as this shot
         */
        public Reading(double raw, double corrected, double wallDamage, boolean shot, boolean phantom,
                       boolean hidden, boolean uncertain) {
            this(raw, corrected, wallDamage, shot, phantom, hidden, uncertain, corrected);
        }

        /**
         * A reading with a best-guess power (SHIELD-14), as {@link EnergyLedger#scan} makes it.
         *
         * @param guess the power the ledger thinks an uncertain shot most likely had; {@code corrected} otherwise
         */
        public Reading(double raw, double corrected, double wallDamage, boolean shot, boolean phantom,
                       boolean hidden, boolean uncertain, double guess) {
            this.guess = guess;
            this.raw = raw;
            this.corrected = corrected;
            this.wallDamage = wallDamage;
            this.shot = shot;
            this.phantom = phantom;
            this.hidden = hidden;
            this.uncertain = uncertain;
        }

        /** The energy the enemy lost since the last scan, as read (negative if it gained), in energy. */
        public double raw() {
            return raw;
        }

        /** The loss the ledger could not explain, in energy: the bullet power when {@link #shot()} is true. */
        public double corrected() {
            return corrected;
        }

        /** The wall damage the ledger inferred for this interval, in energy, or 0 if none. */
        public double wallDamage() {
            return wallDamage;
        }

        /** Whether the corrected drop is a bullet's power, in [0.1, 3.0] (WAVE-2), so a firing wave is due. */
        public boolean shot() {
            return shot;
        }

        /** Whether the raw drop would have been a shot to 1.20 but the ledger explained it away. */
        public boolean phantom() {
            return phantom;
        }

        /** Whether the ledger found a shot that the raw drop, outside [0.1, 3.0], hid. */
        public boolean hidden() {
            return hidden;
        }

        /**
         * WAVE-3: whether a wall hit was inferred over the same interval as this shot, so the
         * split between wall damage and bullet power is a guess rather than a clean read.
         * Only meaningful when {@link #shot()} is true.
         */
        public boolean uncertain() {
            return uncertain;
        }

        /**
         * SHIELD-14: the power an uncertain shot most likely had: of the powers left by each
         * impact speed the wall hit could have had, the one nearest the enemy's last sure shot.
         * Equals {@link #corrected()} for a shot that is not uncertain, and when there is no
         * previous sure shot this round or no legal candidate.
         */
        public double guess() {
            return guess;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Reading)) return false;
            Reading that = (Reading) o;
            return Double.compare(raw, that.raw) == 0
                && Double.compare(corrected, that.corrected) == 0
                && Double.compare(wallDamage, that.wallDamage) == 0
                && shot == that.shot
                && phantom == that.phantom
                && hidden == that.hidden
                && uncertain == that.uncertain
                && Double.compare(guess, that.guess) == 0;
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(raw, corrected, wallDamage, shot, phantom, hidden, uncertain, guess);
        }

        @Override
        public String toString() {
            return "Reading[raw=" + raw + ", corrected=" + corrected + ", wallDamage=" + wallDamage
                + ", shot=" + shot + ", phantom=" + phantom + ", hidden=" + hidden
                + ", uncertain=" + uncertain + ", guess=" + guess + "]";
        }

        /** The reading for a round's first scan: nothing to compare with, so no shot. */
        static final Reading FIRST = new Reading(0, 0, 0, false, false, false, false);
    }

    /** The field's size, in px, for telling whether the enemy is next to a wall. */
    private final double fieldWidth;
    private final double fieldHeight;
    /** Whether a scan has set the baseline since the last {@link #newRound()}. */
    private boolean seen;
    /** The last scan's energy, velocity (px/tick, signed) and tick. */
    private double lastEnergy;
    private double lastVelocity;
    private long lastTime;
    /**
     * Corrections held since the last scan, in energy: damage our bullets did, the refund
     * the enemy got for hitting us, and collision damage. Each is cleared by the next scan.
     */
    private double ourDamage;
    private double theirRefund;
    private double collisionDamage;
    /** WAVE-5: our energy and tick at the last {@link #ourTick}, and the drain ticks since the last scan. */
    private boolean ourSeen;
    private double lastOurEnergy;
    private long lastOurTime;
    private int drainTicks;
    /** SHIELD-14: the corrected power of the latest sure shot this round, or NaN. */
    private double lastSurePower = Double.NaN;

    /**
     * A ledger for a field of the given size.
     *
     * @param fieldWidth the field's width, in px
     * @param fieldHeight the field's height, in px
     */
    public EnergyLedger(double fieldWidth, double fieldHeight) {
        this.fieldWidth = fieldWidth;
        this.fieldHeight = fieldHeight;
    }

    /** Forgets the last scan; the next scan only sets the baseline. */
    public void newRound() {
        seen = false;
        lastSurePower = Double.NaN;
        ourDamage = 0;
        theirRefund = 0;
        collisionDamage = 0;
        ourSeen = false;
        drainTicks = 0;
    }

    /**
     * WAVE-5: our own energy at {@code time}, offered every tick of a duel (scanned or not).
     * Robocode's inactivity rule takes {@link Rules#INACTIVITY_DRAIN} from every robot on a
     * turn when none has been damaged for a long while. If ours fell by exactly that since
     * the previous tick and nothing of ours explains it, this is a drain turn, and the enemy
     * lost the same 0.1 on it: the next {@link #scan} takes it off the enemy's drop, so it
     * is not read as a 0.1 shot and does not turn a real shot into a different power.
     *
     * @param time the tick
     * @param energy our energy this tick
     * @param explained whether something of ours moves our energy: a shot left last tick, or
     *     a bullet hit us, our bullet hit, or a wall or robot was hit this tick
     */
    public void ourTick(long time, double energy, boolean explained) {
        if (ourSeen && time == lastOurTime + 1 && !explained
                && Math.abs((lastOurEnergy - energy) - Rules.INACTIVITY_DRAIN) < EPSILON) {
            drainTicks++;
        }
        ourSeen = true;
        lastOurEnergy = energy;
        lastOurTime = time;
    }

    /**
     * One of our bullets of {@code power} hit the enemy (WAVE-1): its damage,
     * {@link Rules#getBulletDamage(double)}, is part of the next drop.
     *
     * @param power the bullet's power, in energy
     */
    public void ourBulletHit(double power) {
        ourDamage += Rules.getBulletDamage(power);
    }

    /**
     * An enemy bullet of {@code power} hit us; the enemy gains 3 × power (WAVE-1). The
     * refund can cancel a shot on the same tick out of the raw drop, so it is added back.
     *
     * @param power the enemy bullet's power, in energy
     */
    public void enemyBulletHitUs(double power) {
        theirRefund += Rules.getBulletHitBonus(power);
    }

    /** The robots collided; each loses {@link Rules#ROBOT_HIT_DAMAGE}. */
    public void robotsCollided() {
        collisionDamage += Rules.ROBOT_HIT_DAMAGE;
    }

    /**
     * Reads the enemy's energy from a scan at {@code time}. The enemy is at ({@code x},
     * {@code y}) moving at {@code velocity}.
     *
     * <p>The drop since the last scan is corrected in this order (WAVE-1): our bullets'
     * damage and collision damage are taken off it, the enemy's refund for hitting us is
     * added back to it, the inactivity drain of WAVE-5 is taken off, and then any wall damage is taken off. What is left is a shot only
     * if it lies in [0.1, 3.0] (WAVE-2). The held corrections are cleared either way, so each
     * applies to one scan only.</p>
     *
     * @param time the scan's tick
     * @param energy the enemy's energy
     * @param velocity the enemy's velocity, in px/tick (signed)
     * @param x the enemy's x, in px
     * @param y the enemy's y, in px
     * @return the reading; {@code Reading.FIRST} (no shot) for a round's first scan
     */
    public Reading scan(long time, double energy, double velocity, double x, double y) {
        if (!seen) {
            // Nothing to compare with: this scan is only the baseline.
            seen = true;
            remember(time, energy, velocity);
            return Reading.FIRST;
        }
        // Ticks since the last scan: more than 1 when scans were missed. The wall test
        // needs it to tell braking from a crash.
        long elapsed = Math.max(1, time - lastTime);
        double raw = lastEnergy - energy;
        // WAVE-5: each drain tick since the last scan took 0.1 off the enemy too.
        double explained = raw - ourDamage + theirRefund - collisionDamage
            - drainTicks * Rules.INACTIVITY_DRAIN;
        // A collision can stop the enemy as dead as a wall can, and the two cannot be told
        // apart, so no wall hit is inferred on a scan that follows a collision.
        double wall = collisionDamage == 0
            ? wallDamage(explained, lastVelocity, velocity, x, y, elapsed) : 0;
        double corrected = explained - wall;
        // WAVE-6: a full-power shot fired on the tick the enemy touches a wall drops its energy by a little over 3.
        double touch = wall == 0 && collisionDamage == 0
            ? wallTouch(explained, lastVelocity, velocity, x, y, elapsed) : 0;
        if (touch > 0) {
            wall = touch;
            corrected = MAX_SHOT;
        }
        boolean rawShot = isShot(raw);
        boolean shot = isShot(corrected);
        // WAVE-3: a wall hit was inferred on the same interval as a shot-sized remainder, so
        // the split between the two is a guess; clamp to the nearest legal power and flag it.
        boolean uncertain = shot && wall > 0 && touch == 0;
        if (uncertain) corrected = Math.max(MIN_SHOT, Math.min(MAX_SHOT, corrected));
        double guess = uncertain ? guessPower(explained, lastVelocity, elapsed, corrected) : corrected;
        if (shot && !uncertain) lastSurePower = corrected;
        remember(time, energy, velocity);
        return new Reading(raw, corrected, wall, shot, rawShot && !shot, shot && !rawShot, uncertain, guess);
    }

    /**
     * SHIELD-14: for an uncertain shot, the candidate power {@code explained - wallDamage(impact)}
     * over the impact speeds {@link #impactSpeeds} lists (for one tick: 1 faster, as scanned,
     * 1 and 2 slower), kept if it is a legal bullet power, nearest the last sure shot's power.
     * Falls back to {@code corrected} with no sure shot yet or no legal candidate.
     */
    private double guessPower(double explained, double previousVelocity, long elapsed, double corrected) {
        if (Double.isNaN(lastSurePower)) return corrected;
        double best = corrected;
        double bestGap = Double.POSITIVE_INFINITY;
        for (double impact : impactSpeeds(Math.abs(previousVelocity), elapsed)) {
            double candidate = explained - Rules.getWallHitDamage(impact);
            if (candidate < MIN_SHOT - EPSILON || candidate > MAX_SHOT + EPSILON) continue;
            double gap = Math.abs(candidate - lastSurePower);
            if (gap < bestGap - EPSILON) {
                bestGap = gap;
                best = Math.max(MIN_SHOT, Math.min(MAX_SHOT, candidate));
            }
        }
        return best;
    }

    /**
     * Energies arrive as doubles, so a 0.1 shot can read as 0.09999999999999998. Drops are
     * compared with this much slack; it is far below the 0.1 step between bullet powers.
     */
    static final double EPSILON = 1e-6;

    /**
     * WAVE-2: only a corrected drop in [0.1, 3.0] is a bullet. The bounds are
     * {@link #MIN_SHOT} and {@link #MAX_SHOT}, widened by {@code EPSILON} for rounding.
     *
     * @param drop an energy loss, in energy
     * @return whether a bullet of that power could have caused it
     */
    public static boolean isShot(double drop) {
        return drop >= MIN_SHOT - EPSILON && drop <= MAX_SHOT + EPSILON;
    }

    /**
     * Damage from a wall hit since the last scan, {@code elapsed} ticks ago, or 0.
     * {@code unexplained} is the drop left after the other corrections.
     *
     * <p>A robot brakes by at most 2 per tick, so stopping dead next to a wall means it hit
     * the wall unless it could have braked in the time since the last scan. The engine
     * applies each tick's acceleration before it checks walls, so the speed at impact is
     * anywhere from {@code elapsed} faster to {@code 2 × elapsed} slower than last scanned,
     * and the damage differs by 0.5 per step. Energy alone can't always say which, so, in
     * order:</p>
     * <ol>
     * <li>if the enemy is not stopped now, was already stopped at the last scan, or is not
     *     within {@link #WALL_MARGIN} of a wall, there was no wall hit;</li>
     * <li>if it could have braked to a stop legally over a scan gap (more than one tick), no
     *     wall hit is assumed, even if a wall hit would explain the drop;</li>
     * <li>a speed whose damage explains the whole drop is taken (no shot): that step is far
     *     likelier than a shot of exactly that power fired as the enemy struck the wall;</li>
     * <li>if it could have braked in the single tick (it was doing 2 px/tick or less), no
     *     wall hit is assumed;</li>
     * <li>otherwise the speed nearest the scanned one that leaves a legal bullet power is
     *     taken, so a shot fired at the wall still becomes a wave, if possibly 0.5 off;</li>
     * <li>failing all that, the damage at the scanned speed is taken.</li>
     * </ol>
     */
    double wallDamage(double unexplained, double previousVelocity, double velocity,
                      double x, double y, long elapsed) {
        // The engine zeroes a robot's velocity when it hits a wall: a moving robot, or one
        // that was already standing, did not just crash.
        if (velocity != 0 || previousVelocity == 0) return 0;
        boolean nearWall = x <= WALL_MARGIN || y <= WALL_MARGIN
            || x >= fieldWidth - WALL_MARGIN || y >= fieldHeight - WALL_MARGIN;
        if (!nearWall) return 0;
        double speed = Math.abs(previousVelocity);
        // Braking at 2 px/tick, could it have stopped in the ticks since the last scan?
        // No robot is faster than 8 px/tick, so any gap of 4 ticks or more returns just
        // below, and impactSpeeds is only ever asked for 1 to 3 ticks (at most 10 speeds).
        boolean couldBrake = speed <= Rules.DECELERATION * elapsed;
        if (couldBrake && elapsed > 1) return 0;
        double[] impacts = impactSpeeds(speed, elapsed);
        for (double impact : impacts) {
            // Damage 0 (2 px/tick or slower) explains nothing, so it cannot be the match.
            double damage = Rules.getWallHitDamage(impact);
            if (damage > 0 && Math.abs(unexplained - damage) < EPSILON) return damage;
        }
        if (couldBrake) return 0;
        for (double impact : impacts) {
            double damage = Rules.getWallHitDamage(impact);
            if (isShot(unexplained - damage)) return damage;
        }
        return Rules.getWallHitDamage(speed);
    }

    /**
     * WAVE-6: the wall damage that rode on a full-power shot, or 0. A robot that stops dead at a wall, having moved at the
     * last scan, and whose unexplained drop is above {@link #MAX_SHOT} by no more than the hardest wall hit it could have
     * made since then (one px/tick of acceleration a tick, any speed in between) fired a bullet of power 3 as it touched
     * the wall; the rest of the drop is the wall's. Without this the drop is over any bullet's power and no wave is made.
     */
    double wallTouch(double unexplained, double previousVelocity, double velocity,
                     double x, double y, long elapsed) {
        // Over a scan gap several shots could add up to the same drop, so only a single tick is read this way.
        if (elapsed != 1 || velocity != 0 || previousVelocity == 0 || unexplained <= MAX_SHOT + EPSILON) return 0;
        boolean nearWall = x <= WALL_MARGIN || y <= WALL_MARGIN
            || x >= fieldWidth - WALL_MARGIN || y >= fieldHeight - WALL_MARGIN;
        if (!nearWall) return 0;
        double fastest = Math.min(Rules.MAX_VELOCITY, Math.abs(previousVelocity) + Rules.ACCELERATION * elapsed);
        double over = unexplained - MAX_SHOT;
        return over <= Rules.getWallHitDamage(fastest) + EPSILON ? over : 0;
    }

    /**
     * Speeds the enemy could have struck the wall at, nearest the scanned {@code speed}
     * first: {@code elapsed} ticks of acceleration by 1 or braking by 2 each.
     *
     * <p>The candidates go in 1 px/tick steps (each step is 0.5 of wall damage): the scanned
     * speed, then one faster and one slower, then two of each, and so on. Faster speeds stop
     * at 8 px/tick (the cap can repeat 8), and slower ones stop above 0, since a robot
     * travelling at 0 does no damage. At most {@code 3 × elapsed + 1} speeds.</p>
     *
     * @param speed the speed at the last scan, in px/tick, not negative
     * @param elapsed ticks since the last scan, at least 1
     * @return the candidate impact speeds, in px/tick, nearest {@code speed} first
     */
    static double[] impactSpeeds(double speed, long elapsed) {
        long up = elapsed;
        long down = 2 * elapsed;
        double[] out = new double[(int) (up + down + 1)];
        int n = 0;
        out[n++] = speed;
        for (long step = 1; step <= Math.max(up, down); step++) {
            if (step <= up) out[n++] = Math.min(speed + step * Rules.ACCELERATION, Rules.MAX_VELOCITY);
            if (step <= down && speed - step > 0) out[n++] = speed - step;
        }
        return Arrays.copyOf(out, n);
    }

    /** Makes this scan the baseline for the next, and clears the held corrections. */
    private void remember(long time, double energy, double velocity) {
        lastTime = time;
        lastEnergy = energy;
        lastVelocity = velocity;
        ourDamage = 0;
        theirRefund = 0;
        collisionDamage = 0;
        drainTicks = 0;
    }
}
