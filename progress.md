# Queue pc-cigaret: progress

Updated 2026-12-11 05:35:56 PC time (05:35 UTC), runner pid 115500.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 7 min
- `screen` done, exit 0 in 5 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 996 battles/h, about 0 min left (ends ~05:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.5, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.40 | - | - | - | 10.5 |
| bb | 62 | 0 | 83.67 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 612 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 599 h before this step started: check it is not stale

### screen

**128 of 128 battles** (100%), 0 failed. Running 5 min, 1517 battles/h, about 0 min left (ends ~05:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 100 11.3, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 32 | 0 | 75.04 | - | - | - | 11.0 |
| aa | 32 | 0 | 74.01 | -0.00 (2 robots) | ±0.01 | -0.01 .. +0.01 | 11.4 |
| sa | 32 | 0 | 79.20 | +0.01 (2 robots) | ±0.02 | -0.03 .. +0.05 | 10.3 |
| sx | 32 | 0 | 88.43 | +0.02 (2 robots) | ±0.03 | -0.02 .. +0.06 | 11.2 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.
A/A: aa - c -1.03 pts over 2 robots; 1% band ±2.06 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 128 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.6 a battle over the last 24 (first 24: 13.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:20:55 start prep
05:20:57 progress pushed to origin claude/pc-cigaret-progress (every 15 min)
05:23:15 prep exit=0 in 140 s
05:23:15 start livematch
05:23:15 watching livematch: 3 stop rule(s)
05:23:56 progress livematch: 15/124 (12%) battles, 1337/h, ETA 5 min, 0 failed, skips 5.0/battle (last 100), bb +0.42
05:30:44 livematch exit=0 in 448 s
05:30:44 start screen
05:30:44 watching screen: 4 stop rule(s)
05:35:47 screen exit=0 in 303 s
05:35:47 start gate
05:35:49 gate exit=0 in 1 s
05:35:49 start pr
05:35:56 pr exit=0 in 6 s
05:35:56 ALLDONE
```
