# Config lines: a lever on every part of the robot, per opponent

Status: stage S0 built (this document's PR). Owner: Leigh. Written 2026-12-02 for the agents that carry it on.

This plan is written to be followed step by step by an agent with no memory of the conversation it came
from. Read sections 1 to 4 once, then work the first stage in section 5 that is not done.

## 1. Why

The 1v1 lines approach is what took Hadur up the ladder: scan the name, play the line benched for that
robot. It has not run out. What ran out is the menu.

| Fact (master, 2 Dec 2026) | Figure |
|---|---|
| Line kinds in `ShieldTableData` | 54, nearly all on/off name lists |
| Field robots with at least one line | 782 of 1,213 (431 with none) |
| Numeric settings fixed for the whole field | about 375 (move 124, shield mode 93, policy 63, gun 33, the rest shared) |
| Radar settings a line could change | 0 |
| Sweeps 45 to 47: ten existing levers on 246 fresh robots | every arm within ±0.03 APS of zero |
| Rounds 43 to 47: what banked | settings the named robot's own play called for (WallPM mimic +11.7, IWillFireNoBullet cap +2.3, Star2 and Shiva jitter) |
| Hadur 3.25 live, 27 Nov | 93.93 APS |
| Behind the best of eight rivals, summed over the names where we trail | about 2.2 APS, an upper bound (best-of-eight on a few battles each flatters the rivals) |
| The same, robots 3 to 20 points behind | 293 robots, about 1.6 APS |

So the sweeps were right about the ten levers and wrong as a verdict on the approach. An on/off list can say
"cap the power at 0.2" but not "cap it at 1.1"; it can say "gun stack" but not "TripHammer without the
free gun". The gains now sit in values the lists cannot name, on robots that each give a little.

One arithmetic fact shapes everything below: **one point on one robot is 1/1217 = 0.0008 APS**. A +11.7 on
WallPM is +0.01 APS. First place needs hundreds of robots to move, so every step here is built to run on
many robots at once, by machine, and to be judged robot by robot.

## 2. What a config line is

A config line gives one opponent a value for any number of knobs:

```
config: pow.cap=1.1,mov.dist=450,gun.trip=1 abc.Shadow 3.84
```

- Requirements: CONF-1 (the line), CONF-2 (what each knob does), MOVE-92 (drive-through), in
  [`requirements/duel.md`](requirements/duel.md).
- Code: `core/shieldmode/Knob.java` (the knobs), `OpponentConfig.java` (one opponent's values),
  `ShieldList.CONFIG_PREFIX` and `configFor`, `DuelController.applyConfig`, `ShieldMode` (shd.stay).
- Table: `ShieldTableData.configs()` in the robot, **empty until a PC lock banks a line**.
- A line is taken whole or skipped whole. Lines for one robot add up; a later value wins.
- A config value stands over the robot's older lines. A knob that is not set changes nothing.
- A floor is held at or under the cap, and stands over an older power band.
- To read one part of a bundled older line alone, set the other parts off in the same line
  (`gun.trip=1,gun.free=0,gun.undecayed=0`): a knob only changes what it names.
- Duel only. No config line ever acts in melee or team, and a robot no line names plays tick for tick as before
  (13 replay fixtures, 26,144 ticks, no difference with this PR).
- Bench arm: `CONFIG=<file> CONFIG_SUFFIX=<suffix> bash ./build-ablation.sh cfglist`, where the file holds
  `settings name` lines.

### The knobs in S0

| Area | Key | Range | What it sets | Older line it generalises |
|---|---|---|---|---|
| Power | `pow.cap` | 0.1 to 3 | most the main gun fires | `power-cap:` 0.2, `power-cap5:` 0.5 |
| Power | `pow.floor` | 0.1 to 3 | least it fires while energy is high | `hard-fire:` 0.6 |
| Power | `pow.floor-energy` | 0 to 100 | the energy that floor needs (60) | none |
| Power | `pow.gap` | 12 to 200, whole | least ticks between real shots | `fire-gap:` |
| Power | `pow.far-cap` | 0.5 to 3 | POW-5 cap against a T3 gun (1.7) | none |
| Power | `pow.far-range` | 300 to 700 | beyond this, px, POW-5 caps (500) | none |
| Power | `pow.full-range` | 150 to 600 | POW-3 fires full power at a T1 gun inside this, px (450) | none |
| Power | `pow.our-rate` | 0.05 to 0.4 | POW-2: the hit rate ours must clear (0.20) | none |
| Power | `pow.their-rate` | 0.05 to 0.4 | POW-2: the hit rate theirs must stay under (0.10) | none |
| Power | `pow.close-range` | 100 to 300 | inside this, px, the close power is fired (150) | none |
| Power | `pow.close-power` | 1 to 3 | the power fired inside it (2.95) | none |
| Power | `pow.finish-at` | 5 to 40 | END-1: FINISH starts under this enemy energy (16) | none |
| Power | `pow.finish-need` | 10 to 80 | END-1: FINISH needs more of our energy than this (40) | none |
| Power | `pow.b0` to `pow.b3` | 0.3 to 2 | POW-20 multiplier by our energy: under 40, 40 to 60, 60 to 80, 80 up (1) | `power-band:` |
| Movement | `mov.dist-min`, `mov.dist-max` | 150 to 800; 200 to 900 | the band DIST-1's target stays in (400, 650) | none |
| Movement | `mov.stop-go` | 0 to 4, whole | stop-and-go prefire ticks, 0 off | `stop-go:` |
| Gun | `gun.open` | 0 to 2, whole | opening gun: 0 live, 1 main, 2 anti-surfer | none |
| Radar | `rad.reacquire` | 1 to 4, whole | missed scans before the radar sweeps (1) | none |
| Gun | `gun.k` | 20 to 250, whole | main gun's most neighbours (100) | none |
| Gun | `gun.k-div` | 5 to 20, whole | points in its view per neighbour (10) | none |
| Gun | `gun.data-min` | 3 to 30, whole | points the main view needs before the gun aims by it (9) | none |
| Gun | `gun.peak-k` | 1 to 12, whole | separate density peaks the main gun picks among by weight, per wave (1: best only) | none |
| Gun | `gun.pass` | 0 or 1 | in a duel the pass rule (COPY-3), fed with the roles swapped so it learns from our own bullets that passed the enemy, gives the fire angle once it has learnt a pass (GUN-43) | none |
| Gun | `gun.sample-t` | 0 to 1 | temperature the main gun draws its shot from its candidates at, weight (density / best) ^ (1 / T), per wave (0: best only) | none |
| Gun | `gun.sample-from` | 0 to 34, whole | first round `gun.sample-t` plays; the best angle before it (0) | none |
| Gun | `gun.learn-gate` | 0 to 2 | with `gun.sample-t` or `gun.peak-k`, spread the fired angle only once the best aim has out-scored the fired one by this margin over 40 waves (0, ungated) | none |
| Gun | `gun.cover` | 0 to 5, whole | covering angles each published surf interval offers the shadow aim: firing angles whose bullet meets an enemy bullet bound for our planned place, scored by the shadow aim's own value rule (0: none) | none |
| Gun | `gun.cover-w` | 0.05 to 1 | with `gun.cover`, the share of a covering angle's saving that counts against the hit it gives up (1) | none |
| Gun | `gun.cover-keep` | 0 to 1 | with `gun.cover`, the least share of the gun's own hit chance a covering angle must keep to be a candidate (0: any) | none |
| Gun | `gun.cover-pmax` | 0 to 3 | with `gun.cover`, the heaviest bullet power that gets covering angles, so 0.7 covers only tiny shots (0: any power) | none |
| Gun | `gun.swap` | 0 to 1 | with `gun.cover`, the light power (0.1) a planned shot may be swapped for when the covering light shot is worth more than the planned one (0: off) | none |
| Gun | `gun.swap-min` | 0.1 to 3 | with `gun.swap`, the least planned power that may be swapped (1.0 unless set) | none |
| Gun | `gun.swap-margin` | 0 to 10 | with `gun.swap`, the factor the light shot's value must exceed the planned shot's by (1 unless set) | none |
| Power | `pow.bait` | 5 to 400, whole | ticks fire is held after a shot of 1.5 or more (off) | none |
| Power | `pow.rhythm` | 1 to 20, whole | tiny shots after each normal shot (off) | none |
| Power | `pow.lead-slope` | 0.002 to 0.05 | power added per point of energy lead over the enemy (off) | none |
| Power | `pow.lo-cap`, `pow.lo-lead` | 0.1 to 3; 0 to 100 | main-gun cap in a round whose enemy's first three shots average under 0.6, and the lead that lifts it (off) | none |
| Power | `pow.lift` | 0.05 to 1.0 | power added to a planned shot of 0.5 to 2.0 while energy and lead allow; never in races, under caps, floors, bands, bait, rhythm, idle line, full-off or x5 (off); see POW-37 | none |
| Power | `pow.cap-lead` | 0 to 100 | energy lead over the enemy at which the `pow.cap` cap stops holding (off) | none |
| Gun | `gun.idle-line` | 0 to 200 | ticks of enemy silence after which the gun aims at the line (off) | none |
| Gun | `gun.idle-power` | 0.1 to 3.0 | power fired in that idle state (1.5) | none |
| Power | `pow.lead-base` | 0.1 to 1.0 | the lead-linked floor at no lead (0.1) | none |
| Shield mode | `shd.floor` | 0.1 to 1 | least power of a shield shot; turns the SHIELD-25 floor on (0.4) | `shield-floor:` |
| Shield mode | `shd.step` | 0.02 to 0.5 | step aside before a shield shot, px (0.1) | `shield-step:` |
| Shield mode | `shd.bail-hits` | 1 to 5, whole | unpredicted hits that end the round (2) | `shield-bail:` |
| Shield mode | `shd.cross` | 0 or 1 | SHIELD-42's crossing shield for a shield-listed opponent: the tightest head-on guess, the cheapest truly crossing shot, round exits (off) | none |
| Shield mode | `shd.crossv` | 0 or 1 | SHIELD-43's second build of the crossing shield for a shield-listed opponent, where `shd.cross` is not set (off) | none |
| Shield mode | `shd.aim-bail` | 1 to 5, whole | SHIELD-45: off-aim hits among a round's first 8 enemy bullets that hand the round to the duel, whose later hits then skip the battle exit (off) | none |
| Shield mode | `shd.skip-fire` | 0 or 1 | SHIELD-48: across skipped turns, date a shot by the enemy's gun heat, draw its base spots between the scans either side, and plan a shield shot again when its fire tick was skipped (off) | none |
| Shield mode | `shd.late-dodge` | 1 to 120, whole | SHIELD-49: after an enemy shot fired two or more ticks after its gun was cool, step this many px sideways, stopped again before its next shot (off) | none |
| Shield mode | `shd.cross-early` | 0 or 1 | SHIELD-50: with the crossing shield, fire each crossing at the first tick that has one, never waiting for a more forgiving one (off) | none |
| Shield mode | `shd.cross-pick` | 1 to 4, whole | SHIELD-51: with the crossing shield, trust this head-on guess with no offset until two enemy bullets agree on one (off) | none |
| Shield mode | `shd.edge` | 0 to 7.5 | SHIELD-52: with no shield plan under the half-diagonal contact bound, plan again up to where the bullet line enters the body box, this many px short of it (off) | none |
| Power | `pow.rich-power`, `pow.rich-energy` | 0.1 to 3, 0 to 100 | POW-34: while the enemy holds this much energy (default 50) the main gun fires at least this power (off) | none |
| Shield mode | `shd.close-fire` | 50 to 250 | SHIELD-53: with no shield plan and the enemy inside this many px, lift the hold and fire the main gun's shot (off) | none |
| Shield mode | `shd.wild-exit` | 1 to 10 | SHIELD-54: with the crossing shield, leave shield mode for the battle once this many rounds were left on wild hits (off) | none |
| Shield mode | `shd.late-exit` | 2 to 100 | SHIELD-55: with the crossing shield, leave shield mode for the battle once the enemy has fired this many shots 2 to 11 ticks after its gun was cool (off) | none |
| Shield mode | `shd.late-by` | 1 to 34 | SHIELD-55: the last round (from 0) in which `shd.late-exit` may end the shield; later late shots never do (every round) | none |
| Shield mode | `shd.fire-late` | 0.5 to 50 | SHIELD-56: once 30 enemy shots are in and this percent of them came 3 or more ticks after its gun was cool (pauses count), shield mode fires as on a SHIELD-40 fire line while the share holds (off) | none |
| Shield mode | `shd.heavy-first` | 0 or 1 | SHIELD-57: 1 plans the heaviest crossing enemy bullet that can still be met first, not the earliest (not on the crossing shields) (off) | none |
| Movement | `mov.dist` | 150 to 900 | pinned distance, px | `dist-pin:` |
| Movement | `mov.dist-hard` | 0 or 1 | the pin is hard | `dist-pin-hard:` |
| Movement | `mov.head-on` | 0 to 1 | danger floor on the fire bearing | `head-on-floor:` 0.5 |
| Movement | `mov.flee-start` | 100 to 500 | flee a charger inside this, px (turns the flee on) | `ram-flee:` 200 |
| Movement | `mov.flee-rate` | 0 to 8 | closing speed that starts it (2) | none |
| Movement | `mov.flee-release` | 150 to 800 | distance that ends it (300) | none |
| Movement | `mov.drive-through` | 0 or 1 | MOVE-92, section 6 | none |
| Movement | `mov.stop-go-adapt` | 0 or 1 | POISON-3: stop-and-go times its reverse crawl from the gaps the enemy's gun has left; needs `mov.stop-go` | off |
| Movement | `mov.stop-go-len` | 0 or 1 | POISON-5: stop-and-go draws the length of each go per enemy shot (none, 3, 5 ticks or full); needs stop-and-go on | off |
| Shield | `shd.open` | 0 or 1 | SHIELD-17: the opening drive off or on for a shield-listed opponent; unset keeps the lists' policy | lists |
| Movement | `mov.flat-at` | 1 to 15 | hit % that turns the surf's flattener views on (4.5) | none |
| Movement | `mov.decay` | 1 to 5 | decay divisor of the surf's decaying views (1.8) | none |
| Movement | `mov.wall-stick` | 100 to 220 | wall smoothing reach for the surf's heading, px (160) | none |
| Movement | `mov.orbit-lead` | 0 to 30 | ticks ahead the orbit that runs while no wave is in the air takes the enemy to be, along its heading at its speed (0, the last scan) | none |
| Movement | `mov.close-cost` | 1.5 to 4 | base of the distancing factor (2.5) | none |
| Movement | `mov.reverse-share` | 0.3 to 0.9 | share the other way must be under for the steady orbit to reverse (0.5) | none |
| Movement | `mov.orbit-hold` | 0.05 to 1.5 | margin in radians by which the other side's wall-smoothed heading must be closer to straight away before the orbit that runs while no wave is in the air changes side; the first tick of a round picks afresh (0, the side is picked afresh each tick) | none |
| Movement | `mov.flip-bias` | 0.5 to 2 | multiplier on the current way's danger when the three-option surf weighs the two ways (1) | none |
| Movement | `mov.lock-at` | whole 0 to 4 | heavy (power 1.5 or more) hits inside `mov.lock-hold` ticks that turn the surf's flattener views on, over the duel's flattener-off setting (0, off) | none |
| Movement | `mov.lock-hold` | whole 30 to 600 | ticks a heavy hit counts toward `mov.lock-at` (150; no effect unless `mov.lock-at` is above 0) | none |
| Movement | `mov.ghost` | 0 or 1 | GHOST-1: the wall-bump drive in place of the surf and the gun (0, off) | none |
| Movement | `mov.plan-h` | 0 to 10 | PLAN-1: with `mov.plan-race`, the running-count threshold on the plan's round results: each lost round adds and each won round subtracts (floor 0), a draw counts for nothing, and when the count reaches this value the battle changes plan; the plan taken is counted afresh, and a battle changes plan twice at most. Off when not set (0). |
| Movement | `mov.plan-start` | 0 to 1 | PLAN-1: with `mov.plan-h`, 1 (as set when absent) starts on the line's plan and leaves it; 0 starts on the duel's own power and enters the line's plan. |
| Movement | `mov.plan-race` | 0 to 1 | PLAN-1: with `mov.plan-h`, 1 makes the line's plan the energy-race power (POW-17). Off when not set. |
| Movement | `mov.rev-prior` | 0 to 16 | MOVE-97: weight of the reversal-timed aim prior on each enemy wave (0, off) | none |
| Movement | `mov.rev-auto` | 0 to 16 | MOVE-98: the reversal-timed prior's weight once the in-battle detector finds the gun keys on our reversals (0, off) | none |
| Movement | `mov.faim` | 0 to 16 | MOVE-99: the weight of the learned feature-keyed aim prior on an enemy wave (0, off) | none |
| Movement | `mov.faim-key` | 1 to 5 | MOVE-99: the feature of our movement that keys the learned aim prior: 1 room to the wall ahead, 2 distance, 3 acceleration, 4 scans since our speed last changed by more than 0.5, 5 our energy (1) | none |
| Movement | `mov.plan` | 0 to 1023 whole | MOVE-93 committed-plan surf, a bit mask: 1 on, 2 no 1/time-to-impact weight, 32 no commitment, 64 two reversals, 128 steady plans only, 256 the three-option stop rated beside the plans, 512 floor ties go to the plan on the current side with the fewest flips and the stop must beat the best plan strictly (0) | none |
| Movement | `mov.plan-margin` | 0 to 0.5 | share of the incumbent plan's danger an alternative must undercut to replace it (0.1) | none |
| Movement | `mov.plan-floor` | 0 to 0.2 | the least price the plan surf scores a path at; paths under it tie and the steady plan wins the tie (0, off) | none |
| Movement | `mov.plan-pad` | 0 to 0.3 | the share of the wave's escape angle the plan surf widens each path's footprint by when it prices it, so a path that threads a gap between data points no longer looks free; the published leg is unchanged (0, off) | none |
| Movement | `mov.rail` | 0 to 0.9 | while the enemy is at the target distance (`mov.dist`) or further when a wave breaks, the surf multiplies a path's danger by 1 less this times the share of its crossing states inside 30 px of a wall, so the wall band is cheap while we stand far out (0, off) | none |
| Movement | `mov.cruise` | 0.5 to 3 | multiplies the stop option's danger in the surf and the plan surf, so standing still costs more (over 1) or less (1, off) | none |
| Movement | `mov.wave2` | 0 to 4 | multiplies the second wave's best danger that the surf adds to each option's price for the first wave (1, off) | none |
| Movement | `mov.kernel` | 0.25 to 4 | multiplies the danger kernel's width in every view (1, off) | none |
| Movement | `mov.view-k` | 0.25 to 4 | multiplies the neighbour count of every danger view that averages more than one (1, off) | none |
| Movement | `mov.waves` | 1 to 3 | how many waves the surf looks ahead at full computation (2, off) | none |
| Movement | `mov.visit` | 0 to 1 | the share of the views' score (under the aim members) read from our own crossings of every enemy wave, filed by our situation as the main gun files a target; it joins once it holds 150 crossings (VISIT-1; 0, off) | none |
| Movement | `mov.visit-shots` | 0 or 1 | with `mov.visit`, 1 files only the waves that carried a bullet, the ablation of VISIT-2 (0, every wave) | none |
| Movement | `mov.goto` | 0 or 1 | 1 surfs every wave by stop points along both orbits from the first wave on, not only after MOVE-2's step (COUNTER-1, Sidestep; 0, off) | none |
| Movement | `mov.near` | -0.9 to 3 | the go-to surf's price on travel: a candidate's danger times 1 plus this times its distance as a share of the farthest candidate's, so above 0 the nearer end wins a near-tie and below 0 the farther (COUNTER-2, Matador; 0, off; needs go-to surfing) | none |
| Movement | `mov.mix` | 0 to 0.9 | the size of a per-wave preference field multiplied into every option's danger, so near-ties fall differently from wave to wave (COUNTER-3, Shuffle; 0, off) | none |
| Movement | `mov.gear` | 1 to 7.5 | a second cruise speed, in px a tick, the three-option surf also rates both orbits at and takes when clearly cheaper (COUNTER-4, Gearbox; off) | none |
| Movement | `mov.flutter` | 0 to 2 | the width, in px a tick, of a band under the cruise speed our speed cap is drawn in each tick, the same draw in the surf's predictions as in the drive (COUNTER-5, Flutter; 0, off; three-option surf and no-wave orbit) | none |
| Movement | `mov.engine` | 0 or 1 | 1 prices the surf on the danger crowd: one distribution a wave from simple aims, nearest-neighbour members taught by the enemy's bullets and flatteners taught by our crossings, weighed by how much of each lay on the bullets seen (CROWD-1 to CROWD-7; 0, off) | none |
| Movement | `mov.colony` | 0 to 1 | the most of the views' score (under the aim members) the watch may carry: a colony of small predicting cells that models their gun, taught by our crossings of every enemy wave and by every enemy bullet (its line when we see it, else the range we stood on, which it missed), paid on every bullet; what it carries is earned, this ceiling times the normal probability that its danger for where we stood leads the hit rate alone at telling which bullets hit, less one standard error, nothing before twenty bullets; the log prints `COLONY,mov,...` at each round's start (COLONY-8 to COLONY-10; 0, off) | none |
| Movement | `mov.colony-fixed` | 0 or 1 | with `mov.colony`, 1 holds the watch's share at its ceiling from the first wave, the ablation of the earned share (COLONY-9; 0, earned) | none |
| Movement | `mov.herd` | 0, 1 or 2 | 2 is the control (the same twelve habits drawn evenly, no selection, no births); 1 hands the three-option surf's second speed, preference field and speed band (`mov.gear`, `mov.mix`, `mov.flutter`) to a herd of twelve driving habits: one is in force from one enemy shot to the next and answers for the shot that ends its turn, a habit's wealth falls with what its shots cost (the real outcome, mixed with the watch's chance as far as the watch has earned trust), turns are drawn by wealth, and each round the poorest habits give way to children of richer ones; the shipped drive is always one of the twelve; the log prints `HERD,...` at each round's start (COLONY-11 to COLONY-13; 0, off) | none |
| Movement | `mov.tree` | 0, 1 or 2 | 1 has the path tree drive the duel's surf: a search over legs, one level for each wave in the air, priced through the surf's danger function (TREE-1 to TREE-3, TREE-5); 2 also multiplies a path's price by the position factor of its first leg in place of the surf's distance, rail and escape terms (TREE-4; 0, off) | none |
| Movement | `mov.tree-waves` | 1 to 3 | how many waves the path tree looks at; the third is priced coarsely (TREE-3; 3) | none |
| Movement | `mov.tree-plain` | 0 or 1 | 1 leaves the timed legs out of the path tree (TREE-2; 0) | none |
| Movement | `mov.tree-margin` | 0 to 0.5 | the share of the last plan's price another path must undercut to replace it (TREE-5; 0) | none |
| Movement | `mov.tree-wide` | 0 or 1 | 1 gives every orbit a timed leg for each of the three ways of arriving, every tick (TREE-2; 0) | none |
| Movement | `mov.tree-draw` | 0 or 1 | 1 draws how each timed leg arrives afresh at every node of every search (TREE-6; 0) | none |
| Movement | `mov.tree-budget` | 0 to 400 | the most legs one search runs once it holds a path, the kept plan first (TREE-6; 0, no limit) | none |
| Movement | `mov.tree-orbit` | 0, 1 or 2 | 1 drives every leg on the orbit round the enemy with the surf's lean; 2 with a lean that only opens the range, by how far inside 650 px we are (TREE-7; 0, the run at the far reach point) | none |
| Movement | `mov.tree-far` | 0 or 1 | 1 gives the coarsely priced wave the same wave weight as the others (TREE-8; 0) | none |
| Movement | `mov.tree-here` | 0 or 1 | 1 offers a leg that drives away and comes back where a side's cheapest spot is where we stand (TREE-9; 0) | none |
| Movement | `mov.tree-late` | 0 or 1 | 1 keeps a wave in the search until it has wholly passed us (TREE-10; 0) | none |
| Movement | `mov.plan-trace` | 0 or 1 | the plan surf prints a PLN record each tick it drives and an STP record (time, wave fire time, stop and best-plan raw prices) each tick the stop wins (bench read of the execution gap) | none |
| Gun | `gun.trip` | 0 or 1 | TripHammer view aims (GUN-8) alone | `gun-stack:` (all three) |
| Gun | `gun.free` | 0 or 1 | free gun (GUN-9) alone | `free-gun:` |
| Gun | `gun.undecayed` | 0 or 1 | ratings do not decay (GUN-10) alone | `gun-stack:` (all three) |
| Gun | `gun.force` | 0 to 3 (whole) | every duel shot aims with one gun: 1 main, 2 anti-surfer, 3 hybrid; the ratings, the static aim (`gun.static`) and the pass gun (`gun.pass`) stand aside; with `gun.trip` the main gun is TripHammer; the idle line (`gun.idle-line`) still fires head-on before the enemy's first shot (GUN-59, 0 = off) | none |
| Gun | `gun.cap` | 0 to 50000 (whole) | in a duel the main gun's view keeps at most this many points, the oldest dropped first (GUN-61); 0 or unset keeps the default 50,000; the log prints `CAP,<cap>,<points kept>` every 2,000th broken wave | none |
| Gun | `gun.wall` | 0 to 20 (whole) | in a duel the main gun's key gets an eleventh feature, the enemy's distance to its nearest wall (over 300 px, capped at 1), at this weight (GUN-62); 0 or unset keeps the ten features | none |
| Gun | `gun.span` | 0, 1 or 2 | in a duel every shot is aimed by the span gun, our own gun over the spans of guess factors that hit (GUN-63); 1 uses the shipped bank of settings, 2 a plain bank with every reading at the same weight; it learns from every gun wave from the first; the log prints `SPAN,<space>,<aims>,<points>,<hits>,<shots resolved>` every hundredth aim | none |
| Gun | `gun.colony` | 0 to 2 (whole) | in a duel the pack fires beside the guns: a colony of small predicting cells that learns from every gun wave and is paid on real shots; 1 gives it the share of the real shots it has earned on those shots' own outcomes against the gun pick (about one in six with nothing known, 2% to 95%), 2 every shot it has a proposal for (the bench's ablation); a forced gun (`gun.force`) and the static aim (`gun.static`) are never replaced; the log prints `COLONY,gun,...` at each round's start (COLONY-6, COLONY-7; 0, off) | none |
| Gun | `gun.span` | 0, 1, 2 or 3 | in a duel every shot is aimed by the span gun, our own gun over the spans of guess factors that hit (GUN-63); 1 uses the shipped bank of settings, 2 a plain bank with every reading at the same weight, 3 a bank fitted on our own recorded battles (GUN-64); it learns from every gun wave from the first; the log prints `SPAN,<space>,<aims>,<points>,<hits>,<shots resolved>` every hundredth aim | none |
| Gun | `gun.mix` | 0 or 1 | main and anti-surfer mixed (GUN-30) | `gun-mix:` |
| Gun | `gun.static` | 10 to 500, whole | static guess-factor gun after N waves | `static-gf:` |
| Shield mode | `shd.stay` | 50 to 2000 | damage the stay leaves at (150) | `shield-exit4:` 400, `shield-exit0:` |
| Radar | `rad.lock` | 1 to 3 | multiple of the angle the lock turns (2) | none |

## 3. Ground rules

These hold for every stage. An agent that cannot keep one stops and says so in its PR.

1. **Nothing ships without a PC lock.** A line enters `ShieldTableData.configs()` only in a bank PR that cites
   the PC results PR it rests on. Cloud reads and screens pick candidates; they never ship.
2. **No line, no change.** A knob's unset value must reproduce today's play exactly. The replay fixtures and
   `ConfigDuelTest.othersPlayAsBefore` are the proof; both stay green.
3. **Per opponent, duel only.** Never a field-wide switch from this plan. If a knob looks good for everyone,
   say so in the results PR and leave the field-wide decision to Leigh.
4. **Robot by robot.** Judge each robot on its own read against both controls (c and aa). A pooled gain is a
   reason to look, never a reason to ship.
5. **Price it in APS.** Every claim carries points on N robots and the APS that is (points x robots / 1217).
6. **Check before starting.** List open and recently merged PRs first (`gh api
   "repos/lgriffin/Hadur_Robot/pulls?state=all&per_page=40&sort=updated&direction=desc"`). Take the next free
   requirement and BENCH numbers from master at the time you branch, and re-check before merge.
7. **We learn from the leaders, we do not copy their code.**
8. **One step, one PR**, with its tests, its requirement rows and its pins. CI green before asking for a merge.
9. **Say what is measured and what is modelled.** A cloud or model figure is labelled as one.

## 4. The loop

Every lever goes through the same four gates. The first three are the existing sweep and lock machinery.

| Gate | Where | Size | Passes when | Tooling |
|---|---|---|---|---|
| Screen | PC card | 8 fresh seeds a robot, c + aa + arms | a robot's read clears +2 points over c **and** over aa | `pc-config1` as the template; `tools/per_robot.py` |
| Cloud lock | cloud bench | 12 fresh seeds at the live constant | the 95% low end is above 0 against c and against aa | the cloud lock of rounds 40 to 47 (header of `plans/pc-locks47.queue`) |
| PC lock | PC card | 48 fresh seeds, margin 0, A/A inside its band | the pick holds on the PC's own read | `tools/lock_prep.py`, `pc-locks47` as the template |
| Bank | PR | n/a | the line goes into `configs()` with its PR number and gain as a comment | `ShieldListResourceTest` gets a count test |

Picking the best of ten arms on eight seeds flatters the winner. That is expected and is what the two lock
gates are for; never skip from screen to bank.

## 5. Stages

### S0. The mechanism and the first card (done in this PR)

- CONF-1, CONF-2, MOVE-92 with tests; 18 knobs across five areas; `cfglist`; the empty table.
- `pc-config1` (BENCH-314): 100 robots x (c, aa, 10 knob arms) x 8 seeds, about 7 hours.

### S1. Read pc-config1 and lock its leads

When the results PR opens (`claude/pc-config1-results`):

1. Read `pc-config1-per-robot-vc.tsv` and `-vaa.tsv`. A lead is a robot and arm at +2 or more on both.
2. Post the verdict on the results PR: leads by arm, the pooled table, and each arm's count of robots at -2 or
   worse (a knob that hurts many robots is information for S3 too).
3. For the drive-through arm (`kdt`) also report pooled bullet damage taken if truth logs are on, and apply
   section 6's rule.
4. Cloud-lock every lead (12 fresh seeds). Carry the survivors to a PC lock card `pc-locks48` built as
   `pc-locks47` was, with twelve padding robots on aa.
5. Bank what holds.

Done when: every lead has a recorded outcome (banked, failed cloud lock, failed PC lock) in the results PR.

### S2. Lock tooling for config arms

`tools/lock_prep.py` rebuilds each picked arm with only its own robots, from a name list. A config pick needs
the whole line, as a power-band pick does.

1. Add a `plans/config-lines.txt` convention: one `settings name` line per candidate, with a comment naming the
   screen it came from.
2. In `lock_prep.py`, let any arm whose suffix starts with `k` map to `cfglist` with `CONFIG` set to a file
   written from the picked robots' lines and `CONFIG_SUFFIX` set to the arm, following the `PB_LINES` code path.
3. Tests in `tools/test_lock_prep.py`, tagged with the new BENCH id's `@Tag` comment.

Done when: a pick TSV with two config arms produces a `build.sh` that builds both, and the test proves it.

### S3. More knobs, area by area

Each knob is one small PR using the checklist in section 7. Take them in this order; the order is by how
directly the constant bears on damage taken or dealt. Names are the constants as they stand on master.

| Area | Constant | File | Knob to add | Start range |
|---|---|---|---|---|
| Movement | `FLATTENER_THRESHOLD` 4.5 | `move/MoveController` | `mov.flat-at` (hit % that turns the flattener on) | 2 to 12 |
| Movement | `WALL_STICK` 160 | `move/SurfMover` | `mov.wall-stick` | 100 to 220 |
| Movement | `DISTANCING_DANGER_BASE` 2.5 | `move/SurfMover` | `mov.close-cost` | 1.5 to 4 |
| Movement | `DECAY_RATE` 1.8 | `move/MoveController` | `mov.decay` | 1 to 4 |
| Movement | `ORBIT_REVERSE_SHARE` 0.5 | `move/SurfMover` | `mov.reverse-share` (with steady orbit) | 0.3 to 0.9 |
| Movement | `FLOOR` 400, `CEILING` 650, `STEP` 25 | `policy/DistancePolicy` | `mov.dist-min`, `mov.dist-max` (a band, not a pin) | 200 to 800 |
| Movement | stop-and-go prefire 1 or 2 | `move/StopAndGo` | `mov.stop-go` | 1 to 4 |
| Power | `OUR_RATE` 0.20, `THEIR_RATE` 0.10 | `policy/PowerPolicy` | `pow.our-rate`, `pow.their-rate` | 0.05 to 0.4 |
| Power | `POW_5_CAP` 1.7, `POW_5_RANGE` 500 | `policy/PowerPolicy` | `pow.far-cap`, `pow.far-range` | 0.5 to 3; 300 to 700 |
| Power | `POW_3_RANGE` 450 | `policy/PowerPolicy` | `pow.full-range` | 150 to 600 |
| Power | hard-round power cap (off) | `DuelController` POW-23 | `pow.hard-cap`, `pow.hard-at` | 0.1 to 3; 5 to 90 (40) |
| Power | `CLOSE_RANGE` 150, `CLOSE_POWER` 2.95 | `gun/GunController` | `pow.close-range`, `pow.close-power` | 100 to 300; 1 to 3 |
| Power | `FINISH_ENEMY_ENERGY` 16, `FINISH_OUR_ENERGY` 40 | `policy/Endgame` | `pow.finish-at`, `pow.finish-need` | 5 to 40; 10 to 80 |
| Power | power bands (four multipliers) | `power-band:` line | `pow.b0` to `pow.b3` | as POW-20 |
| Gun | `K_SIZE` 100, `K_DIVISOR` 10 | `gun/MainGun` | `gun.k`, `gun.k-div` | 20 to 250; 5 to 20 |
| Gun | `DATA_THRESHOLD` 9 | `gun/GunController` | `gun.data-min` | 3 to 30 |
| Gun | opening gun (main, anti-surfer, live) | `adapt/OpeningBook` | `gun.open` (0 live, 1 main, 2 anti-surfer) | 0 to 2 |
| Shield mode | `FLOOR_POWER` 0.4 | `shieldmode/ShieldMode` | `shd.floor` | 0.1 to 1 |
| Shield mode | `WIGGLE` 0.1 (step) | `shieldmode/ShieldMode` | `shd.step` | as SHIELD-38 |
| Shield mode | `MAX_UNPREDICTED_HITS` 2 | `shieldmode/ShieldMode` | `shd.bail-hits` | 1 to 6 |
| Radar | lock after a missed scan | `duel/DuelController` (RADAR-1) | `rad.reacquire` (ticks before the full sweep) | 1 to 4 |

Notes for whoever builds these:

- A constant read in a static method or shared by melee needs the value passed in, not a static changed. If
  that touches more than the duel's own call path, stop and write the options in the PR.
- Radar: in a duel the lock already scans every tick, so expect nothing from `rad.*`. `pc-config1` carries one
  radar arm to settle it with data; if it reads zero, stop adding radar knobs and record why here.
- After every five knobs, a new sweep card (`pc-config2`, ...) screens them on the robots S5's ledger says are
  still open.

Done when: every row above is either a knob with a screen read, or struck out here with the reason.

### S4a. Root cause first, for every robot that costs APS

Searching knob values on a robot we have not diagnosed is guessing, and the tuner's batches show what guessing
returns (stage-1 leads that vanish on fresh seeds). So the robots are ranked by what they cost and each is
diagnosed before any line is tried.

1. **Rank.** `hadur-bench/field-ledger.tsv`, by `gap_best` (our share against the robot, to the best share any
   robot gets on it), divided by the number of robots: the APS at stake. Published as
   `ranked-aps-at-stake.tsv` with a running total. The ledger is first rebuilt for the current master and live
   field (`tools/field_ledger.py`), and the ranking records the build and field size it used. The top half (about 600 robots, 95% of the stake) gets an RCA;
   the bottom half goes to the easy-robot dodge lane. A gap to the best share is a ceiling, not a target: the
   best rival may have a matchup we cannot copy, so the RCA also says how much of it is reachable.
2. **Read the battles, not the ledger.** For each robot, `c` against it and the mid-strong reference (DrussGT)
   against it on the same seeds, truth logs on, then `data/tools/diagnose_field.py`. The RCA is
   evidence for each of these: who hits whom and how often (hit rate, damage taken and dealt), when (first
   ten rounds or all, after our reversal or in a stable orbit, near a wall), at what distance and energy, and
   whether the points go to the gun, the dodge or the power exchange.
3. **Write the cause in one paragraph per robot** (`docs/rca/`, batches of ten to twenty): the cause, the evidence
   with its numbers, and the reach (points of the gap this cause can explain).
4. **Pick the remedy.** A knob that expresses the cause, with the value the evidence suggests; or, when no knob
   fits, the movement or gun change needed, named with its requirement-row idea. A cause that shows on many
   robots is flagged as a field-wide candidate and reported before anything is built.
5. **Ledger.** The outcome of every diagnosis is kept in its own file, `hadur-bench/rca-outcomes.tsv` (robot,
   cause, remedy, lead or none, batch), which `field_ledger.py` does not regenerate; the ledger's `config` column
   still comes from banked lines and screened cards. A robot is cleared from `not-screened` when it has a row there
   or reads `at-ceiling`, so the 898 robots never screened are cleared by diagnosis first and screening second.
6. Only then S4's tuner runs, seeded with the robot's own remedy, not a blind grid.

Done when: every robot in the top half has an RCA and a ledger outcome.

### S4. The per-robot tuner

Sweeps test one value for everyone. The tuner searches values for one robot.

1. `hadur-bench/tools/config_tune.py`: for a robot and a list of knobs with ranges, run successive halving on
   the cloud bench: 4 seeds on a coarse grid, keep the best third, 8 more seeds, keep the best, compare with c
   and aa on 12 fresh seeds. Output one `settings name` line or nothing.
2. Combine only knobs that each showed a lead alone; then test the pair against the better single, since two
   gains rarely add.
3. Run it first on the 293 robots that are 3 to 20 points behind the best rival, biggest gap first.
4. Its output is a candidate file for a PC lock card. The tuner never ships a line.

Done when: the tuner has a recorded outcome for each of the 293.

### S5. Every robot has a decision

Extend `hadur-bench/field-ledger.tsv` (tool `tools/field_ledger.py`) with a `config` column: the banked line,
or `screened-none` with the card, or `not-screened`. The 431 robots with no line of any kind are the first to
clear from `not-screened`. A robot we already score 99 or more against is `at-ceiling` and is left alone.

Done when: no robot reads `not-screened`.

## 6. MOVE-92: the drive-through scorer

Source: a review of `SurfMover.checkDanger` (2 Dec 2026). The three-option surf scores a wave on states that
brake from the tick it first touches our box, but starts the next wave's leg from the state the full-speed
drive reaches. One option's total therefore joins two different paths. Go-to surfing (`goToDanger`) already
scores the path it drives.

Measured on the cloud (one geometry, a clockwise orbit): the interval an orbit is scored on is 4 to 39% wider
when it drives through (1.6 to 13 px at 250 to 500 px, power 0.5 to 3). So the braking score understates an
orbit's exposure relative to a stop. Whether that costs hits, and against whom, is not measured.

`mov.drive-through=1` turns the consistent scoring on for one opponent. Rule after `pc-config1`:

| `kdt` read | Next step |
|---|---|
| Leads on some robots, flat pooled | Lock those robots; it is a per-robot line like any other |
| Pooled gain of +0.5 points or more, few robots hurt | Report to Leigh as a candidate field-wide change; build the replay proof below before any field card |
| Flat everywhere | Record it here and close the angle |
| Pooled loss | Build the second form (brake, and start the next leg from the braked state) as `mov.drive-through=2` and screen it once |

The replay proof, when called for (no battles; `data/tools`, from truth logs):

- For each first-wave decision, score the options three ways: as today, driving through, and braking with the
  braked state handed on.
- Go on only if the winning option changes on at least 3% of decisions, the changes are at least twice as
  common in the ten ticks after a reversal as elsewhere (or explain a fifth of the extra hits there), and on
  bullets that were really fired the consistent choice is hit less.
- Under 1%, or no link to hits: stop.

## 7. Checklist: adding a knob

1. One constant in `Knob.java`: key `area.name`, range, whole or not, a one-line doc naming the requirement.
2. One read where the duel sets per-opponent state: `DuelController.applyConfig` (or `ShieldMode`'s decide
   block for `shd.*`). Unset must give today's value exactly.
3. Add it to CONF-2's row in `requirements/duel.md` and to the table in section 2.
4. Tests: add the knob to `ConfigDuelTest` (value reaches the duel; another robot plays as before) and, where
   the knob changes an order, one test that reads the order.
5. Re-pin: `mvn -q test -Dhadur.pin=duel -Dhadur.duel.snapshot=write -pl hadur-core`, then check the diff of
   `pins/duel.sha256` and `duel-sources.sha256` names only the files you edited.
6. `mvn -B verify` green. The replay fixtures must not change.

## 8. Checklist: building a sweep card

1. Copy `plans/pc-config1.queue`, `.arms` and `PcConfig1PlanTest`; rename; new seed base (next thousand after
   the highest `--seed-base` in `plans/`); new work folder.
2. Panel: `name | role | jar` lines from `census-live.txt`, no robot from the engine's broken list.
3. One `plans/<card>-<arm>.txt` per arm: `settings name`, one line a panel robot. An arm's suffix starts with
   `k` and is unique in the card.
4. The header says why it should win, in numbers, and what happens to a lead.
5. A BENCH row in `requirements/bench.md`, tagged by the plan test.
6. `python3 benchqueue.py status <card>` lists the steps; the plan test and `PcLiveMatchPlanTest` pass.

## 9. Limits to keep in view

- The 2.2 APS is an upper bound from few-battle live pages. Expect the real open ground to be smaller.
- Most single lines are worth 0.002 to 0.01 APS. The plan pays only if the loop runs wide and cheap.
- Each added knob multiplies what a search can overfit. The lock gates are the defence; do not weaken them
  to bank more lines.
- Config lines pin a robot's play to one opponent version's behaviour. A line carries over to a new version
  (SHIELD-26); the live watch catches a line that turns bad, as Mjolnir's did in 3.21.
