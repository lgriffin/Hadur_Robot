# Queue pc-strong: progress

Updated 2026-12-31 16:45:49 PC time (16:45 UTC), runner pid 39540.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 15 min
- `scan` done, exit 0 in 1.0 h
- `gaff` done, exit 0 in 4 min
- `solo` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1019 battles/h, about 0 min left (ends ~15:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.1, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.19 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.64 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1101 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1088 h before this step started: check it is not stale

### scan

**1080 of 1080 battles** (100%), 0 failed. Running 1.0 h, 982 battles/h, about 0 min left (ends ~16:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.2 overall, first 100 14.3, last 100 13.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 360 | 0 | 77.71 | - | - | - | 12.9 |
| aa | 360 | 0 | 77.56 | -0.15 (15 robots) | ±0.48 | -0.88 .. +0.58 | 13.0 |
| sl | 360 | 0 | 81.15 | +3.52 (15 robots) | ±1.21 | +1.67 .. +5.37 | 13.8 |

APS = mean difference over the robots read x 15 panel robots / 15 pairings.
A/A: aa - c -0.15 pts over 15 robots; 1% band ±0.62 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1080 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms sl` | halt | ok | 13.7 a battle over the last 24 (first 24: 15.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### gaff

**96 of 96 battles** (100%), 0 failed. Running 4 min, 1502 battles/h, about 0 min left (ends ~16:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.2 overall, first 96 15.2, last 96 15.2; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 78.78 | - | - | - | 14.2 |
| aa | 24 | 0 | 78.86 | +0.08 (1 robots) | - | - | 14.5 |
| sl | 24 | 0 | 82.47 | +3.64 (1 robots) | - | - | 15.2 |
| sg | 24 | 0 | 79.04 | +0.22 (1 robots) | - | - | 16.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.08 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms sl` | halt | ok | 15.2 a battle over the last 24 (first 24: 15.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### solo

**70 of 72 battles** (97%), 0 failed. Running 23 min, 181 battles/h, about 1 min left (ends ~16:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.7 overall, first 70 8.7, last 70 8.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 35.45 | - | - | - | 7.8 |
| aa | 24 | 0 | 36.07 | +0.62 (1 robots) | - | - | 8.2 |
| sl | 22 | 0 | 45.04 | +9.27 (1 robots) | - | - | 10.3 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.62 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 70 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:02:44 start livematch
15:02:44 watching livematch: 3 stop rule(s)
15:03:00 progress livematch: 0/248 (0%) battles, 0 failed
15:17:20 livematch exit=0 in 876 s
15:17:20 start scan
15:17:20 watching scan: 4 stop rule(s)
15:33:15 progress scan: 340/1080 (31%) battles, 1282/h, ETA 35 min, 0 failed, skips 12.9/battle (last 100), aa -0.06, sl +2.81
16:03:31 progress scan: 923/1080 (85%) battles, 1158/h, ETA 8 min, 0 failed, skips 14.1/battle (last 100), aa -0.26, sl +3.53
16:18:46 scan exit=0 in 3685 s
16:18:46 start gaff
16:18:46 watching gaff: 4 stop rule(s)
16:22:36 gaff exit=0 in 230 s
16:22:36 start solo
16:22:36 watching solo: 3 stop rule(s)
16:33:44 progress solo: 32/72 (44%) battles, 172/h, ETA 14 min, 0 failed, skips 9.6/battle (last 100), aa +0.62, sl +11.89
```
