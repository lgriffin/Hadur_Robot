# Queue pc-sixref: progress

Updated 2026-12-05 15:59:10 PC time (15:59 UTC), runner pid 87384.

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

**1212 of 16926 battles** (7%), 0 failed. Running 1.6 h, 674 battles/h, about 23.3 h left (ends ~15:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.2 overall, first 100 10.5, last 100 9.3; engine disables 92.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 175 | 0 | 93.93 | - | - | - | 41.4 |
| bb | 172 | 0 | 95.00 | +0.85 (164 robots) | ±0.71 | -0.24 .. +1.94 | 1.1 |
| dg | 171 | 0 | 93.53 | -0.73 (162 robots) | ±0.82 | -1.99 .. +0.53 | 0.1 |
| sg | 173 | 0 | 93.30 | -0.83 (166 robots) | ±0.79 | -2.05 .. +0.39 | 20.0 |
| ic | 172 | 0 | 92.69 | -1.52 (163 robots) | ±0.88 | -2.87 .. -0.16 | 1.0 |
| ns | 173 | 0 | 95.34 | +1.22 (165 robots) | ±0.78 | +0.02 .. +2.41 | 0.4 |
| ru | 176 | 0 | 93.59 | -0.39 (166 robots) | ±0.74 | -1.53 .. +0.74 | 0.0 |

APS = mean difference over the robots read x 1209 panel robots / 1209 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1212 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 175 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15714 battles unrun (about 23.3 h); every battle already fought is kept and a rerun resumes from it.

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
```
