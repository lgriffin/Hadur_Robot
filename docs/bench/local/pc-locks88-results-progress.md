# Queue pc-locks88: progress

Updated 2026-12-17 04:13:21 PC time (04:13 UTC), runner pid 190284.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 0 min
- `lock` done, exit 0 in 33 min
- `stage` done, exit 0 in 0 min
- `lock-wx` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed, 124 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 67.16 | - | - | - | 36.3 |
| bb | 62 | 0 | 83.85 | +0.42 (31 robots) | ±0.08 | +0.31 .. +0.54 | 17.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun; every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 754 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 741 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 33 min, 2070 battles/h, about 0 min left (ends ~04:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.6 overall, first 100 13.1, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 80.00 | - | - | - | 11.5 |
| aa | 576 | 0 | 79.89 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.00 | 11.6 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.11 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-wx

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 3 min, 949 battles/h, about 0 min left (ends ~04:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 48 16.2, last 48 16.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 95.97 | - | - | - | 12.4 |
| wx | 48 | 0 | 95.48 | -0.00 (1 robots) | - | - | 16.2 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.8 a battle over the last 24 (first 24: 18.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:34:52 start prep
03:34:54 progress pushed to origin claude/pc-locks88-progress (every 15 min)
03:36:39 prep exit=0 in 107 s
03:36:39 start livematch
03:36:39 watching livematch: 3 stop rule(s)
03:36:49 livematch exit=0 in 9 s
03:36:49 start lock
03:36:49 watching lock: 4 stop rule(s)
03:36:53 progress lock: 25/1152 (2%) battles, 0 failed, aa +0.02
04:07:17 progress lock: 1058/1152 (92%) battles, 2100/h, ETA 3 min, 0 failed, skips 11.4/battle (last 100), aa -0.00
04:10:17 lock exit=0 in 2007 s
04:10:17 start stage
04:10:19 stage exit=0 in 1 s
04:10:19 start lock-wx
04:10:19 watching lock-wx: 4 stop rule(s)
```
