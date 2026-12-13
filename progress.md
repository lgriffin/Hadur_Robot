# Queue pc-sample-r3: progress

Updated 2026-12-13 16:56:12 PC time (16:56 UTC), runner pid 64884.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 24 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1088 battles/h, about 0 min left (ends ~16:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.52 | - | - | - | 11.4 |
| bb | 124 | 0 | 84.22 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 671 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 658 h before this step started: check it is not stale

### scan

**216 of 216 battles** (100%), 0 failed. Running 24 min, 550 battles/h, about 0 min left (ends ~16:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.0 overall, first 100 8.5, last 100 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 42.29 | - | - | - | 8.1 |
| aa | 72 | 0 | 41.72 | -0.57 (3 robots) | ±2.13 | -3.83 .. +2.70 | 8.1 |
| sr | 72 | 0 | 41.25 | -0.76 (3 robots) | ±0.50 | -1.52 .. -0.00 | 7.9 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -0.57 pts over 3 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 7.6 a battle over the last 24 (first 24: 8.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:17:03 progress pushed to origin claude/pc-sample-r3-progress (every 15 min)
16:18:50 prep exit=0 in 109 s
16:18:50 start livematch
16:18:50 watching livematch: 3 stop rule(s)
16:19:01 progress livematch: 0/248 (0%) battles, 0 failed
16:32:31 livematch exit=0 in 820 s
16:32:31 start scan
16:32:31 watching scan: 4 stop rule(s)
16:49:15 progress scan: 167/216 (77%) battles, 598/h, ETA 5 min, 0 failed, skips 7.6/battle (last 100), aa -0.70, sr -0.79
16:56:04 scan exit=0 in 1412 s
16:56:04 start read
16:56:05 read exit=0 in 1 s
16:56:05 start pr
16:56:12 pr exit=0 in 7 s
16:56:12 ALLDONE
```
