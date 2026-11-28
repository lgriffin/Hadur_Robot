# Queue pc-clinch: progress

Updated 2026-11-28 17:07:55 PC time (17:07 UTC), runner pid 55448.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 925 battles/h, about 0 min left (ends ~15:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.3, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.91 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.54 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 309 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 296 h before this step started: check it is not stale

### census

**2080 of 9696 battles** (21%), 0 failed. Running 2.1 h, 818 battles/h, about 9.3 h left (ends ~02:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 41.5 overall, first 100 43.1, last 100 39.7; engine disables 910.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 519 | 0 | 94.15 | - | - | - | 41.1 |
| aa | 519 | 0 | 94.19 | +0.06 (459 robots) | ±0.30 | -0.40 .. +0.51 | 42.2 |
| cb | 522 | 0 | 94.29 | +0.11 (458 robots) | ±0.25 | -0.28 .. +0.49 | 42.2 |
| cbe | 520 | 0 | 94.38 | +0.20 (458 robots) | ±0.24 | -0.17 .. +0.57 | 40.6 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.06 pts over 459 robots; 1% band ±0.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2080 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 42.8 a battle over the last 200 (first 200: 41.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.06 pts over 459 robots, stop band ±0.60 |
| `futility cb,cbe below 0.02 after 30%` | finish | waiting | checks from 30% of the battles (now 21%) |

Stopping now would leave 7616 battles unrun (about 9.3 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:51:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:51:38 start prep
14:51:40 progress pushed to origin claude/pc-clinch-progress (every 15 min)
14:54:14 prep exit=0 in 156 s
14:54:14 start livematch
14:54:14 watching livematch: 3 stop rule(s)
14:54:39 progress livematch: 10/124 (8%) battles, 1427/h, ETA 5 min, 0 failed, skips 5.4/battle (last 100), bb +0.23
15:02:16 livematch exit=0 in 482 s
15:02:16 start census
15:02:17 watching census: 6 stop rule(s)
15:24:55 progress census: 499/9696 (5%) battles, 1323/h, ETA 7.0 h, 0 failed, skips 44.8/battle (last 100), aa -0.13, cb -0.03, cbe +0.30
15:55:12 progress census: 1058/9696 (11%) battles, 1116/h, ETA 7.7 h, 0 failed, skips 37.2/battle (last 100), aa +0.06, cb +0.24, cbe +0.31
16:25:31 progress census: 1516/9696 (16%) battles, 900/h, ETA 9.1 h, 0 failed, skips 45.0/battle (last 100), aa +0.03, cb +0.08, cbe +0.09
16:55:48 progress census: 1899/9696 (20%) battles, 742/h, ETA 10.5 h, 0 failed, skips 37.5/battle (last 100), aa +0.01, cb +0.09, cbe +0.22
```
