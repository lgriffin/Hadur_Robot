# A second space for robots we rarely hit, on the span gun's own bank (not held)

Cloud, 30 and 31 Dec, live constant, 35 rounds, two battles at a time, power pinned to 2.0 in every arm.
Second space: fitted like the first (`data/tools/span_fit/train.py --robots`), on 14 of the 20 fit robots we hit 13% or less
(6 held out), with the hit and met readings in. It aims while our hit rate in the battle is 13% or less (`pick hard below 0.13`).
Replay on the 6 held out: 19.0 v 18.7 for the first space alone.

Screen, 8 robots of the fit x 4 seeds from 5330001, 160 battles, hit rate v the first space alone (standard error over robots):
as fitted +0.17 (0.11); the shots reading's gain x4 +0.38 (0.17); the hit and met gains x3 +0.11 (0.09); 60 nearest at most +0.43 (0.19).

Test, named before it ran (one batch; pass = ahead of the first space alone and of its renamed copy, both 95% low ends above
zero): the shots x4 candidate (new) v the first space alone (own), its renamed copy and the published bank (bb), on PinkPanther 1.1
and 9 robots drawn at random from 25 strong dodgers the fit never saw, 6 seeds from 5340001, 240 battles. Three of the nine
(Gilgalad, Chalk, Firebird) are played without our gun, so six dodgers and PinkPanther carry the read.


## our hit rate, points
| robot | n | new | own | copy | bb | new-own | new-copy | new-bb | own-copy |
|---|---|---|---|---|---|---|---|---|---|
| ags.Midboss_1q.fast | 6 | 14.22 | 14.40 | 14.90 | 14.47 | -0.18 | -0.68 | -0.25 | -0.50 |
| aw.Gilgalad_1.99.5c | 6 | 1.50 | 1.15 | 1.20 | 1.00 | +0.35 | +0.30 | +0.50 | -0.05 |
| cjm.chalk.Chalk_2.6.Be | 6 | 0.00 | 0.00 | 0.00 | 0.00 | +0.00 | +0.00 | +0.00 | +0.00 |
| cs.s2.Seraphim_2.3.1 | 6 | 11.47 | 11.27 | 11.65 | 11.43 | +0.20 | -0.18 | +0.03 | -0.38 |
| davidalves.Firebird_0.25 | 6 | 0.00 | 0.00 | 0.00 | 0.00 | +0.00 | +0.00 | +0.00 | +0.00 |
| dmh.robocode.robot.PinkPanther_1.1 | 6 | 12.62 | 12.80 | 10.60 | 11.92 | -0.18 | +2.02 | +0.70 | +2.20 |
| mn.Combat_3.25.0 | 6 | 9.67 | 9.92 | 9.93 | 10.67 | -0.25 | -0.27 | -1.00 | -0.02 |
| pc.Wavelet_1.5 | 6 | 11.58 | 12.38 | 11.62 | 11.85 | -0.80 | -0.03 | -0.27 | +0.77 |
| pulsar.PulsarMax_0.8.9 | 6 | 11.30 | 11.55 | 10.98 | 11.58 | -0.25 | +0.32 | -0.28 | +0.57 |
| rsalesc.roborio.Roborio_1.2.4 | 6 | 12.68 | 13.58 | 12.77 | 13.28 | -0.90 | -0.08 | -0.60 | +0.82 |
new - own over 10 robots: -0.20, 95% interval -0.48 to +0.08
new - copy over 10 robots: +0.14, 95% interval -0.38 to +0.65
new - bb over 10 robots: -0.12, 95% interval -0.47 to +0.24
own - copy over 10 robots: +0.34, 95% interval -0.23 to +0.91
  unseen only, new - own over 9 robots: -0.20, 95% interval -0.52 to +0.12
  unseen only, new - copy over 9 robots: -0.07, 95% interval -0.30 to +0.16
  unseen only, new - bb over 9 robots: -0.21, 95% interval -0.53 to +0.12
  unseen only, own - copy over 9 robots: +0.13, 95% interval -0.23 to +0.50

## score share
| robot | n | new | own | copy | bb | new-own | new-copy | new-bb | own-copy |
|---|---|---|---|---|---|---|---|---|---|
| ags.Midboss_1q.fast | 6 | 79.77 | 76.91 | 78.55 | 73.81 | +2.85 | +1.22 | +5.96 | -1.64 |
| aw.Gilgalad_1.99.5c | 6 | 86.12 | 84.16 | 87.15 | 87.45 | +1.96 | -1.03 | -1.33 | -2.99 |
| cjm.chalk.Chalk_2.6.Be | 6 | 99.75 | 99.76 | 99.85 | 99.74 | -0.01 | -0.09 | +0.01 | -0.09 |
| cs.s2.Seraphim_2.3.1 | 6 | 71.74 | 74.21 | 74.19 | 73.74 | -2.47 | -2.46 | -2.00 | +0.01 |
| davidalves.Firebird_0.25 | 6 | 99.75 | 99.95 | 99.89 | 99.12 | -0.20 | -0.14 | +0.63 | +0.06 |
| dmh.robocode.robot.PinkPanther_1.1 | 6 | 79.69 | 75.90 | 76.74 | 79.46 | +3.79 | +2.95 | +0.23 | -0.84 |
| mn.Combat_3.25.0 | 6 | 72.43 | 74.46 | 71.71 | 74.87 | -2.03 | +0.72 | -2.44 | +2.76 |
| pc.Wavelet_1.5 | 6 | 55.57 | 58.97 | 59.17 | 56.85 | -3.39 | -3.60 | -1.28 | -0.20 |
| pulsar.PulsarMax_0.8.9 | 6 | 90.97 | 90.86 | 90.16 | 89.16 | +0.12 | +0.82 | +1.81 | +0.70 |
| rsalesc.roborio.Roborio_1.2.4 | 6 | 66.04 | 69.22 | 68.44 | 69.18 | -3.17 | -2.40 | -3.14 | +0.78 |
new - own over 10 robots: -0.26, 95% interval -2.07 to +1.55
new - copy over 10 robots: -0.40, 95% interval -1.82 to +1.02
new - bb over 10 robots: -0.15, 95% interval -2.03 to +1.72
own - copy over 10 robots: -0.15, 95% interval -1.23 to +0.94
  unseen only, new - own over 9 robots: -0.71, 95% interval -2.41 to +1.00
  unseen only, new - copy over 9 robots: -0.77, 95% interval -2.08 to +0.53
  unseen only, new - bb over 9 robots: -0.20, 95% interval -2.34 to +1.94
  unseen only, own - copy over 9 robots: -0.07, 95% interval -1.29 to +1.16

skipped turns a battle: new 8.2, own 7.1, copy 6.6, bb 7.3
