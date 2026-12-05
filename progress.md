# Queue pc-sixref: progress

Updated 2026-12-05 14:43:29 PC time (14:43 UTC), runner pid 87384.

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

**308 of 16926 battles** (2%), 0 failed. Running 22 min, 847 battles/h, about 19.6 h left (ends ~10:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.0 overall, first 100 10.5, last 100 9.6; engine disables 38.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 46 | 0 | 94.47 | - | - | - | 50.7 |
| bb | 44 | 0 | 96.17 | +1.24 (43 robots) | ±1.24 | -0.66 .. +3.14 | 1.2 |
| dg | 44 | 0 | 94.29 | +0.23 (43 robots) | ±1.64 | -2.28 .. +2.75 | 0.1 |
| sg | 42 | 0 | 94.22 | -0.56 (40 robots) | ±1.35 | -2.63 .. +1.52 | 29.9 |
| ic | 44 | 0 | 93.53 | -0.38 (42 robots) | ±1.50 | -2.67 .. +1.92 | 1.0 |
| ns | 43 | 0 | 95.71 | +1.59 (42 robots) | ±1.85 | -1.25 .. +4.42 | 0.5 |
| ru | 45 | 0 | 93.83 | -0.20 (43 robots) | ±1.18 | -2.01 .. +1.60 | 0.0 |

APS = mean difference over the robots read x 1209 panel robots / 1209 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 308 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 46 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16618 battles unrun (about 19.6 h); every battle already fought is kept and a rerun resumes from it.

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
```
