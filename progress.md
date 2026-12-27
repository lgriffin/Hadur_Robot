# Queue pc-matrix: progress

Updated 2026-12-27 18:41:28 PC time (18:41 UTC), runner pid 48388.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 17 min
- `pool` done, exit 0 in 2.2 h
- `leaders` done, exit 0 in 50 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 17 min, 891 battles/h, about 0 min left (ends ~15:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.4, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.16 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.51 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1006 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 993 h before this step started: check it is not stale

### pool

**2808 of 2808 battles** (100%), 0 failed. Running 2.2 h, 1136 battles/h, about 0 min left (ends ~17:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.8 overall, first 100 18.8, last 100 13.4; engine disables 84.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 312 | 0 | 83.80 | - | - | - | 16.8 |
| aa | 312 | 0 | 83.62 | -0.18 (52 robots) | ±0.48 | -0.92 .. +0.56 | 16.4 |
| p1 | 312 | 0 | 83.41 | -0.30 (52 robots) | ±0.76 | -1.45 .. +0.86 | 15.9 |
| p2 | 312 | 0 | 80.61 | -3.10 (52 robots) | ±0.87 | -4.44 .. -1.76 | 15.5 |
| p3 | 312 | 0 | 81.57 | -2.14 (52 robots) | ±0.81 | -3.37 .. -0.91 | 15.8 |
| p4 | 312 | 0 | 83.89 | +0.18 (52 robots) | ±0.40 | -0.43 .. +0.80 | 16.3 |
| p5 | 312 | 0 | 83.40 | -0.31 (52 robots) | ±0.74 | -1.44 .. +0.83 | 15.4 |
| p6 | 312 | 0 | 80.68 | -3.03 (52 robots) | ±0.97 | -4.51 .. -1.55 | 15.1 |
| p7 | 312 | 0 | 81.93 | -1.77 (52 robots) | ±0.73 | -2.90 .. -0.65 | 15.5 |

APS = mean difference over the robots read x 52 panel robots / 52 pairings.
A/A: aa - c -0.18 pts over 52 robots; 1% band ±0.66 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2808 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 16.5) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### leaders

**360 of 360 battles** (100%), 0 failed. Running 50 min, 316 battles/h, about 0 min left (ends ~18:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.3 overall, first 100 11.6, last 100 12.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 40 | 0 | 59.88 | - | - | - | 11.9 |
| aa | 40 | 0 | 59.62 | -0.26 (5 robots) | ±1.06 | -1.88 .. +1.37 | 11.9 |
| p1 | 40 | 0 | 61.23 | +1.48 (5 robots) | ±3.51 | -3.89 .. +6.85 | 12.2 |
| p2 | 40 | 0 | 60.59 | +0.83 (5 robots) | ±2.49 | -2.98 .. +4.65 | 11.9 |
| p3 | 40 | 0 | 62.71 | +2.96 (5 robots) | ±2.82 | -1.36 .. +7.27 | 12.3 |
| p4 | 40 | 0 | 60.55 | +0.80 (5 robots) | ±0.36 | +0.25 .. +1.35 | 12.3 |
| p5 | 40 | 0 | 61.73 | +1.98 (5 robots) | ±2.74 | -2.22 .. +6.17 | 13.1 |
| p6 | 40 | 0 | 59.66 | -0.09 (5 robots) | ±1.75 | -2.78 .. +2.59 | 12.2 |
| p7 | 40 | 0 | 61.41 | +1.66 (5 robots) | ±2.61 | -2.33 .. +5.64 | 12.8 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c -0.26 pts over 5 robots; 1% band ±1.85 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 360 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.0 a battle over the last 24 (first 24: 11.9) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:55:28 progress pool: 351/2808 (12%) battles, 1476/h, ETA 1.7 h, 0 failed, skips 15.8/battle (last 100), aa -1.72, p1 -1.94, p2 -1.56, p3 -1.25, p4 +0.14, p5 -1.56, p6 -2.94, p7 -2.11
16:25:44 progress pool: 1046/2808 (37%) battles, 1380/h, ETA 1.3 h, 0 failed, skips 17.2/battle (last 100), aa -0.37, p1 -0.23, p2 -2.48, p3 -1.84, p4 +0.59, p5 -0.45, p6 -3.13, p7 -1.75
16:56:01 progress pool: 1610/2808 (57%) battles, 1112/h, ETA 1.1 h, 0 failed, skips 15.0/battle (last 100), aa -0.53, p1 -0.14, p2 -2.96, p3 -1.80, p4 +0.44, p5 -0.28, p6 -2.70, p7 -1.95
17:26:19 progress pool: 2355/2808 (84%) battles, 1474/h, ETA 18 min, 0 failed, skips 16.2/battle (last 100), aa -0.11, p1 -0.13, p2 -2.98, p3 -2.18, p4 +0.20, p5 -0.28, p6 -2.87, p7 -1.84
17:51:19 pool exit=0 in 7807 s
17:51:19 start leaders
17:51:19 watching leaders: 4 stop rule(s)
17:56:35 progress leaders: 49/360 (14%) battles, 558/h, ETA 33 min, 0 failed, skips 11.5/battle (last 100), aa +7.30, p1 +1.42, p2 +8.07, p3 +6.34, p4 +0.25, p5 +3.27, p6 +4.69, p7 -0.98
18:26:48 progress leaders: 328/360 (91%) battles, 554/h, ETA 3 min, 0 failed, skips 12.5/battle (last 100), aa -0.85, p1 +1.30, p2 +0.68, p3 +2.88, p4 +0.98, p5 +1.87, p6 -0.14, p7 +1.43
18:41:21 leaders exit=0 in 3002 s
18:41:21 start read
18:41:22 read exit=0 in 0 s
18:41:22 start pr
18:41:28 pr exit=0 in 5 s
18:41:28 ALLDONE
```
