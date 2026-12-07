# Top-half root causes and the movement gates, 4 to 7 Dec

What was read, what was screened, what came out. Every figure is a cloud bench read (35 rounds, truth logs, the
live constant), labelled as measured. Each line was screened on 12 fresh seeds against master (`c`) and its A/A copy.

## Root causes, 157 robots against DrussGT 3.1.20 (this thread) on top of ranks 1-400 (#1210)

Batches: ranks 401-446 (46 robots), then 48 + 48 + 15 further top-half robots by APS at stake (157 in all; with the 400 robots of #1210 that is 557 of the 595 in the top half, the remaining 38 were claimed by other boxes) (from
`dodge-study/ranked-aps-at-stake.tsv`), 3 seeds each. Tables: `rca-notscreened-b11` to `b14` in the shared folder.

- 2 to 8 robots a batch are 2 or more points behind DrussGT; the rest are at par or ahead of it. The robots that
  are behind do not share a power or distance cause: hit rates beyond 200 px are the difference.
- Derived lines (DrussGT's own power and distance as a `pow.floor`, `pow.cap` or `mov.dist` line) were screened on
  12 seeds for NanoLauLectrik, FlowerBot, AHEB, Lacrimas, Aurora, Help, GrubbmGrb, Blade, Swiffer, Stampede2 and
  BlackDestroyer: all within 2 points of both controls. No line held.

## Leader contact (13 top-gap robots, master v BeepBoop v Nullstride)

Under 1% of the enemy's bullets (about 700 of 150,000 an arm) are fired inside 200 px, so close range cannot carry
the gap. Beyond 200 px master is hit on 9.3% of bullets against 7.6% and 7.7% for the two leaders, on every robot
with data. No per-robot contact change was built.

## Movement rebuild, stage 0b: execution gap (`hadur-bench/tools/exec_gap.py`)

7 strong learners, 6 seeds, 136,433 matched waves: 9.7% end more than a bot width outside the plan interval the
surf first rated, median gap 0 px, 8 to 11% on every robot. Between the plan's 8% (drop commitment) and 20%
(build it). The plan interval barely predicts the hit (10.7% inside, 11.8% outside).

## Stage 0c: family replay (`hadur-bench/tools/family_replay.py`)

34,039 sampled waves, same robots. Plan-hit rate (the real bullet within half a bot width of the plan's end): three
options 11.0%, the 60-plan family 10.9%, a -1% change (gate: a 10% cut; under 5% do not build). The plan clock starts at the wave's fire time, so the rate now sits at the real hit rate of about 10%. Limits: a
single-view kernel scorer, the enemy's aim held fixed, walls clip and are not smoothed, one wave scored at a time.
So timed reversals alone do not beat the three options under a plain density scorer; a gain would have to come
from scoring, commitment or the quiet orbit.
