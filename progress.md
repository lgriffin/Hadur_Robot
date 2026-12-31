# Queue pc-pair: progress

Updated 2026-12-31 03:33:05 PC time (03:33 UTC), runner pid 16092.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 59 min
- `select` done, exit 0 in 0 min
- `scan-pr` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1051 battles/h, about 0 min left (ends ~02:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.5, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.51 | - | - | - | 13.1 |
| bb | 124 | 0 | 84.00 | +0.32 (31 robots) | ±0.06 | +0.22 .. +0.41 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1089 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1076 h before this step started: check it is not stale

### screen

**1548 of 1548 battles** (100%), 0 failed. Running 59 min, 1520 battles/h, about 0 min left (ends ~03:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.9 overall, first 100 26.5, last 100 20.7; engine disables 101.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 516 | 0 | 78.74 | - | - | - | 20.2 |
| aa | 516 | 0 | 78.81 | +0.07 (129 robots) | ±0.41 | -0.56 .. +0.70 | 19.4 |
| pr | 516 | 0 | 79.81 | +1.04 (129 robots) | ±0.70 | -0.03 .. +2.10 | 20.1 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c +0.07 pts over 129 robots; 1% band ±0.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1548 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms pr` | halt | ok | 19.4 a battle over the last 100 (first 100: 21.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan-pr

**16 of 2160 battles** (1%), 0 failed. Running 1 min, 1589 battles/h, about 1.3 h left (ends ~04:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.2 overall, first 16 28.2, last 16 28.2; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 4 | 0 | 79.67 | - | - | - | 40.2 |
| aa | 6 | 0 | 78.89 | +1.19 (1 robots) | - | - | 18.7 |
| pr | 6 | 0 | 80.11 | - | - | - | 29.8 |

APS = mean difference over the robots read x 30 panel robots / 40 pairings.
A/A: aa - c +1.59 pts over 1 robots; 1% band ±11.68 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 16 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms pr` | halt | waiting | 6 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2144 battles unrun (about 1.3 h); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
02:17:25 progress pushed to origin claude/pc-pair-progress (every 15 min)
02:19:27 prep exit=0 in 124 s
02:19:27 start livematch
02:19:27 watching livematch: 3 stop rule(s)
02:20:23 progress livematch: 23/248 (9%) battles, 1469/h, ETA 9 min, 0 failed, skips 8.3/battle (last 100), bb +0.34
02:33:36 livematch exit=0 in 849 s
02:33:36 start screen
02:33:36 watching screen: 4 stop rule(s)
02:50:39 progress screen: 450/1548 (29%) battles, 1583/h, ETA 42 min, 0 failed, skips 18.0/battle (last 100), aa +0.12, pr +1.14
03:20:57 progress screen: 1306/1548 (84%) battles, 1694/h, ETA 9 min, 0 failed, skips 22.7/battle (last 100), aa +0.27, pr +0.97
03:32:23 screen exit=0 in 3526 s
03:32:23 start select
03:32:28 select exit=0 in 5 s
03:32:28 start scan-pr
03:32:28 watching scan-pr: 4 stop rule(s)
```
