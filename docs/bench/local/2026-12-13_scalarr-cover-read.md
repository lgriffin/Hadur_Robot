# ScalarR read: energy books and own-bullet cover, master v BeepBoop (13 Dec 2026)

Read only, no lever. Master `a3e72149` and BeepBoop 2.0, each against ScalarR 0.005h.053-noshield:
10 seeds from 1600001, 35 rounds, Robocode 1.12.0, truth logs on (run table
`2026-12-13_srgap.md`). Ledger: C10 (new), one row in C7.

Method: every bullet in the truth log is tracked from spawn to its end and classed as hit (the target's
energy drops by the bullet's damage as the path meets it), shot down (ends beside an enemy bullet that ends
the same tick), wall, or other. For each bullet the target's position when the wave reaches it gives the
guess factor it ended at; a bullet is **on course** when its fired guess factor is within one robot
half-width of that. Per round, spend + damage taken - energy back from hits accounts for each robot's final
energy to within 1.0-1.6 energy (master's rounds) and 5.2 (BeepBoop's rounds, where the engine's inactivity
drain of 0.1 a tick after 450 ticks without a hit makes up the rest).

## Round economy (mean of 350 rounds an arm)

| | master v ScalarR | BeepBoop v ScalarR |
|---|---|---|
| score share | 41.5 | 59.5 |
| rounds won | 39.7% | 62.0% |
| end energy, robot minus ScalarR (sd) | -3.3 (29.0) | +5.7 (16.9) |
| round length, ticks | 2,678 | 6,689 |
| robot: fire spend / back from hits / damage taken | 73.3 / 15.5 / 30.7 | 77.2 / 19.7 / 27.4 |
| ScalarR: fire spend / back from hits / damage taken | 81.6 / 19.8 / 24.0 | 82.8 / 19.3 / 26.9 |

Shots a round, hit rate, and the shooter's net energy swing per shot (power spent, less 3 x power back and
the damage done, at the hit rate; negative means the shot costs the shooter more than the target):

| shooter, class | shots a round | mean power | hit rate | swing a shot | swing a round |
|---|---|---|---|---|---|
| master tiny (under 0.3) | 189.1 | 0.10 | 8.3% | -0.042 | -8.0 |
| master full power (1.5+) | 27.1 | 1.95 | 6.6% | -0.93 | -25.1 |
| ScalarR at master, tiny | 175.9 | 0.10 | 10.2% | -0.029 | -5.1 |
| ScalarR at master, full power | 29.9 | 1.96 | 7.6% | -0.77 | -23.2 |
| BeepBoop tiny | 562.3 | 0.10 | 9.0% | -0.038 | -21.3 |
| BeepBoop 0.3-1.5 | 11.2 | 0.76 | 9.4% | -0.26 | -2.9 |
| BeepBoop full power | 5.0 | 2.13 | 5.1% | -1.25 | -6.3 |
| ScalarR at BeepBoop, tiny | 561.3 | 0.10 | 8.0% | -0.044 | -24.8 |
| ScalarR at BeepBoop, full power | 10.9 | 1.99 | 7.4% | -0.82 | -9.0 |

ScalarR fires full power beyond 325 px at master on 92-99% of its shots while its energy is 65 or more and
on 15% or fewer below that; at BeepBoop on about 1% at every energy.

## What happens to ScalarR's bullets

| ScalarR's bullets | at master | at BeepBoop |
|---|---|---|
| all bullets that hit | 9.7% | 8.0% |
| tiny: hit rate (sd over 10 battles) | 10.2% (0.5) | 8.0% (0.2) |
| tiny: on course | 8.8% | 8.4% |
| tiny on course: shot down / hit | 21.7% / 74.1% | 30.0% / 64.9% |
| tiny 1-2 half-widths off: shot down / hit | 16.3% / 31.3% | 23.0% / 23.0% |
| tiny 2+ half-widths off: shot down | 9.7% | 9.7% |
| full power on course: shot down / hit (bullets) | 18.9% / 72.0% (760) | 28.8% / 59.0% (312) |

On-course bullets shot down, all powers:

| split | at master | at BeepBoop |
|---|---|---|
| rounds 0-2 / 3-9 / 10-19 / 20+ | 20.0 / 21.1 / 20.5 / 22.2% | 29.6 / 30.0 / 29.7 / 30.1% |
| distance 400-450 / 450-500 / 500-550 / 550+ px | 21.2 / 21.7 / 20.5 / 20.9% | 35.7 / 31.7 / 27.7 / 24.1% |
| target ends at guess factor 0-0.15 / 0.15-0.35 / 0.35-0.6 / 0.6-0.85 / 0.85+ | 14.3 / 18.9 / 22.0 / 27.3 / 31.6% | 18.0 / 20.8 / 29.6 / 54.2 / 73.0% |
| target reversals during the flight 0 / 1 / 2+ | 23.4 / 18.5 / 27.3% | 46.9 / 23.7 / 25.3% |

ScalarR's 1.95 shots fired from 150-325 px: 1,386 at BeepBoop, hit 11.2%; 178 at master, hit 20.2%.

## Covering angle

For each on-course ScalarR tiny bullet and each shot the target fired from 22 ticks before it to 3 ticks
before its arrival, the covering angle is the firing angle whose bullet meets the enemy bullet on its line.
Table: the smallest gap between a real shot's heading and its covering angle.

| nearest real shot to a covering angle, rad | shot down, master | shot down, BeepBoop | share of on-course bullets, master | BeepBoop |
|---|---|---|---|---|
| 0-0.006 | 59.7% | 68.3% | 10.2% | 13.4% |
| 0.006-0.012 | 47.3% | 53.8% | 9.9% | 12.0% |
| 0.012-0.024 | 29.4% | 38.6% | 17.4% | 18.8% |
| 0.024-0.036 | 19.1% | 29.0% | 11.4% | 12.4% |
| 0.036-0.072 | 12.4% | 13.9% | 23.3% | 19.7% |
| 0.072-0.144 | 2.5% | 4.2% | 17.1% | 15.8% |
| 0.144+ | 2.3% | 1.6% | 10.5% | 7.7% |

Of master's on-course bullets not shot down (4,272), a real shot was within 0.036 rad of a covering angle for
39.4% and within 0.072 rad for 65.4%. One robot half-width at 500 px is 0.036 rad.

## Other reads

- Our tiny shots at ScalarR are on course 8.0% of the time against BeepBoop's 8.8% and hit 8.3% against
  9.0% (C6); ScalarR shoots down 24.5% of our on-course tiny bullets and 26.9% of BeepBoop's.
- ScalarR's tiny hit rate by round, at master / at BeepBoop: round 0 9.8 / 6.5%, rounds 1-2 9.0 / 7.1%,
  3-9 9.8 / 7.8%, 10-19 10.6 / 8.2%, 20+ 10.2 / 8.2%.
- Counterfactual: master's exposure with BeepBoop's on-course and near-miss rates gives ScalarR a tiny hit
  rate of 8.3% and a full-power one of 6.0%, about +2.1 and +7.1 energy a round.

Tools and the per-bullet table are kept with the bench data (`dodge-study/scalarr-gap-13dec/`: `ext.py`,
`an.py`, `an2.py`, `feas.py`, `f-tables.txt`).
