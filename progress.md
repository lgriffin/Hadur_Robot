# Queue pc-cover-pk: progress

Updated 2026-12-15 10:48:09 PC time (10:48 UTC), runner pid 160084.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 20 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1105 battles/h, about 0 min left (ends ~10:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.0, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.72 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.98 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 713 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 700 h before this step started: check it is not stale

### scan

**480 of 480 battles** (100%), 0 failed. Running 20 min, 1414 battles/h, about 0 min left (ends ~10:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.5 overall, first 100 11.1, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 120 | 0 | 67.46 | - | - | - | 10.6 |
| aa | 120 | 0 | 66.74 | -0.72 (5 robots) | ±0.61 | -1.65 .. +0.22 | 10.2 |
| cp | 120 | 0 | 69.05 | +1.95 (5 robots) | ±1.24 | +0.04 .. +3.85 | 10.6 |
| pk | 120 | 0 | 67.65 | +0.55 (5 robots) | ±0.87 | -0.78 .. +1.89 | 10.5 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c -0.72 pts over 5 robots; 1% band ±1.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 480 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 12.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:11:53 progress pushed to origin claude/pc-cover-pk-progress (every 15 min)
10:14:09 prep exit=0 in 138 s
10:14:09 start livematch
10:14:09 watching livematch: 3 stop rule(s)
10:14:52 progress livematch: 27/248 (11%) battles, 2298/h, ETA 6 min, 0 failed, skips 7.8/battle (last 100), bb +0.26
10:27:38 livematch exit=0 in 808 s
10:27:38 start scan
10:27:38 watching scan: 4 stop rule(s)
10:45:08 progress scan: 460/480 (96%) battles, 1576/h, ETA 1 min, 0 failed, skips 10.4/battle (last 100), aa -0.57, cp +2.01, pk +0.58
10:48:00 scan exit=0 in 1222 s
10:48:00 start read
10:48:02 read exit=0 in 1 s
10:48:02 start pr
10:48:09 pr exit=0 in 7 s
10:48:09 ALLDONE
```
