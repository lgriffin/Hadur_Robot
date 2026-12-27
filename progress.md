# Queue pc-matrix-lock: progress

Updated 2026-12-27 22:16:40 PC time (22:16 UTC), runner pid 3916.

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

**251 of 300 battles** (84%), 0 failed. Running 25 min, 592 battles/h, about 5 min left (ends ~22:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 100 13.9, last 100 11.6; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 53 | 0 | 56.73 | - | - | - | 12.2 |
| aa | 52 | 0 | 58.28 | +1.56 (5 robots) | ±4.16 | -4.81 .. +7.92 | 12.6 |
| r | 48 | 0 | 61.39 | +3.88 (5 robots) | ±5.80 | -5.01 .. +12.76 | 11.9 |
| ox | 50 | 0 | 54.66 | -2.85 (5 robots) | ±3.01 | -7.46 .. +1.75 | 15.0 |
| p3 | 48 | 0 | 51.51 | -6.00 (5 robots) | ±7.17 | -16.98 .. +4.98 | 11.7 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c +1.56 pts over 5 robots; 1% band ±1.61 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 251 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.4 a battle over the last 24 (first 24: 19.1) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 49 battles unrun (about 5 min); every battle already fought is kept and a rerun resumes from it.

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
22:05:36 progress scan: 137/300 (46%) battles, 573/h, ETA 17 min, 0 failed, skips 12.6/battle (last 100), aa +1.75, r +5.67, ox -1.54, p3 -5.96
```
