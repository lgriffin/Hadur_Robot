# Queue pc-locks89: progress

Updated 2026-12-17 05:08:08 PC time (05:08 UTC), runner pid 176904.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-le` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 849 battles/h, about 0 min left (ends ~04:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.0, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.09 | - | - | - | 12.9 |
| bb | 62 | 0 | 84.41 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.48 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 755 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 742 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 30 min, 2284 battles/h, about 0 min left (ends ~05:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.8 overall, first 100 13.2, last 100 11.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.50 | - | - | - | 11.8 |
| aa | 576 | 0 | 79.84 | +0.00 (12 robots) | ±0.00 | -0.00 .. +0.01 | 11.8 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.33 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.6 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-le

**64 of 96 battles** (67%), 0 failed, 48 read back from an earlier run. Running 1 min, 1583 battles/h, about 1 min left (ends ~05:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.8 overall, first 16 19.8, last 16 19.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 90.43 | - | - | - | 12.0 |
| le | 16 | 0 | 89.87 | -0.00 (1 robots) | - | - | 19.8 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 16 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 32 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
04:26:35 start prep
04:26:38 progress pushed to origin claude/pc-locks89-progress (every 15 min)
04:28:20 prep exit=0 in 104 s
04:28:20 start livematch
04:28:20 watching livematch: 3 stop rule(s)
04:28:37 progress livematch: 1/124 (1%) battles, 210/h, ETA 35 min, 0 failed, skips 0.0/battle (last 100)
04:37:06 livematch exit=0 in 525 s
04:37:06 start lock
04:37:06 watching lock: 4 stop rule(s)
04:59:01 progress lock: 862/1152 (75%) battles, 2361/h, ETA 7 min, 0 failed, skips 12.1/battle (last 100), aa +0.00
05:07:30 lock exit=0 in 1824 s
05:07:30 start stage
05:07:32 stage exit=0 in 2 s
05:07:32 start lock-le
05:07:32 watching lock-le: 4 stop rule(s)
```
