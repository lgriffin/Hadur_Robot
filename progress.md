# Queue pc-pairing: progress

Updated 2026-12-16 18:31:28 PC time (18:31 UTC), runner pid 190300.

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

**1854 of 2088 battles** (89%), 0 failed. Running 2.2 h, 840 battles/h, about 17 min left (ends ~18:48 PC time). Last battle -0 min ago.
Skipped turns a battle: 26.1 overall, first 100 18.2, last 100 40.4; engine disables 34.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 308 | 0 | 74.18 | - | - | - | 18.9 |
| aa | 309 | 0 | 75.05 | +0.87 (29 robots) | ±0.70 | -0.20 .. +1.94 | 18.8 |
| bm | 310 | 0 | 66.92 | -7.70 (29 robots) | ±4.77 | -15.00 .. -0.39 | 30.1 |
| bp | 310 | 0 | 70.05 | -4.57 (29 robots) | ±4.50 | -11.45 .. +2.31 | 31.6 |
| bq | 307 | 0 | 73.09 | -1.52 (29 robots) | ±4.68 | -8.69 .. +5.65 | 44.5 |
| bb | 310 | 0 | 81.51 | +6.89 (29 robots) | ±1.77 | +4.18 .. +9.60 | 12.7 |

APS = mean difference over the robots read x 29 panel robots / 29 pairings.
A/A: aa - c +0.87 pts over 29 robots; 1% band ±0.66 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1854 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 19.9 a battle over the last 200 (first 200: 17.9) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 234 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 730 h before this step started: check it is not stale

### Queue log (last lines)

```
15:45:57 prep exit=0 in 91 s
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
```
