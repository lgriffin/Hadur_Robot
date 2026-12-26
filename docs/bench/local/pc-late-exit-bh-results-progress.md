# Queue pc-late-exit-bh: progress

Updated 2026-12-26 15:21:02 PC time (15:21 UTC), runner pid 24792.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `half` done, exit 0 in 4 min
- `quarter` done, exit 0 in 2 min
- `live` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1108 battles/h, about 0 min left (ends ~15:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.7, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.65 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.96 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 981 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 968 h before this step started: check it is not stale

### half

**144 of 144 battles** (100%), 0 failed. Running 4 min, 2259 battles/h, about 0 min left (ends ~15:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 37.3 overall, first 100 38.8, last 100 35.9; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 75.06 | - | - | - | 37.3 |
| aa | 48 | 0 | 75.15 | +0.19 (2 robots) | ±1.00 | -1.35 .. +1.72 | 36.5 |
| le | 48 | 0 | 78.95 | +7.69 (2 robots) | ±15.43 | -15.92 .. +31.30 | 38.2 |

APS = mean difference over the robots read x 2 panel robots / 1 pairings.
A/A: aa - c +0.09 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### quarter

**144 of 144 battles** (100%), 0 failed. Running 3 min, 3448 battles/h, about 0 min left (ends ~15:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 2362.1 overall, first 100 2411.0, last 100 2332.9; engine disables 101.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 67.89 | - | - | - | 2377.6 |
| aa | 48 | 0 | 66.69 | -2.40 (2 robots) | ±1.79 | -5.15 .. +0.34 | 2377.7 |
| le | 48 | 0 | 71.77 | +8.97 (2 robots) | ±14.12 | -12.65 .. +30.59 | 2331.0 |

APS = mean difference over the robots read x 2 panel robots / 1 pairings.
A/A: aa - c -1.20 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**135 of 144 battles** (94%), 0 failed. Running 6 min, 1378 battles/h, about 0 min left (ends ~15:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 100 13.6, last 100 11.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 44 | 0 | 93.43 | - | - | - | 12.9 |
| aa | 47 | 0 | 93.95 | +1.05 (2 robots) | ±0.95 | -0.41 .. +2.51 | 12.6 |
| le | 44 | 0 | 93.98 | +0.57 (2 robots) | ±0.79 | -0.65 .. +1.78 | 12.6 |

APS = mean difference over the robots read x 2 panel robots / 1 pairings.
A/A: aa - c +0.53 pts over 2 robots; 1% band ±1.73 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 135 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:53:48 start prep
14:53:51 progress pushed to origin claude/pc-late-exit-bh-progress (every 15 min)
14:55:23 prep exit=0 in 94 s
14:55:23 start livematch
14:55:23 watching livematch: 3 stop rule(s)
14:55:50 progress livematch: 17/248 (7%) battles, 2339/h, ETA 6 min, 0 failed, skips 7.2/battle (last 100), bb +0.16
15:08:49 livematch exit=0 in 805 s
15:08:49 start half
15:08:49 watching half: 3 stop rule(s)
15:12:39 half exit=0 in 229 s
15:12:39 start quarter
15:12:39 watching quarter: 3 stop rule(s)
15:15:09 quarter exit=0 in 150 s
15:15:09 start live
15:15:09 watching live: 3 stop rule(s)
```
