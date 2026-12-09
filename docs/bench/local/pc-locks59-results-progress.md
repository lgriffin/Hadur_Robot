# Queue pc-locks59: progress

Updated 2026-12-09 01:45:33 PC time (01:45 UTC), runner pid 105132.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-kd56` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 908 battles/h, about 0 min left (ends ~01:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.0, last 100 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.67 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.48 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 559 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 546 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 29 min, 2368 battles/h, about 0 min left (ends ~01:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.6, last 100 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 78.79 | - | - | - | 10.8 |
| aa | 576 | 0 | 78.79 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.01 | 10.7 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.00 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kd56

**80 of 96 battles** (83%), 0 failed, 48 read back from an earlier run. Running 1 min, 1429 battles/h, about 1 min left (ends ~01:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.5 overall, first 32 14.5, last 32 14.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.37 | - | - | - | 11.2 |
| kd56 | 32 | 0 | 87.15 | +0.00 (1 robots) | - | - | 14.5 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 80 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.1 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:05:08 start prep
01:05:10 progress pushed to origin claude/pc-locks59-progress (every 15 min)
01:06:48 prep exit=0 in 99 s
01:06:48 start livematch
01:06:48 watching livematch: 3 stop rule(s)
01:07:09 progress livematch: 5/124 (4%) battles, 850/h, ETA 8 min, 0 failed, skips 4.8/battle (last 100), bb +0.04
01:14:59 livematch exit=0 in 491 s
01:14:59 start lock
01:14:59 watching lock: 4 stop rule(s)
01:37:28 progress lock: 911/1152 (79%) battles, 2433/h, ETA 6 min, 0 failed, skips 11.0/battle (last 100), aa -0.00
01:44:11 lock exit=0 in 1751 s
01:44:11 start stage
01:44:13 stage exit=0 in 1 s
01:44:13 start lock-kd56
01:44:13 watching lock-kd56: 4 stop rule(s)
```
