package hadur117.core.gun;

import hadur117.core.knn.KnnView;
import hadur117.core.model.TimestampedFiringAngle;
import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import java.awt.geom.Point2D;

/**
 * GUN-4: a third gun, rated beside the main and anti-surfer guns and fired when it rates highest. It
 * aims as the anti-surfer gun does ({@link TurnVotes}, in the {@link AntiSurferFormula} space), but
 * from one long memory in place of four short ones.
 *
 * <p>{@link GunController} rates it only while GUN-4's gate is open (the live movement tier is M2 or
 * M3, or the main and anti-surfer guns' ratings already call for a switch), and fires it only once it
 * holds enough waves and leads the other two by more than the margin of error. Until then a third gun
 * costs nothing and noise cannot pick it.</p>
 *
 * <p>Credit: parts of this class (names, settings and a few statements) follow Diamond 1.8.22 by Voidious,
 * zlib licence. The rest is our own code.</p>
 */
public class HybridGun {
    private static final String VIEW_NAME = "hybridView";
    /** The waves it keeps (RES-2): more than any anti-surfer memory, as it stands in for them all. */
    private static final int MEMORY = 6000;

    private final BattleField battleField;
    private final boolean is1v1;

    /**
     * The hybrid gun.
     *
     * @param battleField the battlefield
     * @param is1v1 whether the battle began with one opponent
     */
    public HybridGun(BattleField battleField, boolean is1v1) {
        this.battleField = battleField;
        this.is1v1 = is1v1;
    }

    /** The gun's name in the logs. */
    public String getLabel() {
        return "Hybrid Gun";
    }

    /** The view's key in a {@link GunController} view map. */
    public static String viewName() {
        return VIEW_NAME;
    }

    /**
     * This gun's memory, empty: up to 30 neighbours, one for every eight waves held. It learns from every
     * wave of a duel, real or virtual.
     *
     * @return the view, named {@link #viewName()}
     */
    public KnnView<TimestampedFiringAngle> createView() {
        return new KnnView<TimestampedFiringAngle>(VIEW_NAME, new AntiSurferFormula())
            .remember(MEMORY).closest(30, 8).learnsVisits(true, false);
    }

    /**
     * The absolute bearing to fire along, in radians.
     *
     * @param w the gun wave for the shot
     * @param view this gun's view for the target
     * @param myNextLocation where the bullet will start, our place on the next tick
     * @param currentTime the present tick
     * @return a bearing in [0, 2pi), or {@code w.absBearing} while the view holds nothing that counts
     */
    public double aim(Wave w, KnnView<TimestampedFiringAngle> view, Point2D.Double myNextLocation,
                      long currentTime) {
        TurnVotes shot = new TurnVotes(w, myNextLocation, currentTime, battleField, is1v1);
        if (view.effectiveSize() > 0) shot.ask(view);
        return shot.winner();
    }
}
