# Queue pc-new-form-screen: progress

Updated 2026-12-28 17:57:45 PC time (17:57 UTC), runner pid 53216.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 23 min
- `select` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1101 battles/h, about 0 min left (ends ~17:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.7, last 100 8.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.31 | - | - | - | 13.0 |
| bb | 124 | 0 | 83.90 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1032 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1019 h before this step started: check it is not stale

### screen

**696 of 696 battles** (100%), 0 failed. Running 23 min, 1817 battles/h, about 0 min left (ends ~17:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.9 overall, first 100 24.6, last 100 17.5; engine disables 75.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 348 | 0 | 89.39 | - | - | - | 24.0 |
| nf | 348 | 0 | 72.48 | -16.91 (348 robots) | ±1.21 | -18.76 .. -15.06 | 21.8 |

APS = mean difference over the robots read x 348 panel robots / 348 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 696 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**354 of 432 battles** (82%), 0 failed. Running 6 min, 3363 battles/h, about 1 min left (ends ~17:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 16.0, last 100 15.7; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 86.70 | - | - | - | 16.0 |
| aa | 119 | 0 | 86.33 | -0.37 (6 robots) | ±0.73 | -1.48 .. +0.75 | 16.1 |
| nf | 117 | 0 | 90.20 | +3.68 (6 robots) | ±5.87 | -5.30 .. +12.67 | 14.7 |
A/A: aa - c -0.37 pts over 6 robots; 1% band ±1.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 354 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms nf` | halt | ok | 15.4 a battle over the last 24 (first 24: 15.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 78 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
17:12:20 start prep
17:12:23 progress pushed to origin claude/pc-new-form-screen-progress (every 15 min)
17:14:55 prep exit=0 in 154 s
17:14:55 start livematch
17:14:55 watching livematch: 3 stop rule(s)
17:15:22 progress livematch: 8/248 (3%) battles, 1058/h, ETA 14 min, 0 failed, skips 9.1/battle (last 100), bb +0.20
17:28:26 livematch exit=0 in 811 s
17:28:26 start screen
17:28:26 watching screen: 3 stop rule(s)
17:45:38 progress screen: 629/696 (90%) battles, 2195/h, ETA 2 min, 0 failed, skips 21.0/battle (last 100), nf -16.54
17:51:25 screen exit=0 in 1379 s
17:51:25 start select
17:51:25 select exit=0 in 0 s
17:51:25 start scan
17:51:25 watching scan: 4 stop rule(s)
```
