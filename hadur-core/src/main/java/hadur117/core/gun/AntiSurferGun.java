package hadur117.core.gun;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.knn.KnnView;
import hadur117.core.model.TimestampedFiringAngle;
import hadur117.core.model.Wave;
import hadur117.core.physics.BattleField;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The anti-surfer gun: aims by what the target did lately.
 *
 * <p>A wave surfer learns where our bullets go and keeps away from there, so what it did long ago
 * misleads. This gun holds four short memories of it, of the last 125, 400, 1,500 and 4,000 waves,
 * and asks each for no more than three waves like the present one. All of them vote on the shot
 * together ({@link TurnVotes}), so the latest waves, which every memory holds, have the most say.</p>
 *
 * <p>{@link GunController} fires it in duels only: when the virtual guns rate it above the main gun,
 * or from the first wave when the opening book picks it (ADAPT-1).</p>
 *
 * <p>Credit: a gun of four short memories follows Diamond 1.8.22's by Voidious. The code is our own.</p>
 */
public class AntiSurferGun {
    /** The memories by name, and how many waves each keeps (RES-2). */
    private static final Map<String, Integer> MEMORIES = new LinkedHashMap<>();

    static {
        MEMORIES.put("asView1", 125);
        MEMORIES.put("asView2", 400);
        MEMORIES.put("asView3", 1500);
        MEMORIES.put("asView4", 4000);
    }

    private final BattleField battleField;
    private final boolean is1v1;

    /**
     * The anti-surfer gun.
     *
     * @param battleField the battlefield
     * @param is1v1 whether the battle began with one opponent
     */
    public AntiSurferGun(BattleField battleField, boolean is1v1) {
        this.battleField = battleField;
        this.is1v1 = is1v1;
    }

    /** The gun's name in the logs. */
    public String getLabel() {
        return "Anti-Surfer Gun";
    }

    /**
     * The four memories, empty. They share one {@link AntiSurferFormula} and learn from every wave of a
     * duel, real or virtual.
     *
     * @return the views, shortest memory first
     */
    public List<KnnView<TimestampedFiringAngle>> createViews() {
        DistanceFormula space = new AntiSurferFormula();
        List<KnnView<TimestampedFiringAngle>> memories = new ArrayList<>();
        MEMORIES.forEach((name, waves) -> memories.add(new KnnView<TimestampedFiringAngle>(name, space)
            .remember(waves).closest(3, 10).learnsVisits(true, false)));
        return memories;
    }

    /**
     * The absolute bearing to fire along, in radians.
     *
     * @param w the gun wave for the shot
     * @param views the target's gun views by name, this gun's among them
     * @param myNextLocation where the bullet will start, our place on the next tick
     * @param currentTime the present tick
     * @return a bearing in [0, 2pi), or {@code w.absBearing} while no memory holds ten waves that still
     *     count (RES-4: a faded seed does not)
     */
    public double aim(Wave w, Map<String, KnnView<TimestampedFiringAngle>> views,
                      Point2D.Double myNextLocation, long currentTime) {
        TurnVotes shot = new TurnVotes(w, myNextLocation, currentTime, battleField, is1v1);
        for (String name : MEMORIES.keySet()) {
            KnnView<TimestampedFiringAngle> memory = views.get(name);
            if (memory != null && memory.effectiveSize() >= memory.kDivisor) shot.ask(memory);
        }
        return shot.winner();
    }
}
