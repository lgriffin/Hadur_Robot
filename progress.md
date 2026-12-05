# Queue pc-sixref: progress

Updated 2026-12-05 19:17:15 PC time (19:17 UTC), runner pid 121652.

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

**3425 of 9534 battles** (36%), 0 failed, 1446 read back from an earlier run. Running 2.8 h, 718 battles/h, about 8.5 h left (ends ~03:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.6, last 100 7.6; engine disables 144.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 400 | 0 | 92.83 | - | - | - | 37.8 |
| bb | 502 | 0 | 93.45 | +0.79 (362 robots) | ±0.56 | -0.06 .. +1.64 | 1.3 |
| dg | 503 | 0 | 91.77 | -0.88 (363 robots) | ±0.56 | -1.74 .. -0.02 | 0.1 |
| sg | 509 | 0 | 91.13 | -1.59 (363 robots) | ±0.67 | -2.61 .. -0.56 | 17.5 |
| ic | 506 | 0 | 90.88 | -1.73 (364 robots) | ±0.62 | -2.68 .. -0.78 | 1.0 |
| ns | 500 | 0 | 93.67 | +0.86 (363 robots) | ±0.57 | -0.01 .. +1.73 | 0.5 |
| ru | 505 | 0 | 92.28 | -0.22 (364 robots) | ±0.50 | -0.99 .. +0.55 | 0.0 |

APS = mean difference over the robots read x 681 panel robots / 681 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3425 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 39.4 a battle over the last 200 (first 200: 36.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6109 battles unrun (about 8.5 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 466 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 285 h before this step started: check it is not stale

> warning: arm sg's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 341 h before this step started: check it is not stale

> warning: arm ns's jar opponents/jd.Nullstride_2.3.3.jar was built 1443 h before this step started: check it is not stale

### Queue log (last lines)

```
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
17:32:16 progress scan: 2181/9534 (23%) battles, 746/h, ETA 9.9 h, 0 failed, skips 9.7/battle (last 100), bb +0.56, dg -1.01, sg -1.31, ic -1.78, ns +0.38, ru -0.42
18:02:33 progress scan: 2540/9534 (27%) battles, 716/h, ETA 9.8 h, 0 failed, skips 10.5/battle (last 100), bb +0.73, dg -0.75, sg -1.08, ic -1.48, ns +0.69, ru -0.05
18:32:49 progress scan: 2904/9534 (30%) battles, 718/h, ETA 9.2 h, 0 failed, skips 9.2/battle (last 100), bb +0.65, dg -0.73, sg -1.45, ic -1.54, ns +0.72, ru -0.05
19:03:19 progress scan: 3262/9534 (34%) battles, 706/h, ETA 8.9 h, 0 failed, skips 8.3/battle (last 100), bb +0.71, dg -0.87, sg -1.59, ic -1.76, ns +0.80, ru -0.13
```
