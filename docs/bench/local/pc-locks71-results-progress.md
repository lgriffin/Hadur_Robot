# Queue pc-locks71: progress

Updated 2026-12-11 08:49:04 PC time (08:49 UTC), runner pid 106756.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 45 min
- `stage` done, exit 0 in 0 min
- `lock-cx` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 876 battles/h, about 0 min left (ends ~07:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.0, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.23 | - | - | - | 10.9 |
| bb | 62 | 0 | 83.89 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 614 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 601 h before this step started: check it is not stale

### lock

**2112 of 2112 battles** (100%), 0 failed. Running 45 min, 2766 battles/h, about 0 min left (ends ~08:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.6 overall, first 100 12.1, last 100 11.3; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1056 | 0 | 86.12 | - | - | - | 11.7 |
| aa | 1056 | 0 | 86.09 | -0.00 (22 robots) | ±0.01 | -0.01 .. +0.01 | 11.6 |

APS = mean difference over the robots read x 22 panel robots / 1217 pairings.
A/A: aa - c -0.03 pts over 22 robots; 1% band ±0.36 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2112 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.6 a battle over the last 24 (first 24: 13.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cx

**1096 of 1152 battles** (95%), 0 failed, 576 read back from an earlier run. Running 9 min, 3557 battles/h, about 1 min left (ends ~08:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.5 overall, first 100 13.4, last 100 11.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 93.65 | - | - | - | 11.9 |
| cx | 520 | 0 | 97.44 | +0.04 (12 robots) | ±0.01 | +0.03 .. +0.05 | 12.5 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1096 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.9 a battle over the last 24 (first 24: 17.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 56 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:45:18 progress pushed to origin claude/pc-locks71-progress (every 15 min)
07:47:00 prep exit=0 in 104 s
07:47:00 start livematch
07:47:00 watching livematch: 3 stop rule(s)
07:47:16 progress livematch: 1/124 (1%) battles, 223/h, ETA 33 min, 0 failed, skips 0.0/battle (last 100)
07:55:30 livematch exit=0 in 509 s
07:55:30 start lock
07:55:30 watching lock: 4 stop rule(s)
08:17:39 progress lock: 1082/2112 (51%) battles, 2931/h, ETA 21 min, 0 failed, skips 11.5/battle (last 100), aa -0.00
08:40:10 lock exit=0 in 2680 s
08:40:10 start stage
08:40:18 stage exit=0 in 7 s
08:40:18 start lock-cx
08:40:18 watching lock-cx: 4 stop rule(s)
08:48:03 progress lock-cx: 1035/1152 (90%) battles, 3550/h, ETA 2 min, 0 failed, skips 12.4/battle (last 100), cx +0.04
```
