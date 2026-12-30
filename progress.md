# Queue pc-counter-moves: progress

Updated 2026-12-30 21:30:49 PC time (21:30 UTC), runner pid 17308.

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

**2409 of 3096 battles** (78%), 0 failed. Running 1.4 h, 1458 battles/h, about 28 min left (ends ~21:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.1 overall, first 100 24.5, last 100 16.5; engine disables 164.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 302 | 0 | 78.83 | - | - | - | 19.6 |
| aa | 298 | 0 | 78.75 | -0.05 (127 robots) | ±0.60 | -0.97 .. +0.87 | 21.2 |
| ks | 301 | 0 | 77.74 | -1.04 (127 robots) | ±0.69 | -2.09 .. +0.01 | 21.1 |
| kx | 301 | 0 | 76.60 | -2.16 (126 robots) | ±0.64 | -3.13 .. -1.19 | 18.6 |
| kg | 303 | 0 | 78.86 | +0.05 (127 robots) | ±0.53 | -0.76 .. +0.86 | 19.2 |
| kf | 304 | 0 | 77.99 | -0.81 (127 robots) | ±0.61 | -1.75 .. +0.12 | 19.6 |
| kv | 298 | 0 | 79.60 | +0.81 (126 robots) | ±0.57 | -0.07 .. +1.69 | 20.8 |
| kz | 302 | 0 | 79.36 | +0.54 (126 robots) | ±0.61 | -0.39 .. +1.48 | 20.7 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.05 pts over 127 robots; 1% band ±0.67 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2409 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 14.2 a battle over the last 100 (first 100: 26.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 687 battles unrun (about 28 min); every battle already fought is kept and a rerun resumes from it.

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
