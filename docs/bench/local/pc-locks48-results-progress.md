# Queue pc-locks48: progress

Updated 2026-12-03 09:36:23 PC time (09:36 UTC), runner pid 88588.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-gl` done, exit 0 in 1 min
- `lock-zl` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 923 battles/h, about 0 min left (ends ~09:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.2 overall, first 100 4.6, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.80 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.42 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 423 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 410 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 30 min, 2668 battles/h, about 0 min left (ends ~09:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 11.8, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 80.36 | - | - | - | 11.3 |
| aa | 672 | 0 | 80.41 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 11.1 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.05 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 14.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-gl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3151 battles/h, about 0 min left (ends ~09:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 48 17.3, last 48 17.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.53 | - | - | - | 11.7 |
| gl | 48 | 0 | 85.11 | -0.00 (1 robots) | - | - | 17.3 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.4 a battle over the last 24 (first 24: 20.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-zl

**64 of 96 battles** (67%), 0 failed, 48 read back from an earlier run. Running 0 min, 2594 battles/h, about 1 min left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.1 overall, first 16 23.1, last 16 23.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.77 | - | - | - | 12.3 |
| zl | 16 | 0 | 97.67 | +0.00 (1 robots) | - | - | 23.1 |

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
08:56:33 start livematch
08:56:33 watching livematch: 3 stop rule(s)
08:56:55 progress livematch: 6/124 (5%) battles, 976/h, ETA 7 min, 0 failed, skips 6.3/battle (last 100), bb +0.05
09:04:36 livematch exit=0 in 483 s
09:04:36 start lock
09:04:37 watching lock: 4 stop rule(s)
09:27:17 progress lock: 1014/1344 (75%) battles, 2685/h, ETA 7 min, 0 failed, skips 10.9/battle (last 100), aa +0.00
09:35:04 lock exit=0 in 1827 s
09:35:04 start stage
09:35:06 stage exit=0 in 2 s
09:35:06 start lock-gl
09:35:06 watching lock-gl: 4 stop rule(s)
09:36:01 lock-gl exit=0 in 55 s
09:36:01 start lock-zl
09:36:01 watching lock-zl: 4 stop rule(s)
```
