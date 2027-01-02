# pc-aps-check10: expected APS, PWIN and the changed-robot split

m built from commit e546f0d9b3e9fe1361d1dae446f6d4efc295e723.

Changed set: robots whose resolved settings differ between v3.27.3 and e546f0d9b3e9 (393 robot names in the source).

Robots read in every arm: 1219 (field 1219). Changed since the release: 358 on an own or group line now, 34 that lost their line and have none; 827 unchanged.

## Expected APS and PWIN

| Arm | APS (mean share) | PWIN | Robots under 50 |
|---|---:|---:|---:|
| c | 95.56 | 99.84 | 2 |
| aa | 95.56 | 99.84 | 2 |
| m | 95.69 | 99.75 | 3 |

## Differences against c, in points a robot (the All robots column is the change in APS)

| Arm | All robots | Changed, own or group line now | Changed, line lost | Everyone else |
|---|---:|---:|---:|---:|
| aa - c | +0.005 ± 0.106 (1219) | +0.023 ± 0.229 (358) | +0.030 ± 0.498 (34) | -0.003 ± 0.118 (827) |
| m - c | +0.135 ± 0.167 (1219) | +0.673 ± 0.456 (358) | -2.616 ± 0.967 (34) | +0.015 ± 0.134 (827) |
| m - aa | +0.130 ± 0.172 (1219) | | | |

Each column is points a robot averaged over that column's robots. Its share of the APS change is that mean times its robots over all robots.

Against check 9 (31 Dec, master 92fe230bfaa): m - c now +0.135 ± 0.167; check 9 (31 Dec, master 92fe230bfaa) read -0.34. Change: +0.470.

## Robots under 50 in any arm (mean share)

| Robot | c | aa | m | Changed |
|---|---:|---:|---:|---|
| stelo.NeuroVortex 2.5 | 29.3 | 26.5 | 39.6 | line |
| jk.mega.DrussGT 4.0.2 | 50.0 | 47.5 | 41.7 | line |
| fnh.mega.DumDum 2.0 | 59.9 | 62.0 | 46.8 | line |
