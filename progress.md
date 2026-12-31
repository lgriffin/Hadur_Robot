# Queue pc-dodge: progress

Updated 2026-12-31 10:24:48 PC time (10:24 UTC), runner pid 24396.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 15 min
- `screen` done, exit 0 in 1.3 h
- `select` done, exit 0 in 0 min
- `scan-pd` running
- `scan-pg` pending
- `read` pending
- `results` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1022 battles/h, about 0 min left (ends ~08:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.5, last 100 8.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.30 | - | - | - | 13.1 |
| bb | 124 | 0 | 83.78 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1094 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1081 h before this step started: check it is not stale

### screen

**1936 of 1936 battles** (100%), 0 failed. Running 1.3 h, 1170 battles/h, about 0 min left (ends ~09:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.0 overall, first 100 22.8, last 100 18.4; engine disables 109.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 484 | 0 | 79.14 | - | - | - | 19.4 |
| aa | 484 | 0 | 79.13 | -0.01 (121 robots) | ±0.42 | -0.65 .. +0.62 | 18.7 |
| pd | 484 | 0 | 81.22 | +2.09 (121 robots) | ±0.66 | +1.08 .. +3.10 | 19.3 |
| pg | 484 | 0 | 81.68 | +2.54 (121 robots) | ±0.77 | +1.36 .. +3.72 | 18.8 |

APS = mean difference over the robots read x 121 panel robots / 121 pairings.
A/A: aa - c -0.01 pts over 121 robots; 1% band ±0.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1936 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms pd` | halt | ok | 18.3 a battle over the last 100 (first 100: 19.5) |
| `skips 60 over 100 arms pg` | halt | ok | 19.1 a battle over the last 100 (first 100: 17.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan-pd

**636 of 720 battles** (88%), 0 failed. Running 42 min, 852 battles/h, about 6 min left (ends ~10:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 100 14.0, last 100 12.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 208 | 0 | 78.62 | - | - | - | 12.4 |
| aa | 214 | 0 | 78.26 | -0.09 (10 robots) | ±0.14 | -0.30 .. +0.12 | 12.3 |
| pd | 214 | 0 | 81.19 | +0.69 (10 robots) | ±0.20 | +0.38 .. +0.99 | 13.3 |

APS = mean difference over the robots read x 10 panel robots / 40 pairings.
A/A: aa - c -0.36 pts over 10 robots; 1% band ±0.80 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 636 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms pd` | halt | ok | 13.3 a battle over the last 24 (first 24: 15.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 84 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

### Queue log (last lines)

```
08:11:26 start livematch
08:11:26 watching livematch: 3 stop rule(s)
08:11:36 progress livematch: 0/248 (0%) battles, 0 failed
08:26:00 livematch exit=0 in 873 s
08:26:00 start screen
08:26:00 watching screen: 5 stop rule(s)
08:41:52 progress screen: 468/1936 (24%) battles, 1770/h, ETA 50 min, 0 failed, skips 17.2/battle (last 100), aa -0.11, pd +2.01, pg +1.40
09:12:10 progress screen: 1350/1936 (70%) battles, 1744/h, ETA 20 min, 0 failed, skips 20.6/battle (last 100), aa -0.28, pd +2.15, pg +2.29
09:42:18 screen exit=0 in 4577 s
09:42:18 start select
09:42:25 select exit=0 in 7 s
09:42:25 start scan-pd
09:42:25 watching scan-pd: 4 stop rule(s)
09:42:28 progress scan-pd: 0/720 (0%) battles, 0 failed
10:12:42 progress scan-pd: 474/720 (66%) battles, 944/h, ETA 16 min, 0 failed, skips 12.6/battle (last 100), aa -0.00, pd +0.65
```
