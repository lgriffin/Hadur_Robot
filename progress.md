# Queue pc-counter-moves: progress

Updated 2026-12-31 00:02:10 PC time (00:02 UTC), runner pid 17308.

- `prep` done, exit 0 in 6 min
- `livematch` done, exit 0 in 13 min
- `screen` done, exit 0 in 2.3 h
- `select` done, exit 0 in 0 min
- `scan-ks` done, exit 0 in 10 min
- `scan-kx` done, exit 0 in 3 min
- `scan-kg` done, exit 0 in 3 min
- `scan-kf` done, exit 0 in 6 min
- `scan-kv` done, exit 0 in 24 min
- `scan-kz` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1152 battles/h, about 0 min left (ends ~20:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.2, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.14 | - | - | - | 13.3 |
| bb | 124 | 0 | 83.62 | +0.34 (31 robots) | ±0.08 | +0.23 .. +0.46 | 3.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1082 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1069 h before this step started: check it is not stale

### screen

**3096 of 3096 battles** (100%), 0 failed. Running 2.3 h, 202 battles/h, about 0 min left (ends ~22:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.5 overall, first 100 24.5, last 100 12.5; engine disables 195.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 387 | 0 | 78.66 | - | - | - | 19.2 |
| aa | 387 | 0 | 78.53 | -0.13 (129 robots) | ±0.48 | -0.87 .. +0.61 | 20.0 |
| ks | 387 | 0 | 77.81 | -0.79 (129 robots) | ±0.57 | -1.66 .. +0.09 | 21.0 |
| kx | 387 | 0 | 76.63 | -1.96 (129 robots) | ±0.55 | -2.81 .. -1.12 | 18.0 |
| kg | 387 | 0 | 78.88 | +0.28 (129 robots) | ±0.45 | -0.40 .. +0.96 | 18.6 |
| kf | 387 | 0 | 77.66 | -0.94 (129 robots) | ±0.47 | -1.65 .. -0.22 | 19.4 |
| kv | 387 | 0 | 79.21 | +0.61 (129 robots) | ±0.51 | -0.16 .. +1.38 | 20.2 |
| kz | 387 | 0 | 78.94 | +0.35 (129 robots) | ±0.52 | -0.45 .. +1.14 | 20.1 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.13 pts over 129 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3096 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 16.5 a battle over the last 100 (first 100: 26.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan-ks

**576 of 576 battles** (100%), 0 failed. Running 10 min, 3383 battles/h, about 0 min left (ends ~22:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.1 overall, first 100 15.5, last 100 14.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 80.47 | - | - | - | 15.0 |
| aa | 192 | 0 | 80.43 | -0.01 (8 robots) | ±0.05 | -0.08 .. +0.07 | 14.5 |
| ks | 192 | 0 | 80.86 | +0.05 (8 robots) | ±0.19 | -0.23 .. +0.34 | 15.6 |

APS = mean difference over the robots read x 8 panel robots / 60 pairings.
A/A: aa - c -0.05 pts over 8 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms ks` | halt | ok | 14.7 a battle over the last 24 (first 24: 16.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-kx

**216 of 216 battles** (100%), 0 failed. Running 3 min, 3995 battles/h, about 0 min left (ends ~22:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.7 overall, first 100 18.5, last 100 17.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 84.67 | - | - | - | 17.0 |
| aa | 72 | 0 | 84.64 | -0.00 (3 robots) | ±0.02 | -0.03 .. +0.03 | 18.4 |
| kx | 72 | 0 | 83.22 | -0.07 (3 robots) | ±0.05 | -0.14 .. -0.00 | 17.5 |

APS = mean difference over the robots read x 3 panel robots / 60 pairings.
A/A: aa - c -0.03 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms kx` | halt | ok | 16.0 a battle over the last 24 (first 24: 19.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-kg

**144 of 144 battles** (100%), 0 failed. Running 3 min, 3121 battles/h, about 0 min left (ends ~22:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.4 overall, first 100 15.8, last 100 14.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 80.30 | - | - | - | 14.1 |
| aa | 48 | 0 | 80.07 | -0.01 (2 robots) | ±0.02 | -0.03 .. +0.02 | 16.0 |
| kg | 48 | 0 | 79.08 | -0.04 (2 robots) | ±0.04 | -0.10 .. +0.02 | 16.2 |

APS = mean difference over the robots read x 2 panel robots / 60 pairings.
A/A: aa - c -0.22 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms kg` | halt | ok | 14.8 a battle over the last 24 (first 24: 17.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-kf

**216 of 216 battles** (100%), 0 failed. Running 6 min, 2245 battles/h, about 0 min left (ends ~22:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 14.2, last 100 13.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 74.63 | - | - | - | 13.5 |
| aa | 72 | 0 | 73.77 | -0.04 (3 robots) | ±0.08 | -0.16 .. +0.07 | 14.2 |
| kf | 72 | 0 | 72.15 | -0.10 (3 robots) | ±0.05 | -0.18 .. -0.03 | 13.3 |

APS = mean difference over the robots read x 3 panel robots / 60 pairings.
A/A: aa - c -0.86 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms kf` | halt | ok | 12.6 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-kv

**648 of 648 battles** (100%), 0 failed. Running 24 min, 1600 battles/h, about 0 min left (ends ~23:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.1 overall, first 100 14.1, last 100 12.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 216 | 0 | 72.42 | - | - | - | 12.8 |
| aa | 216 | 0 | 72.41 | -0.00 (9 robots) | ±0.10 | -0.16 .. +0.15 | 13.5 |
| kv | 216 | 0 | 73.96 | +0.23 (9 robots) | ±0.17 | -0.02 .. +0.49 | 13.0 |

APS = mean difference over the robots read x 9 panel robots / 60 pairings.
A/A: aa - c -0.01 pts over 9 robots; 1% band ±0.79 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 648 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms kv` | halt | ok | 12.2 a battle over the last 24 (first 24: 14.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-kz

**572 of 576 battles** (99%), 0 failed. Running 52 min, 490 battles/h, about 0 min left (ends ~00:02 PC time). Last battle 2 min ago.
Skipped turns a battle: 11.7 overall, first 100 12.4, last 100 11.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 191 | 0 | 69.41 | - | - | - | 11.6 |
| aa | 190 | 0 | 69.32 | -0.01 (8 robots) | ±0.12 | -0.20 .. +0.17 | 11.3 |
| kz | 191 | 0 | 72.45 | +0.41 (8 robots) | ±0.25 | +0.02 .. +0.80 | 12.3 |

APS = mean difference over the robots read x 8 panel robots / 60 pairings.
A/A: aa - c -0.09 pts over 8 robots; 1% band ±0.85 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 572 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms kz` | halt | ok | 12.7 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 2 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
22:37:34 scan-kx exit=0 in 194 s
22:37:34 start scan-kg
22:37:34 watching scan-kg: 4 stop rule(s)
22:40:21 scan-kg exit=0 in 166 s
22:40:21 start scan-kf
22:40:21 watching scan-kf: 4 stop rule(s)
22:46:07 scan-kf exit=0 in 346 s
22:46:07 start scan-kv
22:46:07 watching scan-kv: 4 stop rule(s)
22:53:38 progress scan-kv: 236/648 (36%) battles, 1883/h, ETA 13 min, 0 failed, skips 12.9/battle (last 100), aa +0.07, kv +0.29
23:10:25 scan-kv exit=0 in 1457 s
23:10:25 start scan-kz
23:10:25 watching scan-kz: 4 stop rule(s)
23:23:53 progress scan-kz: 222/576 (39%) battles, 989/h, ETA 21 min, 0 failed, skips 12.1/battle (last 100), aa +0.15, kz +0.39
23:54:07 progress scan-kz: 557/576 (97%) battles, 658/h, ETA 2 min, 0 failed, skips 11.8/battle (last 100), aa -0.01, kz +0.41
```
