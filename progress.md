# Queue pc-transplant: progress

Updated 2026-12-07 18:15:17 PC time (18:15 UTC), runner pid 47456.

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

**11995 of 12258 battles** (98%), 9 failed. Running 9.3 h, 1180 battles/h, about 13 min left (ends ~18:28 PC time). Last battle -0 min ago.
Skipped turns a battle: 23.9 overall, first 100 28.7, last 100 31.1; engine disables 2350.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2000 | 0 | 90.69 | - | - | - | 26.8 |
| aa | 1997 | 0 | 90.86 | +0.17 (681 robots) | ±0.17 | -0.10 .. +0.43 | 25.9 |
| hp | 2000 | 0 | 90.75 | -0.03 (681 robots) | ±0.14 | -0.24 .. +0.19 | 27.9 |
| bm | 1999 | 2 | 89.51 | -1.30 (680 robots) | ±0.47 | -2.02 .. -0.58 | 31.8 |
| mb | 2001 | 3 | 89.02 | -1.76 (681 robots) | ±0.39 | -2.36 .. -1.16 | 30.1 |
| bb | 1998 | 4 | 92.10 | +1.34 (680 robots) | ±0.38 | +0.75 .. +1.92 | 0.9 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.
A/A: aa - c +0.17 pts over 681 robots; 1% band ±0.26 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 9 failed of 11995 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 38.8 a battle over the last 200 (first 200: 30.5) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 263 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 506 h before this step started: check it is not stale

### Queue log (last lines)

```
10:43:31 progress scan: 2812/12258 (23%) battles, 1452/h, ETA 6.5 h, 0 failed, skips 24.4/battle (last 100), aa +0.15, hp +0.00, bm -0.93, mb -1.78, bb +1.33
11:13:52 progress scan: 3558/12258 (29%) battles, 1472/h, ETA 5.9 h, 1 failed, skips 25.5/battle (last 100), aa +0.17, hp -0.01, bm -1.02, mb -1.98, bb +1.19
11:44:11 progress scan: 4256/12258 (35%) battles, 1386/h, ETA 5.8 h, 1 failed, skips 28.0/battle (last 100), aa +0.28, hp -0.06, bm -1.07, mb -1.89, bb +1.21
12:14:18 progress scan: 4939/12258 (40%) battles, 1360/h, ETA 5.4 h, 1 failed, skips 26.6/battle (last 100), aa +0.18, hp -0.02, bm -1.14, mb -1.91, bb +1.20
12:44:29 progress scan: 5582/12258 (46%) battles, 1280/h, ETA 5.2 h, 1 failed, skips 23.8/battle (last 100), aa +0.24, hp -0.04, bm -1.23, mb -1.99, bb +1.25
13:14:41 progress scan: 6226/12258 (51%) battles, 1278/h, ETA 4.7 h, 2 failed, skips 27.1/battle (last 100), aa +0.19, hp +0.01, bm -1.13, mb -1.82, bb +1.32
13:44:51 progress scan: 6844/12258 (56%) battles, 1230/h, ETA 4.4 h, 3 failed, skips 19.6/battle (last 100), aa +0.22, hp -0.02, bm -1.25, mb -1.75, bb +1.28
14:15:07 progress scan: 7421/12258 (61%) battles, 1146/h, ETA 4.2 h, 4 failed, skips 12.4/battle (last 100), aa +0.28, hp -0.05, bm -1.25, mb -1.76, bb +1.34
14:45:19 progress scan: 7982/12258 (65%) battles, 1118/h, ETA 3.8 h, 5 failed, skips 15.0/battle (last 100), aa +0.22, hp -0.05, bm -1.33, mb -1.74, bb +1.28
15:15:34 progress scan: 8570/12258 (70%) battles, 1176/h, ETA 3.1 h, 5 failed, skips 9.0/battle (last 100), aa +0.18, hp +0.02, bm -1.30, mb -1.62, bb +1.31
15:45:46 progress scan: 9124/12258 (74%) battles, 1096/h, ETA 2.9 h, 5 failed, skips 16.4/battle (last 100), aa +0.20, hp +0.03, bm -1.31, mb -1.65, bb +1.29
16:16:04 progress scan: 9692/12258 (79%) battles, 1130/h, ETA 2.3 h, 7 failed, skips 11.0/battle (last 100), aa +0.17, hp -0.02, bm -1.30, mb -1.67, bb +1.30
16:46:21 progress scan: 10255/12258 (84%) battles, 1120/h, ETA 1.8 h, 7 failed, skips 24.6/battle (last 100), aa +0.13, hp -0.01, bm -1.25, mb -1.70, bb +1.36
17:16:40 progress scan: 10815/12258 (88%) battles, 1110/h, ETA 1.3 h, 8 failed, skips 25.8/battle (last 100), aa +0.15, hp -0.04, bm -1.29, mb -1.70, bb +1.32
17:46:59 progress scan: 11434/12258 (93%) battles, 1226/h, ETA 40 min, 9 failed, skips 30.0/battle (last 100), aa +0.16, hp -0.04, bm -1.30, mb -1.73, bb +1.30
```
