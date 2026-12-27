# Queue pc-matrix: progress

Updated 2026-12-27 17:48:32 PC time (17:48 UTC), runner pid 48388.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 17 min
- `pool` running
- `leaders` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 17 min, 891 battles/h, about 0 min left (ends ~15:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.4, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.16 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.51 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1006 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 993 h before this step started: check it is not stale

### pool

**2805 of 2808 battles** (100%), 0 failed. Running 2.1 h, 1276 battles/h, about 0 min left (ends ~17:48 PC time). Last battle 1 min ago.
Skipped turns a battle: 15.9 overall, first 100 18.8, last 100 13.5; engine disables 84.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 312 | 0 | 83.80 | - | - | - | 16.8 |
| aa | 312 | 0 | 83.62 | -0.18 (52 robots) | ±0.48 | -0.92 .. +0.56 | 16.4 |
| p1 | 312 | 0 | 83.41 | -0.30 (52 robots) | ±0.76 | -1.45 .. +0.86 | 15.9 |
| p2 | 311 | 0 | 80.59 | -3.11 (52 robots) | ±0.88 | -4.46 .. -1.77 | 15.5 |
| p3 | 311 | 0 | 81.58 | -2.13 (52 robots) | ±0.80 | -3.36 .. -0.90 | 15.8 |
| p4 | 311 | 0 | 83.89 | +0.18 (52 robots) | ±0.40 | -0.43 .. +0.80 | 16.3 |
| p5 | 312 | 0 | 83.40 | -0.31 (52 robots) | ±0.74 | -1.44 .. +0.83 | 15.4 |
| p6 | 312 | 0 | 80.68 | -3.03 (52 robots) | ±0.97 | -4.51 .. -1.55 | 15.1 |
| p7 | 312 | 0 | 81.93 | -1.77 (52 robots) | ±0.73 | -2.90 .. -0.65 | 15.5 |

APS = mean difference over the robots read x 52 panel robots / 52 pairings.
A/A: aa - c -0.18 pts over 52 robots; 1% band ±0.66 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2805 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.4 a battle over the last 24 (first 24: 16.5) |
| `stall 45m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:17:09 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
15:17:09 start prep
15:17:12 progress pushed to origin claude/pc-matrix-progress (every 15 min)
15:24:29 prep exit=0 in 440 s
15:24:29 start livematch
15:24:29 watching livematch: 3 stop rule(s)
15:25:13 progress livematch: 19/248 (8%) battles, 1581/h, ETA 9 min, 0 failed, skips 6.3/battle (last 100), bb +0.41
15:41:12 livematch exit=0 in 1002 s
15:41:12 start pool
15:41:12 watching pool: 4 stop rule(s)
15:55:28 progress pool: 351/2808 (12%) battles, 1476/h, ETA 1.7 h, 0 failed, skips 15.8/battle (last 100), aa -1.72, p1 -1.94, p2 -1.56, p3 -1.25, p4 +0.14, p5 -1.56, p6 -2.94, p7 -2.11
16:25:44 progress pool: 1046/2808 (37%) battles, 1380/h, ETA 1.3 h, 0 failed, skips 17.2/battle (last 100), aa -0.37, p1 -0.23, p2 -2.48, p3 -1.84, p4 +0.59, p5 -0.45, p6 -3.13, p7 -1.75
16:56:01 progress pool: 1610/2808 (57%) battles, 1112/h, ETA 1.1 h, 0 failed, skips 15.0/battle (last 100), aa -0.53, p1 -0.14, p2 -2.96, p3 -1.80, p4 +0.44, p5 -0.28, p6 -2.70, p7 -1.95
17:26:19 progress pool: 2355/2808 (84%) battles, 1474/h, ETA 18 min, 0 failed, skips 16.2/battle (last 100), aa -0.11, p1 -0.13, p2 -2.98, p3 -2.18, p4 +0.20, p5 -0.28, p6 -2.87, p7 -1.84
```
