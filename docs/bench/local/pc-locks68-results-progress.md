# Queue pc-locks68: progress

Updated 2026-12-11 06:19:44 PC time (06:19 UTC), runner pid 153748.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 31 min
- `stage` done, exit 0 in 0 min
- `lock-kbkz` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 869 battles/h, about 0 min left (ends ~05:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.0, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.73 | - | - | - | 11.1 |
| bb | 62 | 0 | 84.01 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.47 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 612 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 599 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 31 min, 2428 battles/h, about 0 min left (ends ~06:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.8, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 80.61 | - | - | - | 10.9 |
| aa | 624 | 0 | 80.44 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.8 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.16 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kbkz

**189 of 192 battles** (98%), 0 failed, 96 read back from an earlier run. Running 2 min, 2350 battles/h, about 0 min left (ends ~06:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 93 12.7, last 93 12.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 94.38 | - | - | - | 11.2 |
| kbkz | 93 | 0 | 97.03 | +0.00 (2 robots) | ±0.00 | +0.00 .. +0.01 | 12.7 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 189 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.4 a battle over the last 24 (first 24: 14.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:36:15 start prep
05:36:17 progress pushed to origin claude/pc-locks68-progress (every 15 min)
05:37:54 prep exit=0 in 98 s
05:37:54 start livematch
05:37:54 watching livematch: 3 stop rule(s)
05:38:16 progress livematch: 4/124 (3%) battles, 650/h, ETA 11 min, 0 failed, skips 5.8/battle (last 100)
05:46:28 livematch exit=0 in 513 s
05:46:28 start lock
05:46:28 watching lock: 4 stop rule(s)
06:08:36 progress lock: 938/1248 (75%) battles, 2543/h, ETA 7 min, 0 failed, skips 10.9/battle (last 100), aa +0.00
06:17:19 lock exit=0 in 1851 s
06:17:19 start stage
06:17:21 stage exit=0 in 1 s
06:17:21 start lock-kbkz
06:17:21 watching lock-kbkz: 4 stop rule(s)
```
