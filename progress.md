# Queue pc-aps-check3: progress

Updated 2026-12-09 07:55:30 PC time (07:55 UTC), runner pid 124988.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~04:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.3, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.88 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.33 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 562 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 549 h before this step started: check it is not stale

### census

**4554 of 7272 battles** (63%), 0 failed. Running 3.9 h, 1066 battles/h, about 2.5 h left (ends ~10:28 PC time). Last battle -0 min ago.
Skipped turns a battle: 36.2 overall, first 100 35.1, last 100 33.1; engine disables 1481.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1519 | 0 | 93.79 | - | - | - | 35.8 |
| aa | 1517 | 0 | 93.79 | -0.00 (1039 robots) | ±0.18 | -0.28 .. +0.27 | 36.8 |
| m | 1518 | 0 | 94.25 | +0.47 (1038 robots) | ±0.20 | +0.15 .. +0.78 | 35.9 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.00 pts over 1039 robots; 1% band ±0.30 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4554 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 37.7 a battle over the last 200 (first 200: 36.2) |
| `stall 30m` | halt | ok | last battle -0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.00 pts over 1039 robots, stop band ±0.35 |

Stopping now would leave 2718 battles unrun (about 2.5 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:51:56 progress pushed to origin claude/pc-aps-check3-progress (every 15 min)
03:53:40 prep exit=0 in 106 s
03:53:40 start livematch
03:53:40 watching livematch: 3 stop rule(s)
03:53:55 progress livematch: 2/124 (2%) battles, 475/h, ETA 15 min, 0 failed, skips 1.0/battle (last 100)
04:01:41 livematch exit=0 in 481 s
04:01:41 start census
04:01:41 watching census: 5 stop rule(s)
04:24:15 progress census: 529/7272 (7%) battles, 1409/h, ETA 4.8 h, 0 failed, skips 30.2/battle (last 100), aa +0.28, m +0.67
04:54:31 progress census: 1170/7272 (16%) battles, 1272/h, ETA 4.8 h, 0 failed, skips 33.9/battle (last 100), aa -0.06, m +0.55
05:24:51 progress census: 1801/7272 (25%) battles, 1258/h, ETA 4.3 h, 0 failed, skips 37.8/battle (last 100), aa -0.07, m +0.35
05:55:11 progress census: 2398/7272 (33%) battles, 1188/h, ETA 4.1 h, 0 failed, skips 30.8/battle (last 100), aa -0.02, m +0.38
06:25:28 progress census: 2979/7272 (41%) battles, 1144/h, ETA 3.8 h, 0 failed, skips 33.3/battle (last 100), aa +0.00, m +0.33
06:55:51 progress census: 3509/7272 (48%) battles, 1038/h, ETA 3.6 h, 0 failed, skips 33.0/battle (last 100), aa -0.02, m +0.36
07:26:12 progress census: 4036/7272 (56%) battles, 1032/h, ETA 3.1 h, 0 failed, skips 34.6/battle (last 100), aa -0.01, m +0.39
```
