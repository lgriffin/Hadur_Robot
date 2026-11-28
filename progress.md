# Queue pc-clinch: progress

Updated 2026-11-28 16:07:25 PC time (16:07 UTC), runner pid 55448.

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

**1285 of 9696 battles** (13%), 0 failed. Running 1.1 h, 1122 battles/h, about 7.5 h left (ends ~23:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 42.5 overall, first 100 43.1, last 100 41.4; engine disables 596.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 320 | 0 | 93.90 | - | - | - | 41.0 |
| aa | 322 | 0 | 94.01 | +0.06 (297 robots) | ±0.41 | -0.57 .. +0.68 | 44.0 |
| cb | 322 | 0 | 94.05 | +0.15 (296 robots) | ±0.33 | -0.36 .. +0.66 | 42.9 |
| cbe | 321 | 0 | 93.96 | +0.06 (296 robots) | ±0.34 | -0.47 .. +0.58 | 41.9 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.06 pts over 297 robots; 1% band ±0.65 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1285 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 40.9 a battle over the last 200 (first 200: 41.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 13%) |
| `futility cb,cbe below 0.02 after 30%` | finish | waiting | checks from 30% of the battles (now 13%) |

Stopping now would leave 8411 battles unrun (about 7.5 h); every battle already fought is kept and a rerun resumes from it.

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
```
