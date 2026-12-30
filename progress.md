# Queue pc-counter-moves: progress

Updated 2026-12-30 21:15:39 PC time (21:15 UTC), runner pid 17308.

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

**2091 of 3096 battles** (68%), 0 failed. Running 1.2 h, 1696 battles/h, about 36 min left (ends ~21:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.8 overall, first 100 24.5, last 100 17.5; engine disables 157.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 260 | 0 | 78.86 | - | - | - | 20.6 |
| aa | 260 | 0 | 78.71 | -0.15 (124 robots) | ±0.63 | -1.12 .. +0.82 | 22.0 |
| ks | 264 | 0 | 78.02 | -0.86 (123 robots) | ±0.68 | -1.90 .. +0.19 | 21.5 |
| kx | 261 | 0 | 76.64 | -2.14 (124 robots) | ±0.69 | -3.20 .. -1.08 | 19.4 |
| kg | 261 | 0 | 78.85 | +0.08 (124 robots) | ±0.57 | -0.80 .. +0.95 | 19.5 |
| kf | 262 | 0 | 77.83 | -0.95 (124 robots) | ±0.68 | -1.99 .. +0.10 | 20.0 |
| kv | 262 | 0 | 79.59 | +0.82 (124 robots) | ±0.63 | -0.15 .. +1.79 | 21.5 |
| kz | 261 | 0 | 79.17 | +0.39 (124 robots) | ±0.75 | -0.75 .. +1.54 | 21.6 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.15 pts over 124 robots; 1% band ±0.72 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2091 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 18.9 a battle over the last 100 (first 100: 26.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1005 battles unrun (about 36 min); every battle already fought is kept and a rerun resumes from it.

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
```
