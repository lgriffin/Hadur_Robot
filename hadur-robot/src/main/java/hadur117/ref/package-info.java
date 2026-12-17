/**
 * A reference drive for named opponents: the wave-surfing movement of BeepBoop 2.0 by Kevin Clark
 * (https://robowiki.net/wiki/BeepBoop), carried here beside Hadur's own gun, power and radar and switched on
 * per opponent by the {@code mov.ref} config line (off for every robot that has no such line).
 *
 * <p>BeepBoop's source is published inside its own RoboRumble jar. These classes are that movement code,
 * ported with its package names changed to {@code hadur117.ref} and with its two third-party helpers
 * brought in: {@code FastTrig} (Skilgannon's fast trigonometry, shipped inside BeepBoop) and a Manhattan
 * KD-tree after Rednaxela's. The dataset-writing call in the danger estimator was removed (it only exported
 * training data) and the Manhattan tree is {@link hadur117.ref.utils.KdTree}; nothing else in the movement
 * path was changed. Credit for the movement, its danger models and its path surfing belongs to Kevin Clark.</p>
 *
 * <p>BeepBoop is released under the RoboWiki Public Code Licence (RWPCL), which asks that the original author is
 * credited and that a robot built on the code publishes its source. The credit is kept in every ported file and
 * here, and Hadur's full source is published in this repository.</p>
 *
 * <p>{@link hadur117.ref.RefDrive} is Hadur's own code: it runs BeepBoop's turn beside Hadur's, hands the
 * body orders to BeepBoop's movement and leaves the gun and radar to Hadur.</p>
 */
package hadur117.ref;
