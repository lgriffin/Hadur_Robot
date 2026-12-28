# Queue pc-matrix-low: progress

Updated 2026-12-28 01:57:29 PC time (01:57 UTC), runner pid 52408.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 907 battles/h, about 0 min left (ends ~01:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.3, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.81 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1016 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1003 h before this step started: check it is not stale

### scan

**314 of 1512 battles** (21%), 0 failed. Running 7 min, 2592 battles/h, about 28 min left (ends ~02:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.5 overall, first 100 14.3, last 100 14.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 36 | 0 | 84.13 | - | - | - | 15.8 |
| aa | 33 | 0 | 84.18 | +0.34 (17 robots) | ±1.93 | -2.62 .. +3.30 | 14.2 |
| q1 | 34 | 0 | 80.87 | -3.29 (17 robots) | ±2.99 | -7.87 .. +1.29 | 13.9 |
| q2 | 33 | 0 | 78.91 | -3.87 (16 robots) | ±2.28 | -7.35 .. -0.39 | 13.9 |
| q3 | 36 | 0 | 83.41 | -0.48 (17 robots) | ±1.41 | -2.64 .. +1.67 | 14.1 |
| q4 | 34 | 0 | 85.05 | +0.77 (17 robots) | ±1.99 | -2.28 .. +3.82 | 14.8 |
| q5 | 37 | 0 | 81.60 | -2.31 (17 robots) | ±1.90 | -5.22 .. +0.59 | 14.4 |
| q6 | 37 | 0 | 82.06 | -2.20 (17 robots) | ±1.91 | -5.13 .. +0.73 | 14.9 |
| q7 | 34 | 0 | 83.92 | -0.10 (17 robots) | ±1.64 | -2.61 .. +2.40 | 14.6 |

APS = mean difference over the robots read x 21 panel robots / 21 pairings.
A/A: aa - c +0.34 pts over 17 robots; 1% band ±2.02 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 314 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.4 a battle over the last 24 (first 24: 14.3) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1198 battles unrun (about 28 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:27:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
01:27:13 start prep
01:27:16 progress pushed to origin claude/pc-matrix-low-progress (every 15 min)
01:33:49 prep exit=0 in 395 s
01:33:49 start livematch
01:33:49 watching livematch: 3 stop rule(s)
01:34:17 progress livematch: 11/248 (4%) battles, 1405/h, ETA 10 min, 0 failed, skips 6.3/battle (last 100), bb +0.33
01:50:13 livematch exit=0 in 984 s
01:50:13 start scan
01:50:13 watching scan: 4 stop rule(s)
```
