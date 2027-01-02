# Queue pc-open-lines: progress

Updated 2027-01-02 08:34:11 PC time (08:34 UTC), runner pid 17832.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 35 min
- `select` done, exit 0 in 0 min
- `scan-k1` done, exit 0 in 5 min
- `scan-k2` done, exit 0 in 2 min
- `scan-k3` done, exit 0 in 3 min
- `scan-k4` done, exit 0 in 27 min
- `read` done, exit 0 in 0 min
- `pr` running

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1063 battles/h, about 0 min left (ends ~07:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.1, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.97 | - | - | - | 12.2 |
| bb | 124 | 0 | 83.64 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1141 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1128 h before this step started: check it is not stale

### screen

**2340 of 2340 battles** (100%), 0 failed. Running 35 min, 3920 battles/h, about 0 min left (ends ~07:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.0 overall, first 100 24.9, last 100 25.1; engine disables 233.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 390 | 0 | 92.84 | - | - | - | 25.1 |
| aa | 390 | 0 | 92.71 | -0.13 (130 robots) | ±0.19 | -0.42 .. +0.17 | 24.5 |
| k1 | 390 | 0 | 88.90 | -3.87 (130 robots) | ±2.14 | -7.14 .. -0.59 | 25.9 |
| k2 | 390 | 0 | 82.82 | -9.95 (130 robots) | ±3.51 | -15.32 .. -4.59 | 21.8 |
| k3 | 390 | 0 | 92.16 | -0.62 (130 robots) | ±0.33 | -1.12 .. -0.11 | 23.0 |
| k4 | 390 | 0 | 91.76 | -1.01 (130 robots) | ±0.68 | -2.06 .. +0.03 | 23.6 |

APS = mean difference over the robots read x 130 panel robots / 130 pairings.
A/A: aa - c -0.13 pts over 130 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2340 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 27.7 a battle over the last 100 (first 100: 24.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan-k1

**432 of 432 battles** (100%), 0 failed. Running 5 min, 5318 battles/h, about 0 min left (ends ~08:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.1 overall, first 100 19.1, last 100 18.3; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 94.50 | - | - | - | 19.7 |
| aa | 144 | 0 | 94.42 | -0.01 (6 robots) | ±0.03 | -0.05 .. +0.03 | 21.3 |
| k1 | 144 | 0 | 96.08 | +0.16 (6 robots) | ±0.11 | -0.00 .. +0.33 | 19.2 |

APS = mean difference over the robots read x 6 panel robots / 60 pairings.
A/A: aa - c -0.08 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 432 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms k1` | halt | ok | 17.1 a battle over the last 24 (first 24: 21.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-k2

**144 of 144 battles** (100%), 0 failed. Running 2 min, 3568 battles/h, about 0 min left (ends ~08:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.5 overall, first 100 20.1, last 100 17.4; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.82 | - | - | - | 18.5 |
| aa | 48 | 0 | 93.60 | -0.01 (2 robots) | ±0.01 | -0.03 .. +0.01 | 17.1 |
| k2 | 48 | 0 | 93.99 | +0.01 (2 robots) | ±0.08 | -0.12 .. +0.13 | 19.9 |

APS = mean difference over the robots read x 2 panel robots / 60 pairings.
A/A: aa - c -0.22 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms k2` | halt | ok | 15.9 a battle over the last 24 (first 24: 23.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-k3

**216 of 216 battles** (100%), 0 failed. Running 3 min, 5090 battles/h, about 0 min left (ends ~08:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 100 18.4, last 100 18.2; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 91.55 | - | - | - | 18.2 |
| aa | 72 | 0 | 91.56 | +0.00 (3 robots) | ±0.02 | -0.02 .. +0.02 | 18.6 |
| k3 | 72 | 0 | 92.12 | +0.03 (3 robots) | ±0.03 | -0.02 .. +0.07 | 18.5 |

APS = mean difference over the robots read x 3 panel robots / 60 pairings.
A/A: aa - c +0.01 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms k3` | halt | ok | 17.8 a battle over the last 24 (first 24: 19.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### scan-k4

**792 of 792 battles** (100%), 0 failed. Running 27 min, 1767 battles/h, about 0 min left (ends ~08:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 100 16.6, last 100 13.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 264 | 0 | 86.47 | - | - | - | 14.0 |
| aa | 264 | 0 | 86.46 | -0.00 (11 robots) | ±0.05 | -0.08 .. +0.07 | 14.2 |
| k4 | 264 | 0 | 88.56 | +0.38 (11 robots) | ±0.27 | -0.03 .. +0.80 | 14.3 |

APS = mean difference over the robots read x 11 panel robots / 60 pairings.
A/A: aa - c -0.01 pts over 11 robots; 1% band ±0.72 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 792 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms k4` | halt | ok | 13.0 a battle over the last 24 (first 24: 17.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
07:57:00 watching scan-k1: 4 stop rule(s)
08:01:53 scan-k1 exit=0 in 292 s
08:01:53 start scan-k2
08:01:53 watching scan-k2: 4 stop rule(s)
08:04:18 scan-k2 exit=0 in 145 s
08:04:18 start scan-k3
08:04:18 watching scan-k3: 4 stop rule(s)
08:06:51 scan-k3 exit=0 in 152 s
08:06:51 start scan-k4
08:06:51 watching scan-k4: 4 stop rule(s)
08:08:57 progress scan-k4: 109/792 (14%) battles, 3135/h, ETA 13 min, 0 failed, skips 16.0/battle (last 100), aa +0.01, k4 +0.28
08:33:45 scan-k4 exit=0 in 1613 s
08:33:45 start read
08:34:07 read exit=0 in 22 s
08:34:07 start pr
```
