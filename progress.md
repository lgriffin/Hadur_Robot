# Queue pc-sixref: progress

Updated 2026-12-05 16:45:51 PC time (16:45 UTC), runner pid 121652.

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

**1609 of 9534 battles** (17%), 0 failed, 1446 read back from an earlier run. Running 15 min, 668 battles/h, about 11.9 h left (ends ~04:38 PC time). Last battle -0 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.6, last 100 6.4; engine disables 9.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 116 | 0 | 96.52 | - | - | - | 38.9 |
| bb | 246 | 0 | 94.56 | +0.13 (106 robots) | ±0.71 | -0.95 .. +1.21 | 1.3 |
| dg | 249 | 0 | 93.16 | -0.84 (110 robots) | ±0.75 | -1.98 .. +0.31 | 0.1 |
| sg | 252 | 0 | 93.05 | -0.47 (108 robots) | ±0.73 | -1.59 .. +0.65 | 18.6 |
| ic | 249 | 0 | 92.51 | -1.10 (109 robots) | ±0.87 | -2.43 .. +0.22 | 1.0 |
| ns | 246 | 0 | 94.82 | +0.18 (106 robots) | ±0.79 | -1.02 .. +1.39 | 0.5 |
| ru | 251 | 0 | 93.30 | -0.26 (109 robots) | ±0.48 | -1.00 .. +0.47 | 0.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1609 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 25 of 200 battles to read |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 7925 battles unrun (about 11.9 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 285 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 341 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1443 h before this step started: check it is not stale

### Queue log (last lines)

```
15:14:47 progress scan: 705/16926 (4%) battles, 768/h, ETA 21.1 h, 0 failed, skips 6.4/battle (last 100), bb +1.35, dg -0.00, sg -0.16, ic -0.45, ns +1.79, ru +0.08
15:45:05 progress scan: 1049/16926 (6%) battles, 688/h, ETA 23.1 h, 0 failed, skips 10.7/battle (last 100), bb +0.99, dg -0.71, sg -0.78, ic -1.29, ns +1.31, ru -0.35
16:15:20 progress scan: 1394/16926 (8%) battles, 680/h, ETA 22.8 h, 0 failed, skips 8.1/battle (last 100), bb +0.92, dg -0.57, sg -0.62, ic -1.35, ns +1.19, ru -0.40
16:30:02 scan exit=130 in 7703 s (stopped)
16:30:02 stopped; rerun to resume from the interrupted steps
16:30:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:30:34 start prep
16:30:37 progress pushed to origin claude/pc-sixref-progress (every 15 min)
16:30:56 prep exit=0 in 22 s
16:30:56 start livematch
16:30:56 watching livematch: 3 stop rule(s)
16:31:04 livematch exit=0 in 8 s
16:31:04 start scan
16:31:04 watching scan: 4 stop rule(s)
16:31:35 progress scan: 1446/9534 (15%) battles, 0 failed, bb -0.15, dg -0.92, sg -0.37, ic -0.91, ns +0.08, ru -0.21
```
