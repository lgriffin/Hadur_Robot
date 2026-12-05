# Queue pc-sixref: progress

Updated 2026-12-05 16:29:27 PC time (16:29 UTC), runner pid 87384.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `scan` running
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

**1570 of 16926 battles** (9%), 0 failed. Running 2.1 h, 704 battles/h, about 21.8 h left (ends ~14:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.0 overall, first 100 10.5, last 100 7.4; engine disables 117.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 224 | 0 | 94.30 | - | - | - | 41.2 |
| bb | 222 | 0 | 95.02 | +0.78 (209 robots) | ±0.60 | -0.13 .. +1.69 | 1.1 |
| dg | 225 | 0 | 93.75 | -0.56 (210 robots) | ±0.65 | -1.56 .. +0.44 | 0.1 |
| sg | 227 | 0 | 93.54 | -0.64 (210 robots) | ±0.70 | -1.70 .. +0.43 | 19.2 |
| ic | 226 | 0 | 92.89 | -1.38 (210 robots) | ±0.74 | -2.50 .. -0.25 | 1.0 |
| ns | 222 | 0 | 95.33 | +1.07 (209 robots) | ±0.66 | +0.07 .. +2.08 | 0.4 |
| ru | 224 | 0 | 93.91 | -0.37 (210 robots) | ±0.62 | -1.32 .. +0.59 | 0.0 |

APS = mean difference over the robots read x 1209 panel robots / 1209 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1570 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 39.8 a battle over the last 200 (first 200: 40.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15356 battles unrun (about 21.8 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 464 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 283 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 339 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1441 h before this step started: check it is not stale

### Queue log (last lines)

```
14:13:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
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
```
