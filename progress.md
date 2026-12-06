# Queue pc-sixref: progress

Updated 2026-12-06 04:58:42 PC time (04:58 UTC), runner pid 121652.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 0 min
- `scan` running
- `rank` pending
- `top` pending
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

**9973 of 9534 battles** (105%), 2 failed, 1446 read back from an earlier run. Running 12.5 h, 682 battles/h, about -39 min left (ends ~04:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.1 overall, first 100 7.6, last 100 11.5; engine disables 670.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1423 | 0 | 91.62 | - | - | - | 40.1 |
| bb | 1421 | 2 | 92.74 | +1.14 (765 robots) | ±0.37 | +0.58 .. +1.70 | 1.4 |
| dg | 1424 | 0 | 90.78 | -0.85 (768 robots) | ±0.36 | -1.40 .. -0.30 | 0.1 |
| sg | 1427 | 0 | 90.15 | -1.48 (767 robots) | ±0.43 | -2.14 .. -0.82 | 17.5 |
| ic | 1426 | 0 | 90.07 | -1.57 (768 robots) | ±0.41 | -2.20 .. -0.93 | 1.0 |
| ns | 1425 | 0 | 92.92 | +1.31 (767 robots) | ±0.36 | +0.76 .. +1.86 | 0.5 |
| ru | 1427 | 0 | 91.19 | -0.44 (768 robots) | ±0.35 | -0.97 .. +0.09 | 0.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 2 failed of 9973 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 41.4 a battle over the last 200 (first 200: 36.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave -439 battles unrun (about -39 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 285 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 341 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1443 h before this step started: check it is not stale

### Queue log (last lines)

```
21:34:31 progress scan: 4983/9534 (52%) battles, 658/h, ETA 6.9 h, 0 failed, skips 10.5/battle (last 100), bb +1.07, dg -0.82, sg -1.54, ic -1.81, ns +1.26, ru -0.46
22:04:55 progress scan: 5316/9534 (56%) battles, 654/h, ETA 6.4 h, 0 failed, skips 7.9/battle (last 100), bb +1.16, dg -0.79, sg -1.49, ic -1.87, ns +1.27, ru -0.48
22:34:58 progress scan: 5680/9534 (60%) battles, 728/h, ETA 5.3 h, 0 failed, skips 9.5/battle (last 100), bb +1.10, dg -0.83, sg -1.51, ic -1.85, ns +1.25, ru -0.45
23:05:13 progress scan: 6045/9534 (63%) battles, 722/h, ETA 4.8 h, 1 failed, skips 15.3/battle (last 100), bb +1.10, dg -0.87, sg -1.49, ic -1.76, ns +1.21, ru -0.48
23:35:26 progress scan: 6400/9534 (67%) battles, 706/h, ETA 4.4 h, 1 failed, skips 7.9/battle (last 100), bb +1.11, dg -0.85, sg -1.51, ic -1.71, ns +1.23, ru -0.40
00:05:41 progress scan: 6754/9534 (71%) battles, 708/h, ETA 3.9 h, 1 failed, skips 9.6/battle (last 100), bb +1.16, dg -0.80, sg -1.59, ic -1.73, ns +1.25, ru -0.46
00:35:50 progress scan: 7063/9534 (74%) battles, 616/h, ETA 4.0 h, 1 failed, skips 8.6/battle (last 100), bb +1.17, dg -0.78, sg -1.49, ic -1.61, ns +1.27, ru -0.41
01:06:01 progress scan: 7406/9534 (78%) battles, 682/h, ETA 3.1 h, 1 failed, skips 9.8/battle (last 100), bb +1.19, dg -0.77, sg -1.46, ic -1.64, ns +1.27, ru -0.39
01:36:14 progress scan: 7737/9534 (81%) battles, 660/h, ETA 2.7 h, 1 failed, skips 9.1/battle (last 100), bb +1.21, dg -0.76, sg -1.46, ic -1.54, ns +1.33, ru -0.39
02:06:25 progress scan: 8089/9534 (85%) battles, 702/h, ETA 2.1 h, 1 failed, skips 11.2/battle (last 100), bb +1.19, dg -0.78, sg -1.43, ic -1.48, ns +1.33, ru -0.38
02:36:41 progress scan: 8405/9534 (88%) battles, 628/h, ETA 1.8 h, 1 failed, skips 10.3/battle (last 100), bb +1.12, dg -0.86, sg -1.44, ic -1.56, ns +1.27, ru -0.43
03:06:51 progress scan: 8738/9534 (92%) battles, 664/h, ETA 1.2 h, 1 failed, skips 11.4/battle (last 100), bb +1.12, dg -0.89, sg -1.53, ic -1.56, ns +1.25, ru -0.45
03:37:01 progress scan: 9067/9534 (95%) battles, 650/h, ETA 43 min, 1 failed, skips 8.5/battle (last 100), bb +1.07, dg -0.96, sg -1.55, ic -1.60, ns +1.20, ru -0.50
04:07:17 progress scan: 9406/9534 (99%) battles, 672/h, ETA 11 min, 1 failed, skips 8.7/battle (last 100), bb +1.11, dg -0.88, sg -1.51, ic -1.56, ns +1.33, ru -0.46
04:37:31 progress scan: 9734/9534 (102%) battles, 654/h, ETA -18 min, 2 failed, skips 6.8/battle (last 100), bb +1.13, dg -0.87, sg -1.50, ic -1.55, ns +1.31, ru -0.47
```
