# Queue pc-locks59: progress

Updated 2026-12-09 01:45:58 PC time (01:45 UTC), runner pid 105132.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-kd56` done, exit 0 in 2 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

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

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 2 min, 1794 battles/h, about 0 min left (ends ~01:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.1 overall, first 48 13.1, last 48 13.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.37 | - | - | - | 11.2 |
| kd56 | 48 | 0 | 87.39 | +0.00 (1 robots) | - | - | 13.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.5 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:14:59 livematch exit=0 in 491 s
01:14:59 start lock
01:14:59 watching lock: 4 stop rule(s)
01:37:28 progress lock: 911/1152 (79%) battles, 2433/h, ETA 6 min, 0 failed, skips 11.0/battle (last 100), aa -0.00
01:44:11 lock exit=0 in 1751 s
01:44:11 start stage
01:44:13 stage exit=0 in 1 s
01:44:13 start lock-kd56
01:44:13 watching lock-kd56: 4 stop rule(s)
01:45:49 lock-kd56 exit=0 in 96 s
01:45:49 start gate
01:45:51 gate exit=0 in 1 s
01:45:51 start pr
01:45:58 pr exit=0 in 7 s
01:45:58 ALLDONE
```
