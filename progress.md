# Queue pc-counter-moves: progress

Updated 2026-12-30 20:15:03 PC time (20:15 UTC), runner pid 17308.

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

**381 of 3096 battles** (12%), 0 failed. Running 11 min, 2071 battles/h, about 1.3 h left (ends ~21:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.3 overall, first 100 24.5, last 100 22.7; engine disables 40.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 47 | 0 | 79.42 | - | - | - | 26.1 |
| aa | 48 | 0 | 79.23 | -0.48 (40 robots) | ±1.29 | -2.44 .. +1.49 | 26.1 |
| ks | 48 | 0 | 79.51 | +0.71 (40 robots) | ±1.53 | -1.63 .. +3.04 | 23.0 |
| kx | 48 | 0 | 77.61 | -1.64 (39 robots) | ±1.36 | -3.73 .. +0.45 | 21.1 |
| kg | 49 | 0 | 80.21 | +0.89 (40 robots) | ±1.46 | -1.36 .. +3.13 | 21.5 |
| kf | 45 | 0 | 79.83 | +0.06 (39 robots) | ±1.61 | -2.41 .. +2.52 | 20.6 |
| kv | 48 | 0 | 80.07 | +0.72 (39 robots) | ±1.52 | -1.60 .. +3.04 | 21.1 |
| kz | 48 | 0 | 80.69 | +0.83 (38 robots) | ±1.45 | -1.39 .. +3.05 | 26.9 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.48 pts over 40 robots; 1% band ±1.73 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 381 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | waiting | 95 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2715 battles unrun (about 1.3 h); every battle already fought is kept and a rerun resumes from it.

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
```
