# Queue pc-matrix-lock: progress

Updated 2026-12-27 22:01:34 PC time (22:01 UTC), runner pid 3916.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 904 battles/h, about 0 min left (ends ~21:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.4, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.54 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.96 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1012 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 999 h before this step started: check it is not stale

### scan

**91 of 300 battles** (30%), 0 failed. Running 10 min, 529 battles/h, about 24 min left (ends ~22:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.0 overall, first 91 14.0, last 91 14.0; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 18 | 0 | 55.49 | - | - | - | 12.7 |
| aa | 18 | 0 | 57.71 | +2.22 (5 robots) | ±6.23 | -7.31 .. +11.76 | 12.0 |
| r | 20 | 0 | 61.85 | +4.98 (5 robots) | ±6.59 | -5.12 .. +15.07 | 12.0 |
| ox | 17 | 0 | 54.26 | -2.61 (5 robots) | ±2.81 | -6.91 .. +1.70 | 21.5 |
| p3 | 18 | 0 | 50.18 | -6.69 (5 robots) | ±5.19 | -14.64 .. +1.26 | 12.3 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c +2.22 pts over 5 robots; 1% band ±2.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 91 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.4 a battle over the last 24 (first 24: 19.1) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 209 battles unrun (about 24 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:31:21 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:31:21 start prep
21:31:23 progress pushed to origin claude/pc-matrix-lock-progress (every 15 min)
21:34:47 prep exit=0 in 206 s
21:34:47 start livematch
21:34:47 watching livematch: 3 stop rule(s)
21:35:22 progress livematch: 13/248 (5%) battles, 1329/h, ETA 11 min, 0 failed, skips 6.8/battle (last 100), bb +0.28
21:51:15 livematch exit=0 in 987 s
21:51:15 start scan
21:51:15 watching scan: 4 stop rule(s)
```
