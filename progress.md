# Queue pc-open-lines: progress

Updated 2027-01-02 08:03:54 PC time (08:03 UTC), runner pid 17832.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 35 min
- `select` done, exit 0 in 0 min
- `scan-k1` done, exit 0 in 5 min
- `scan-k2` running
- `scan-k3` pending
- `scan-k4` pending
- `read` pending
- `pr` pending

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

**135 of 144 battles** (94%), 0 failed. Running 2 min, 4013 battles/h, about 0 min left (ends ~08:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.9 overall, first 100 20.1, last 100 18.5; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 46 | 0 | 93.99 | - | - | - | 18.7 |
| aa | 43 | 0 | 93.62 | -0.01 (2 robots) | ±0.00 | -0.01 .. -0.01 | 17.8 |
| k2 | 46 | 0 | 94.03 | +0.01 (2 robots) | ±0.09 | -0.13 .. +0.14 | 20.2 |

APS = mean difference over the robots read x 2 panel robots / 60 pairings.
A/A: aa - c -0.37 pts over 2 robots; 1% band ±1.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 135 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms k2` | halt | ok | 16.1 a battle over the last 24 (first 24: 23.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
07:07:52 start livematch
07:07:52 watching livematch: 3 stop rule(s)
07:08:16 progress livematch: 6/248 (2%) battles, 893/h, ETA 16 min, 0 failed, skips 9.2/battle (last 100), bb +0.20
07:21:52 livematch exit=0 in 839 s
07:21:52 start screen
07:21:52 watching screen: 4 stop rule(s)
07:38:36 progress screen: 1201/2340 (51%) battles, 4305/h, ETA 16 min, 0 failed, skips 24.6/battle (last 100), aa -0.27, k1 -3.71, k2 -9.45, k3 -0.65, k4 -1.25
07:57:00 screen exit=0 in 2108 s
07:57:00 start select
07:57:00 select exit=0 in 0 s
07:57:00 start scan-k1
07:57:00 watching scan-k1: 4 stop rule(s)
08:01:53 scan-k1 exit=0 in 292 s
08:01:53 start scan-k2
08:01:53 watching scan-k2: 4 stop rule(s)
```
