# NeuroVortex 1.0 against the five references, and what it is built from

19 Dec 2026. Read for ledger C8. `stelo.NeuroVortex 1.0` is a new robot that ships its source in
its jar. Master scores about 28% against it, so this note asks what it is and who beats it.

## Run

NeuroVortex as the bench's robot (a reference build) against five references, cold, 35 rounds x 4
seeds from 2700000, 800x600, Robocode 1.12.0, truth logs on, set `hadur-bench/nv-top5.txt`.
The published jar targets a newer Java than the bench runs, so the same source was compiled for
Java 21. Cloud box, 4 cores, 2 battles at a time. NeuroVortex skipped 3,113 turns over the 20
battles (1,945 of them in the four DrussGT battles, about 0.2% of turns), so read the DrussGT row
with that in mind. Shot outcomes are from the bench's bullet walker
(`hadur-bench/tools/bullet_outcomes.py`), which follows every bullet in the truth log to its end
(hit, met a bullet, wall); its damage totals agree with the engine's bullet-damage shares.

## Who beats it

| Opponent | NeuroVortex share | Rounds won | Ticks a round |
|---|---|---|---|
| BeepBoop 2.0 | 48.3 +- 3.4 | 66 / 140 | 6,564 |
| DrussGT 3.1.20 | 69.4 +- 7.3 | 109 / 140 | 8,009 |
| ScalarR 0.005h.053-noshield | 63.7 +- 4.7 | 104 / 140 | 6,215 |
| Incognito 1.1 | 68.3 +- 7.4 | 111 / 140 | 3,502 |
| Saguaro 1.1.4 | 67.4 +- 4.7 | 106 / 140 | 1,233 |

Only BeepBoop is ahead of it, and by less than the interval: BeepBoop won three of the four battles
by 2 to 8 points of share.

## How (per round, NeuroVortex / opponent)

| Opponent | Shots | Mean power | Hit rate | Shot down | Damage dealt | Mean distance | Energy at round end |
|---|---|---|---|---|---|---|---|
| BeepBoop | 570 / 570 | 0.13 / 0.13 | 6.7 / 6.8 | 12.4 / 12.4 | 18.6 / 18.3 | 581 | 6.5 / 7.0 |
| DrussGT | 700 / 703 | 0.12 / 0.11 | 8.6 / 7.1 | 12.4 / 12.3 | 28.4 / 21.1 | 533 | 5.0 / 3.7 |
| ScalarR | 537 / 535 | 0.14 / 0.15 | 8.9 / 7.9 | 12.5 / 12.6 | 25.3 / 25.5 | 495 | 11.4 / 5.8 |
| Incognito | 294 / 283 | 0.24 / 0.31 | 8.7 / 7.0 | 11.0 / 11.4 | 18.7 / 18.9 | 550 | 23.9 / 3.4 |
| Saguaro | 87 / 49 | 0.78 / 1.58 | 11.9 / 6.4 | 5.4 / 9.6 | 28.5 / 22.5 | 554 | 28.2 / 5.6 |

- **BeepBoop** is a mirror match: the same power, the same shot count, the same hit rate, the
  same share of bullets shot down. BeepBoop's margin is the first rounds (it hits 6.6% v 6.1% in
  rounds 0-4 and wins 12 of those 20 rounds) and survival (53 v 47).
- **DrussGT** loses the first five rounds 20 to 0 and then learns: from round 15 the rounds split
  40 to 40, and its hit rate climbs 6.6, 7.1, 7.2 by round bucket while NeuroVortex's stays 8.6.
- **ScalarR** is out-hit (8.9 v 7.9) and keeps the damage level with about 12 heavy shots a
  round that hit 6.6%, and still loses 73% of rounds on energy: those shots cost it, and
  NeuroVortex never lets a shot take it below the opponent's energy late in a round.
- **Incognito and Saguaro** are out-hit (8.7 v 7.0, 11.9 v 6.4). Against Saguaro it fires 0.78
  where Saguaro fires 1.58.

## What it is

Its 1v1 engine follows BeepBoop's design part for part: a path surfer over a tree of
forward, back and stop steps scored on up to three waves; the same set of danger views (seven
simple-aim models, ten nearest-neighbour views on different feature sets, five flatteners and a
pattern-matching flattener of its own track), each view weighted by the cube of the danger it
put where bullets really arrived; two nearest-neighbour aim models (main and anti-surfer, the
second used while its hit rate is under 12%); a bullet power chosen from 37 candidates by
estimated win probability and score; and an aim that picks among 15 candidate angles by aim
score over the danger left on the enemy's waves after its own bullet's shadow.

What it adds to that design:

1. Three small online neural nets (23 inputs, two hidden layers, 47 guess-factor bins): one
   nudges each aim neighbour's weight by up to 10%, one does the same for the anti-surfer model,
   one is an extra danger view.
2. Two short-memory hit views (the last 40 and 110 waves) and a short-memory flattener (350).
3. A peak pick that prefers a broad mode over a narrow one (0.88 of the peak, 0.06 of each
   neighbour).
4. A melee robot around it (below), which hands the last opponent to the duel engine mid-round.

The mirror result against BeepBoop says these additions are worth about nothing against
BeepBoop itself. Its 68% on Incognito, a robot that beats BeepBoop, is not the additions either:
the same engine under another name does not meet whatever Incognito holds for BeepBoop by name.

## Against master's parts

| Part | NeuroVortex | Master | Ledger |
|---|---|---|---|
| Danger views | 26 views over many feature sets, weighted by scored hits cubed | 11 views, one feature set at several memory lengths; view weighting `mov.view-learn` exists | C7: parked, no holder |
| Short-memory views | last 40 / 110 waves | recent1 to recent6 (last 1, last 5, age-decayed) | have it |
| Drive | BeepBoop's path surfer | own surf; BeepBoop's mover as a per-robot line | C1, C8: banked per robot |
| Aim from several peaks | samples 15 angles from the neighbours | `gun.peak-k`, `gun.sample-t` | C6: banked per robot |
| Shadow-aware aim | aim score over remaining danger | `gun.cover` | C10: banked on four robots |
| Power | win-probability pick, 0.1 to 0.15 against the leaders | table; tiny-power caps lost | C3, C6: closed without the leaders' gun and drive |
| Neural views | three online nets | none | not tried |

## Melee

One field, master and NeuroVortex with nine of the MeleeRumble's leaders, 1000x1000, 35 rounds x
4 battles from 2710000 (set `hadur-bench/nv-melee.txt`). A size read, not a ranking.

| Robot | Mean place | Score share | Firsts |
|---|---|---|---|
| ScalarR 0.005g.047 | 1.3 | 11.6% | 28 |
| Mirage 0.2 | 4.5 | 9.6% | 11 |
| NeuroVortex 1.0 | 4.5 | 9.4% | 19 |
| master | 5.0 | 10.0% | 8 |
| DemonicRage 3.4 | 5.0 | 9.5% | 12 |
| Diamond 1.8.28 | 5.3 | 9.4% | 15 |
| Neuromancer 7.12 | 5.8 | 9.2% | 18 |
| Firestarter 2.0f | 6.8 | 8.9% | 17 |

Shadow, Glacier and Portia finished below these. NeuroVortex scores a little under master and wins more than twice the rounds (19 v 8): it is the
last to hit master in 19 of master's 132 deaths, second only to ScalarR. Its melee parts:

- **Movement.** A two-leg search: about 20 destinations (stop point, wall-slide points, a
  corner-seeking point, four headings at 140 px, a ring of eight, one random), each simulated
  tick by tick until the first wave passes, then the best eight extended by a second leg. A leg
  costs (wave danger + position risk) x (1 + position risk). Master scores ring points at the
  destination and keeps one leg.
- **Whose wave is it.** Each wave in flight is weighted by how likely we were its target:
  (distance from the shooter to its nearest other robot / its distance to us) squared, 0.12 to 1.
  Master doubles an opponent's risk where we would be its closest robot.
- **Waves that are not there yet.** With no wave in flight it surfs a head-on wave from every
  opponent whose closest robot we nearly are.
- **Gun.** One angle for the whole field: every opponent's played-forward positions go into one
  sweep and the gun fires where the value is highest. Master's field gun already works this way.
- **Power.** 1300 / distance to the closest robot, capped by a fifteenth of our energy beyond
  325 px, a sixth of our energy always, and the strongest opponent's energy. Master uses a table
  by distance band.
- **Last duel.** With one opponent left it starts its full duel engine mid-round with that
  opponent's waves in flight and its own recent track carried over, and the power pick values a
  win at the melee's larger survival score.

## Candidates, ranked

1v1 (melee is separate and changes nothing in 1v1):

1. **Give NeuroVortex the BeepBoop lines.** Its engine is BeepBoop's, and master holds 72 on
   BeepBoop with its lines and about 41 without. Not screened here: the screen is owed to C8.
2. **A neural danger view** is the only part master has no counterpart for. The mirror match
   gives it no measured value and C7's offline ceiling for a learned scorer is about +0.5 a robot.
   Offline gate first, on existing truth logs.
3. Nothing else: the remaining parts are in master or closed in the ledger (table above).

Melee, by expected size:

1. **Last duel entry.** The gap in round wins (19 v 8 at a like score) points at the end of the
   round: carry the last opponent's waves and our track into the duel and price power on the
   melee's win value.
2. **Target-likelihood weight on waves** in place of the closest-robot doubling.
3. **Two-leg destination search** with waves priced along the path.
4. **Power as a smooth function of the closest distance** with the energy caps.
