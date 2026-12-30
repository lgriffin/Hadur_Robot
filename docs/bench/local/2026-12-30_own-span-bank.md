# The span gun on a bank fitted on our own battles (GUN-64, `gun.span=3`)

Cloud, 30 Dec, live constant, 35 rounds, two battles at a time, power pinned to 2.0 in every arm (`pow.cap=2,pow.floor=2`).
Arms: own = `gun.span=3`, plain = `gun.span=2`, copy = the plain arm under another name, bb = `gun.span=1` (the published fitted settings).
Robots: PinkPanther 1.1 and NeuralPremier 0.51, and 8 robots drawn at random from `panel-removal-sweep.txt` among those the fit
never saw. 12 seeds a robot and arm (6 from 5310001, then 6 from 5320001), 480 battles. The first 6 seeds read +0.75 v plain
(-0.22 to +1.72) and +0.95 v the copy (+0.20 to +1.70); the second 6 were added to settle it, with the 12-seed read named as the
read before they ran. Differences are paired by seed, averaged by robot; the interval is 95% over robots.

Fit: `data/tools/span_fit/`, on the enemy movement of 38 robots' truth logs (2 battles each, seeds 5010001-2), 26 to fit on and
12 whole robots held out. Replay hit rate on the 12 held out: plain 16.8, own 18.1 (ahead on 12 of 12), the published first space 18.3.
The replay gain over plain was 1.3 points and the battle gain 0.9.

## our hit rate, points
| robot | n | own | plain | copy | bb | own-plain | own-copy | own-bb | plain-copy |
|---|---|---|---|---|---|---|---|---|---|
| alpha.RainingFire_1.0 | 12 | 15.87 | 16.12 | 15.43 | 15.25 | -0.26 | +0.43 | +0.62 | +0.69 |
| areb.Union_1.06 | 12 | 21.64 | 21.29 | 21.03 | 19.12 | +0.35 | +0.62 | +2.52 | +0.27 |
| catcat20.helios.Helios_1.5 | 12 | 20.66 | 17.84 | 19.30 | 20.45 | +2.82 | +1.36 | +0.21 | -1.46 |
| dmh.robocode.robot.PinkPanther_1.1 | 12 | 12.68 | 12.85 | 12.47 | 14.45 | -0.17 | +0.21 | -1.77 | +0.38 |
| fushi.PvP1.PvP1_2004_02_16 | 12 | 18.75 | 17.02 | 17.02 | 19.07 | +1.73 | +1.73 | -0.32 | +0.00 |
| jp.Perpy_16.0 | 12 | 18.98 | 18.29 | 18.37 | 18.47 | +0.69 | +0.62 | +0.51 | -0.07 |
| kawigi.sbf.Teancum_1.3 | 12 | 18.16 | 16.06 | 16.51 | 16.60 | +2.10 | +1.65 | +1.56 | -0.45 |
| paulk.PaulV3_1.7 | 12 | 16.12 | 15.97 | 16.21 | 15.90 | +0.14 | -0.09 | +0.22 | -0.23 |
| synnalagma.NeuralPremier_0.51 | 12 | 23.51 | 21.70 | 21.24 | 22.69 | +1.81 | +2.27 | +0.82 | +0.46 |
| wcsv.Stampede2.Stampede2_1.1.0 | 12 | 11.97 | 11.82 | 11.92 | 12.29 | +0.16 | +0.05 | -0.32 | -0.11 |
own - plain over 10 robots: +0.94, 95% interval +0.16 to +1.71
own - copy over 10 robots: +0.88, 95% interval +0.31 to +1.46
own - bb over 10 robots: +0.40, 95% interval -0.42 to +1.22
plain - copy over 10 robots: -0.05, 95% interval -0.48 to +0.38
  unseen only, own - plain over 8 robots: +0.97, 95% interval +0.04 to +1.89
  unseen only, own - copy over 8 robots: +0.80, 95% interval +0.21 to +1.38
  unseen only, own - bb over 8 robots: +0.62, 95% interval -0.19 to +1.43
  unseen only, plain - copy over 8 robots: -0.17, 95% interval -0.69 to +0.35

## score share
| robot | n | own | plain | copy | bb | own-plain | own-copy | own-bb | plain-copy |
|---|---|---|---|---|---|---|---|---|---|
| alpha.RainingFire_1.0 | 12 | 82.08 | 78.84 | 80.60 | 80.66 | +3.25 | +1.48 | +1.43 | -1.76 |
| areb.Union_1.06 | 12 | 95.38 | 95.47 | 96.30 | 95.14 | -0.09 | -0.92 | +0.24 | -0.83 |
| catcat20.helios.Helios_1.5 | 12 | 89.11 | 87.57 | 86.94 | 88.16 | +1.54 | +2.17 | +0.95 | +0.63 |
| dmh.robocode.robot.PinkPanther_1.1 | 12 | 77.71 | 77.88 | 76.90 | 78.37 | -0.17 | +0.80 | -0.66 | +0.98 |
| fushi.PvP1.PvP1_2004_02_16 | 12 | 88.53 | 87.76 | 88.02 | 89.80 | +0.76 | +0.51 | -1.27 | -0.26 |
| jp.Perpy_16.0 | 12 | 88.16 | 87.23 | 88.16 | 88.38 | +0.92 | +0.00 | -0.22 | -0.92 |
| kawigi.sbf.Teancum_1.3 | 12 | 83.92 | 82.59 | 84.65 | 82.44 | +1.33 | -0.72 | +1.48 | -2.05 |
| paulk.PaulV3_1.7 | 12 | 82.77 | 81.85 | 83.12 | 82.40 | +0.92 | -0.35 | +0.37 | -1.27 |
| synnalagma.NeuralPremier_0.51 | 12 | 89.21 | 87.94 | 87.73 | 88.72 | +1.27 | +1.48 | +0.49 | +0.21 |
| wcsv.Stampede2.Stampede2_1.1.0 | 12 | 82.56 | 80.80 | 80.21 | 81.49 | +1.76 | +2.35 | +1.06 | +0.59 |
own - plain over 10 robots: +1.15, 95% interval +0.45 to +1.84
own - copy over 10 robots: +0.68, 95% interval -0.16 to +1.52
own - bb over 10 robots: +0.39, 95% interval -0.26 to +1.03
plain - copy over 10 robots: -0.47, 95% interval -1.23 to +0.29
  unseen only, own - plain over 8 robots: +1.30, 95% interval +0.49 to +2.11
  unseen only, own - copy over 8 robots: +0.57, 95% interval -0.51 to +1.64
  unseen only, own - bb over 8 robots: +0.51, 95% interval -0.27 to +1.28
  unseen only, plain - copy over 8 robots: -0.73, 95% interval -1.57 to +0.10

skipped turns a battle: own 5.5, plain 5.4, copy 5.8, bb 6.5
