# Queue pc-removal-sweep: progress

Updated 2026-12-30 16:36:09 PC time (16:36 UTC), runner pid 4264.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 2.5 h
- `select` done, exit 0 in 0 min
- `scan-vl` done, exit 0 in 3 min
- `scan-wv` done, exit 0 in 4 min
- `scan-wa` running
- `scan-wb` pending
- `scan-sh` pending
- `scan-cc` pending
- `scan-em` pending
- `scan-ra` pending
- `read` pending
- `pr` pending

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

**61 of 432 battles** (14%), 0 failed. Running 1 min, 2594 battles/h, about 9 min left (ends ~16:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.5 overall, first 61 14.5, last 61 14.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 22 | 0 | 79.61 | - | - | - | 14.4 |
| aa | 17 | 0 | 78.42 | -0.16 (5 robots) | ±0.23 | -0.50 .. +0.19 | 15.1 |
| wa | 22 | 0 | 76.64 | -0.18 (5 robots) | ±0.26 | -0.58 .. +0.21 | 14.2 |

APS = mean difference over the robots read x 6 panel robots / 60 pairings.
A/A: aa - c -1.55 pts over 5 robots; 1% band ±2.72 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 61 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms wa` | halt | waiting | 22 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 371 battles unrun (about 9 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
14:42:57 progress screen: 1358/3870 (35%) battles, 1626/h, ETA 1.5 h, 0 failed, skips 23.6/battle (last 100), aa -0.31, vl -1.03, wv -0.60, wa +0.01, wb -0.75, sh -1.09, cc -0.51, em -1.32, ra -0.63
15:13:16 progress screen: 2220/3870 (57%) battles, 1702/h, ETA 58 min, 0 failed, skips 22.9/battle (last 100), aa -0.51, vl -0.63, wv -0.23, wa +0.02, wb -0.45, sh -0.98, cc -0.28, em -0.86, ra -0.29
15:43:36 progress screen: 3007/3870 (78%) battles, 1550/h, ETA 33 min, 0 failed, skips 17.0/battle (last 100), aa -0.64, vl -0.51, wv +0.04, wa -0.19, wb -0.55, sh -0.97, cc -0.30, em -0.90, ra -0.38
16:13:57 progress screen: 3759/3870 (97%) battles, 1486/h, ETA 4 min, 0 failed, skips 18.5/battle (last 100), aa -0.48, vl -0.53, wv -0.13, wa -0.22, wb -0.60, sh -0.74, cc -0.36, em -1.10, ra -0.23
16:27:36 screen exit=0 in 9092 s
16:27:36 start select
16:27:37 select exit=0 in 0 s
16:27:37 start scan-vl
16:27:37 watching scan-vl: 4 stop rule(s)
16:30:34 scan-vl exit=0 in 177 s
16:30:34 start scan-wv
16:30:34 watching scan-wv: 4 stop rule(s)
16:34:44 scan-wv exit=0 in 250 s
16:34:44 start scan-wa
16:34:44 watching scan-wa: 4 stop rule(s)
```
