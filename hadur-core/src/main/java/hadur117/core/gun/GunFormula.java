/*
 * Parts of this file are an altered version of code in Diamond 1.8.22 by Voidious (no single source class; closest matches voidious.gun.PerceptualGun and voidious.move.formulas.NormalFormula). It is not the
 * original software, and it has been changed from it. The notice of the original follows.
 *
 * Copyright (c) 2009-2012 - Voidious
 *
 * This software is provided 'as-is', without any express or implied
 * warranty. In no event will the authors be held liable for any damages
 * arising from the use of this software.
 *
 * Permission is granted to anyone to use this software for any purpose,
 * including commercial applications, and to alter it and redistribute it
 * freely, subject to the following restrictions:
 *
 *    1. The origin of this software must not be misrepresented; you must not
 *    claim that you wrote the original software.
 *
 *    2. Altered source versions must be plainly marked as such, and must not be
 *    misrepresented as being the original software.
 *
 *    3. This notice may not be removed or altered from any source
 *    distribution.
 */
package hadur117.core.gun;

import hadur117.core.model.*;
import hadur117.core.physics.*;
import hadur117.core.knn.*;
import hadur117.core.gun.*;
import hadur117.core.move.*;


/**
 * The main gun's feature space: ten features of the target's situation when a gun wave
 * was fired, each scaled to about [0, 1].
 *
 * <p>The features, in order (weights in brackets), all read from the {@link Wave}, whose
 * target is the enemy and whose source is us:</p>
 * <ol start="0">
 * <li>Bullet flight time: distance over bullet speed, in ticks, capped at 91 and divided
 *     by 91 [3].</li>
 * <li>Speed: the target's speed in px/tick (0 to 8) plus 0.1, over 8.1 [4].</li>
 * <li>Lateral share of its heading: the sine of its heading relative to the line from us,
 *     0 moving straight toward or away, 1 moving square across [3].</li>
 * <li>Advancing or retreating: that angle's cosine, mapped to [0, 1]; 1 is straight away
 *     from us, 0 straight at us [2].</li>
 * <li>Acceleration: speed change in px/tick per tick. Robocode accelerates by 1 and
 *     brakes by 2, so braking is halved to put both in [-1, 1], then mapped to [0, 1] [2].</li>
 * <li>Wall ahead: how far the target could orbit us in its direction of travel, at its
 *     present distance, before leaving the field, as a fraction of the maximum escape
 *     angle, capped at 1 [4].</li>
 * <li>Wall behind: the same against its direction of travel [2].</li>
 * <li>Time since its speed last changed by more than 0.5, over the flight time, capped at
 *     1 [3].</li>
 * <li>Virtuality: 0 for a wave that carried a real bullet (and for an aiming query); for a
 *     virtual wave, the ticks since our last real bullet or until the gun is next cool,
 *     whichever is fewer, over 8 (capped at 1 only before our first shot). Waves fired
 *     close to a real bullet so look most like one [2].</li>
 * <li>Crowd: the square root of (opponents alive - 1) / (opponents at the start - 1), so 1
 *     at a melee's start and 0 with one left; always 0 in a duel [2].</li>
 * </ol>
 *
 * <p>The first ten values of a gun seed sample are this point
 * ({@link GunController#SAMPLE_WIDTH}); {@link AntiSurferFormula} uses the first nine.</p>
 */
public class GunFormula extends DistanceFormula {

    /** The opponents at the start of the battle, for the crowd feature. */
    private final int enemiesTotal;

    /**
     * The main gun's formula.
     *
     * @param enemiesTotal the opponents at the start of the battle
     */
    public GunFormula(int enemiesTotal) {
        this.enemiesTotal = enemiesTotal;
        this.weights = new double[]{3, 4, 3, 2, 2, 4, 2, 3, 2, 2};
    }

    /**
     * GUN-62: the main gun's formula with an eleventh feature, the target's distance to the nearest wall (over 300 px,
     * capped at 1), at {@code wallWeight}. With a weight of 0 or less it is the ten-feature formula.
     *
     * @param enemiesTotal the opponents at the start of the battle
     * @param wallWeight the weight of the wall-distance feature, 0 for none
     * @param field the battlefield, for the wall distance
     */
    public GunFormula(int enemiesTotal, double wallWeight, BattleField field) {
        this(enemiesTotal);
        if (wallWeight > 0) {
            this.wallWeight = wallWeight;
            this.field = field;
            this.weights = new double[]{3, 4, 3, 2, 2, 4, 2, 3, 2, 2, wallWeight};
        }
    }

    /** GUN-62: the weight of the wall-distance feature; 0 when the formula has ten features. */
    private double wallWeight;
    /** GUN-62: the field the wall distance is read from. */
    private BattleField field;

    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        double[] p = tenFeatures(w, aiming);
        if (wallWeight <= 0) return p;
        double[] q = java.util.Arrays.copyOf(p, 11);
        double x = w.targetLocation.x, y = w.targetLocation.y;
        double d = Math.min(Math.min(x, field.width - x), Math.min(y, field.height - y));
        q[10] = Math.min(1.0, Math.max(0.0, d) / 300.0);
        return q;
    }

    private double[] tenFeatures(Wave w, boolean aiming) {
        return new double[]{
            Math.min(91.0, w.targetDistance / w.bulletSpeed()) / 91.0,
            // The sign is the target's last non-zero direction, so this is its speed.
            ((double) w.targetVelocitySign * w.targetVelocity + 0.1) / 8.1,
            // targetRelativeHeading is in [0, pi], so the sine is in [0, 1].
            Math.sin(w.targetRelativeHeading),
            (Math.cos(w.targetRelativeHeading) + 1.0) / 2.0,
            (w.targetAccel / (w.targetAccel < 0 ? 2.0 : 1.0) + 1.0) / 2.0,
            Math.min(1.0, w.targetWallDistance),
            Math.min(1.0, w.targetRevWallDistance),
            Math.min(1.0, (double) w.targetVchangeTime / (w.targetDistance / w.bulletSpeed())),
            // A query is always for a real shot, so it sits among the real bullets.
            aiming ? 0.0 : w.virtuality(),
            // (alive - 1) / (total - 1); the max keeps a duel's denominator at 1.
            Math.sqrt((double) (w.enemiesAlive - 1) / Math.max(enemiesTotal - 1, 1))
        };
    }
}
