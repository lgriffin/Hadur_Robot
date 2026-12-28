# Queue pc-new-form-screen: progress

Updated 2026-12-28 17:59:24 PC time (17:59 UTC), runner pid 53216.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 23 min
- `select` done, exit 0 in 0 min
- `scan` done, exit 0 in 8 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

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

**432 of 432 battles** (100%), 0 failed. Running 8 min, 3301 battles/h, about 0 min left (ends ~17:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 16.0, last 100 15.6; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 86.66 | - | - | - | 16.0 |
| aa | 144 | 0 | 86.53 | -0.13 (6 robots) | ±0.57 | -1.00 .. +0.75 | 16.0 |
| nf | 144 | 0 | 90.18 | +3.59 (6 robots) | ±6.06 | -5.69 .. +12.86 | 14.7 |
A/A: aa - c -0.13 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 432 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms nf` | halt | ok | 14.6 a battle over the last 24 (first 24: 15.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
17:28:26 livematch exit=0 in 811 s
17:28:26 start screen
17:28:26 watching screen: 3 stop rule(s)
17:45:38 progress screen: 629/696 (90%) battles, 2195/h, ETA 2 min, 0 failed, skips 21.0/battle (last 100), nf -16.54
17:51:25 screen exit=0 in 1379 s
17:51:25 start select
17:51:25 select exit=0 in 0 s
17:51:25 start scan
17:51:25 watching scan: 4 stop rule(s)
17:59:17 scan exit=0 in 471 s
17:59:17 start read
17:59:18 read exit=0 in 1 s
17:59:18 start pr
17:59:24 pr exit=0 in 6 s
17:59:24 ALLDONE
```
