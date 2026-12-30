# Queue pc-counter-moves: progress

Updated 2026-12-30 22:16:16 PC time (22:16 UTC), runner pid 17308.

- `prep` done, exit 0 in 6 min
- `livematch` done, exit 0 in 13 min
- `screen` running
- `select` pending
- `scan-ks` pending
- `scan-kx` pending
- `scan-kg` pending
- `scan-kf` pending
- `scan-kv` pending
- `scan-kz` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1152 battles/h, about 0 min left (ends ~20:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.2, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.14 | - | - | - | 13.3 |
| bb | 124 | 0 | 83.62 | +0.34 (31 robots) | ±0.08 | +0.23 .. +0.46 | 3.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1082 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1069 h before this step started: check it is not stale

### screen

**3093 of 3096 battles** (100%), 0 failed. Running 2.2 h, 616 battles/h, about 0 min left (ends ~22:16 PC time). Last battle 2 min ago.
Skipped turns a battle: 19.5 overall, first 100 24.5, last 100 12.7; engine disables 195.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 387 | 0 | 78.66 | - | - | - | 19.2 |
| aa | 387 | 0 | 78.53 | -0.13 (129 robots) | ±0.48 | -0.87 .. +0.61 | 20.0 |
| ks | 386 | 0 | 77.81 | -0.79 (129 robots) | ±0.57 | -1.67 .. +0.09 | 21.0 |
| kx | 386 | 0 | 76.63 | -1.97 (129 robots) | ±0.55 | -2.81 .. -1.12 | 18.0 |
| kg | 386 | 0 | 78.89 | +0.29 (129 robots) | ±0.45 | -0.40 .. +0.97 | 18.6 |
| kf | 387 | 0 | 77.66 | -0.94 (129 robots) | ±0.47 | -1.65 .. -0.22 | 19.4 |
| kv | 387 | 0 | 79.21 | +0.61 (129 robots) | ±0.51 | -0.16 .. +1.38 | 20.2 |
| kz | 387 | 0 | 78.94 | +0.35 (129 robots) | ±0.52 | -0.45 .. +1.14 | 20.1 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.13 pts over 129 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3093 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 16.5 a battle over the last 100 (first 100: 26.7) |
| `stall 30m` | halt | ok | last battle 2 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:44:46 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:44:46 start prep
19:44:49 progress pushed to origin claude/pc-counter-moves-progress (every 15 min)
19:51:05 prep exit=0 in 378 s
19:51:05 start livematch
19:51:05 watching livematch: 3 stop rule(s)
19:51:50 progress livematch: 17/248 (7%) battles, 1383/h, ETA 10 min, 0 failed, skips 7.8/battle (last 100), bb +0.15
20:04:00 livematch exit=0 in 774 s
20:04:00 start screen
20:04:00 watching screen: 4 stop rule(s)
20:22:07 progress screen: 611/3096 (20%) battles, 2025/h, ETA 1.2 h, 0 failed, skips 19.4/battle (last 100), aa +0.18, ks -0.03, kx -1.84, kg +0.72, kf +0.04, kv +1.05, kz +1.23
20:52:25 progress screen: 1422/3096 (46%) battles, 1606/h, ETA 1.0 h, 0 failed, skips 17.9/battle (last 100), aa -0.44, ks -0.52, kx -1.99, kg +0.29, kf -0.64, kv +0.88, kz +0.46
21:22:43 progress screen: 2236/3096 (72%) battles, 1606/h, ETA 32 min, 0 failed, skips 15.2/battle (last 100), aa -0.06, ks -0.90, kx -2.07, kg -0.00, kf -0.82, kv +0.83, kz +0.52
21:53:04 progress screen: 2972/3096 (96%) battles, 1458/h, ETA 5 min, 0 failed, skips 17.9/battle (last 100), aa -0.19, ks -0.77, kx -1.92, kg +0.26, kf -0.88, kv +0.70, kz +0.44
```
