# Queue pc-room: progress

Updated 2026-12-28 15:40:12 PC time (15:40 UTC), runner pid 52080.

- `prep` done, exit 0 in 11 min
- `livematch` done, exit 0 in 14 min
- `s1geomancy` done, exit 0 in 2 min
- `s1oldmanxp` done, exit 0 in 1 min
- `s1festis` done, exit 0 in 2 min
- `s1cinnamon` done, exit 0 in 2 min
- `s1nan` done, exit 0 in 2 min
- `s1mirror` done, exit 0 in 2 min
- `s1mimic` done, exit 0 in 2 min
- `s1swim` done, exit 0 in 2 min
- `s1samekh` done, exit 0 in 4 min
- `s1wavesurferpg` done, exit 0 in 7 min
- `pickgeomancy` done, exit 0 in 0 min
- `pickoldmanxp` done, exit 0 in 0 min
- `pickfestis` done, exit 0 in 0 min
- `pickcinnamon` done, exit 0 in 0 min
- `picknan` done, exit 0 in 0 min
- `pickmirror` done, exit 0 in 0 min
- `pickmimic` done, exit 0 in 0 min
- `pickswim` done, exit 0 in 0 min
- `picksamekh` done, exit 0 in 0 min
- `pickwavesurferpg` done, exit 0 in 0 min
- `s2geomancy` done, exit 0 in 3 min
- `s2oldmanxp` done, exit 0 in 2 min
- `s2festis` done, exit 0 in 0 min
- `s2cinnamon` done, exit 0 in 2 min
- `s2nan` done, exit 0 in 0 min
- `s2mirror` done, exit 0 in 0 min
- `s2mimic` done, exit 0 in 0 min
- `s2swim` done, exit 0 in 3 min
- `s2samekh` done, exit 0 in 5 min
- `s2wavesurferpg` done, exit 0 in 0 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1070 battles/h, about 0 min left (ends ~14:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.1, last 100 8.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.60 | - | - | - | 12.6 |
| bb | 124 | 0 | 83.67 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.42 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1029 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1016 h before this step started: check it is not stale

### s1geomancy

**160 battles**, 0 failed. Running 2 min, 3983 battles/h. Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 100 17.1, last 100 16.6; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 77.96 | - | - | - | 18.1 |
| arm1 | 16 | 0 | 78.62 | +0.65 (1 robots) | - | - | 16.2 |
| arm2 | 16 | 0 | 77.90 | -0.06 (1 robots) | - | - | 16.6 |
| arm3 | 16 | 0 | 79.66 | +1.69 (1 robots) | - | - | 17.8 |
| arm4 | 16 | 0 | 78.63 | +0.67 (1 robots) | - | - | 16.9 |
| arm8 | 16 | 0 | 76.88 | -1.08 (1 robots) | - | - | 16.5 |
| arm9 | 16 | 0 | 77.66 | -0.31 (1 robots) | - | - | 16.8 |
| arm10 | 16 | 0 | 77.82 | -0.15 (1 robots) | - | - | 17.6 |
| arm11 | 16 | 0 | 77.71 | -0.25 (1 robots) | - | - | 15.8 |
| asp2 | 16 | 0 | 79.11 | +1.15 (1 robots) | - | - | 16.4 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 160 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm4 arm8 arm9 arm10 arm11 asp2` | halt | ok | 15.4 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1oldmanxp

**112 battles**, 0 failed. Running 1 min, 5136 battles/h. Last battle 0 min ago.
Skipped turns a battle: 20.1 overall, first 100 20.2, last 100 19.8; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 86.35 | - | - | - | 19.8 |
| arm1 | 16 | 0 | 88.33 | +1.98 (1 robots) | - | - | 18.6 |
| arm5 | 16 | 0 | 82.45 | -3.89 (1 robots) | - | - | 19.6 |
| arm9 | 16 | 0 | 87.15 | +0.80 (1 robots) | - | - | 19.6 |
| arm10 | 16 | 0 | 87.30 | +0.95 (1 robots) | - | - | 21.4 |
| arm11 | 16 | 0 | 86.94 | +0.59 (1 robots) | - | - | 21.6 |
| asp2 | 16 | 0 | 87.77 | +1.42 (1 robots) | - | - | 19.9 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 112 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm5 arm9 arm10 arm11 asp2` | halt | ok | 20.0 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1festis

**160 battles**, 0 failed. Running 2 min, 5080 battles/h. Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 17.8, last 100 17.4; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 96.31 | - | - | - | 17.7 |
| arm1 | 16 | 0 | 94.36 | -1.95 (1 robots) | - | - | 18.6 |
| arm2 | 16 | 0 | 95.98 | -0.33 (1 robots) | - | - | 17.4 |
| arm3 | 16 | 0 | 94.77 | -1.54 (1 robots) | - | - | 17.8 |
| arm4 | 16 | 0 | 95.98 | -0.33 (1 robots) | - | - | 17.7 |
| arm5 | 16 | 0 | 94.31 | -2.00 (1 robots) | - | - | 16.4 |
| arm8 | 16 | 0 | 95.27 | -1.04 (1 robots) | - | - | 17.4 |
| arm9 | 16 | 0 | 95.29 | -1.03 (1 robots) | - | - | 17.4 |
| arm10 | 16 | 0 | 96.03 | -0.28 (1 robots) | - | - | 18.2 |
| arm11 | 16 | 0 | 88.39 | -7.92 (1 robots) | - | - | 18.0 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 160 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm4 arm5 arm8 arm9 arm10 arm11` | halt | ok | 17.0 a battle over the last 24 (first 24: 18.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1cinnamon

**160 battles**, 0 failed. Running 2 min, 4803 battles/h. Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 100 17.6, last 100 16.8; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 93.81 | - | - | - | 16.1 |
| arm1 | 16 | 0 | 93.69 | -0.13 (1 robots) | - | - | 16.8 |
| arm2 | 16 | 0 | 93.85 | +0.03 (1 robots) | - | - | 17.3 |
| arm3 | 16 | 0 | 93.92 | +0.11 (1 robots) | - | - | 17.2 |
| arm4 | 16 | 0 | 93.96 | +0.14 (1 robots) | - | - | 17.8 |
| arm5 | 16 | 0 | 88.68 | -5.14 (1 robots) | - | - | 16.5 |
| arm8 | 16 | 0 | 94.26 | +0.44 (1 robots) | - | - | 17.6 |
| arm9 | 16 | 0 | 95.49 | +1.67 (1 robots) | - | - | 17.2 |
| arm10 | 16 | 0 | 93.29 | -0.53 (1 robots) | - | - | 18.2 |
| arm11 | 16 | 0 | 95.05 | +1.24 (1 robots) | - | - | 18.1 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 160 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm4 arm5 arm8 arm9 arm10 arm11` | halt | ok | 15.9 a battle over the last 24 (first 24: 18.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1nan

**144 battles**, 0 failed. Running 2 min, 5715 battles/h. Last battle 0 min ago.
Skipped turns a battle: 20.9 overall, first 100 21.4, last 100 20.3; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 92.36 | - | - | - | 20.6 |
| arm1 | 16 | 0 | 91.72 | -0.65 (1 robots) | - | - | 20.4 |
| arm2 | 16 | 0 | 92.10 | -0.26 (1 robots) | - | - | 21.5 |
| arm3 | 16 | 0 | 91.96 | -0.40 (1 robots) | - | - | 20.4 |
| arm8 | 16 | 0 | 91.10 | -1.26 (1 robots) | - | - | 22.1 |
| arm9 | 16 | 0 | 91.43 | -0.93 (1 robots) | - | - | 20.6 |
| arm10 | 16 | 0 | 91.25 | -1.11 (1 robots) | - | - | 21.2 |
| arm11 | 16 | 0 | 91.37 | -0.99 (1 robots) | - | - | 21.5 |
| asp2 | 16 | 0 | 91.36 | -1.00 (1 robots) | - | - | 19.5 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm8 arm9 arm10 arm11 asp2` | halt | ok | 19.3 a battle over the last 24 (first 24: 22.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1mirror

**160 battles**, 0 failed. Running 2 min, 5715 battles/h. Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 18.1, last 100 16.9; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 91.61 | - | - | - | 17.8 |
| arm1 | 16 | 0 | 91.61 | +0.01 (1 robots) | - | - | 18.4 |
| arm2 | 16 | 0 | 91.92 | +0.31 (1 robots) | - | - | 17.2 |
| arm3 | 16 | 0 | 91.76 | +0.15 (1 robots) | - | - | 17.8 |
| arm4 | 16 | 0 | 91.65 | +0.04 (1 robots) | - | - | 16.7 |
| arm8 | 16 | 0 | 91.68 | +0.07 (1 robots) | - | - | 17.7 |
| arm9 | 16 | 0 | 91.49 | -0.12 (1 robots) | - | - | 18.3 |
| arm10 | 16 | 0 | 91.75 | +0.14 (1 robots) | - | - | 17.8 |
| arm11 | 16 | 0 | 91.35 | -0.26 (1 robots) | - | - | 16.6 |
| asp2 | 16 | 0 | 91.69 | +0.08 (1 robots) | - | - | 17.9 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 160 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm4 arm8 arm9 arm10 arm11 asp2` | halt | ok | 16.1 a battle over the last 24 (first 24: 20.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1mimic

**208 battles**, 0 failed. Running 2 min, 5713 battles/h. Last battle 0 min ago.
Skipped turns a battle: 18.0 overall, first 100 18.8, last 100 17.3; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 94.37 | - | - | - | 18.3 |
| arm1 | 16 | 0 | 94.71 | +0.34 (1 robots) | - | - | 17.9 |
| arm2 | 16 | 0 | 94.33 | -0.04 (1 robots) | - | - | 17.9 |
| arm3 | 16 | 0 | 94.58 | +0.21 (1 robots) | - | - | 18.2 |
| arm4 | 16 | 0 | 94.48 | +0.11 (1 robots) | - | - | 18.2 |
| arm5 | 16 | 0 | 94.23 | -0.14 (1 robots) | - | - | 17.1 |
| arm6 | 16 | 0 | 94.43 | +0.06 (1 robots) | - | - | 18.3 |
| arm7 | 16 | 0 | 94.52 | +0.16 (1 robots) | - | - | 17.3 |
| arm8 | 16 | 0 | 94.65 | +0.28 (1 robots) | - | - | 18.2 |
| arm9 | 16 | 0 | 94.48 | +0.11 (1 robots) | - | - | 17.6 |
| arm10 | 16 | 0 | 94.79 | +0.42 (1 robots) | - | - | 18.6 |
| arm11 | 16 | 0 | 94.51 | +0.14 (1 robots) | - | - | 18.3 |
| asp2 | 16 | 0 | 94.58 | +0.21 (1 robots) | - | - | 18.4 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 208 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm4 arm5 arm6 arm7 arm8 arm9 arm10 arm11 asp2` | halt | ok | 17.1 a battle over the last 24 (first 24: 20.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1swim

**128 battles**, 0 failed. Running 2 min, 3347 battles/h. Last battle 0 min ago.
Skipped turns a battle: 15.8 overall, first 100 16.1, last 100 15.5; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 91.22 | - | - | - | 15.7 |
| arm1 | 16 | 0 | 90.26 | -0.96 (1 robots) | - | - | 16.5 |
| arm2 | 16 | 0 | 90.20 | -1.02 (1 robots) | - | - | 15.6 |
| arm3 | 16 | 0 | 89.79 | -1.43 (1 robots) | - | - | 16.2 |
| arm9 | 16 | 0 | 93.87 | +2.65 (1 robots) | - | - | 15.4 |
| arm10 | 16 | 0 | 90.31 | -0.91 (1 robots) | - | - | 15.8 |
| arm11 | 16 | 0 | 92.35 | +1.13 (1 robots) | - | - | 15.6 |
| asp2 | 16 | 0 | 90.35 | -0.87 (1 robots) | - | - | 15.4 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 128 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm9 arm10 arm11 asp2` | halt | ok | 14.8 a battle over the last 24 (first 24: 16.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1samekh

**128 battles**, 0 failed. Running 4 min, 2148 battles/h. Last battle 0 min ago.
Skipped turns a battle: 17.4 overall, first 100 17.7, last 100 17.0; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 75.01 | - | - | - | 16.9 |
| arm1 | 16 | 0 | 74.93 | -0.08 (1 robots) | - | - | 16.9 |
| arm4 | 16 | 0 | 76.98 | +1.97 (1 robots) | - | - | 17.1 |
| arm6 | 16 | 0 | 77.61 | +2.60 (1 robots) | - | - | 17.9 |
| arm7 | 16 | 0 | 77.55 | +2.54 (1 robots) | - | - | 16.6 |
| arm8 | 16 | 0 | 75.14 | +0.13 (1 robots) | - | - | 17.7 |
| arm9 | 16 | 0 | 76.71 | +1.71 (1 robots) | - | - | 17.9 |
| arm10 | 16 | 0 | 76.20 | +1.19 (1 robots) | - | - | 18.1 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 128 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm4 arm6 arm7 arm8 arm9 arm10` | halt | ok | 16.4 a battle over the last 24 (first 24: 18.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1wavesurferpg

**112 battles**, 0 failed. Running 7 min, 1015 battles/h. Last battle 0 min ago.
Skipped turns a battle: 16.3 overall, first 100 16.5, last 100 15.8; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 90.51 | - | - | - | 16.9 |
| arm2 | 16 | 0 | 90.04 | -0.47 (1 robots) | - | - | 15.3 |
| arm3 | 16 | 0 | 90.58 | +0.08 (1 robots) | - | - | 15.8 |
| arm5 | 16 | 0 | 90.33 | -0.17 (1 robots) | - | - | 16.9 |
| arm9 | 16 | 0 | 90.47 | -0.04 (1 robots) | - | - | 17.1 |
| arm11 | 16 | 0 | 90.60 | +0.09 (1 robots) | - | - | 16.1 |
| asp2 | 16 | 0 | 90.48 | -0.02 (1 robots) | - | - | 15.9 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 112 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm2 arm3 arm5 arm9 arm11 asp2` | halt | ok | 14.7 a battle over the last 24 (first 24: 17.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s2geomancy

**192 of 192 battles** (100%), 0 failed. Running 3 min, 4332 battles/h, about 0 min left (ends ~15:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.1 overall, first 100 17.2, last 100 17.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 78.09 | - | - | - | 17.6 |
| aa | 48 | 0 | 77.73 | -0.37 (1 robots) | - | - | 17.1 |
| arm3 | 48 | 0 | 79.06 | +1.15 (1 robots) | - | - | 16.9 |
| asp2 | 48 | 0 | 79.05 | +1.15 (1 robots) | - | - | 16.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.37 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | ok | 15.9 a battle over the last 24 (first 24: 19.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2oldmanxp

**192 of 192 battles** (100%), 0 failed. Running 2 min, 5651 battles/h, about 0 min left (ends ~15:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.5 overall, first 100 19.8, last 100 19.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 87.95 | - | - | - | 19.8 |
| aa | 48 | 0 | 88.50 | +0.55 (1 robots) | - | - | 19.3 |
| arm1 | 48 | 0 | 88.01 | -0.22 (1 robots) | - | - | 19.5 |
| asp2 | 48 | 0 | 88.04 | -0.18 (1 robots) | - | - | 19.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.55 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | ok | 17.7 a battle over the last 24 (first 24: 21.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2festis

**0 battles**, 0 failed. Running 0 min. Last battle 0 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2cinnamon

**192 of 192 battles** (100%), 0 failed. Running 2 min, 5369 battles/h, about 0 min left (ends ~15:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 100 18.4, last 100 16.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.60 | - | - | - | 17.4 |
| aa | 48 | 0 | 94.36 | +0.76 (1 robots) | - | - | 17.5 |
| arm9 | 48 | 0 | 95.62 | +1.64 (1 robots) | - | - | 18.0 |
| arm11 | 48 | 0 | 95.67 | +1.70 (1 robots) | - | - | 17.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.76 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | ok | 16.2 a battle over the last 24 (first 24: 20.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2nan

**0 battles**, 0 failed. Running 0 min. Last battle 0 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2mirror

**0 battles**, 0 failed. Running 0 min. Last battle 0 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2mimic

**0 battles**, 0 failed. Running 0 min. Last battle 0 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2swim

**192 of 192 battles** (100%), 0 failed. Running 3 min, 3737 battles/h, about 0 min left (ends ~15:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 100 19.2, last 100 15.2; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 90.66 | - | - | - | 18.1 |
| aa | 48 | 0 | 91.04 | +0.38 (1 robots) | - | - | 17.1 |
| arm9 | 48 | 0 | 93.45 | +2.61 (1 robots) | - | - | 15.5 |
| arm11 | 48 | 0 | 92.09 | +1.24 (1 robots) | - | - | 18.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.38 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | ok | 14.7 a battle over the last 24 (first 24: 30.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2samekh

**192 of 192 battles** (100%), 0 failed. Running 5 min, 2265 battles/h, about 0 min left (ends ~15:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 100 17.4, last 100 16.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 76.75 | - | - | - | 16.8 |
| aa | 48 | 0 | 76.88 | +0.13 (1 robots) | - | - | 16.6 |
| arm6 | 48 | 0 | 76.59 | -0.23 (1 robots) | - | - | 17.0 |
| arm7 | 48 | 0 | 77.70 | +0.88 (1 robots) | - | - | 17.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.13 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | ok | 15.0 a battle over the last 24 (first 24: 19.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### s2wavesurferpg

**0 battles**, 0 failed. Running 0 min. Last battle 0 min ago.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms c aa ?arm1 ?arm2 ?arm3 ?arm4 ?arm5 ?arm6 ?arm7 ?arm8 ?arm9 ?arm10 ?arm11 ?asp2` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
15:31:47 s2mimic exit=0 in 0 s
15:31:47 start s2swim
15:31:47 watching s2swim: 4 stop rule(s)
15:34:52 s2swim exit=0 in 184 s
15:34:52 start s2samekh
15:34:52 watching s2samekh: 4 stop rule(s)
15:39:58 s2samekh exit=0 in 305 s
15:39:58 start s2wavesurferpg
15:39:58 watching s2wavesurferpg: 4 stop rule(s)
15:39:58 s2wavesurferpg exit=0 in 0 s
15:39:58 start read
15:40:04 read exit=0 in 5 s
15:40:04 start pr
15:40:12 pr exit=0 in 8 s
15:40:12 ALLDONE
```
