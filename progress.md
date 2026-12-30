# Queue pc-counter-moves: progress

Updated 2026-12-30 20:45:21 PC time (20:45 UTC), runner pid 17308.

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

**1231 of 3096 battles** (40%), 0 failed. Running 41 min, 1686 battles/h, about 1.1 h left (ends ~21:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.7 overall, first 100 24.5, last 100 18.4; engine disables 94.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 153 | 0 | 78.76 | - | - | - | 21.5 |
| aa | 155 | 0 | 78.30 | -0.26 (97 robots) | ±0.87 | -1.59 .. +1.06 | 22.2 |
| ks | 151 | 0 | 78.35 | -0.44 (94 robots) | ±0.92 | -1.85 .. +0.97 | 22.3 |
| kx | 156 | 0 | 76.90 | -1.72 (96 robots) | ±0.94 | -3.16 .. -0.28 | 18.6 |
| kg | 154 | 0 | 79.28 | +0.42 (95 robots) | ±0.80 | -0.81 .. +1.65 | 19.9 |
| kf | 154 | 0 | 78.16 | -0.47 (97 robots) | ±0.88 | -1.82 .. +0.88 | 19.0 |
| kv | 154 | 0 | 79.55 | +1.07 (95 robots) | ±0.80 | -0.16 .. +2.30 | 20.9 |
| kz | 154 | 0 | 79.06 | +0.51 (96 robots) | ±0.96 | -0.97 .. +1.98 | 21.3 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.26 pts over 97 robots; 1% band ±0.95 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1231 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 17.6 a battle over the last 100 (first 100: 26.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1865 battles unrun (about 1.1 h); every battle already fought is kept and a rerun resumes from it.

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
