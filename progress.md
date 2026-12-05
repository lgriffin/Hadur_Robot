# Queue pc-sixref: progress

Updated 2026-12-05 16:30:02 PC time (16:30 UTC), runner pid 87384.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `scan` interrupted, exit 130 in 2.1 h
- `rank` pending
- `top` pending
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 948 battles/h, about 0 min left (ends ~14:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 4.8, last 100 5.3; engine disables 0.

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

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 477 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 464 h before this step started: check it is not stale

### scan

**1580 of 16926 battles** (9%), 0 failed. Running 2.1 h, 714 battles/h, about 21.5 h left (ends ~13:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.0 overall, first 100 10.5, last 100 6.5; engine disables 117.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 225 | 0 | 94.15 | - | - | - | 41.1 |
| bb | 223 | 0 | 95.02 | +0.79 (209 robots) | ±0.59 | -0.12 .. +1.70 | 1.1 |
| dg | 225 | 0 | 93.75 | -0.56 (210 robots) | ±0.65 | -1.56 .. +0.44 | 0.1 |
| sg | 230 | 0 | 93.61 | -0.62 (210 robots) | ±0.70 | -1.68 .. +0.45 | 19.0 |
| ic | 227 | 0 | 92.91 | -1.38 (211 robots) | ±0.73 | -2.51 .. -0.26 | 1.0 |
| ns | 222 | 0 | 95.33 | +1.07 (209 robots) | ±0.66 | +0.07 .. +2.08 | 0.4 |
| ru | 228 | 0 | 93.80 | -0.37 (210 robots) | ±0.62 | -1.32 .. +0.59 | 0.0 |

APS = mean difference over the robots read x 1209 panel robots / 1209 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1580 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 39.8 a battle over the last 200 (first 200: 40.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15346 battles unrun (about 21.5 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 464 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 283 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 339 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1441 h before this step started: check it is not stale

### Queue log (last lines)

```
14:13:13 start prep
14:13:15 progress pushed to origin claude/pc-sixref-progress (every 15 min)
14:13:48 prep exit=0 in 35 s
14:13:48 start livematch
14:13:48 watching livematch: 3 stop rule(s)
14:14:13 progress livematch: 10/124 (8%) battles, 1430/h, ETA 5 min, 0 failed, skips 5.7/battle (last 100), bb +0.06
14:21:39 livematch exit=0 in 470 s
14:21:39 start scan
14:21:39 watching scan: 4 stop rule(s)
14:44:29 progress scan: 319/16926 (2%) battles, 838/h, ETA 19.8 h, 0 failed, skips 10.0/battle (last 100), bb +1.31, dg +0.22, sg -0.50, ic -0.34, ns +1.51, ru -0.20
15:14:47 progress scan: 705/16926 (4%) battles, 768/h, ETA 21.1 h, 0 failed, skips 6.4/battle (last 100), bb +1.35, dg -0.00, sg -0.16, ic -0.45, ns +1.79, ru +0.08
15:45:05 progress scan: 1049/16926 (6%) battles, 688/h, ETA 23.1 h, 0 failed, skips 10.7/battle (last 100), bb +0.99, dg -0.71, sg -0.78, ic -1.29, ns +1.31, ru -0.35
16:15:20 progress scan: 1394/16926 (8%) battles, 680/h, ETA 22.8 h, 0 failed, skips 8.1/battle (last 100), bb +0.92, dg -0.57, sg -0.62, ic -1.35, ns +1.19, ru -0.40
16:30:02 scan exit=130 in 7703 s (stopped)
16:30:02 stopped; rerun to resume from the interrupted steps
```
