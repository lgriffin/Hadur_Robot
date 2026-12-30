# Queue pc-counter-moves: progress

Updated 2026-12-30 20:30:12 PC time (20:30 UTC), runner pid 17308.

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

**837 of 3096 battles** (27%), 0 failed. Running 26 min, 1918 battles/h, about 1.2 h left (ends ~21:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.3 overall, first 100 24.5, last 100 17.4; engine disables 72.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 104 | 0 | 79.08 | - | - | - | 23.9 |
| aa | 105 | 0 | 78.81 | -0.10 (74 robots) | ±1.01 | -1.64 .. +1.44 | 23.8 |
| ks | 104 | 0 | 78.72 | -0.22 (74 robots) | ±1.18 | -2.02 .. +1.57 | 21.4 |
| kx | 102 | 0 | 77.78 | -1.35 (74 robots) | ±1.06 | -2.98 .. +0.27 | 20.5 |
| kg | 105 | 0 | 79.74 | +0.63 (74 robots) | ±0.97 | -0.85 .. +2.11 | 18.8 |
| kf | 105 | 0 | 78.56 | -0.03 (74 robots) | ±1.18 | -1.83 .. +1.78 | 19.2 |
| kv | 105 | 0 | 80.11 | +0.98 (74 robots) | ±1.04 | -0.61 .. +2.58 | 21.1 |
| kz | 107 | 0 | 80.00 | +1.12 (74 robots) | ±1.04 | -0.47 .. +2.72 | 21.8 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.10 pts over 74 robots; 1% band ±1.16 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 837 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 21.4 a battle over the last 100 (first 100: 26.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2259 battles unrun (about 1.2 h); every battle already fought is kept and a rerun resumes from it.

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
```
