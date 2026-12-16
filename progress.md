# Queue pc-nearmiss: progress

Updated 2026-12-16 02:46:15 PC time (02:46 UTC), runner pid 98748.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1127 battles/h, about 0 min left (ends ~23:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.8, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 10.1 |
| bb | 124 | 0 | 83.93 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 726 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 713 h before this step started: check it is not stale

### scan

**3632 of 4032 battles** (90%), 0 failed. Running 3.0 h, 1376 battles/h, about 17 min left (ends ~03:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 14.2, last 100 11.8; engine disables 22.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 608 | 0 | 67.72 | - | - | - | 10.9 |
| aa | 605 | 0 | 67.67 | -0.05 (7 robots) | ±0.57 | -0.93 .. +0.83 | 10.7 |
| cp | 605 | 0 | 68.19 | +0.49 (7 robots) | ±0.86 | -0.83 .. +1.82 | 10.6 |
| tp | 604 | 0 | 68.08 | +0.38 (7 robots) | ±0.99 | -1.13 .. +1.90 | 11.1 |
| v3 | 605 | 0 | 67.35 | -0.34 (7 robots) | ±0.58 | -1.23 .. +0.54 | 11.0 |
| v15 | 605 | 0 | 67.29 | -0.41 (7 robots) | ±0.32 | -0.89 .. +0.08 | 10.9 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c -0.05 pts over 7 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3632 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.3 a battle over the last 24 (first 24: 19.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 400 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:29:15 start prep
23:29:18 progress pushed to origin claude/pc-nearmiss-progress (every 15 min)
23:33:02 prep exit=0 in 227 s
23:33:02 start livematch
23:33:02 watching livematch: 3 stop rule(s)
23:33:17 progress livematch: 1/248 (0%) battles, 256/h, ETA 58 min, 0 failed, skips 1.0/battle (last 100)
23:46:15 livematch exit=0 in 792 s
23:46:15 start scan
23:46:15 watching scan: 4 stop rule(s)
00:03:32 progress scan: 378/4032 (9%) battles, 1313/h, ETA 2.8 h, 0 failed, skips 10.6/battle (last 100), aa -1.14, cp -0.25, tp +0.10, v3 -0.20, v15 -0.65
00:33:47 progress scan: 976/4032 (24%) battles, 1190/h, ETA 2.6 h, 0 failed, skips 10.2/battle (last 100), aa -0.29, cp +0.28, tp +0.02, v3 -0.24, v15 -0.88
01:04:04 progress scan: 1587/4032 (39%) battles, 1212/h, ETA 2.0 h, 0 failed, skips 12.3/battle (last 100), aa -0.26, cp +0.42, tp +0.24, v3 -0.46, v15 -0.30
01:34:24 progress scan: 2166/4032 (54%) battles, 1140/h, ETA 1.6 h, 0 failed, skips 9.6/battle (last 100), aa -0.11, cp +0.46, tp +0.28, v3 -0.22, v15 -0.15
02:04:44 progress scan: 2712/4032 (67%) battles, 1074/h, ETA 1.2 h, 0 failed, skips 9.9/battle (last 100), aa -0.04, cp +0.46, tp +0.25, v3 -0.42, v15 -0.30
02:35:06 progress scan: 3409/4032 (85%) battles, 1378/h, ETA 27 min, 0 failed, skips 12.0/battle (last 100), aa -0.04, cp +0.44, tp +0.42, v3 -0.34, v15 -0.34
```
