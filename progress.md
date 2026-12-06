# Queue pc-sixref: progress

Updated 2026-12-06 02:25:42 PC time (02:25 UTC), runner pid 121652.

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

**8295 of 9534 battles** (87%), 1 failed, 1446 read back from an earlier run. Running 9.9 h, 664 battles/h, about 1.9 h left (ends ~04:17 PC time). Last battle -0 min ago.
Skipped turns a battle: 9.0 overall, first 100 7.6, last 100 14.6; engine disables 525.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1154 | 0 | 91.70 | - | - | - | 40.0 |
| bb | 1184 | 1 | 92.79 | +1.11 (724 robots) | ±0.39 | +0.51 .. +1.71 | 1.3 |
| dg | 1191 | 0 | 90.89 | -0.81 (726 robots) | ±0.39 | -1.41 .. -0.21 | 0.1 |
| sg | 1190 | 0 | 90.29 | -1.42 (726 robots) | ±0.46 | -2.12 .. -0.72 | 17.6 |
| ic | 1192 | 0 | 90.18 | -1.51 (726 robots) | ±0.44 | -2.17 .. -0.84 | 1.0 |
| ns | 1191 | 0 | 92.95 | +1.25 (726 robots) | ±0.40 | +0.64 .. +1.86 | 0.5 |
| ru | 1193 | 0 | 91.32 | -0.39 (726 robots) | ±0.36 | -0.94 .. +0.15 | 0.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 1 failed of 8295 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 44.3 a battle over the last 200 (first 200: 36.8) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 1239 battles unrun (about 1.9 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 285 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 341 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1443 h before this step started: check it is not stale

### Queue log (last lines)

```
19:03:19 progress scan: 3262/9534 (34%) battles, 706/h, ETA 8.9 h, 0 failed, skips 8.3/battle (last 100), bb +0.71, dg -0.87, sg -1.59, ic -1.76, ns +0.80, ru -0.13
19:33:26 progress scan: 3621/9534 (38%) battles, 718/h, ETA 8.2 h, 0 failed, skips 9.6/battle (last 100), bb +0.85, dg -0.72, sg -1.67, ic -1.79, ns +1.00, ru -0.29
20:03:46 progress scan: 3963/9534 (42%) battles, 678/h, ETA 8.2 h, 0 failed, skips 10.5/battle (last 100), bb +1.00, dg -0.74, sg -1.64, ic -1.71, ns +1.13, ru -0.25
20:34:18 progress scan: 4304/9534 (45%) battles, 676/h, ETA 7.7 h, 0 failed, skips 6.3/battle (last 100), bb +1.01, dg -0.83, sg -1.52, ic -1.76, ns +1.16, ru -0.36
21:04:30 progress scan: 4651/9534 (49%) battles, 694/h, ETA 7.0 h, 0 failed, skips 8.2/battle (last 100), bb +1.00, dg -0.89, sg -1.55, ic -1.90, ns +1.18, ru -0.46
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
```
