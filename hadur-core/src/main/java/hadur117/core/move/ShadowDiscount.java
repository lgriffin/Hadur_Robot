package hadur117.core.move;

/**
 * MOVE-102: the discount the three-option surf puts on an option's price for the share of us our own
 * bullets already in the air certainly shadow on the first wave: {@code price * exp(-k * cover^2)}.
 * It keeps the price's order between options at equal cover.
 */
public final class ShadowDiscount {

    private ShadowDiscount() {
    }

    /**
     * The discounted price.
     *
     * @param price the option's raw danger
     * @param cover the certain shadow share, held to [0, 1]
     * @param k the weight, 0 for none
     * @return the discounted price
     */
    public static double apply(double price, double cover, double k) {
        double c = Math.max(0, Math.min(1, cover));
        return price * Math.exp(-k * c * c);
    }
}
