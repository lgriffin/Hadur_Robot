# Queue pc-matrix-shield: progress

Updated 2026-12-27 19:26:55 PC time (19:26 UTC), runner pid 40048.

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

**871 of 1728 battles** (50%), 0 failed. Running 22 min, 2353 battles/h, about 22 min left (ends ~19:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 14.3, last 100 13.1; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 97 | 0 | 94.14 | - | - | - | 14.1 |
| aa | 97 | 0 | 94.28 | +0.13 (24 robots) | ±0.69 | -0.92 .. +1.19 | 13.5 |
| s1 | 96 | 0 | 93.56 | -0.64 (24 robots) | ±0.61 | -1.57 .. +0.29 | 13.4 |
| s2 | 95 | 0 | 92.70 | -1.50 (24 robots) | ±1.54 | -3.85 .. +0.85 | 13.4 |
| s3 | 98 | 0 | 92.34 | -1.86 (24 robots) | ±1.75 | -4.54 .. +0.81 | 13.3 |
| s4 | 98 | 0 | 92.65 | -1.55 (24 robots) | ±1.41 | -3.71 .. +0.60 | 13.5 |
| s5 | 97 | 0 | 92.08 | -2.12 (24 robots) | ±1.47 | -4.38 .. +0.14 | 13.4 |
| s6 | 95 | 0 | 91.46 | -2.74 (24 robots) | ±1.72 | -5.37 .. -0.12 | 13.1 |
| s7 | 98 | 0 | 91.01 | -3.19 (24 robots) | ±1.97 | -6.21 .. -0.17 | 14.2 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.13 pts over 24 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 871 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.5 a battle over the last 24 (first 24: 15.3) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 857 battles unrun (about 22 min); every battle already fought is kept and a rerun resumes from it.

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
19:18:51 progress scan: 586/1728 (34%) battles, 2487/h, ETA 28 min, 0 failed, skips 13.3/battle (last 100), aa +0.47, s1 -0.55, s2 -1.74, s3 -1.83, s4 -2.02, s5 -1.94, s6 -3.27, s7 -3.12
```
