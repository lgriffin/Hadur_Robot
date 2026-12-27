# Queue pc-matrix: progress

Updated 2026-12-27 16:02:32 PC time (16:02 UTC), runner pid 48388.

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

**504 of 2808 battles** (18%), 0 failed. Running 21 min, 1418 battles/h, about 1.6 h left (ends ~17:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.5 overall, first 100 18.8, last 100 15.2; engine disables 18.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 55 | 0 | 84.76 | - | - | - | 17.6 |
| aa | 57 | 0 | 83.84 | -0.96 (38 robots) | ±1.20 | -2.79 .. +0.87 | 16.7 |
| p1 | 56 | 0 | 83.10 | -0.97 (37 robots) | ±1.67 | -3.52 .. +1.58 | 15.4 |
| p2 | 57 | 0 | 81.37 | -3.01 (38 robots) | ±1.63 | -5.51 .. -0.51 | 14.5 |
| p3 | 56 | 0 | 81.48 | -2.18 (37 robots) | ±1.15 | -3.94 .. -0.42 | 17.6 |
| p4 | 54 | 0 | 83.98 | +0.18 (36 robots) | ±0.92 | -1.23 .. +1.59 | 17.0 |
| p5 | 57 | 0 | 83.31 | -1.04 (38 robots) | ±1.61 | -3.50 .. +1.41 | 17.1 |
| p6 | 56 | 0 | 80.57 | -3.39 (37 robots) | ±1.40 | -5.53 .. -1.25 | 16.5 |
| p7 | 56 | 0 | 82.03 | -2.23 (37 robots) | ±1.20 | -4.06 .. -0.40 | 16.4 |

APS = mean difference over the robots read x 52 panel robots / 52 pairings.
A/A: aa - c -0.96 pts over 38 robots; 1% band ±1.57 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 504 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.3 a battle over the last 24 (first 24: 16.5) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2304 battles unrun (about 1.6 h); every battle already fought is kept and a rerun resumes from it.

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
