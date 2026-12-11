# Queue pc-locks67: progress

Updated 2026-12-11 05:14:43 PC time (05:14 UTC), runner pid 146792.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 34 min
- `stage` done, exit 0 in 0 min
- `lock-cx` running
- `lock-cp` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~04:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.48 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.40 | +0.35 (31 robots) | ±0.08 | +0.24 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 611 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 598 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 34 min, 2366 battles/h, about 0 min left (ends ~05:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.1 overall, first 100 14.9, last 100 11.1; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 77.53 | - | - | - | 12.2 |
| aa | 672 | 0 | 77.63 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 12.1 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.10 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 19.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cx

**112 of 192 battles** (58%), 0 failed, 96 read back from an earlier run. Running 0 min, 2717 battles/h, about 2 min left (ends ~05:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.4 overall, first 16 19.4, last 16 19.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 87.94 | - | - | - | 12.6 |
| cx | 16 | 0 | 94.97 | +0.01 (2 robots) | ±0.00 | +0.01 .. +0.01 | 19.4 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 112 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 16 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 80 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
04:29:11 start prep
04:29:14 progress pushed to origin claude/pc-locks67-progress (every 15 min)
04:31:44 prep exit=0 in 153 s
04:31:44 start livematch
04:31:44 watching livematch: 3 stop rule(s)
04:32:12 progress livematch: 5/124 (4%) battles, 641/h, ETA 11 min, 0 failed, skips 5.0/battle (last 100)
04:40:13 livematch exit=0 in 508 s
04:40:13 start lock
04:40:13 watching lock: 4 stop rule(s)
05:02:34 progress lock: 922/1344 (69%) battles, 2477/h, ETA 10 min, 0 failed, skips 10.9/battle (last 100), aa +0.00
05:14:19 lock exit=0 in 2045 s
05:14:19 start stage
05:14:21 stage exit=0 in 2 s
05:14:21 start lock-cx
05:14:21 watching lock-cx: 4 stop rule(s)
```
