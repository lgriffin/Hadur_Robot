# Queue pc-sixref: progress

Updated 2026-12-05 15:13:45 PC time (15:13 UTC), runner pid 87384.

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

**689 of 16926 battles** (4%), 0 failed. Running 52 min, 758 battles/h, about 21.4 h left (ends ~12:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.9 overall, first 100 10.5, last 100 8.3; engine disables 59.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 98 | 0 | 94.63 | - | - | - | 43.3 |
| bb | 101 | 0 | 95.73 | +1.41 (94 robots) | ±0.88 | +0.06 .. +2.76 | 1.0 |
| dg | 99 | 0 | 94.24 | +0.00 (95 robots) | ±1.08 | -1.65 .. +1.65 | 0.1 |
| sg | 98 | 0 | 94.37 | -0.16 (96 robots) | ±0.89 | -1.53 .. +1.21 | 24.0 |
| ic | 100 | 0 | 93.68 | -0.42 (94 robots) | ±0.94 | -1.85 .. +1.02 | 1.0 |
| ns | 97 | 0 | 96.33 | +1.79 (94 robots) | ±1.10 | +0.11 .. +3.48 | 0.4 |
| ru | 96 | 0 | 94.60 | +0.10 (93 robots) | ±0.80 | -1.12 .. +1.33 | 0.0 |

APS = mean difference over the robots read x 1209 panel robots / 1209 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 689 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 98 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16237 battles unrun (about 21.4 h); every battle already fought is kept and a rerun resumes from it.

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
```
