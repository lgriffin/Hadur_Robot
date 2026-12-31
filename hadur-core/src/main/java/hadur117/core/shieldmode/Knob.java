package hadur117.core.shieldmode;

/**
 * CONF-1: the settings a {@code config:} line can give one opponent a value for. Each knob has a
 * key, written {@code area.name}, and the range a value must lie in; a knob marked whole takes
 * whole numbers only, and a switch is a whole knob held to 0 or 1.
 *
 * <p>The area is the part of the robot the knob belongs to: {@code pow} the bullet power and its
 * timing, {@code mov} the movement, {@code gun} the aim, {@code shd} shield mode and {@code rad}
 * the radar. Adding a knob is one constant here, one read where the duel sets its per-opponent
 * state, a row in {@code docs/plan-config-lines.md} and a test (CONF-2).</p>
 */
public enum Knob {

    /** POW-28 at any value: ticks fire is held after a heavy (1.5+) shot, so a power-copying enemy keeps firing heavy. */
    POW_BAIT("pow.bait", 5, 400, true),
    /** POW-28 at any value: tiny shots after each normal shot (the rhythm). */
    POW_RHYTHM("pow.rhythm", 1, 20, true),
    /** POW-18 at any value: the most the main gun fires. */
    POW_CAP("pow.cap", 0.1, 3.0, false),
    /** POW-32 at any value: the energy lead over the enemy at which a POW-18 cap stops holding (off when not set). */
    POW_CAP_LEAD("pow.cap-lead", 0, 100, false),
    /** POW-33 at any value: the most the main gun fires in a round whose enemy opened light (its first three shots under 0.6 on average). */
    POW_LO_CAP("pow.lo-cap", 0.1, 3.0, false),
    /** POW-33: the energy lead over the enemy at which that cap stops holding (holds all round when not set). */
    POW_LO_LEAD("pow.lo-lead", 0, 100, false),
    /** POW-19 at any value: the least the main gun fires while our energy is at {@link #POW_FLOOR_ENERGY} or more. */
    POW_FLOOR("pow.floor", 0.1, 3.0, false),
    /** POW-19's energy threshold (60 when not set). */
    POW_FLOOR_ENERGY("pow.floor-energy", 0, 100, false),
    /** POW-29 at any value: the power the main gun is raised to per point of energy lead over the enemy (off when not set). */
    POW_LEAD_SLOPE("pow.lead-slope", 0.002, 0.05, false),
    /** POW-29: the least that lead-linked floor, at no lead (0.1 when not set). */
    POW_LEAD_BASE("pow.lead-base", 0.1, 1.0, false),
    /** POW-34 at any value: the least the main gun fires while the enemy's energy is at {@link #POW_RICH_ENERGY} or more (off when not set). */
    POW_RICH("pow.rich-power", 0.1, 3.0, false),
    /** POW-34's enemy-energy threshold (50 when not set). */
    POW_RICH_ENERGY("pow.rich-energy", 0, 100, false),
    /** GUN-43 at any value: ticks since the enemy last fired after which the main gun aims at the line (off when 0). */
    GUN_IDLE_LINE("gun.idle-line", 0, 200, false),
    /** GUN-43: the power the main gun fires at in that idle state (1.5 when not set). */
    GUN_IDLE_POWER("gun.idle-power", 0.1, 3.0, false),
    /** GUN-44 at 1: the duel gun fires the least power at the line to the enemy every time it can, with no SHIELD-2 offset (off when 0). */
    GUN_BAIT("gun.bait", 0, 1, true),
    /** GUN-45: while our energy is above this in a round, the bait's shot goes at {@link #GUN_BAIT_SPEND} power, so a shield that drops once the shooter keeps most of its energy stays up (off when 0). */
    GUN_BAIT_FLOOR("gun.bait-floor", 0, 100, false),
    /** GUN-45: the bait's shot power above {@link #GUN_BAIT_FLOOR} (1 when not set). */
    GUN_BAIT_SPEND("gun.bait-spend", 0.1, 3.0, false),
    /** GUN-46: ticks with no bullet damage either way after which the bait, at or under its floor, lays its next shot off the line by part of the enemy's half-width, so one shot lands and the inactivity drain restarts (off when 0). */
    GUN_BAIT_POKE("gun.bait-poke", 0, 2000, false),
    /** GUN-46: the bait's spend shots above its floor are laid a quarter turn off the enemy, so they cost the enemy no damage allowance (0 off). */
    GUN_BAIT_DUMP("gun.bait-dump", 0, 1, false),
    /** POW-23 at any value: the most the main gun fires once the round has cost {@link #POW_HARD_AT} damage. */
    POW_HARD_CAP("pow.hard-cap", 0.1, 3.0, false),
    /** POW-23: the damage taken in a round before {@link #POW_HARD_CAP} holds (40 when not set). */
    POW_HARD_AT("pow.hard-at", 5, 90, false),
    /** POW-21: the least gap between real shots, in ticks. */
    POW_GAP("pow.gap", ShieldList.FIRE_GAP_MIN, ShieldList.FIRE_GAP_MAX, true),

    /** GHOST-1: a switch; the wall-bump drive holds body and gun against this opponent. */
    MOV_GHOST("mov.ghost", 0, 1, true),
    /** PLAN-1: with {@code mov.plan-race}, the running-count threshold on round results at which the duel changes plan, twice at most (0 off). While the plan being played wins its rounds the count stays near zero; it grows with lost rounds and the plan changes when it reaches this value. */
    MOV_PLAN_H("mov.plan-h", 0, 10, false),
    /** PLAN-1: with {@code mov.plan-h}, 1 (as set when absent) starts on the line's plan and leaves it on lost rounds; 0 starts on the duel's own drive and enters the line's plan on lost rounds. */
    MOV_PLAN_START("mov.plan-start", 0, 1, true),
    /** PLAN-1: 1, with {@code mov.plan-h}, makes the line's plan the energy-race power (POW-17): start 1 plays the race from round 0 and leaves it on lost rounds, start 0 enters it. */
    MOV_PLAN_RACE("mov.plan-race", 0, 1, true),

    /** POW-36 at 1: the energy race picks every duel shot's power from the gun's own hit chance for that shot (off when 0 or not set). */
    POW_VALUE("pow.value", 0, 1, true),
    /** POW-36 with pow.value: a shot is held while the race values holding fire above every shot (at most 40 ticks in a row). */
    POW_VALUE_HOLD("pow.value-hold", 0, 1, true),
    /** POW-37: the planned shot power is raised by this much where it sits between 0.5 and 2.0 and the energy lead is not at risk (off when not set). */
    POW_LIFT("pow.lift", 0.05, 1.0, false),
    /** POW-5 at any value: the power cap against a T3 gun beyond {@link #POW_FAR_RANGE} (1.7 when not set). */
    POW_FAR_CAP("pow.far-cap", 0.5, 3.0, false),
    /** POW-5 at any value: the distance in px beyond which a T3 gun's shot is capped (500 when not set). */
    POW_FAR_RANGE("pow.far-range", 300, 700, false),
    /** POW-3 at any value: a T1 gun inside this distance in px is shot at full power (450 when not set). */
    POW_FULL_RANGE("pow.full-range", 150, 600, false),
    /** POW-2 at any value: the hit rate ours must clear (0.20 when not set). */
    POW_OUR_RATE("pow.our-rate", 0.05, 0.4, false),
    /** POW-2 at any value: the hit rate theirs must stay under (0.10 when not set). */
    POW_THEIR_RATE("pow.their-rate", 0.05, 0.4, false),
    /** POW-13 at any value: the distance inside which the close power is fired (150 px when not set). */
    POW_CLOSE_RANGE("pow.close-range", 100, 300, false),
    /** POW-13 at any value: the close-range power (2.95 when not set). */
    POW_CLOSE_POWER("pow.close-power", 1.0, 3.0, false),
    /** DIST-1 at any value: the closest the distance controller goes, px (400 when not set). */
    MOV_DIST_MIN("mov.dist-min", 150, 800, false),
    /** DIST-1 at any value: the furthest the distance controller goes, px (650 when not set; held at the min or over). */
    MOV_DIST_MAX("mov.dist-max", 200, 900, false),
    /** POISON-2 at any value: the ticks before the enemy's gun is ready that stop-and-go reverses (0 turns it off). */
    MOV_STOP_GO("mov.stop-go", 0, 4, true),
    /** ADAPT-1 at any value: the opening gun, 0 live, 1 main, 2 anti-surfer. */
    GUN_OPEN("gun.open", 0, 2, true),
    /** RADAR-1 at any value: the scans missed before the radar sweeps to find the enemy (1 when not set). */
    RAD_REACQUIRE("rad.reacquire", 1, 4, true),
    /** END-1 at any value: FINISH starts under this enemy energy (16 when not set). */
    POW_FINISH_AT("pow.finish-at", 5, 40, false),
    /** END-1 at any value: FINISH needs more than this energy of ours (40 when not set). */
    POW_FINISH_NEED("pow.finish-need", 10, 80, false),
    /** POW-20 at any value: the power multiplier at our energy under 40 (1 where no band line is set). */
    POW_B0("pow.b0", 0.3, 2.0, false),
    /** POW-20 at any value: the multiplier at our energy 40 to 60. */
    POW_B1("pow.b1", 0.3, 2.0, false),
    /** POW-20 at any value: the multiplier at our energy 60 to 80. */
    POW_B2("pow.b2", 0.3, 2.0, false),
    /** POW-20 at any value: the multiplier at our energy 80 and over. */
    POW_B3("pow.b3", 0.3, 2.0, false),
    /** The main gun's most neighbours one aim uses (100 when not set). */
    GUN_K("gun.k", 20, 250, true),
    /** The main gun's points in its view per neighbour (10 when not set). */
    GUN_K_DIV("gun.k-div", 5, 20, true),
    /** The effective points the main view needs before the gun aims by it instead of head-on (9 when not set). */
    GUN_DATA_MIN("gun.data-min", 3, 30, true),

    /** DIST-4: the pinned duel distance, in px. */
    MOV_DIST("mov.dist", ShieldList.DIST_PIN_MIN, ShieldList.DIST_PIN_MAX, false),
    /** MOVE-79: whether the pinned distance is hard. Acts only where a distance is pinned. */
    MOV_DIST_HARD("mov.dist-hard", 0, 1, true),
    /** MOVE-71 at any share: the danger floor on the fire bearing. */
    MOV_HEAD_ON("mov.head-on", 0, 1, false),
    /** RAM-15 at any range: back away from a charger inside this distance, in px. Setting it turns the flee on. */
    MOV_FLEE_START("mov.flee-start", 100, 500, false),
    /** RAM-15's closing speed that starts the flee, in px a tick (2 when not set). */
    MOV_FLEE_RATE("mov.flee-rate", 0, 8, false),
    /** RAM-15's distance that ends the flee, in px (300 when not set; never under the start). */
    MOV_FLEE_RELEASE("mov.flee-release", 150, 800, false),
    /** CONF-3: the hit percentage, less its margin, that turns the surf's flattener views on (4.5 when not set). */
    MOV_FLAT_AT("mov.flat-at", 1, 15, false),
    /** CONF-4: ticks ahead the no-wave orbit takes the enemy to be, along its heading at its speed (0 when not set). */
    MOV_ORBIT_LEAD("mov.orbit-lead", 0, 30, false),
    /** CONF-3: the decay divisor per step back in time of the surf's decaying views (1.8 when not set). */
    MOV_DECAY("mov.decay", 1, 5, false),
    /** CONF-3: wall smoothing's reach for the surf's heading, in px (160 when not set). */
    MOV_WALL_STICK("mov.wall-stick", 100, 220, false),
    /** CONF-3: the base of the surf's distancing factor; higher punishes closing in harder (2.5 when not set). */
    MOV_CLOSE_COST("mov.close-cost", 1.5, 4.0, false),
    /** CONF-3: the share of the current way's danger the other way must be under before the steady orbit reverses (0.5 when not set; acts only where the steady orbit is on). */
    MOV_REVERSE_SHARE("mov.reverse-share", 0.3, 0.9, false),
    /** CONF-3: the multiplier on the current way's danger when the surf weighs the two ways; over 1 it turns round sooner, under 1 it holds its way (1 when not set). */
    /** MOVE-101: the margin, in radians, by which the other side's heading must be closer to straight away before the no-wave orbit changes side (0, side picked afresh each tick, when not set). */
    MOV_ORBIT_HOLD("mov.orbit-hold", 0.05, 1.5, false),
    /** MOVE-103: the heavy hits within {@code mov.lock-hold} ticks that turn the surf's flattener views on (0, off, when not set). */
    MOV_LOCK_AT("mov.lock-at", 0, 4, true),
    /** MOVE-103: the ticks a heavy hit counts toward {@code mov.lock-at} (150 when not set). */
    MOV_LOCK_HOLD("mov.lock-hold", 30, 600, true),
    MOV_FLIP_BIAS("mov.flip-bias", 0.5, 2.0, false),
    /** MOVE-97: the weight of the reversal-timed aim prior on an enemy wave (0, off, when not set). */
    MOV_REV_PRIOR("mov.rev-prior", 0.0, 16.0, false),
    /** MOVE-98: the reversal-timed prior's weight once the in-battle detector finds the gun keys on our reversals (0, off, when not set). */
    MOV_REV_AUTO("mov.rev-auto", 0.0, 16.0, false),
    /** MOVE-99: the weight of the learned feature-keyed aim prior on an enemy wave (0, off, when not set). */
    MOV_FEATURE_AIM("mov.faim", 0.0, 16.0, false),
    /** MOVE-99: which feature of our movement keys that prior: 1 wall ahead, 2 distance, 3 acceleration, 4 time since our speed changed by more than 0.5, 5 our energy (1 when not set). */
    MOV_FEATURE_AIM_KEY("mov.faim-key", 1, 5, true),
    /** MOVE-93: the committed-plan surf, a bit mask: 1 switches it on, the other bits are its parts (SurfMover.PLAN_*). */
    MOV_PLAN("mov.plan", 0, 1023, true),
    /** MOVE-93: the share of the incumbent plan's danger an alternative must undercut to replace it. */
    MOV_PLAN_MARGIN("mov.plan-margin", 0.0, 0.5, false),
    /** MOVE-93: a path's price is floored at this, and a tie goes to the steady plan (0 when not set: off). */
    MOV_PLAN_FLOOR("mov.plan-floor", 0.0, 0.2, false),
    MOV_PLAN_PAD("mov.plan-pad", 0.0, 0.3, false),
    /** MOVE-100: the surf prices the wall band (inside 30 px) down by this share while the enemy is at the target distance or further (0 when not set: off). */
    MOV_RAIL("mov.rail", 0.0, 0.9, false),
    /** MOVE-108: the surf divides each wave's danger by the share of the in-field escape range we keep at the end point, to this power (0 when not set: off; 2 is the strong learners' own price). */
    /** MOVE-109: adds a hit view on the wall-aware feature space (in-field escape angle and wall-stick bend ahead and behind) at this weight (0 when not set: off; the recent views carry 100). */
    MOV_WALL_VIEW("mov.wall-view", 0.0, 1000.0, false),
    /** MOVE-110: weights each danger view by the density it put where bullets hit us, to this power (0 when not set: off). */
    MOV_VIEW_LEARN("mov.view-learn", 0.0, 6.0, false),
    /** VISIT-1: the share of the views' score (under the aim members and the head-on floor) read from our own crossings of every enemy wave, filed as a gun that learns from our movement files them (0 when not set: off). */
    MOV_VISIT("mov.visit", 0.0, 1.0, false),
    /** VISIT-2: with {@code mov.visit}, 1 files only the waves that carried a bullet (0 when not set: every wave). */
    MOV_VISIT_SHOTS("mov.visit-shots", 0, 1, true),
    /** COUNTER-1 (Sidestep): 1 surfs every wave by stop points along both orbits, from the first wave on (off when not set). */
    MOV_GOTO("mov.goto", 0, 1, true),
    /** COUNTER-2 (Matador): the go-to surf's price on travel, as a share of the farthest candidate's; above 0 the nearer of two like-priced ends wins, below 0 the farther (0 when not set: off; needs go-to surfing). */
    MOV_NEAR("mov.near", -0.9, 3.0, false),
    /** COUNTER-3 (Shuffle): the size of the per-wave preference field multiplied into every option's danger (0 when not set: off). */
    MOV_MIX("mov.mix", 0.0, 0.9, false),
    /** COUNTER-4 (Gearbox): the second cruise speed, in px a tick, the three-option surf also rates both orbits at (off when not set). */
    MOV_GEAR("mov.gear", 1.0, 7.5, false),
    /** COUNTER-5 (Flutter): the width, in px a tick, of the band under the cruise speed our speed cap is drawn in each tick, known to the surf's predictions (0 when not set: off). */
    MOV_FLUTTER("mov.flutter", 0.0, 2.0, false),
    /** CROWD-1: 1 prices the surf on the danger crowd's distribution for each wave in place of the views' score; CROWD-17: 2 also drives by the path mover in place of the three-option surf (off when not set). */
    MOV_ENGINE("mov.engine", 0, 2, true),
    /** CROWD-12: the most outcomes each member of the danger crowd keeps, a pattern member eight times that many ticks, never under what it looks back (the bank's own caps when not set). */
    MOV_CROWD_CAP("mov.crowd-cap", 100, 20000, true),
    /** CROWD-26: 1 runs the danger crowd on the second bank, fitted numbers from BeepBoop 2.0 used with credit, in place of our own hand-set one (our own when not set). */
    MOV_BANK("mov.bank", 0, 1, true),
    /** CROWD-28: against an opponent with a learned copy of its gun (COPY-2), the factor on the weight of the danger crowd's member that says where the copy aims (no such member when not set). */
    MOV_CROWD_COPY("mov.crowd-copy", 0, 20, false),
    /** TREE-1: 1 has the path tree drive the duel's surf, 2 with its position factor in place of the surf's distance, rail and escape terms (off when not set). */
    MOV_TREE("mov.tree", 0, 2, true),
    /** TREE-1: how many waves the path tree looks at, the third priced coarsely (3 when not set). */
    MOV_TREE_WAVES("mov.tree-waves", 1, 3, true),
    /** TREE-5: the share of the last plan's price another path must undercut to replace it (0 when not set). */
    MOV_TREE_MARGIN("mov.tree-margin", 0.0, 0.5, false),
    /** TREE-2: 1 leaves the timed legs out of the path tree, so each level holds the plan's leg, both orbits and the brake (off when not set). */
    MOV_TREE_PLAIN("mov.tree-plain", 0, 1, true),
    /** CROWD-11: 1 prices each plan of the three-option surf whole, with the danger crowd on (off when not set). */
    MOV_WHOLE("mov.whole", 0, 1, true),
    /** CROWD-19: with the danger crowd on, 1 adds spot legs with a drawn arrival to the three-option surf, 2 with the arrival always a stop, 3 with arrival and place drawn afresh every tick and the leg driven kept (off when not set). */
    MOV_SPOT("mov.spot", 0, 3, true),
    /** CROWD-14: with the danger crowd on, the plain mover's parts as a sum: 1 the orbit round the enemy, 2 the place search with no wave in the air, 4 the whole-plan price, 8 the end-place price on the ordinary legs, 16 the no-wave search between the two sides only (off when not set). */
    MOV_PLAIN("mov.plain", 0, 31, true),
    /** CROWD-15: 1 prices, on every option, each wave that has passed our centre but not yet all of us, on the ticks the option really drives (off when not set). */
    MOV_TOUCH("mov.touch", 0, 1, true),
    /** MOVE-11, MOVE-13: 1 surfs the wave of the enemy's next shot from the tick its gun is about to be cool, taken afresh each tick; 2 the same held while the gun stays ready; 3 a wave of its own for the shot, from where the enemy will be on the tick its gun is cool, at its last power capped by its energy, queued wherever it falls; 4 as 3 but priced by the bullet-taught members alone, never a third wave, and not before the enemy's first shot of a round (off when not set). */
    /** CROWD-17, ORBIT-1: with the path mover, 1 takes its legs' headings from the orbit shape and its wall rules in place of the plain wall stick (off when not set). */
    MOV_SHAPE("mov.shape", 0, 1, true),
    /** CROWD-17: the path mover's later parts as a sum: 1 the kept plan carried as its orders across a change of waves, 2 the foreseen enemy keeps its turn, 4 a stop is dearer with no wave in the air, 8 the angles of a wave that have crossed us are left out of its price, 16 with 8 the slice of a passing wave that meets our body on the present tick counts as crossed too (off when not set). */
    MOV_PATH("mov.path", 0, 31, true),
    /** ORBIT-1: with {@code mov.shape=1}, the range in px inside which the orbit leans away from the enemy (the shape's own 650 when not set). */
    MOV_SHAPE_FAR("mov.shape-far", 0, 1000, false),
    /** ORBIT-2: with {@code mov.shape=1}, the reach in px of the orbit's long look ahead for walls; a short reach lets paths run nearer a wall (the shape's own 150 when not set). */
    MOV_PATH_STICK("mov.path-stick", 1, 400, false),
    /** WALL-1: with {@code mov.engine=2}, the share taken off the place factor of a first leg that ends within 60 px of a wall, so that paths may end at walls (0, off, when not set). */
    /** Bench read: with {@code mov.engine=2}, 1 writes a PTR record each tick the first wave is within 14 ticks: where the chosen first leg meets its front (off when not set). */
    MOV_PATH_TRACE("mov.path-trace", 0, 1, true),
    MOV_PATH_WALL("mov.path-wall", 0.05, 0.9, false),
    MOV_HEAT_WAVE("mov.heat-wave", 0, 4, true),
    MOV_ESCAPE_MUL("mov.escape-mul", 0.0, 4.0, false),
    /** MOVE-100: multiplies the stop option's danger, so standing still costs more (1 when not set: off). */
    MOV_CRUISE("mov.cruise", 0.5, 3.0, false),
    /** SURF-1: multiplies the best danger of the waves after the first (the second, and the third too when mov.waves=3) added to each option's price in the surf (1 when not set: off). */
    MOV_WAVE2("mov.wave2", 0.0, 4.0, false),
    /** SURF-2: multiplies every danger view's kernel width (1 when not set: off). */
    MOV_KERNEL("mov.kernel", 0.25, 4.0, false),
    /** SURF-3: multiplies the neighbour count of every danger view that averages more than one (1 when not set: off). */
    MOV_VIEW_K("mov.view-k", 0.25, 4.0, false),
    /** SURF-4: how many waves the surf looks ahead when it has the time (2 when not set: off). */
    MOV_WAVES("mov.waves", 1, 3, true),
    /** MOVE-102: the weight k of the certain-shadow discount exp(-k cover^2) on each surf option's price (0 when not set: off; 0.95 is the offline fit). */
    MOV_SHADOW_DISC("mov.shadow-disc", 0.0, 10.0, false),
    /** MOVE-93 bench read: 1 prints a PLN telemetry record each tick the plan surf drives and an STP record each tick the stop wins (0 when not set); 2 also prints a PLA record per family path (price and footprint) the first tick of each surfed wave. */
    MOV_PLAN_TRACE("mov.plan-trace", 0, 2, true),
    /** MOVE-92: the orbit options are scored driving on through the wave, not braking where it first touches us. */
    MOV_DRIVE_THROUGH("mov.drive-through", 0, 1, true),
    /** POISON-3: stop-and-go times its reverse crawl from the enemy's measured lateness (needs {@link #MOV_STOP_GO}). */
    MOV_STOP_GO_ADAPT("mov.stop-go-adapt", 0, 1, true),
    /** POISON-5: stop-and-go runs each go for a length drawn per enemy shot (needs {@link #MOV_STOP_GO} or a stop-and-go list entry). */
    MOV_STOP_GO_LEN("mov.stop-go-len", 0, 1, true),
    /** RAM-22: the rammer escape also tries arcs turning this many radians a tick either way (off when not set). */
    MOV_RAM_ARC("mov.ram-arc", 0.02, 0.15, false),
    /** RAM-28: the rammer escape swerves to the other side of the charger's bearing this many ticks before its gun is cool (0: on the cool tick); not set is off. */
    MOV_RAM_PRE("mov.ram-pre", 0, 5, true),
    /** RAM-28: with {@code mov.ram-pre}, the range in px inside which the timed swerve holds (100 when not set). */
    MOV_RAM_PRE_RANGE("mov.ram-pre-range", 40, 300, false),
    /** RAM-29: 1 drives the rammer escape by the timed rule (run 144 degrees off the charger's bearing, swerve to the mirror line {@code mov.ram-pre} ticks before its gun is cool inside {@code mov.ram-pre-range}, on seeing its shot outside) in place of the closest-approach search; not set is off. */
    MOV_RAM_RULE("mov.ram-rule", 0, 5, true),
    /** RAM-40: 1 never uses the rammer escape against this robot, so the surf fights on in contact (off when not set). */
    MOV_RAM_FIGHT("mov.ram-fight", 0, 1, true),
    /** RAM-41: inside this many px of a charger the rammer escape hands over to the near drive, which needs the danger crowd ({@code mov.engine}); off when not set. */
    MOV_RAM_NEAR("mov.ram-near", 60, 400, false),
    /** RAM-35: the rammer escape prices a path by the learned density where each shot in flight crosses it: px of closest approach lost per unit of density over flat (0 when not set: off). */
    MOV_RAM_GF("mov.ram-gf", 10, 300, false),
    /** RAM-35: with {@code mov.ram-gf}, the density is split by our lateral speed at fire (fast or slow). */
    MOV_RAM_GF_SEG("mov.ram-gf-seg", 0, 1, true),
    /** RAM-22: with {@code mov.ram-arc}, the straight headings are left out. */
    MOV_RAM_ARC_ONLY("mov.ram-arc-only", 0, 1, true),
    /** RAM-23: a rammer escape path within this many px of a wall loses half the shortfall from its closest approach. */
    MOV_RAM_WALL("mov.ram-wall", 20, 200, false),
    /** RAM-25: the rammer escape never turns us round while the charger is within this many px. */
    MOV_RAM_NOREV("mov.ram-norev", 50, 400, false),

    /** GUN-8 alone: the TripHammer view aims the main gun. Never on a shield-listed opponent. */
    GUN_TRIP("gun.trip", 0, 1, true),
    /** GUN-9 alone: the highest-rated gun fires with no margin test. */
    GUN_FREE("gun.free", 0, 1, true),
    /** GUN-10 alone: the gun ratings do not decay. */
    GUN_UNDECAYED("gun.undecayed", 0, 1, true),
    /** GUN-30: the main and anti-surfer guns mixed per wave. */
    GUN_MIX("gun.mix", 0, 1, true),
    /** GUN-34: the main gun fires at one of its K strongest separate density peaks, picked per wave by weight. */
    GUN_PEAK_K("gun.peak-k", 1, 12, true),
    /** GUN-43: the pass rule aims our gun in a duel (test knob). */
    GUN_PASS("gun.pass", 0, 1, true),
    /** GUN-35: the main gun draws its shot from its candidates at this density temperature. */
    GUN_SAMPLE_T("gun.sample-t", 0, 1, false),
    /** GUN-35: with gun.sample-t, the first round the sampled aim plays (0, from the start, when not set). */
    GUN_SAMPLE_FROM("gun.sample-from", 0, 34, true),
    /** GUN-36: peak-k / sample-t fire only against an opponent whose fired angles are being learned: the margin by which the best aim out-scores the fired one (0 = ungated). */
    GUN_LEARN_GATE("gun.learn-gate", 0, 2, false),
    /** GUN-37: covering angles each published surf interval offers the shadow aim as candidates (0: none). */
    GUN_COVER("gun.cover", 0, 5, true),
    /** GUN-37: the share of a covering angle's saving that counts against the hit it gives up (1 unless set). */
    GUN_COVER_W("gun.cover-w", 0.05, 1, false),
    /** GUN-37: the least share of the gun's own hit chance a covering angle must keep (0 unless set: any). */
    GUN_COVER_KEEP("gun.cover-keep", 0, 1, false),
    /** GUN-37: the heaviest bullet power that gets covering angles (0 unless set: any). */
    GUN_COVER_PMAX("gun.cover-pmax", 0, 3, false),
    /** GUN-54: 1 aims the covering angle at the danger peak of each published interval in place of the evenly spaced ones, 2 adds it to them (0 unless set: the evenly spaced ones). */
    GUN_COVER_PICK("gun.cover-pick", 0, 2, true),
    /** GUN-38: the light power a planned shot may be swapped for when cover makes it worth more (0 unless set: off). */
    GUN_SWAP("gun.swap", 0, 1, false),
    /** GUN-38: the least planned power that may be swapped (1.0 unless set). */
    GUN_SWAP_MIN("gun.swap-min", 0.1, 3, false),
    /** GUN-38: the factor the light shot's value must exceed the planned shot's by (1 unless set). */
    GUN_SWAP_MARGIN("gun.swap-margin", 0, 10, false),
    /** GUN-28: the static guess-factor gun aims after this many broken firing waves. */
    GUN_STATIC("gun.static", ShieldList.STATIC_GF_MIN, ShieldList.STATIC_GF_MAX, true),
    /** GUN-59: in a duel, every shot aims with one gun whatever the ratings say: 1 main, 2 anti-surfer, 3 hybrid (0 unless set: off). */
    GUN_FORCE("gun.force", 0, 3, true),
    /** GUN-61: the most points the main gun's view keeps, the oldest dropped first (0 unless set: the default 50,000). */
    GUN_CAP("gun.cap", 0, 50000, true),
    /** GUN-62: the weight of the main gun's wall-distance feature, the target's distance to its nearest wall (0 unless set: no such feature). */
    GUN_WALL("gun.wall", 0, 20, true),

    /** GUN-63: in a duel, every shot aims with the span gun, our own gun over the spans of guess factors that hit (0 unless set: off). */
    GUN_SPAN("gun.span", 0, 3, true),
    /** GUN-63: the most points each of the span gun's memories keeps (unset: the bank's own, 50,000). */
    GUN_SPAN_CAP("gun.span-cap", 500, 50000, true),
    /** GUN-65: with the span gun on, a shot also weighs the cover its bullet gives our plan; the value is the covering angles each published interval offers (0 unless set: off). */
    GUN_SPAN_COVER("gun.span-cover", 0, 5, true),
    /** GUN-65: 0 sums a span shot's hit and its saving; above 0 the hit chance is divided by the danger left on the plan to this power (0 unless set). */
    GUN_SPAN_TRADE("gun.span-trade", 0, 4, false),
    /** GUN-65: the least share of the span gun's own hit chance a shot fired for its cover must keep (0 unless set: any). */
    GUN_SPAN_KEEP("gun.span-keep", 0, 1, false),
    /** GUN-65: what the damage a span shot's cover saves counts for at an even battle, before the lean (1 unless set). */
    GUN_SPAN_SAVE("gun.span-save", 0.05, 2, false),

    /** SHIELD-19 at any value: the enemy bullet damage shield mode stays through before it leaves the battle. */
    SHD_STAY("shd.stay", 50, 2000, false),
    /** SHIELD-25 at any value: shield mode fires no shot under this power, and the line turns the floor on (0.4 on a floor line). */
    SHD_FLOOR("shd.floor", 0.1, 1.0, false),
    /** SHIELD-38 at any value: the step aside before a shield shot, in px (0.1 unless a step line names the opponent). */
    SHD_STEP("shd.step", 0.02, 0.5, false),
    /** SHIELD-36 at any value: the unpredicted hits that make shield mode leave the round (2 when not set; the line also turns the round bail on for a shield-listed opponent). */
    SHD_BAIL_HITS("shd.bail-hits", 1, 5, true),
    /** SHIELD-17: 0 turns the opening drive off, 1 on, for a shield-listed opponent whatever the move lists say. */
    SHD_OPEN("shd.open", 0, 1, true),
    /** SHIELD-42: the crossing shield (the tightest head-on guess, the cheapest truly crossing shot, round exits) for a shield-listed opponent. */
    SHD_CROSS("shd.cross", 0, 1, true),
    /** SHIELD-43 at 1: the second aim picker and shot planner, with its own exits, against a shield-listed opponent. */
    SHD_CROSSV("shd.crossv", 0, 1, true),
    /** SHIELD-45: the hits off the planned heading, among a round's first enemy bullets, that hand the round to the duel. */
    SHD_AIM_BAIL("shd.aim-bail", 1, 5, true),
    /** SHIELD-48: 1 keeps the shield through skipped turns: a shot seen across missed scans is dated by the enemy's gun heat and based on spots drawn between the scans either side, and a shield shot whose fire tick was skipped is planned again (off when not set). */
    SHD_SKIP_FIRE("shd.skip-fire", 0, 1, true),
    /** SHIELD-61 at 1: an enemy shot fired N ticks after its gun was cool is taken as aimed N ticks earlier (a robot that skipped turns fires its stale aim). */
    SHD_LATE_AIM("shd.late-aim", 0, 1, true),
    /** SHIELD-66 at 1: while the shield holds every attack shot, the main gun's aim search is not run (its aim would never be fired); 0 keeps the search. */
    SHD_IDLE_AIM("shd.idle-aim", 0, 1, true),
    /** SHIELD-49: after an enemy shot fired two or more ticks after its gun was cool, step this many px sideways, stopped again before its next shot (off when not set). */
    SHD_LATE_DODGE("shd.late-dodge", 1, 120, true),
    /** SHIELD-50 at 1: the crossing shield fires each crossing at the first tick that has one, never waiting for a more forgiving one (off when not set). */
    SHD_CROSS_EARLY("shd.cross-early", 0, 1, true),
    /** SHIELD-51: the crossing shield trusts this head-on guess (1 to 4), with no offset, until two of the enemy's bullets agree on one (off when not set). */
    SHD_CROSS_PICK("shd.cross-pick", 1, 4, true),
    /** SHIELD-52 at any value: when no shield plan exists under the half-diagonal contact bound, plan again up to where the bullet line enters the body box, this many px short of it (off when not set). */
    SHD_EDGE("shd.edge", 0, 7.5, false),
    /** SHIELD-53: with no shield plan and the enemy inside this many px, shield mode lifts its hold and fires the main gun's shot (off when not set). */
    SHD_CLOSE_FIRE("shd.close-fire", 50, 250, false),
    /** SHIELD-54: the crossing shield leaves the battle once this many of its rounds were left on wild hits (off when not set). */
    SHD_WILD_EXIT("shd.wild-exit", 1, 10, true),
    /** SHIELD-55: the crossing shield leaves the battle once the enemy has fired this many shots 2 to 11 ticks after its gun was cool (off when not set). */
    SHD_LATE_EXIT("shd.late-exit", 2, 100, true),
    /** The shield leaves the battle once this many bullets that our shield shot missed have hit us while it was playing; the crossing shield has its own exits and does not count (off when not set). */
    SHD_MISS_EXIT("shd.miss-exit", 1, 20, true),
    /** SHIELD-65: no shield shot of the non-crossing plan carries more power than this (off when not set). */
    SHD_CAP("shd.cap", 0.1, 3.0, false),
    /** SHIELD-55: the late-shot exit acts only up to this round (every round when not set). */
    SHD_LATE_BY("shd.late-by", 1, 34, true),
    /** SHIELD-56: the share of the enemy's shots, in percent, that must come 3 or more ticks after its gun was cool before shield mode fires as on a fire line (off when not set). */
    SHD_FIRE_LATE("shd.fire-late", 0.5, 50, false),
    /** SHIELD-57: 1 plans the heaviest enemy bullet in flight that crosses our body first, not the earliest (off when not set). */
    SHD_HEAVY_FIRST("shd.heavy-first", 0, 1, true),

    /** SHIELD-59: shield-fire attack shots only on the idle path (the enemy silent for IDLE_TICKS and its gun cool), never squeezed in before a shield deadline (off when not set). */
    SHD_FIRE_IDLE("shd.fire-idle", 0, 1, true),
    /** SHIELD-58: with no shield plan, from this many ticks before the enemy's gun is cool, hold fire and point the gun along the line to the enemy (off when not set). */
    SHD_PRE_AIM("shd.pre-aim", 1, 6, true),
    /** SHIELD-60: against a SHIELD-35 close-yield opponent, the duel takes the drive when the gap falls under this many px (BREAK_RANGE, 150, when not set). */
    SHD_YIELD_NEAR("shd.yield-near", 50, 600, false),
    /** SHIELD-60: against a SHIELD-35 close-yield opponent, shield mode takes the drive back when the gap passes this many px (YIELD_BACK, 250, when not set; never under shd.yield-near). */
    SHD_YIELD_BACK("shd.yield-back", 100, 800, false),

    /** The radar lock: how many times the angle to the enemy the radar lock turns (2 when not set). */
    RAD_LOCK("rad.lock", 1.0, 3.0, false);

    /** The key a line names the knob by. */
    public final String key;
    /** The least value a line may give. */
    public final double min;
    /** The greatest value a line may give. */
    public final double max;
    /** Whether the value must be a whole number. */
    public final boolean whole;

    Knob(String key, double min, double max, boolean whole) {
        this.key = key;
        this.min = min;
        this.max = max;
        this.whole = whole;
    }

    /**
     * The knob a key names.
     *
     * @param key the key as a line writes it
     * @return the knob, or null when no knob has that key
     */
    public static Knob of(String key) {
        for (Knob k : values()) if (k.key.equals(key)) return k;
        return null;
    }

    /**
     * Whether a value is one this knob takes: inside its range, and whole where it must be.
     *
     * @param value the value a line gives
     * @return whether the knob accepts it
     */
    public boolean accepts(double value) {
        if (Double.isNaN(value) || value < min || value > max) return false;
        return !whole || value == Math.rint(value);
    }
}
