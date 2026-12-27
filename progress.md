# Queue pc-matrix: progress

Updated 2026-12-27 16:47:56 PC time (16:47 UTC), runner pid 48388.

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

**1447 of 2808 battles** (52%), 0 failed. Running 1.1 h, 1200 battles/h, about 1.1 h left (ends ~17:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 18.8, last 100 13.8; engine disables 35.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 162 | 0 | 83.88 | - | - | - | 16.2 |
| aa | 159 | 0 | 83.28 | -0.60 (52 robots) | ±0.78 | -1.80 .. +0.60 | 16.8 |
| p1 | 159 | 0 | 83.46 | -0.18 (52 robots) | ±1.00 | -1.71 .. +1.35 | 14.6 |
| p2 | 161 | 0 | 80.72 | -2.91 (52 robots) | ±1.05 | -4.52 .. -1.31 | 14.8 |
| p3 | 161 | 0 | 81.80 | -1.84 (52 robots) | ±0.82 | -3.10 .. -0.58 | 16.5 |
| p4 | 161 | 0 | 84.07 | +0.44 (52 robots) | ±0.68 | -0.61 .. +1.48 | 15.8 |
| p5 | 162 | 0 | 83.11 | -0.52 (52 robots) | ±1.00 | -2.05 .. +1.00 | 15.3 |
| p6 | 162 | 0 | 80.85 | -2.79 (52 robots) | ±1.10 | -4.47 .. -1.10 | 14.9 |
| p7 | 160 | 0 | 81.77 | -1.86 (52 robots) | ±0.93 | -3.29 .. -0.44 | 15.2 |

APS = mean difference over the robots read x 52 panel robots / 52 pairings.
A/A: aa - c -0.60 pts over 52 robots; 1% band ±0.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1447 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.2 a battle over the last 24 (first 24: 16.5) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1361 battles unrun (about 1.1 h); every battle already fought is kept and a rerun resumes from it.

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
```
