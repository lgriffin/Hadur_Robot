# Root causes on the 85-97 band, batch 1 (48 robots)

Written 4 Dec 2026. Master fba1daee (3.25.1 plus everything banked since). Cloud bench, Robocode 1.12.0, 35 rounds,
truth logs on, seeds 360000-363999. Reference robot: DrussGT 3.1.20 on the same seeds. Controls for every knob
read: master (c) and its A/A copy (aa).

## Which robots

The 48 robots we score 85 to 97 on the live 3.25 page with the biggest gap to the median of the eight rivals
(`field-ledger.tsv`, column `gap_median`). Panel: `hadur-bench/zz-panel-rca-b1.txt`. On the live page these 48 are
worth 0.24 APS to the rivals' median.

## How each robot was read

For each robot, 4 seeds of master and 4 of DrussGT, then three scripts on the truth logs:

- The share points we lose are split into the enemy's bullet damage, its survival and last-survivor bonus, and
  ram, plus our own bullet damage (a smaller score of ours costs share too).
- Tools: `bul.py` (bullets from the truth log), `rca.py` (the split below), `perrobot.py` (knob reads per robot).
- Every enemy bullet is classed by the aim that fits it (head-on, linear, circular, or none of these: a learning
  gun), and by the situation when it was fired: range, wall distance, ticks since our last reversal, power.
- The share of enemy bullets shot down by our bullets tells shield play from surf play, for both robots.

## Result in one table

| Root cause | Robots | Master share | DrussGT share | What it is |
|---|---|---|---|---|
| Live gap does not reproduce | 18 | 98.3 | 96.6 | Master scores 96 to 100 on the bench; the live figure came from 1 to 6 battles a pairing, and these 48 were picked for having the worst ones |
| Level with or ahead of DrussGT | 11 | 92.2 | 92.0 | Share within 1.3 points of DrussGT's or ahead, in the same mode. On 8 of them learning-gun bullets do 69-88% of the damage; on Bruce, Miedzix and ArthurPanzergon simple guns do most of it, and we take less than DrussGT on two of the three |
| DrussGT shoots down a learning gun's bullets, we surf | 6 | 90.8 | 93.1 | DrussGT shoots down 30-88% of their bullets and is hit half as often |
| Shield fights at par | 6 | 92.6 | 91.3 | Both robots shield; we are as good or better |
| Learning guns hit us more than DrussGT | 2 | 90.8 | 93.5 | NanoSkank, Vapour: same mode, 1.3-1.4x DrussGT's hits |
| Our shield leaks | 2 | 92.7 | 96.2 | fromHell C22H30N2O2S, PointInLineRRAL nano: 2.4-2.7x DrussGT's damage through the shield |
| Shielding starves our score | 2 | 90.0 | 95.3 | Recrimpo, Squirrel: we shield, DrussGT surfs and deals 4-5x our damage |
| First-round losses | 1 | 88.5 | 92.2 | killer: 7 lost rounds in 4 battles, 2 of them round 0 |

Pooled over the 48 robots master scores 94.17 and DrussGT 93.80.

## What the pooled hits say

On the battles where we surf (112 for master, 97 for DrussGT), the enemy's hit rate on us is the same as on
DrussGT, situation by situation, with one exception:

| Bullet class | Share of bullets | Master hit % | DrussGT hit % |
|---|---|---|---|
| Learning gun (no simple aim fits) | 57% | 6.36 | 5.47 |
| Head-on | 17% | 2.89 | 4.91 |
| Linear | 23% | 3.54 | 3.97 |
| Circular | 3% | 6.77 | 7.12 |
| Fired within 12 ticks of our reversal | 37% | 4.67 | 4.84 |
| Fired while we were within 60 px of a wall | 20% | 5.70 | 6.16 |
| Fired from beyond 500 px | 22% (DrussGT 38%) | 3.62 | 3.79 |

So the surf is not behind DrussGT's on simple guns, walls or reversals. It is behind on learning guns, by about
16%, and DrussGT spends far more time beyond 500 px, where everyone is hit less.

## Knob screens (cloud, 4 seeds a robot surf, 6 seeds shield)

Surf robots (19): `mov.flat-at=2`, `mov.wall-stick=200`, `mov.decay=3`, `mov.reverse-share=0.35`.
Shield robots (8): `shd.stay=50`, `shd.bail-hits=1`, `shd.step=0.3`.

At 4 seeds a robot (A/A noise up to 3 points) this screen can only find large effects; the ledger marks these robots `screened-none rca-b1-4seed` so a later, larger screen can tell them from robots read at 8 or more seeds. No surf knob reached +2 over both controls on any robot (best: NanoSkank `mov.reverse-share` +2.7/+1.6, Miedzix
`mov.decay` +2.3/+1.0; A/A noise on this panel up to 3 points). Pooled, every arm was within 0.3 points of c.

Shield knobs: one lead, WeekendObsession `shd.step=0.3` (+3.5 over c, +3.2 over aa). Near: Recrimpo `shd.stay=50`
(+3.1/+1.8). Both went to a 12-seed cloud lock (seeds 363000+, c and aa):

| Robot | Knob | vs c | vs aa | Outcome |
|---|---|---|---|---|
| Recrimpo 2.51 | `shd.stay=50` | +4.58 +- 1.22 | +4.57 +- 1.27 | Held the cloud lock (low end +3.3); goes to a PC lock |
| WeekendObsession_S 1.7 | `shd.step=0.3` | -1.22 +- 3.29 | -1.00 +- 2.19 | Failed; the screen read was noise |

Recrimpo is the clearest root cause in the batch: we stay in shield mode while DrussGT surfs and deals four times our
damage. Leaving the shield after 50 damage gives back most of that.

## Robot by robot

`live`: the 3.25 live share. `bench`: master on 4 seeds. `dr`: DrussGT. `taken`: enemy bullet damage a battle,
master / DrussGT. `dealt`: our bullet damage a battle, master / DrussGT. `down`: % of enemy bullets shot down. `learn`: % of the damage from learning-gun bullets.

| Robot | Cause | live | bench | dr | taken | dealt | down | learn | Best knob read (vs c / vs aa) | Next |
|---|---|---|---|---|---|---|---|---|---|---|
| nanoskank.NanoSkank 1.0 | Learning gun hits us more | 88.5 | 93.5 | 95.5 | 290 / 204 | 1878 / 1854 | 8 / 8 | 92 | mov.reverse-share=0.35 +2.7 / +1.6 | Learning-gun dodge (candidate 2) |
| shrub.Vapour v159 | Learning gun hits us more | 86.6 | 88.2 | 91.5 | 538 / 393 | 1893 / 1924 | 10 / 10 | 85 | mov.reverse-share=0.35 -0.3 / +0.6 | Learning-gun dodge (candidate 2) |
| Fenix.FenixTrack 1.0 | Live gap does not reproduce | 93.4 | 97.8 | 98.2 | 97 / 76 | 1907 / 1904 | 5 / 5 | 24 | not screened | None: re-measure live; no lever |
| asm.Statistas 0.1 | Live gap does not reproduce | 87.7 | 99.0 | 95.1 | 20 / 92 | 1 / 10 | 100 / 99 | 20 | not screened | None: re-measure live; no lever |
| buba.Archivist 0.1 | Live gap does not reproduce | 91.6 | 97.5 | 97.2 | 55 / 63 | 0 / 15 | 100 / 100 | 0 | not screened | None: re-measure live; no lever |
| cx.nano.Smog 2.6 | Live gap does not reproduce | 90.6 | 97.0 | 93.6 | 136 / 270 | 1913 / 1513 | 4 / 16 | 5 | not screened | None: re-measure live; no lever |
| davidalves.Firebird 0.25 | Live gap does not reproduce | 94.2 | 98.8 | 99.0 | 25 / 21 | 0 / 0 | 100 / 100 | 16 | not screened | None: re-measure live; no lever |
| eem.IWillFireNoBullet v2.4 | Live gap does not reproduce | 91.8 | 100.0 | 100.0 | 0 / 0 | 3494 / 3497 | 0 / 0 | 0 | not screened | None: re-measure live; no lever |
| hp.Athena 0.1 | Live gap does not reproduce | 85.8 | 96.2 | 92.1 | 195 / 338 | 2337 / 1505 | 14 / 22 | 51 | not screened | None: re-measure live; no lever |
| janm.Jammy 1.0 | Live gap does not reproduce | 86.8 | 99.0 | 95.1 | 48 / 170 | 2392 / 1045 | 7 / 43 | 42 | not screened | None: re-measure live; no lever |
| jekl.Jekyl .70 | Live gap does not reproduce | 92.8 | 98.3 | 97.0 | 34 / 59 | 0 / 6 | 100 / 100 | 0 | not screened | None: re-measure live; no lever |
| krillr.mega.Psyche 0.0.3 | Live gap does not reproduce | 94.8 | 98.0 | 98.2 | 73 / 56 | 1250 / 738 | 5 / 59 | 16 | not screened | None: re-measure live; no lever |
| lrem.quickhack.QuickHack 1.0 | Live gap does not reproduce | 93.3 | 99.7 | 99.5 | 6 / 10 | 0 / 0 | 100 / 100 | 0 | not screened | None: re-measure live; no lever |
| ncj.MoxieBot 1.0 | Live gap does not reproduce | 94.3 | 98.9 | 99.1 | 66 / 55 | 3273 / 3312 | 26 / 26 | 79 | not screened | None: re-measure live; no lever |
| oog.micro.MagicD3 0.41 | Live gap does not reproduce | 86.8 | 96.0 | 88.2 | 88 / 440 | 2 / 740 | 100 / 74 | 0 | not screened | None: re-measure live; no lever |
| pez.mini.Gouldingi 1.5 | Live gap does not reproduce | 91.2 | 99.1 | 95.0 | 20 / 118 | 0 / 337 | 100 / 82 | 20 | not screened | None: re-measure live; no lever |
| racso.Crono 1.0 | Live gap does not reproduce | 90.8 | 97.4 | 96.4 | 24 / 132 | 4 / 736 | 100 / 65 | 0 | not screened | None: re-measure live; no lever |
| supersample.SuperRamFire 1.0 | Live gap does not reproduce | 87.0 | 97.2 | 91.4 | 144 / 388 | 2464 / 2700 | 11 / 11 | 38 | not screened | None: re-measure live; no lever |
| theo.Tungsten 1.0a | Live gap does not reproduce | 87.8 | 98.8 | 99.2 | 26 / 16 | 0 / 2 | 100 / 97 | 0 | not screened | None: re-measure live; no lever |
| wiki.nano.Flick 1.0 | Live gap does not reproduce | 94.4 | 99.6 | 99.7 | 10 / 18 | 3131 / 3041 | 10 / 13 | 58 | not screened | None: re-measure live; no lever |
| am.Miedzix 3.0 | Level with or ahead of DrussGT; mostly simple-gun hits | 89.3 | 95.6 | 93.2 | 236 / 324 | 2548 / 2618 | 5 / 10 | 14 | mov.decay=3 +2.3 / +1.0 | None at this depth |
| blir.nano.Bruce R1.0.0 | Level with or ahead of DrussGT; mostly simple-gun hits | 88.1 | 92.9 | 88.5 | 412 / 698 | 3014 / 3112 | 2 / 1 | 0 | not screened | None at this depth |
| dans.Cinnamon 1.2 | Level with or ahead of DrussGT; learning-gun hits | 90.2 | 93.5 | 94.5 | 297 / 252 | 1990 / 1976 | 7 / 13 | 87 | mov.wall-stick=200 +0.8 / +0.5 | Learning-gun dodge (candidate 2) |
| dmh.robocode.robot.GreenDragon 1.0 | Level with or ahead of DrussGT; learning-gun hits | 89.5 | 95.6 | 95.8 | 210 / 186 | 2029 / 1693 | 9 / 20 | 69 | mov.decay=3 +0.8 / +0.7 | Learning-gun dodge (candidate 2) |
| ghent.ArthurPanzergon 1.0.0 | Level with or ahead of DrussGT; mostly simple-gun hits | 87.4 | 91.2 | 91.2 | 451 / 416 | 2524 / 2423 | 5 / 15 | 33 | mov.reverse-share=0.35 -0.4 / +2.7 | None at this depth |
| ratosh.nano.Debo 1.36 | Level with or ahead of DrussGT; learning-gun hits | 89.1 | 91.4 | 92.5 | 378 / 330 | 1748 / 1848 | 10 / 14 | 79 | mov.decay=3 +1.0 / +0.7 | Learning-gun dodge (candidate 2) |
| sheldor.micro.PointInLineRRAL 1.0 | Level with or ahead of DrussGT; learning-gun hits | 85.5 | 88.5 | 89.8 | 450 / 447 | 1248 / 1527 | 8 / 7 | 82 | mov.wall-stick=200 +1.4 / +1.9 | Learning-gun dodge (candidate 2) |
| stelo.FretNano 1.1 | Level with or ahead of DrussGT; learning-gun hits | 88.0 | 92.2 | 91.9 | 340 / 346 | 1590 / 1649 | 8 / 19 | 88 | mov.flat-at=2 +0.6 / +0.4 | Learning-gun dodge (candidate 2) |
| stelo.RamTrackSurfer 1.2 | Level with or ahead of DrussGT; learning-gun hits | 88.1 | 92.7 | 89.7 | 381 / 403 | 2639 / 1562 | 9 / 39 | 73 | mov.decay=3 +0.9 / +0.1 | Learning-gun dodge (candidate 2) |
| unarmedlad.nano.VirginSteele 2.2 | Level with or ahead of DrussGT; learning-gun hits | 90.2 | 93.2 | 92.5 | 286 / 296 | 1682 / 1449 | 7 / 8 | 84 | mov.flat-at=2 -0.2 / +0.9 | Learning-gun dodge (candidate 2) |
| xander.cat.Fiona 1.4 | Level with or ahead of DrussGT; learning-gun hits | 86.0 | 89.3 | 90.3 | 606 / 546 | 2454 / 2468 | 9 / 8 | 83 | mov.wall-stick=200 +0.6 / +0.1 | Learning-gun dodge (candidate 2) |
| apc.botM 3.0 | DrussGT shoots their bullets down; we surf | 87.7 | 93.1 | 94.8 | 306 / 160 | 1685 / 459 | 7 / 80 | 76 | mov.wall-stick=200 +1.5 / +0.5 | Learning-gun shield (candidate 1) |
| ary.nano.ColorNanoP 1.1 | DrussGT shoots their bullets down; we surf | 89.4 | 90.3 | 94.9 | 523 / 190 | 2290 / 460 | 11 / 88 | 78 | mov.decay=3 -0.3 / -0.4 | Learning-gun shield (candidate 1) |
| hamilton.Hamilton 1.0 | DrussGT shoots their bullets down; we surf | 87.0 | 89.0 | 90.5 | 476 / 280 | 2039 / 975 | 9 / 66 | 68 | mov.decay=3 +1.2 / +1.3 | Learning-gun shield (candidate 1) |
| mcb.Audace 1.3 | DrussGT shoots their bullets down; we surf | 92.0 | 93.9 | 94.7 | 328 / 224 | 2474 / 1926 | 5 / 47 | 38 | mov.flat-at=2 +1.1 / +1.3 | Learning-gun shield (candidate 1) |
| stelo.MoojukNano 1.2 | DrussGT shoots their bullets down; we surf | 86.2 | 86.8 | 91.3 | 534 / 361 | 1555 / 1417 | 7 / 30 | 87 | mov.flat-at=2 +0.1 / -0.9 | Learning-gun shield (candidate 1) |
| ultra.Defender 1.2 | DrussGT shoots their bullets down; we surf | 85.4 | 91.7 | 93.4 | 404 / 263 | 2100 / 1624 | 10 / 43 | 81 | mov.flat-at=2 +1.9 / +1.0 | Learning-gun shield (candidate 1) |
| sadoner.killer 0.2 | Rounds lost, 2 of 7 in round 0 | 86.1 | 88.5 | 92.2 | 465 / 379 | 1980 / 2172 | 8 / 9 | 70 | mov.reverse-share=0.35 +0.4 / +1.1 | First-round play with no data |
| fromHell.C22H30N2O2S 2.2 | Our shield leaks | 92.4 | 95.0 | 98.3 | 96 / 36 | 1 / 6 | 99 / 100 | 0 | shd.bail-hits=1 +0.4 / -1.1 | Shield-leak study: close-range and non-head-on hits |
| sheldor.nano.PointInLineRRAL 1.0.0 | Our shield leaks | 87.2 | 90.4 | 94.0 | 280 / 118 | 656 / 62 | 82 / 98 | 37 | shd.stay=50 +1.0 / -0.6 | Shield-leak study: close-range and non-head-on hits |
| alpha.BlackIce 1.0 | Shield fight at par | 88.1 | 92.7 | 93.4 | 169 / 148 | 10 / 2 | 99 / 99 | 0 | shd.bail-hits=1 -5.5 / -3.0 | None at this depth |
| kawigi.sbf.FloodSonnet 0.9 | Shield fight at par | 87.3 | 95.8 | 85.6 | 73 / 454 | 8 / 675 | 100 / 65 | 0 | not screened | None at this depth |
| simonton.nano.WeekendObsession S 1.7 | Shield fight at par | 89.3 | 90.5 | 88.7 | 196 / 372 | 184 / 586 | 93 / 82 | 35 | shd.step=0.3 +3.5 / +3.2 | None at this depth |
| stelo.SteloTestNano 1.0 | Shield fight at par | 90.0 | 95.5 | 89.6 | 80 / 282 | 6 / 524 | 100 / 84 | 0 | not screened | None at this depth |
| suh.micro.MirrorPM 1.00 | Shield fight at par | 86.2 | 91.0 | 91.2 | 430 / 341 | 2226 / 844 | 70 / 76 | 71 | shd.bail-hits=1 +0.6 / +1.6 | None at this depth |
| zeze2.OperatorZeze 1.05 | Shield fight at par | 86.1 | 90.3 | 87.9 | 284 / 401 | 495 / 920 | 82 / 63 | 48 | shd.step=0.3 +1.5 / -0.2 | None at this depth |
| bayen.nut.Squirrel 1.621 | Shielding starves our score | 89.4 | 89.2 | 93.3 | 172 / 262 | 462 / 2440 | 96 / 62 | 26 | shd.stay=50 +0.9 / +4.4 | Leave shield earlier (shd.stay) or surf |
| tango.Recrimpo 2.51 | Shielding starves our score | 88.4 | 90.9 | 97.2 | 210 / 124 | 457 / 1792 | 81 / 18 | 4 | shd.stay=50 +3.1 / +1.8 | Leave shield earlier (shd.stay) or surf |

## Field-wide candidates

1. **Shooting down a learning gun's bullets.** DrussGT intercepts 30-88% of the bullets of six learning-gun
   robots here (botM, ColorNanoP, Hamilton, Audace, MoojukNano, Defender) and takes 35-64% less damage. Our shield
   only aims at bullets a simple aim predicts, so it cannot do this. The same pattern shows on Psyche, Jammy and
   RamTrackSurfer, where it costs DrussGT (it deals less), so the pick must be per robot. This is new movement and
   gun design (a shot at the most dangerous point of the surf's own wave), not a knob.
2. **Learning-gun dodge.** The one bullet class where the surf is behind DrussGT's (6.36% against 5.47%). None of
   the four movement knobs moved it at the values screened.
3. **Distance.** DrussGT is beyond 500 px for 38% of enemy bullets, we are for 22%. Earlier work closed distance as
   a lever against the strongest robots; it is not screened on this band.
4. **The live ledger overstates this band.** 18 of 48 reproduce at 96 or more. Ranking a band on live pairings with
   1 to 6 battles picks noise; rank on bench reads first.

## Not done in this batch

The near-flip ranking had not landed when this batch was picked, so the panel is the ledger's own ordering. The
reference is DrussGT only.
