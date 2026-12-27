# Queue pc-matrix-shield: progress

Updated 2026-12-27 19:42:05 PC time (19:42 UTC), runner pid 40048.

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

**1487 of 1728 battles** (86%), 0 failed. Running 37 min, 2346 battles/h, about 6 min left (ends ~19:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.8 overall, first 100 14.3, last 100 14.0; engine disables 12.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 165 | 0 | 94.41 | - | - | - | 13.8 |
| aa | 165 | 0 | 94.32 | -0.10 (24 robots) | ±0.56 | -0.96 .. +0.76 | 14.2 |
| s1 | 165 | 0 | 93.77 | -0.60 (24 robots) | ±0.63 | -1.56 .. +0.37 | 13.7 |
| s2 | 164 | 0 | 92.81 | -1.56 (24 robots) | ±1.44 | -3.76 .. +0.64 | 14.3 |
| s3 | 167 | 0 | 92.35 | -2.01 (24 robots) | ±1.61 | -4.48 .. +0.45 | 13.8 |
| s4 | 166 | 0 | 92.41 | -1.96 (24 robots) | ±1.49 | -4.23 .. +0.32 | 13.9 |
| s5 | 165 | 0 | 92.45 | -1.92 (24 robots) | ±1.32 | -3.94 .. +0.11 | 13.4 |
| s6 | 164 | 0 | 91.10 | -3.27 (24 robots) | ±1.73 | -5.92 .. -0.61 | 13.4 |
| s7 | 166 | 0 | 91.13 | -3.24 (24 robots) | ±1.99 | -6.28 .. -0.20 | 14.2 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.10 pts over 24 robots; 1% band ±0.91 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1487 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.1 a battle over the last 24 (first 24: 15.3) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 241 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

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
