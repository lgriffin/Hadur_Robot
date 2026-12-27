# Queue pc-matrix: progress

Updated 2026-12-27 16:17:39 PC time (16:17 UTC), runner pid 48388.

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

**842 of 2808 battles** (30%), 0 failed. Running 36 min, 1312 battles/h, about 1.5 h left (ends ~17:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 18.8, last 100 14.4; engine disables 21.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 94 | 0 | 83.89 | - | - | - | 15.8 |
| aa | 94 | 0 | 83.62 | -0.26 (47 robots) | ±0.95 | -1.71 .. +1.18 | 16.0 |
| p1 | 91 | 0 | 82.89 | -0.79 (47 robots) | ±1.33 | -2.82 .. +1.24 | 15.0 |
| p2 | 91 | 0 | 80.95 | -2.91 (47 robots) | ±1.37 | -5.01 .. -0.80 | 14.2 |
| p3 | 95 | 0 | 81.58 | -2.17 (47 robots) | ±0.98 | -3.66 .. -0.67 | 17.0 |
| p4 | 95 | 0 | 84.27 | +0.38 (47 robots) | ±0.73 | -0.74 .. +1.51 | 15.5 |
| p5 | 95 | 0 | 83.18 | -0.48 (47 robots) | ±1.11 | -2.18 .. +1.21 | 15.9 |
| p6 | 94 | 0 | 80.40 | -3.33 (47 robots) | ±1.10 | -5.01 .. -1.65 | 15.3 |
| p7 | 93 | 0 | 81.81 | -1.93 (47 robots) | ±0.98 | -3.42 .. -0.44 | 16.1 |

APS = mean difference over the robots read x 52 panel robots / 52 pairings.
A/A: aa - c -0.26 pts over 47 robots; 1% band ±1.21 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 842 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.2 a battle over the last 24 (first 24: 16.5) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1966 battles unrun (about 1.5 h); every battle already fought is kept and a rerun resumes from it.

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
```
