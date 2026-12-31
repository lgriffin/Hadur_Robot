package hadur117.core.gun;

import hadur117.core.knn.KdTree;
import hadur117.core.knn.KnnView;
import hadur117.core.model.TimestampedFiringAngle;
import hadur117.core.model.Wave;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import java.awt.geom.Point2D;
import java.util.Arrays;

/**
 * One shot at a target that dodges, put to the vote. Every remembered wave a view answers with votes
 * for the turn away from head-on that would have hit, and the shot takes the turn, out of
 * {@link #TURNS} spread over all the target can reach, that the most votes lie close to.
 *
 * <p>The anti-surfer gun asks its four views in turn, the hybrid gun its one. In a battle that began
 * as a duel a vote is the remembered guess factor, stretched to how far this target can get on that
 * side (GUN-3). In one that began as a melee it is the remembered movement, played on from where the
 * target is, and movements that would leave the field are not counted.</p>
 */
final class TurnVotes {
    /** The turns tried. Odd, so that head-on is among them when both sides reach equally far. */
    static final int TURNS = 59;

    private final Wave wave;
    private final Point2D.Double muzzle;
    private final long now;
    /** Where the target's centre can be when votes are movements; null when they are guess factors. */
    private final BattleField field;
    private final double headOn;

    /** The votes, as turns from head-on in radians, and what each counts for. */
    private double[] turns = new double[16];
    private double[] says = new double[16];
    private int votes;
    /** Whether any view had an answer, counted or not. */
    private boolean answered;

    /**
     * An empty ballot.
     *
     * @param wave the gun wave for the shot
     * @param muzzle where the bullet will start, our place on the next tick
     * @param now the present tick
     * @param field the battlefield
     * @param duel whether the battle began with one opponent
     */
    TurnVotes(Wave wave, Point2D.Double muzzle, long now, BattleField field, boolean duel) {
        this.wave = wave;
        this.muzzle = muzzle;
        this.now = now;
        this.field = duel ? null : field;
        this.headOn = DiaUtils.absoluteBearing(muzzle, wave.targetLocation);
    }

    /** Lets the waves {@code view} finds most like this one vote. */
    void ask(KnnView<TimestampedFiringAngle> view) {
        for (KdTree.Entry<TimestampedFiringAngle> found : view.nearestNeighbors(wave, true)) {
            answered = true;
            // ADAPT-3: a seeded wave counts for its seed's weight, a live one for 1.
            double say = view.weight * found.value.weight();
            if (field == null) {
                count(turnTo(found.value.guessFactor), say);
                continue;
            }
            Point2D.Double met = wave.projectLocationBlind(muzzle, found.value.displacementVector, now);
            if (field.rectangle.contains(met)) {
                count(Angles.normalRelativeAngle(DiaUtils.absoluteBearing(muzzle, met) - headOn), say);
            }
        }
    }

    /** A guess factor as a turn: walls and speed let the target get further on one side than the other. */
    private double turnTo(double guessFactor) {
        return guessFactor * wave.orbitDirection * wave.preciseEscapeAngle(guessFactor >= 0);
    }

    private void count(double turn, double say) {
        if (votes == turns.length) {
            turns = Arrays.copyOf(turns, 2 * votes);
            says = Arrays.copyOf(says, 2 * votes);
        }
        turns[votes] = turn;
        says[votes++] = say;
    }

    /**
     * The bearing to fire along, radians in [0, 2pi): the best supported turn, the first of equals. With
     * no answer from any view it is head-on from where the wave was made.
     */
    double winner() {
        if (!answered) return wave.absBearing;
        // Votes a robot's width apart, as seen from the muzzle, still back each other well.
        double width = 2.0 * DiaUtils.botWidthAimAngle(muzzle.distance(wave.targetLocation));
        double best = 0;
        double bestSupport = Double.NEGATIVE_INFINITY;
        for (double turn : DiaUtils.generateFiringAngles(TURNS,
                wave.preciseEscapeAngle(false), wave.preciseEscapeAngle(true))) {
            double support = support(turn, width);
            if (support > bestSupport) {
                bestSupport = support;
                best = turn;
            }
        }
        return Angles.normalAbsoluteAngle(headOn + best);
    }

    /** The votes near {@code turn}, each worth less the further off it is, along a bell curve. */
    private double support(double turn, double width) {
        double sum = 0;
        for (int i = 0; i < votes; i++) {
            double off = (turn - turns[i]) / width;
            sum += Math.exp(-0.5 * off * off) * says[i];
        }
        return sum;
    }
}
