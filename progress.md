# Queue pc-plan-screen: progress

Updated 2026-12-08 03:26:36 PC time (03:26 UTC), runner pid 134216.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 4 min
- `pilot` done, exit 0 in 17 min
- `learner` done, exit 0 in 1.4 h
- `field` done, exit 0 in 2.4 h
- `read` running
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed, 117 read back from an earlier run. Running 4 min, 104 battles/h, about 0 min left (ends ~23:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 7 5.4, last 7 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.03 | - | - | - | 10.8 |
| bb | 62 | 0 | 84.70 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 533 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 521 h before this step started: check it is not stale

### pilot

**480 of 480 battles** (100%), 0 failed. Running 17 min, 1647 battles/h, about 0 min left (ends ~23:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.4, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 84.62 | - | - | - | 11.6 |
| aa | 96 | 0 | 84.57 | -0.04 (24 robots) | ±1.32 | -2.06 .. +1.98 | 11.2 |
| pla | 96 | 0 | 84.41 | -0.19 (24 robots) | ±0.44 | -0.86 .. +0.49 | 11.9 |
| plb | 96 | 0 | 84.16 | -0.44 (24 robots) | ±0.61 | -1.37 .. +0.49 | 11.4 |
| plc | 96 | 0 | 83.38 | -1.22 (24 robots) | ±0.60 | -2.14 .. -0.30 | 11.4 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.04 pts over 24 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 480 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 96 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### learner

**2880 of 2880 battles** (100%), 0 failed. Running 1.4 h, 1310 battles/h, about 0 min left (ends ~00:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.6, last 100 10.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 84.76 | - | - | - | 11.4 |
| aa | 576 | 0 | 84.44 | -0.32 (24 robots) | ±0.70 | -1.39 .. +0.76 | 11.5 |
| pla | 576 | 0 | 84.34 | -0.26 (24 robots) | ±0.49 | -1.00 .. +0.49 | 11.5 |
| plb | 576 | 0 | 83.78 | -0.82 (24 robots) | ±0.42 | -1.46 .. -0.19 | 11.6 |
| plc | 576 | 0 | 83.26 | -1.34 (24 robots) | ±0.71 | -2.42 .. -0.26 | 11.5 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.32 pts over 24 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2880 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 11.4 a battle over the last 200 (first 200: 11.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### field

**6570 of 6570 battles** (100%), 0 failed. Running 2.4 h, 2344 battles/h, about 0 min left (ends ~03:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 25.9 overall, first 100 31.5, last 100 23.9; engine disables 1023.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1314 | 0 | 91.15 | - | - | - | 25.7 |
| aa | 1314 | 0 | 91.17 | +0.02 (219 robots) | ±0.20 | -0.29 .. +0.33 | 26.0 |
| pla | 1314 | 0 | 91.05 | -0.10 (219 robots) | ±0.18 | -0.38 .. +0.17 | 25.9 |
| plb | 1314 | 0 | 90.82 | -0.34 (219 robots) | ±0.21 | -0.66 .. -0.02 | 26.7 |
| plc | 1314 | 0 | 90.67 | -0.49 (219 robots) | ±0.19 | -0.79 .. -0.20 | 25.3 |

APS = mean difference over the robots read x 219 panel robots / 219 pairings.
A/A: aa - c +0.02 pts over 219 robots; 1% band ±0.32 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6570 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 22.7 a battle over the last 200 (first 200: 27.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:33:47 start learner
23:33:47 watching learner: 4 stop rule(s)
23:43:31 progress learner: 486/2880 (17%) battles, 2996/h, ETA 48 min, 0 failed, skips 11.9/battle (last 100), aa +0.52, pla -0.34, plb -0.82, plc -1.77
00:13:54 progress learner: 1728/2880 (60%) battles, 2454/h, ETA 28 min, 0 failed, skips 11.2/battle (last 100), aa -0.26, pla -0.17, plb -0.94, plc -1.32
00:44:17 progress learner: 2766/2880 (96%) battles, 2058/h, ETA 3 min, 0 failed, skips 10.8/battle (last 100), aa -0.31, pla -0.20, plb -0.87, plc -1.35
00:59:11 learner exit=0 in 5123 s
00:59:11 start field
00:59:11 watching field: 4 stop rule(s)
01:14:38 progress field: 822/6570 (13%) battles, 3192/h, ETA 1.8 h, 0 failed, skips 30.2/battle (last 100), aa -0.07, pla +0.19, plb -0.04, plc +0.16
01:45:02 progress field: 2252/6570 (34%) battles, 2828/h, ETA 1.5 h, 0 failed, skips 22.7/battle (last 100), aa -0.00, pla -0.08, plb -0.08, plc -0.27
02:15:16 progress field: 3648/6570 (56%) battles, 2770/h, ETA 1.1 h, 0 failed, skips 24.4/battle (last 100), aa -0.10, pla -0.16, plb -0.36, plc -0.44
02:45:24 progress field: 5019/6570 (76%) battles, 2728/h, ETA 34 min, 0 failed, skips 24.6/battle (last 100), aa -0.16, pla -0.09, plb -0.40, plc -0.49
03:15:32 progress field: 6283/6570 (96%) battles, 2510/h, ETA 7 min, 0 failed, skips 19.6/battle (last 100), aa +0.04, pla -0.10, plb -0.32, plc -0.48
03:24:27 field exit=0 in 8716 s
03:24:27 start read
```
