# Queue pc-removal-sweep: progress

Updated 2026-12-30 17:15:18 PC time (17:15 UTC), runner pid 4264.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 2.5 h
- `select` done, exit 0 in 0 min
- `scan-vl` done, exit 0 in 3 min
- `scan-wv` done, exit 0 in 4 min
- `scan-wa` done, exit 0 in 9 min
- `scan-wb` done, exit 0 in 3 min
- `scan-sh` done, exit 0 in 10 min
- `scan-cc` done, exit 0 in 12 min
- `scan-em` done, exit 0 in 4 min
- `scan-ra` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~13:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.3, last 100 7.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.40 | - | - | - | 13.4 |
| bb | 124 | 0 | 83.34 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1076 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1063 h before this step started: check it is not stale

### screen

**3870 of 3870 battles** (100%), 0 failed. Running 2.5 h, 988 battles/h, about 0 min left (ends ~16:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.3 overall, first 100 27.8, last 100 15.3; engine disables 304.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 387 | 0 | 79.00 | - | - | - | 19.7 |
| aa | 387 | 0 | 78.50 | -0.50 (129 robots) | ±0.50 | -1.26 .. +0.27 | 19.4 |
| vl | 387 | 0 | 78.29 | -0.46 (129 robots) | ±0.42 | -1.10 .. +0.19 | 20.3 |
| wv | 387 | 0 | 78.57 | -0.18 (129 robots) | ±0.41 | -0.80 .. +0.44 | 20.5 |
| wa | 387 | 0 | 78.46 | -0.29 (129 robots) | ±0.41 | -0.91 .. +0.34 | 19.3 |
| wb | 387 | 0 | 78.07 | -0.68 (129 robots) | ±0.48 | -1.42 .. +0.06 | 22.2 |
| sh | 387 | 0 | 78.04 | -0.71 (129 robots) | ±0.49 | -1.46 .. +0.04 | 17.8 |
| cc | 387 | 0 | 78.41 | -0.35 (129 robots) | ±0.46 | -1.04 .. +0.35 | 22.1 |
| em | 387 | 0 | 77.65 | -1.10 (129 robots) | ±0.51 | -1.89 .. -0.32 | 21.1 |
| ra | 387 | 0 | 78.54 | -0.21 (129 robots) | ±0.44 | -0.88 .. +0.46 | 20.9 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.50 pts over 129 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3870 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 16.0 a battle over the last 100 (first 100: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan-vl

**72 of 72 battles** (100%), 0 failed. Running 3 min, 1460 battles/h, about 0 min left (ends ~16:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.8 overall, first 72 14.8, last 72 14.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 77.75 | - | - | - | 15.2 |
| aa | 24 | 0 | 75.51 | -0.04 (1 robots) | - | - | 14.8 |
| vl | 24 | 0 | 75.38 | -0.02 (1 robots) | - | - | 14.6 |

APS = mean difference over the robots read x 1 panel robots / 60 pairings.
A/A: aa - c -2.24 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms vl` | halt | ok | 14.6 a battle over the last 24 (first 24: 14.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-wv

**216 of 216 battles** (100%), 0 failed. Running 4 min, 3109 battles/h, about 0 min left (ends ~16:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.0 overall, first 100 15.1, last 100 13.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 76.85 | - | - | - | 13.5 |
| aa | 72 | 0 | 78.08 | +0.06 (3 robots) | ±0.04 | -0.00 .. +0.12 | 14.4 |
| wv | 72 | 0 | 76.17 | -0.06 (3 robots) | ±0.05 | -0.14 .. +0.02 | 14.2 |

APS = mean difference over the robots read x 3 panel robots / 60 pairings.
A/A: aa - c +1.22 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms wv` | halt | ok | 13.0 a battle over the last 24 (first 24: 16.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-wa

**432 of 432 battles** (100%), 0 failed. Running 9 min, 2760 battles/h, about 0 min left (ends ~16:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.1 overall, first 100 14.5, last 100 13.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 77.67 | - | - | - | 13.8 |
| aa | 144 | 0 | 77.86 | +0.02 (6 robots) | ±0.09 | -0.12 .. +0.16 | 14.2 |
| wa | 144 | 0 | 78.13 | +0.04 (6 robots) | ±0.07 | -0.07 .. +0.14 | 14.2 |

APS = mean difference over the robots read x 6 panel robots / 60 pairings.
A/A: aa - c +0.18 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 432 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms wa` | halt | ok | 13.6 a battle over the last 24 (first 24: 14.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-wb

**144 of 144 battles** (100%), 0 failed. Running 3 min, 2705 battles/h, about 0 min left (ends ~16:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.8 overall, first 100 15.4, last 100 14.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 82.15 | - | - | - | 14.9 |
| aa | 48 | 0 | 81.77 | -0.01 (2 robots) | ±0.01 | -0.03 .. +0.00 | 14.2 |
| wb | 48 | 0 | 81.32 | -0.02 (2 robots) | ±0.04 | -0.08 .. +0.04 | 15.4 |

APS = mean difference over the robots read x 2 panel robots / 60 pairings.
A/A: aa - c -0.38 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms wb` | halt | ok | 14.9 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-sh

**72 of 72 battles** (100%), 0 failed. Running 10 min, 453 battles/h, about 0 min left (ends ~16:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 72 10.7, last 72 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 71.26 | - | - | - | 11.4 |
| aa | 24 | 0 | 71.39 | +0.00 (1 robots) | - | - | 9.6 |
| sh | 24 | 0 | 73.02 | +0.03 (1 robots) | - | - | 11.1 |

APS = mean difference over the robots read x 1 panel robots / 60 pairings.
A/A: aa - c +0.14 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms sh` | halt | ok | 11.1 a battle over the last 24 (first 24: 11.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-cc

**360 of 360 battles** (100%), 0 failed. Running 12 min, 1809 battles/h, about 0 min left (ends ~17:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.8 overall, first 100 12.7, last 100 12.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 120 | 0 | 70.51 | - | - | - | 12.8 |
| aa | 120 | 0 | 70.43 | -0.01 (5 robots) | ±0.02 | -0.04 .. +0.02 | 12.8 |
| cc | 120 | 0 | 69.28 | -0.10 (5 robots) | ±0.11 | -0.27 .. +0.08 | 12.7 |

APS = mean difference over the robots read x 5 panel robots / 60 pairings.
A/A: aa - c -0.09 pts over 5 robots; 1% band ±1.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 360 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms cc` | halt | ok | 12.4 a battle over the last 24 (first 24: 12.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-em

**144 of 144 battles** (100%), 0 failed. Running 4 min, 2407 battles/h, about 0 min left (ends ~17:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.3 overall, first 100 15.0, last 100 12.9; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 70.49 | - | - | - | 14.6 |
| aa | 48 | 0 | 70.34 | -0.01 (2 robots) | ±0.01 | -0.02 .. +0.01 | 14.1 |
| em | 48 | 0 | 68.98 | -0.05 (2 robots) | ±0.05 | -0.12 .. +0.02 | 14.2 |

APS = mean difference over the robots read x 2 panel robots / 60 pairings.
A/A: aa - c -0.15 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms em` | halt | ok | 13.1 a battle over the last 24 (first 24: 15.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-ra

**144 of 144 battles** (100%), 0 failed. Running 3 min, 3443 battles/h, about 0 min left (ends ~17:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.7 overall, first 100 15.0, last 100 14.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 77.12 | - | - | - | 14.6 |
| aa | 48 | 0 | 76.27 | -0.03 (2 robots) | ±0.01 | -0.04 .. -0.02 | 14.6 |
| ra | 48 | 0 | 75.20 | -0.05 (2 robots) | ±0.04 | -0.12 .. +0.02 | 15.0 |

APS = mean difference over the robots read x 2 panel robots / 60 pairings.
A/A: aa - c -0.85 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms ra` | halt | ok | 14.2 a battle over the last 24 (first 24: 15.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
16:56:52 start scan-cc
16:56:52 watching scan-cc: 4 stop rule(s)
17:08:48 scan-cc exit=0 in 716 s
17:08:48 start scan-em
17:08:48 watching scan-em: 4 stop rule(s)
17:12:24 scan-em exit=0 in 215 s
17:12:24 start scan-ra
17:12:24 watching scan-ra: 4 stop rule(s)
17:14:29 progress scan-ra: 122/144 (85%) battles, 3509/h, ETA 0 min, 0 failed, skips 14.5/battle (last 100), aa -0.02, ra -0.04
17:14:54 scan-ra exit=0 in 150 s
17:14:54 start read
17:15:05 read exit=0 in 10 s
17:15:05 start pr
17:15:18 pr exit=0 in 12 s
17:15:18 ALLDONE
```
