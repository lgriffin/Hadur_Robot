package hadur117.core.melee;

import hadur117.core.model.RobotState;
import hadur117.core.world.EnemyShot;

import java.awt.geom.Point2D;

/**
 * TMODE-74: a price for a shot's wave, supplied from outside the melee strand (the strand may not
 * reach the duel's movement code, STRAND-2). The team dodge asks it when {@link TeamModes#WAVE_PORT}
 * is on and one has been set; with none set the dodge is as it was.
 */
public interface WavePricer {
    void newRound();

    /** Registers shot {@code s}, fired while Hadur was in state {@code at} (null: not priced). */
    void register(EnemyShot s, RobotState at);

    /** Lets the waves that have passed {@code me} by {@code now} be learned from. */
    void tick(long now, Point2D.Double me);

    /** Shot {@code s} hit Hadur at {@code at} on tick {@code now}. */
    void hit(EnemyShot s, Point2D.Double at, long now);

    /** Whether the shooter's class holds at least {@code min} learned waves. */
    boolean ready(EnemyShot s, int min);

    /** The danger on shot {@code s} for a box at {@code bearing}, {@code half} radians each side; NaN if not priced. */
    double danger(EnemyShot s, double bearing, double half);
}
