# Queue pc-pairing-2: progress

Updated 2026-12-17 03:24:01 PC time (03:24 UTC), runner pid 174624.

- `prep` done, exit 0 in 12 min
- `livematch` done, exit 0 in 23 min
- `pilot` done, exit 0 in 22 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 23 min, 635 battles/h, about 0 min left (ends ~00:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.8 overall, first 100 24.3, last 100 38.3; engine disables 42.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.29 | - | - | - | 50.3 |
| bb | 124 | 0 | 83.42 | +0.36 (31 robots) | ±0.06 | +0.28 .. +0.44 | 5.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 750 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 737 h before this step started: check it is not stale

### pilot

**96 of 96 battles** (100%), 0 failed. Running 22 min, 258 battles/h, about 0 min left (ends ~00:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 40.4 overall, first 96 40.4, last 96 40.4; engine disables 14.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 72.96 | - | - | - | 45.1 |
| aa | 16 | 0 | 70.59 | -2.37 (8 robots) | ±4.73 | -9.61 .. +4.87 | 24.6 |
| bm | 16 | 0 | 72.69 | +0.92 (8 robots) | ±5.51 | -7.51 .. +9.35 | 49.3 |
| bp | 16 | 0 | 75.40 | +3.63 (8 robots) | ±5.55 | -4.87 .. +12.13 | 29.8 |
| bq | 16 | 0 | 78.50 | +6.73 (8 robots) | ±6.05 | -2.54 .. +15.99 | 88.6 |
| bb | 16 | 0 | 82.85 | +11.07 (8 robots) | ±4.92 | +3.55 .. +18.60 | 4.9 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -2.37 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 737 h before this step started: check it is not stale

### scan

**2080 of 2088 battles** (100%), 0 failed. Running 2.8 h, 684 battles/h, about 1 min left (ends ~03:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 30.4 overall, first 100 15.9, last 100 21.7; engine disables 121.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 347 | 0 | 75.30 | - | - | - | 18.1 |
| aa | 347 | 0 | 74.50 | -0.80 (29 robots) | ±0.90 | -2.17 .. +0.57 | 18.3 |
| bm | 346 | 0 | 73.29 | -1.61 (29 robots) | ±2.61 | -5.60 .. +2.38 | 34.7 |
| bp | 345 | 0 | 75.22 | +0.32 (29 robots) | ±2.18 | -3.02 .. +3.66 | 32.2 |
| bq | 347 | 0 | 79.75 | +4.85 (29 robots) | ±2.40 | +1.18 .. +8.52 | 69.7 |
| bb | 348 | 0 | 81.89 | +6.99 (29 robots) | ±1.64 | +4.47 .. +9.50 | 9.7 |

APS = mean difference over the robots read x 29 panel robots / 29 pairings.
A/A: aa - c -0.80 pts over 29 robots; 1% band ±0.63 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2080 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 16.3 a battle over the last 200 (first 200: 19.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 738 h before this step started: check it is not stale

### Queue log (last lines)

```
23:48:07 watching livematch: 3 stop rule(s)
23:48:41 progress livematch: 0/248 (0%) battles, 0 failed
00:11:32 livematch exit=0 in 1405 s
00:11:32 start pilot
00:11:32 watching pilot: 3 stop rule(s)
00:18:56 progress pilot: 70/96 (73%) battles, 569/h, ETA 3 min, 0 failed, skips 44.9/battle (last 100), aa -2.08, bm +0.34, bp +2.32, bq +5.49, bb +12.34
00:33:52 pilot exit=0 in 1339 s
00:33:52 start scan
00:33:52 watching scan: 4 stop rule(s)
00:49:16 progress scan: 197/2088 (9%) battles, 770/h, ETA 2.5 h, 0 failed, skips 24.3/battle (last 100), aa +0.94, bm -2.18, bp +1.21, bq +2.90, bb +7.62
01:19:32 progress scan: 555/2088 (27%) battles, 710/h, ETA 2.2 h, 0 failed, skips 35.0/battle (last 100), aa -0.21, bm -2.70, bp -0.20, bq +3.93, bb +6.53
01:49:53 progress scan: 892/2088 (43%) battles, 664/h, ETA 1.8 h, 0 failed, skips 30.7/battle (last 100), aa -0.82, bm -2.07, bp -0.43, bq +3.94, bb +6.61
02:20:13 progress scan: 1250/2088 (60%) battles, 702/h, ETA 1.2 h, 0 failed, skips 22.5/battle (last 100), aa -0.80, bm -1.95, bp +0.03, bq +4.22, bb +6.73
02:50:36 progress scan: 1699/2088 (81%) battles, 890/h, ETA 26 min, 0 failed, skips 19.6/battle (last 100), aa -0.82, bm -1.80, bp +0.24, bq +4.57, bb +6.82
03:20:59 progress scan: 2066/2088 (99%) battles, 722/h, ETA 2 min, 0 failed, skips 21.3/battle (last 100), aa -0.78, bm -1.62, bp +0.30, bq +4.84, bb +6.98
```
