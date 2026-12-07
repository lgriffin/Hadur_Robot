# Queue pc-transplant: progress

Updated 2026-12-07 11:27:01 PC time (11:27 UTC), runner pid 47456.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 1.1 h
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 969 battles/h, about 0 min left (ends ~07:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.6, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.72 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.02 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 518 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 505 h before this step started: check it is not stale

### pilot

**480 of 480 battles** (100%), 1 failed. Running 1.1 h, 8 battles/h, about 0 min left (ends ~08:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 13.9, last 100 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 80 | 0 | 71.98 | - | - | - | 13.4 |
| aa | 80 | 0 | 72.45 | +0.47 (40 robots) | ±1.11 | -1.23 .. +2.18 | 13.7 |
| hp | 80 | 0 | 71.75 | -0.47 (40 robots) | ±1.31 | -2.47 .. +1.54 | 15.1 |
| bm | 80 | 1 | 66.31 | -5.91 (40 robots) | ±3.94 | -11.94 .. +0.13 | 23.7 |
| mb | 80 | 0 | 62.27 | -9.94 (40 robots) | ±2.32 | -13.49 .. -6.39 | 12.8 |
| bb | 80 | 0 | 79.70 | +7.48 (40 robots) | ±2.44 | +3.75 .. +11.21 | 4.7 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.47 pts over 40 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 1 failed of 480 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 505 h before this step started: check it is not stale

### scan

**3855 of 12258 battles** (31%), 1 failed. Running 2.5 h, 1410 battles/h, about 6.0 h left (ends ~17:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.9 overall, first 100 28.7, last 100 30.2; engine disables 770.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 642 | 0 | 90.68 | - | - | - | 29.4 |
| aa | 642 | 0 | 90.90 | +0.21 (458 robots) | ±0.32 | -0.29 .. +0.71 | 29.3 |
| hp | 645 | 0 | 90.72 | -0.07 (458 robots) | ±0.29 | -0.50 .. +0.37 | 32.3 |
| bm | 643 | 0 | 89.74 | -1.05 (458 robots) | ±0.62 | -2.00 .. -0.10 | 34.5 |
| mb | 641 | 1 | 88.89 | -1.89 (457 robots) | ±0.57 | -2.77 .. -1.01 | 34.8 |
| bb | 642 | 0 | 92.06 | +1.28 (458 robots) | ±0.53 | +0.48 .. +2.09 | 1.1 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.
A/A: aa - c +0.21 pts over 458 robots; 1% band ±0.46 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 1 failed of 3855 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 29.5 a battle over the last 200 (first 200: 30.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8403 battles unrun (about 6.0 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 506 h before this step started: check it is not stale

### Queue log (last lines)

```
07:41:04 watching livematch: 3 stop rule(s)
07:41:46 progress livematch: 19/124 (15%) battles, 1617/h, ETA 4 min, 0 failed, skips 5.9/battle (last 100), bb +0.11
07:48:44 livematch exit=0 in 460 s
07:48:44 start pilot
07:48:44 watching pilot: 3 stop rule(s)
08:12:02 progress pilot: 394/480 (82%) battles, 1015/h, ETA 5 min, 0 failed, skips 14.5/battle (last 100), aa +0.29, hp -0.75, bm -6.51, mb -10.54, bb +7.21
08:42:14 progress pilot: 477/480 (99%) battles, 166/h, ETA 1 min, 0 failed, skips 13.4/battle (last 100), aa +0.47, hp -0.47, bm -5.91, mb -9.87, bb +7.44
08:56:18 pilot exit=0 in 4054 s
08:56:18 start scan
08:56:18 watching scan: 4 stop rule(s)
09:12:30 progress scan: 484/12258 (4%) battles, 1795/h, ETA 6.6 h, 0 failed, skips 27.8/battle (last 100), aa +0.57, hp -0.56, bm -0.80, mb -1.55, bb +0.64
09:42:52 progress scan: 1299/12258 (11%) battles, 1614/h, ETA 6.8 h, 0 failed, skips 25.1/battle (last 100), aa +0.20, hp -0.25, bm -1.19, mb -1.81, bb +1.15
10:13:09 progress scan: 2078/12258 (17%) battles, 1546/h, ETA 6.6 h, 0 failed, skips 21.2/battle (last 100), aa +0.30, hp -0.07, bm -1.01, mb -1.86, bb +1.29
10:43:31 progress scan: 2812/12258 (23%) battles, 1452/h, ETA 6.5 h, 0 failed, skips 24.4/battle (last 100), aa +0.15, hp +0.00, bm -0.93, mb -1.78, bb +1.33
11:13:52 progress scan: 3558/12258 (29%) battles, 1472/h, ETA 5.9 h, 1 failed, skips 25.5/battle (last 100), aa +0.17, hp -0.01, bm -1.02, mb -1.98, bb +1.19
```
