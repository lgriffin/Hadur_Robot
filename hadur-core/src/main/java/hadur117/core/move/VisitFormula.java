/*
 * Parts of this file are an altered version of code in Diamond 1.8.22 by Voidious (no single source class; closest matches voidious.gun.PerceptualGun and voidious.move.formulas.FlattenerFormula). It is not the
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
package hadur117.core.move;

import hadur117.core.knn.DistanceFormula;
import hadur117.core.model.Wave;

/**
 * VISIT-1: the visit view's feature space: our own situation on an enemy wave's fire tick, filed
 * the way a gun that learns from our movement files its target.
 *
 * <p>Eight values, each scaled to about [0, 1], read from an enemy {@link Wave} (its target is
 * us): the bullet's flight time, our speed, the sine and the cosine of our heading against the
 * line of fire, our acceleration, the wall room ahead of us and behind us as shares of the
 * escape angle, and the time since our speed last changed over the flight time. They are the
 * first eight values the main gun reads of its own target ({@link hadur117.core.gun.GunFormula}),
 * with the weights it gives them, so the view sees us as a gun like ours would. The gun's last
 * two values (virtuality and crowd) describe the shooter's side and a melee, and have no
 * meaning for a wave we are crossing, so the eight are spelled out here; a test holds the two
 * formulas together.</p>
 */
public final class VisitFormula extends DistanceFormula {

    /** The eight weights: the main gun's own for the same eight values. */
    public VisitFormula() {
        this.weights = new double[] {3, 4, 3, 2, 2, 4, 2, 3};
    }

    /**
     * The eight-value point for enemy wave {@code w}.
     *
     * @param w an enemy wave, fired at us or only timed as one
     * @param aiming unused: the surf uses the same point whether it is logging or searching
     * @return a new array of eight values
     */
    @Override
    public double[] dataPointFromWave(Wave w, boolean aiming) {
        double flight = w.targetDistance / w.bulletSpeed();
        return new double[] {
            Math.min(91.0, flight) / 91.0,
            ((double) w.targetVelocitySign * w.targetVelocity + 0.1) / 8.1,
            Math.sin(w.targetRelativeHeading),
            (Math.cos(w.targetRelativeHeading) + 1.0) / 2.0,
            (w.targetAccel / (w.targetAccel < 0 ? 2.0 : 1.0) + 1.0) / 2.0,
            Math.min(1.0, w.targetWallDistance),
            Math.min(1.0, w.targetRevWallDistance),
            Math.min(1.0, (double) w.targetVchangeTime / flight)
        };
    }
}
