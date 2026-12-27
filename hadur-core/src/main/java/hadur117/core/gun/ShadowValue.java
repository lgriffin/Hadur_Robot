package hadur117.core.gun;

/**
 * GUN-7's view of MOVE-8, as the gun is allowed to see it: what firing along an angle is
 * worth in damage we avoid taking, because the bullet's path meets enemy bullets on their
 * way to where our plan puts us. The duel builds one from movement's published intervals
 * (the gun package does not depend on movement's), and hands it to
 * {@link GunController#aim(hadur117.core.model.Wave, java.awt.geom.Point2D.Double, long, ShadowValue)}.
 *
 * <p>Implementations must be pure for the duration of one aim: the same angle and power give
 * the same answer.</p>
 */
public interface ShadowValue {

    /**
     * Whether there is any wave to shadow. When false the gun aims exactly as it did without
     * this term (the choice is not even scored).
     *
     * @return true when at least one enemy wave has a published interval
     */
    boolean active();

    /**
     * The most {@link #avoided} can return for a bullet of {@code power}: every published
     * interval wholly newly stopped. The gun uses it to skip candidates that cannot win.
     *
     * @param power the bullet's power
     * @return the damage, 0 or more
     */
    double ceiling(double power);

    /**
     * The expected damage to us a bullet fired along {@code angle} would prevent, over what
     * our bullets in flight already prevent.
     *
     * @param angle the firing angle, an absolute bearing in radians
     * @param power the bullet's power
     * @return the damage, 0 or more
     */
    double avoided(double angle, double power);

    /**
     * GUN-37: firing angles whose bullet would meet an enemy bullet flying to where our plan
     * puts us, offered to the gun as extra candidates. They are scored like any other
     * candidate, so an angle that covers nothing is never fired for it. Empty unless the
     * opponent's config asks for them.
     *
     * @param power the bullet's power
     * @return absolute bearings in radians, possibly none; never null
     */
    default double[] coverAngles(double power) {
        return NO_ANGLES;
    }

    /**
     * GUN-55: how much of a candidate's hit value is lost to its bullet being stopped by an enemy bullet first,
     * as a share of {@link #stopChance} (0: none).
     *
     * @return a weight in [0, 1]
     */
    default double reachWeight() {
        return 0.0;
    }

    /**
     * GUN-55: the chance a bullet fired along {@code angle} is stopped by an enemy bullet before it can
     * reach the target: one minus the product over published intervals of the share of each that it stops.
     *
     * @param angle the firing angle, an absolute bearing in radians
     * @param power the bullet's power
     * @return a chance in [0, 1]
     */
    default double stopChance(double angle, double power) {
        return 0.0;
    }

    /**
     * GUN-37: what a covering angle's saving counts for against the hit it gives up, as a
     * share of {@link #avoided} (1: in full).
     *
     * @return a weight in (0, 1]
     */
    default double coverWeight() {
        return 1.0;
    }

    /**
     * GUN-37: the least share of the gun's own hit chance a covering angle must keep to be a
     * candidate (0: any).
     *
     * @return a share in [0, 1]
     */
    default double coverKeep() {
        return 0.0;
    }

    /**
     * GUN-37: the heaviest bullet power for which covering angles are offered (0: any power).
     *
     * @return a power in [0, 3]
     */
    default double coverMaxPower() {
        return 0.0;
    }

    /** No covering angles. */
    double[] NO_ANGLES = new double[0];
}
