# Queue pc-sixref: progress

Updated 2026-12-05 20:18:06 PC time (20:18 UTC), runner pid 121652.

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

**4125 of 9534 battles** (43%), 0 failed, 1446 read back from an earlier run. Running 3.8 h, 672 battles/h, about 8.0 h left (ends ~04:20 PC time). Last battle -0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.6, last 100 8.2; engine disables 191.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 511 | 0 | 92.32 | - | - | - | 37.9 |
| bb | 601 | 0 | 93.21 | +1.01 (447 robots) | ±0.50 | +0.25 .. +1.78 | 1.3 |
| dg | 599 | 0 | 91.38 | -0.80 (447 robots) | ±0.50 | -1.57 .. -0.03 | 0.1 |
| sg | 608 | 0 | 90.71 | -1.63 (449 robots) | ±0.58 | -2.51 .. -0.75 | 17.4 |
| ic | 603 | 0 | 90.41 | -1.75 (448 robots) | ±0.55 | -2.60 .. -0.91 | 1.0 |
| ns | 598 | 0 | 93.39 | +1.16 (446 robots) | ±0.50 | +0.38 .. +1.93 | 0.5 |
| ru | 605 | 0 | 91.75 | -0.32 (449 robots) | ±0.47 | -1.03 .. +0.39 | 0.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4125 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 37.7 a battle over the last 200 (first 200: 36.8) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 5409 battles unrun (about 8.0 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 285 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 341 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1443 h before this step started: check it is not stale

### Queue log (last lines)

```
16:30:37 progress pushed to origin claude/pc-sixref-progress (every 15 min)
16:30:56 prep exit=0 in 22 s
16:30:56 start livematch
16:30:56 watching livematch: 3 stop rule(s)
16:31:04 livematch exit=0 in 8 s
16:31:04 start scan
16:31:04 watching scan: 4 stop rule(s)
16:31:35 progress scan: 1446/9534 (15%) battles, 0 failed, bb -0.15, dg -0.92, sg -0.37, ic -0.91, ns +0.08, ru -0.21
17:01:53 progress scan: 1808/9534 (19%) battles, 724/h, ETA 10.7 h, 0 failed, skips 10.1/battle (last 100), bb +0.46, dg -1.20, sg -0.82, ic -1.69, ns +0.28, ru -0.33
17:32:16 progress scan: 2181/9534 (23%) battles, 746/h, ETA 9.9 h, 0 failed, skips 9.7/battle (last 100), bb +0.56, dg -1.01, sg -1.31, ic -1.78, ns +0.38, ru -0.42
18:02:33 progress scan: 2540/9534 (27%) battles, 716/h, ETA 9.8 h, 0 failed, skips 10.5/battle (last 100), bb +0.73, dg -0.75, sg -1.08, ic -1.48, ns +0.69, ru -0.05
18:32:49 progress scan: 2904/9534 (30%) battles, 718/h, ETA 9.2 h, 0 failed, skips 9.2/battle (last 100), bb +0.65, dg -0.73, sg -1.45, ic -1.54, ns +0.72, ru -0.05
19:03:19 progress scan: 3262/9534 (34%) battles, 706/h, ETA 8.9 h, 0 failed, skips 8.3/battle (last 100), bb +0.71, dg -0.87, sg -1.59, ic -1.76, ns +0.80, ru -0.13
19:33:26 progress scan: 3621/9534 (38%) battles, 718/h, ETA 8.2 h, 0 failed, skips 9.6/battle (last 100), bb +0.85, dg -0.72, sg -1.67, ic -1.79, ns +1.00, ru -0.29
20:03:46 progress scan: 3963/9534 (42%) battles, 678/h, ETA 8.2 h, 0 failed, skips 10.5/battle (last 100), bb +1.00, dg -0.74, sg -1.64, ic -1.71, ns +1.13, ru -0.25
```
