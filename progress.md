# Queue pc-cross-fire: progress

Updated 2026-12-28 14:27:45 PC time (14:27 UTC), runner pid 41328.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 36 min
- `select` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1051 battles/h, about 0 min left (ends ~13:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 6.7, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.53 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.52 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.42 | 2.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1028 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1015 h before this step started: check it is not stale

### screen

**2016 of 2016 battles** (100%), 0 failed. Running 36 min, 3356 battles/h, about 0 min left (ends ~14:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.8 overall, first 100 18.5, last 100 22.5; engine disables 262.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 96.16 | - | - | - | 23.1 |
| aa | 672 | 0 | 96.25 | +0.09 (112 robots) | ±0.26 | -0.30 .. +0.48 | 23.2 |
| cf | 672 | 0 | 93.79 | -2.42 (112 robots) | ±1.11 | -4.12 .. -0.71 | 22.0 |

APS = mean difference over the robots read x 112 panel robots / 112 pairings.
A/A: aa - c +0.09 pts over 112 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2016 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms cf` | halt | ok | 19.2 a battle over the last 24 (first 24: 21.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**549 of 936 battles** (59%), 0 failed. Running 8 min, 3923 battles/h, about 6 min left (ends ~14:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.0 overall, first 100 16.0, last 100 16.6; engine disables 2.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 183 | 0 | 92.38 | - | - | - | 16.0 |
| aa | 183 | 0 | 93.27 | +0.89 (13 robots) | ±1.68 | -1.67 .. +3.46 | 15.5 |
| cf | 183 | 0 | 95.37 | +2.52 (13 robots) | ±1.29 | +0.55 .. +4.49 | 16.5 |
A/A: aa - c +0.89 pts over 13 robots; 1% band ±0.86 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 549 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms cf` | halt | ok | 19.6 a battle over the last 24 (first 24: 16.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 387 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
13:27:05 start prep
13:27:08 progress pushed to origin claude/pc-cross-fire-progress (every 15 min)
13:29:04 prep exit=0 in 119 s
13:29:04 start livematch
13:29:04 watching livematch: 3 stop rule(s)
13:29:06 progress livematch: 0/248 (0%) battles, 0 failed
13:43:13 livematch exit=0 in 849 s
13:43:13 start screen
13:43:13 watching screen: 4 stop rule(s)
13:59:24 progress screen: 910/2016 (45%) battles, 3377/h, ETA 20 min, 0 failed, skips 20.7/battle (last 100), aa -0.14, cf -2.51
14:19:20 screen exit=0 in 2166 s
14:19:20 start select
14:19:21 select exit=0 in 0 s
14:19:21 start scan
14:19:21 watching scan: 4 stop rule(s)
```
