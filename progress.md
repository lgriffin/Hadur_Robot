# Queue pc-scalarr-range: progress

Updated 2026-12-13 00:55:46 PC time (00:55 UTC), runner pid 132708.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 11 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~00:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.1, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.61 | - | - | - | 11.2 |
| bb | 124 | 0 | 83.45 | +0.30 (31 robots) | ±0.06 | +0.21 .. +0.40 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 655 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 642 h before this step started: check it is not stale

### scan

**120 of 120 battles** (100%), 0 failed. Running 11 min, 672 battles/h, about 0 min left (ends ~00:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.5, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 41.12 | - | - | - | 8.0 |
| aa | 24 | 0 | 42.51 | +1.39 (1 robots) | - | - | 9.2 |
| d260 | 24 | 0 | 26.28 | -15.54 (1 robots) | - | - | 7.4 |
| d300 | 24 | 0 | 30.37 | -11.45 (1 robots) | - | - | 7.1 |
| d350 | 24 | 0 | 27.96 | -13.86 (1 robots) | - | - | 6.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.39 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 120 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 7.9 a battle over the last 24 (first 24: 8.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:27:34 start prep
00:27:36 progress pushed to origin claude/pc-scalarr-range-progress (every 15 min)
00:31:05 prep exit=0 in 211 s
00:31:05 start livematch
00:31:05 watching livematch: 3 stop rule(s)
00:31:36 progress livematch: 12/248 (5%) battles, 1430/h, ETA 10 min, 0 failed, skips 7.7/battle (last 100), bb +0.17
00:44:54 livematch exit=0 in 828 s
00:44:54 start scan
00:44:54 watching scan: 4 stop rule(s)
00:55:37 scan exit=0 in 642 s
00:55:37 start read
00:55:39 read exit=0 in 2 s
00:55:39 start pr
00:55:46 pr exit=0 in 6 s
00:55:46 ALLDONE
```
