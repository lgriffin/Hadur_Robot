package hadur117.core.duel;

/**
 * PLAN-1: a running count over the rounds of the plan being played, which fires once when the plan loses
 * rounds more often than a plan that is working should.
 *
 * <p>Each round adds the log-likelihood ratio of "this plan wins {@code bad} of its rounds" against "it wins
 * {@code good} of them": a lost round raises the count, a won round lowers it, and the count never goes below
 * zero. It fires when the count reaches {@code threshold}, and then stays quiet for the rest of the battle, so a
 * battle changes plan at most once and cannot flip between plans.
 */
final class PlanSwitch {

    private final double threshold;
    private final double onWin;
    private final double onLoss;
    private double count;
    private boolean fired;

    /**
     * @param threshold the count that fires the switch; zero or less never fires
     * @param good the round win rate of a plan that is working, in (0, 1)
     * @param bad the round win rate of a plan that is not, in (0, good)
     */
    PlanSwitch(double threshold, double good, double bad) {
        if (!(bad > 0 && bad < good && good < 1)) throw new IllegalArgumentException("need 0 < bad < good < 1");
        this.threshold = threshold;
        this.onWin = Math.log(bad / good);
        this.onLoss = Math.log((1 - bad) / (1 - good));
    }

    /**
     * Counts one finished round of the plan being played.
     *
     * @param won whether the round was won
     * @return true on the round the count reaches the threshold, once per battle
     */
    boolean update(boolean won) {
        if (fired || threshold <= 0) return false;
        count = Math.max(0.0, count + (won ? onWin : onLoss));
        if (count >= threshold) {
            fired = true;
            return true;
        }
        return false;
    }

    /** @return whether the switch has fired */
    boolean fired() {
        return fired;
    }

    /** @return the running count */
    double count() {
        return count;
    }
}
