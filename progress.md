# Queue pc-counter-moves: progress

Updated 2026-12-30 21:45:58 PC time (21:45 UTC), runner pid 17308.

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

**2777 of 3096 battles** (90%), 0 failed. Running 1.7 h, 1352 battles/h, about 14 min left (ends ~22:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.9 overall, first 100 24.5, last 100 17.2; engine disables 182.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 346 | 0 | 78.71 | - | - | - | 19.5 |
| aa | 348 | 0 | 78.55 | -0.16 (128 robots) | ±0.51 | -0.94 .. +0.62 | 20.4 |
| ks | 347 | 0 | 77.93 | -0.72 (128 robots) | ±0.59 | -1.62 .. +0.19 | 21.4 |
| kx | 347 | 0 | 76.79 | -1.86 (128 robots) | ±0.59 | -2.75 .. -0.96 | 18.5 |
| kg | 346 | 0 | 78.98 | +0.33 (128 robots) | ±0.48 | -0.40 .. +1.07 | 18.9 |
| kf | 348 | 0 | 77.92 | -0.73 (128 robots) | ±0.52 | -1.52 .. +0.07 | 19.7 |
| kv | 346 | 0 | 79.50 | +0.85 (128 robots) | ±0.51 | +0.08 .. +1.63 | 20.2 |
| kz | 349 | 0 | 79.20 | +0.55 (128 robots) | ±0.56 | -0.30 .. +1.40 | 20.5 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.16 pts over 128 robots; 1% band ±0.63 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2777 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 17.1 a battle over the last 100 (first 100: 26.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 319 battles unrun (about 14 min); every battle already fought is kept and a rerun resumes from it.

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
```
