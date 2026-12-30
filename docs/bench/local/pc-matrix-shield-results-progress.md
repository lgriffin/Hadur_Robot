# Queue pc-matrix-shield: progress

Updated 2026-12-27 19:50:09 PC time (19:50 UTC), runner pid 40048.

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

**1727 of 1728 battles** (100%), 0 failed. Running 45 min, 2194 battles/h, about 0 min left (ends ~19:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.8 overall, first 100 14.3, last 100 12.8; engine disables 12.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 94.41 | - | - | - | 13.7 |
| aa | 192 | 0 | 94.45 | +0.05 (24 robots) | ±0.59 | -0.85 .. +0.94 | 14.0 |
| s1 | 192 | 0 | 93.77 | -0.66 (24 robots) | ±0.59 | -1.57 .. +0.25 | 13.7 |
| s2 | 192 | 0 | 92.97 | -1.46 (24 robots) | ±1.38 | -3.56 .. +0.65 | 14.1 |
| s3 | 192 | 0 | 92.41 | -2.02 (24 robots) | ±1.59 | -4.45 .. +0.42 | 13.7 |
| s4 | 192 | 0 | 92.46 | -1.97 (24 robots) | ±1.42 | -4.15 .. +0.20 | 13.8 |
| s5 | 191 | 0 | 92.47 | -1.96 (24 robots) | ±1.35 | -4.02 .. +0.10 | 13.4 |
| s6 | 192 | 0 | 91.10 | -3.33 (24 robots) | ±1.68 | -5.89 .. -0.76 | 13.3 |
| s7 | 192 | 0 | 91.14 | -3.29 (24 robots) | ±1.94 | -6.26 .. -0.33 | 14.1 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.05 pts over 24 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1727 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 15.3) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
19:49:09 progress scan: 1725/1728 (100%) battles, 2262/h, ETA 0 min, 0 failed, skips 12.9/battle (last 100), aa +0.05, s1 -0.66, s2 -1.46, s3 -2.02, s4 -1.97, s5 -1.96, s6 -3.33, s7 -3.29
```
