# Queue pc-matrix-shield: progress

Updated 2026-12-27 19:11:46 PC time (19:11 UTC), runner pid 40048.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 907 battles/h, about 0 min left (ends ~19:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.2, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.65 | - | - | - | 11.3 |
| bb | 124 | 0 | 83.57 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.42 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1009 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 996 h before this step started: check it is not stale

### scan

**303 of 1728 battles** (18%), 0 failed. Running 7 min, 2573 battles/h, about 33 min left (ends ~19:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.1 overall, first 100 14.3, last 100 13.8; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 34 | 0 | 93.63 | - | - | - | 14.8 |
| aa | 35 | 0 | 94.24 | +0.42 (19 robots) | ±1.09 | -1.25 .. +2.09 | 13.8 |
| s1 | 34 | 0 | 93.70 | -0.31 (19 robots) | ±1.09 | -1.99 .. +1.36 | 14.1 |
| s2 | 33 | 0 | 91.82 | -2.31 (19 robots) | ±2.26 | -5.77 .. +1.15 | 13.9 |
| s3 | 36 | 0 | 91.76 | -2.38 (19 robots) | ±2.89 | -6.80 .. +2.04 | 13.5 |
| s4 | 34 | 0 | 91.30 | -2.43 (18 robots) | ±1.92 | -5.37 .. +0.51 | 14.1 |
| s5 | 31 | 0 | 91.15 | -2.95 (18 robots) | ±2.05 | -6.09 .. +0.19 | 14.1 |
| s6 | 33 | 0 | 90.42 | -3.79 (19 robots) | ±2.18 | -7.13 .. -0.44 | 13.6 |
| s7 | 33 | 0 | 90.50 | -3.71 (19 robots) | ±2.69 | -7.83 .. +0.42 | 15.2 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.42 pts over 19 robots; 1% band ±2.00 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 303 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.2 a battle over the last 24 (first 24: 15.3) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1425 battles unrun (about 33 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:41:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:41:32 start prep
18:41:35 progress pushed to origin claude/pc-matrix-shield-progress (every 15 min)
18:48:18 prep exit=0 in 405 s
18:48:18 start livematch
18:48:18 watching livematch: 3 stop rule(s)
18:48:35 progress livematch: 2/248 (1%) battles, 421/h, ETA 35 min, 0 failed, skips 8.0/battle (last 100), bb +0.15
19:04:42 livematch exit=0 in 983 s
19:04:42 start scan
19:04:42 watching scan: 4 stop rule(s)
```
