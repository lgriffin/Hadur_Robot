# Queue pc-sixref: progress

Updated 2026-12-06 05:45:07 PC time (05:45 UTC), runner pid 121652.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 0 min
- `scan` done, exit 0 in 12.8 h
- `rank` done, exit 0 in 0 min
- `top` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed, 124 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.07 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.72 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.48 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun; every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 479 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

### scan

**10173 of 9534 battles** (107%), 2 failed, 1446 read back from an earlier run. Running 12.8 h, 662 battles/h, about -58 min left (ends ~04:19 PC time). Last battle 1 min ago.
Skipped turns a battle: 9.1 overall, first 100 7.6, last 100 9.2; engine disables 686.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1453 | 0 | 91.61 | - | - | - | 40.0 |
| bb | 1451 | 2 | 92.72 | +1.13 (765 robots) | ±0.37 | +0.57 .. +1.70 | 1.4 |
| dg | 1454 | 0 | 90.77 | -0.85 (768 robots) | ±0.36 | -1.40 .. -0.30 | 0.1 |
| sg | 1454 | 0 | 90.17 | -1.45 (767 robots) | ±0.43 | -2.11 .. -0.79 | 17.6 |
| ic | 1454 | 0 | 90.06 | -1.56 (768 robots) | ±0.41 | -2.19 .. -0.93 | 1.0 |
| ns | 1453 | 0 | 92.91 | +1.31 (767 robots) | ±0.36 | +0.76 .. +1.86 | 0.5 |
| ru | 1454 | 0 | 91.19 | -0.43 (768 robots) | ±0.34 | -0.96 .. +0.10 | 0.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 2 failed of 10173 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 40.4 a battle over the last 200 (first 200: 36.8) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave -639 battles unrun (about -58 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 285 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 341 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1443 h before this step started: check it is not stale

### top

**797 of 1120 battles** (71%), 0 failed. Running 28 min, 1707 battles/h, about 11 min left (ends ~05:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 4.1 overall, first 100 4.7, last 100 4.1; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 114 | 0 | 73.91 | - | - | - | 12.3 |
| bb | 114 | 0 | 83.13 | +9.97 (39 robots) | ±1.72 | +7.35 .. +12.60 | 1.6 |
| dg | 115 | 0 | 77.15 | +4.13 (39 robots) | ±1.58 | +1.70 .. +6.55 | 0.1 |
| sg | 111 | 0 | 72.84 | -0.16 (39 robots) | ±3.66 | -5.76 .. +5.45 | 13.9 |
| ic | 115 | 0 | 77.71 | +4.79 (39 robots) | ±2.37 | +1.17 .. +8.42 | 0.6 |
| ns | 112 | 0 | 84.19 | +10.28 (39 robots) | ±1.75 | +7.60 .. +12.96 | 0.4 |
| ru | 116 | 0 | 77.20 | +4.27 (39 robots) | ±2.70 | +0.14 .. +8.41 | 0.0 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 797 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 12.1 a battle over the last 100 (first 100: 12.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 323 battles unrun (about 11 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/hadur117.Hadur_3.25.1.jar was built 13 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 479 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 298 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 354 h before this step started: check it is not stale

> warning: arm ic's jar opponents/frst.Incognito_1.1.jar was built 15 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1456 h before this step started: check it is not stale

> warning: arm ru's jar opponents/rival.jar was built 15 h before this step started: check it is not stale

### Queue log (last lines)

```
01:06:01 progress scan: 7406/9534 (78%) battles, 682/h, ETA 3.1 h, 1 failed, skips 9.8/battle (last 100), bb +1.19, dg -0.77, sg -1.46, ic -1.64, ns +1.27, ru -0.39
01:36:14 progress scan: 7737/9534 (81%) battles, 660/h, ETA 2.7 h, 1 failed, skips 9.1/battle (last 100), bb +1.21, dg -0.76, sg -1.46, ic -1.54, ns +1.33, ru -0.39
02:06:25 progress scan: 8089/9534 (85%) battles, 702/h, ETA 2.1 h, 1 failed, skips 11.2/battle (last 100), bb +1.19, dg -0.78, sg -1.43, ic -1.48, ns +1.33, ru -0.38
02:36:41 progress scan: 8405/9534 (88%) battles, 628/h, ETA 1.8 h, 1 failed, skips 10.3/battle (last 100), bb +1.12, dg -0.86, sg -1.44, ic -1.56, ns +1.27, ru -0.43
03:06:51 progress scan: 8738/9534 (92%) battles, 664/h, ETA 1.2 h, 1 failed, skips 11.4/battle (last 100), bb +1.12, dg -0.89, sg -1.53, ic -1.56, ns +1.25, ru -0.45
03:37:01 progress scan: 9067/9534 (95%) battles, 650/h, ETA 43 min, 1 failed, skips 8.5/battle (last 100), bb +1.07, dg -0.96, sg -1.55, ic -1.60, ns +1.20, ru -0.50
04:07:17 progress scan: 9406/9534 (99%) battles, 672/h, ETA 11 min, 1 failed, skips 8.7/battle (last 100), bb +1.11, dg -0.88, sg -1.51, ic -1.56, ns +1.33, ru -0.46
04:37:31 progress scan: 9734/9534 (102%) battles, 654/h, ETA -18 min, 2 failed, skips 6.8/battle (last 100), bb +1.13, dg -0.87, sg -1.50, ic -1.55, ns +1.31, ru -0.47
05:07:47 progress scan: 10074/9534 (106%) battles, 676/h, ETA -48 min, 2 failed, skips 8.7/battle (last 100), bb +1.12, dg -0.85, sg -1.48, ic -1.56, ns +1.31, ru -0.45
05:17:05 scan exit=0 in 45961 s
05:17:05 start rank
05:17:06 rank exit=0 in 0 s
05:17:06 start top
05:17:06 watching top: 4 stop rule(s)
05:38:03 progress top: 642/1120 (57%) battles, 1840/h, ETA 16 min, 0 failed, skips 3.8/battle (last 100), bb +10.11, dg +3.54, sg -0.40, ic +4.63, ns +10.36, ru +4.13
```
