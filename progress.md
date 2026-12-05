# Queue pc-sixref: progress

Updated 2026-12-05 17:31:25 PC time (17:31 UTC), runner pid 121652.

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

**2173 of 9534 battles** (23%), 0 failed, 1446 read back from an earlier run. Running 1.0 h, 750 battles/h, about 9.8 h left (ends ~03:20 PC time). Last battle -0 min ago.
Skipped turns a battle: 8.1 overall, first 100 7.6, last 100 9.8; engine disables 52.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 210 | 0 | 94.09 | - | - | - | 36.3 |
| bb | 328 | 0 | 93.89 | +0.56 (200 robots) | ±0.64 | -0.42 .. +1.54 | 1.3 |
| dg | 330 | 0 | 92.45 | -1.01 (201 robots) | ±0.73 | -2.12 .. +0.11 | 0.1 |
| sg | 331 | 0 | 92.38 | -1.29 (198 robots) | ±0.76 | -2.46 .. -0.12 | 18.0 |
| ic | 323 | 0 | 91.59 | -1.87 (194 robots) | ±0.79 | -3.08 .. -0.66 | 1.0 |
| ns | 326 | 0 | 94.10 | +0.38 (199 robots) | ±0.72 | -0.72 .. +1.47 | 0.5 |
| ru | 325 | 0 | 92.85 | -0.38 (196 robots) | ±0.53 | -1.19 .. +0.43 | 0.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2173 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 119 of 200 battles to read |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 7361 battles unrun (about 9.8 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 285 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 341 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1443 h before this step started: check it is not stale

### Queue log (last lines)

```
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
17:01:53 progress scan: 1808/9534 (19%) battles, 724/h, ETA 10.7 h, 0 failed, skips 10.1/battle (last 100), bb +0.46, dg -1.20, sg -0.82, ic -1.69, ns +0.28, ru -0.33
```
