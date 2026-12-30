package hadur117.core.policy;

/**
 * POW-39: bullet power chosen by the share of the battle's score it is expected to leave us with.
 *
 * <p>The other power rules each look at one thing, and the energy race (POW-17) solves the rest of the
 * round on a grid of seven powers. This one prices every power from 0.1 to 3.0 in steps of 0.05 in
 * closed form, each tick, on four questions:</p>
 * <ol>
 * <li>How fast does each side lose energy? Firing costs the power each time the gun is cool, a hit
 *     gives three times the power back, and being hit costs the bullet's damage. Hit chances are this
 *     battle's own counts with a prior, moved to another power by the ratio of escape angles.</li>
 * <li>How long does the round last at those rates? Until the first side's energy would run out.</li>
 * <li>Who is left alive? At that moment the expected energy margin between the two sides has a spread
 *     that comes from the hits being chance; the chance we win is the chance that margin is on our
 *     side, on a normal curve.</li>
 * <li>What is that worth? Each side's bullet damage for the round, the bonus a kill pays on it, and the
 *     survivor's 60 points, added to the battle's score so far and read as our share of both scores,
 *     which is what the rumble ranks by.</li>
 * </ol>
 *
 * <p>Within 100 px the shot is near full power whatever the sums say. Kill shots, the energy we can pay
 * and the endgame stay with the rules that follow it in the duel. Six counters and four totals; nothing
 * is allocated per tick (RES-2). The design is read from BeepBoop 2.0 by Kevin Clark, whose robot
 * publishes its source; the model of who is left alive and the share objective for the whole battle are
 * ours.</p>
 */
public final class ScorePower {

    /** The step between candidate powers. */
    static final double STEP = 0.05;
    /** Survival 50 and last survivor 10. */
    static final double ALIVE = 60.0;
    /** The bonus on a round's bullet damage for the side that kills. */
    static final double KILL_BONUS = 0.2;
    /** The prior: this many hits in this many shots. */
    static final double PRIOR_HITS = 1.0;
    static final double PRIOR_SHOTS = 12.0;
    /** The enemy's hit rate is taken to be no more than this, and ours no less than theirs. */
    static final double THEIR_CEILING = 0.15;
    /** Inside this range the shot goes at {@link #CLOSE_POWER}. */
    static final double CLOSE_RANGE = 100.0;
    static final double CLOSE_POWER = 2.95;
    /** The enemy's power before one of its bullets has resolved. */
    static final double THEIR_FIRST_POWER = 2.0;
    private static final double LEAST_DRAIN = 1e-4;

    private double ourShots, ourHits, ourAngles;
    private double theirShots, theirHits, theirAngles;
    private double theirLastPower = Double.NaN;
    private double roundOurs, roundTheirs;
    private double battleOurs, battleTheirs;
    private double lastChance = Double.NaN;
    private double lastShare;

    /** A new opponent: forget everything. */
    public void clear() {
        ourShots = ourHits = ourAngles = 0;
        theirShots = theirHits = theirAngles = 0;
        theirLastPower = Double.NaN;
        roundOurs = roundTheirs = 0;
        battleOurs = battleTheirs = 0;
        lastChance = Double.NaN;
    }

    /**
     * One of our bullets resolved.
     *
     * @param power its power
     * @param hit whether it hit
     */
    public void ours(double power, boolean hit) {
        if (!(power > 0)) return;
        ourShots++;
        ourAngles += escapeAngle(power);
        if (hit) {
            ourHits++;
            roundOurs += damage(power);
        }
    }

    /**
     * One of their bullets resolved.
     *
     * @param power its power
     * @param hit whether it hit
     */
    public void theirs(double power, boolean hit) {
        if (!(power > 0)) return;
        theirShots++;
        theirAngles += escapeAngle(power);
        theirLastPower = power;
        if (hit) {
            theirHits++;
            roundTheirs += damage(power);
        }
    }

    /**
     * A round ended: its damage and the survivor's points join the battle's score.
     *
     * @param won whether we were left alive
     */
    public void roundEnded(boolean won) {
        battleOurs += roundOurs * (won ? 1 + KILL_BONUS : 1) + (won ? ALIVE : 0);
        battleTheirs += roundTheirs * (won ? 1 : 1 + KILL_BONUS) + (won ? 0 : ALIVE);
        roundOurs = roundTheirs = 0;
    }

    /**
     * The power to fire.
     *
     * @param ourEnergy our energy
     * @param theirEnergy the enemy's
     * @param distance the range, px
     * @param coolingRate the gun heat lost a tick
     * @return the power, or NaN when no shot can be paid for
     */
    public double choose(double ourEnergy, double theirEnergy, double distance, double coolingRate) {
        lastChance = Double.NaN;
        lastShare = Double.NEGATIVE_INFINITY;
        if (!(ourEnergy > 0.1) || !(theirEnergy >= 0) || !(coolingRate > 0)) return Double.NaN;
        if (distance < CLOSE_RANGE) return Math.min(CLOSE_POWER, ourEnergy);
        double theirPower = Math.max(0.1, Math.min(Double.isNaN(theirLastPower) ? THEIR_FIRST_POWER : theirLastPower,
            Math.max(0.1, theirEnergy)));
        double theirRate = Math.min(THEIR_CEILING, rate(theirHits, theirShots, theirAngles, theirPower));
        double best = Double.NaN;
        double bestShare = Double.NEGATIVE_INFINITY;
        int steps = (int) Math.round((3.0 - 0.1) / STEP);
        for (int i = steps; i >= 0; i--) {
            double power = 0.1 + i * STEP;
            if (power > ourEnergy) continue;
            double ourRate = Math.max(Math.min(THEIR_CEILING, rate(theirHits, theirShots, theirAngles, power)),
                rate(ourHits, ourShots, ourAngles, power));
            double share = share(power, ourRate, theirPower, theirRate, ourEnergy, theirEnergy, coolingRate);
            if (share > bestShare) {
                bestShare = share;
                best = power;
            }
        }
        return best;
    }

    /** The chance of winning the round that the last {@link #choose} gave the power it picked; NaN when it picked none by the sums. */
    public double lastChance() {
        return lastChance;
    }

    private double share(double power, double ourRate, double theirPower, double theirRate,
                         double ourEnergy, double theirEnergy, double coolingRate) {
        double ourGap = Math.ceil((1.0 + power / 5.0) / coolingRate);
        double theirGap = Math.ceil((1.0 + theirPower / 5.0) / coolingRate);
        double weDeal = damage(power) * ourRate / ourGap;
        double theyDeal = damage(theirPower) * theirRate / theirGap;
        double ourDrain = Math.max(LEAST_DRAIN, theyDeal + power * (1.0 - 3.0 * ourRate) / ourGap);
        double theirDrain = Math.max(LEAST_DRAIN, weDeal + theirPower * (1.0 - 3.0 * theirRate) / theirGap);
        double ticks = Math.min(ourEnergy / ourDrain, theirEnergy / theirDrain);
        // The energy margin when the first side is expected to run out, and its spread from the hits being chance.
        double margin = (ourEnergy - ourDrain * ticks) - (theirEnergy - theirDrain * ticks);
        double ourSwing = damage(power) + 3.0 * power;
        double theirSwing = damage(theirPower) + 3.0 * theirPower;
        double spread = Math.sqrt(ticks / ourGap * ourRate * (1.0 - ourRate) * ourSwing * ourSwing
            + ticks / theirGap * theirRate * (1.0 - theirRate) * theirSwing * theirSwing);
        double win = spread > 1e-9 ? normal(margin / spread) : margin > 0 ? 1.0 : margin < 0 ? 0.0 : 0.5;
        double ours = (roundOurs + weDeal * ticks) * (1.0 + KILL_BONUS * win) + ALIVE * win;
        double theirs = (roundTheirs + theyDeal * ticks) * (1.0 + KILL_BONUS * (1.0 - win)) + ALIVE * (1.0 - win);
        double all = battleOurs + battleTheirs + ours + theirs;
        double share = all > 0 ? (battleOurs + ours) / all : 0.5;
        if (Double.isNaN(lastChance) || share > lastShare) {
            lastShare = share;
            lastChance = win;
        }
        return share;
    }

    /** A hit rate at {@code power}: the counts with the prior, moved from the mean escape angle of the shots counted. */
    private static double rate(double hits, double shots, double angles, double power) {
        double r = (hits + PRIOR_HITS) / (shots + PRIOR_SHOTS);
        if (shots > 0) r *= (angles / shots) / escapeAngle(power);
        return Math.max(0.001, Math.min(0.999, r));
    }

    /** The widest angle a target can get off the line of a bullet of this power. */
    static double escapeAngle(double power) {
        return Math.asin(8.0 / (20.0 - 3.0 * power));
    }

    /** The damage a bullet of this power does. */
    static double damage(double power) {
        return 4.0 * power + Math.max(0.0, 2.0 * (power - 1.0));
    }

    /** The standard normal curve's share below {@code z} (Abramowitz and Stegun 26.2.17, error under 1e-7). */
    static double normal(double z) {
        double x = Math.abs(z);
        double t = 1.0 / (1.0 + 0.2316419 * x);
        double poly = t * (0.319381530 + t * (-0.356563782 + t * (1.781477937 + t * (-1.821255978 + t * 1.330274429))));
        double tail = Math.exp(-0.5 * x * x) / Math.sqrt(2.0 * Math.PI) * poly;
        return z >= 0 ? 1.0 - tail : tail;
    }
}
