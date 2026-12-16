# Queue pc-pairing: progress

Updated 2026-12-16 19:01:39 PC time (19:01 UTC), runner pid 190300.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `pilot` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 966 battles/h, about 0 min left (ends ~16:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 3.6, last 100 6.1; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.03 | - | - | - | 13.9 |
| bb | 124 | 0 | 83.64 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.47 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 742 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 729 h before this step started: check it is not stale

### pilot

**96 of 96 battles** (100%), 0 failed. Running 15 min, 380 battles/h, about 0 min left (ends ~16:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.7 overall, first 96 26.7, last 96 26.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 77.16 | - | - | - | 20.0 |
| aa | 16 | 0 | 78.65 | +1.49 (8 robots) | ±1.98 | -1.55 .. +4.52 | 15.4 |
| bm | 16 | 0 | 66.44 | -11.47 (8 robots) | ±10.69 | -27.82 .. +4.89 | 28.2 |
| bp | 16 | 0 | 71.96 | -5.95 (8 robots) | ±9.14 | -19.94 .. +8.04 | 27.9 |
| bq | 16 | 0 | 73.54 | -4.36 (8 robots) | ±10.54 | -20.49 .. +11.77 | 50.6 |
| bb | 16 | 0 | 82.33 | +4.43 (8 robots) | ±5.64 | -4.21 .. +13.06 | 18.1 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c +1.49 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 729 h before this step started: check it is not stale

### scan

**2087 of 2088 battles** (100%), 0 failed. Running 2.8 h, 464 battles/h, about 0 min left (ends ~19:01 PC time). Last battle 3 min ago.
Skipped turns a battle: 28.5 overall, first 100 18.2, last 100 42.3; engine disables 88.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 348 | 0 | 74.25 | - | - | - | 22.1 |
| aa | 347 | 0 | 74.79 | +0.53 (29 robots) | ±0.53 | -0.28 .. +1.35 | 20.8 |
| bm | 348 | 0 | 66.82 | -7.70 (29 robots) | ±4.78 | -15.02 .. -0.38 | 35.2 |
| bp | 348 | 0 | 69.93 | -4.59 (29 robots) | ±4.52 | -11.51 .. +2.32 | 34.4 |
| bq | 348 | 0 | 72.81 | -1.71 (29 robots) | ±4.67 | -8.86 .. +5.44 | 46.7 |
| bb | 348 | 0 | 81.35 | +6.83 (29 robots) | ±1.77 | +4.13 .. +9.54 | 11.9 |

APS = mean difference over the robots read x 29 panel robots / 29 pairings.
A/A: aa - c +0.53 pts over 29 robots; 1% band ±0.63 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2087 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 25.8 a battle over the last 200 (first 200: 17.9) |
| `stall 30m` | halt | ok | last battle 3 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 730 h before this step started: check it is not stale

### Queue log (last lines)

```
15:45:57 start livematch
15:45:57 watching livematch: 3 stop rule(s)
15:46:28 progress livematch: 12/248 (5%) battles, 1429/h, ETA 10 min, 0 failed, skips 1.9/battle (last 100), bb +0.20
16:01:21 livematch exit=0 in 923 s
16:01:21 start pilot
16:01:21 watching pilot: 3 stop rule(s)
16:16:30 pilot exit=0 in 908 s
16:16:30 start scan
16:16:30 watching scan: 4 stop rule(s)
16:16:44 progress scan: 0/2088 (0%) battles, 0 failed
16:47:06 progress scan: 463/2088 (22%) battles, 906/h, ETA 1.8 h, 0 failed, skips 24.7/battle (last 100), aa +0.08, bm -7.16, bp -4.45, bq -1.01, bb +7.04
17:17:28 progress scan: 867/2088 (42%) battles, 798/h, ETA 1.5 h, 0 failed, skips 24.0/battle (last 100), aa +0.61, bm -7.67, bp -4.27, bq -1.01, bb +6.83
17:47:52 progress scan: 1248/2088 (60%) battles, 754/h, ETA 1.1 h, 0 failed, skips 22.3/battle (last 100), aa +0.97, bm -7.89, bp -4.52, bq -1.37, bb +6.76
18:18:17 progress scan: 1698/2088 (81%) battles, 886/h, ETA 26 min, 0 failed, skips 24.2/battle (last 100), aa +0.92, bm -7.68, bp -4.58, bq -1.55, bb +6.77
18:48:36 progress scan: 2021/2088 (97%) battles, 636/h, ETA 6 min, 0 failed, skips 56.7/battle (last 100), aa +0.61, bm -7.74, bp -4.61, bq -1.72, bb +6.75
```
