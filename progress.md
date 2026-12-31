# Queue pc-span-aim: progress

Updated 2026-12-31 00:49:48 PC time (00:49 UTC), runner pid 20368.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan-sp` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~00:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.5 overall, first 100 7.2, last 100 9.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.23 | - | - | - | 13.4 |
| bb | 124 | 0 | 83.72 | +0.34 (31 robots) | ±0.08 | +0.22 .. +0.46 | 3.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1086 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1073 h before this step started: check it is not stale

### screen

**797 of 1548 battles** (51%), 0 failed. Running 30 min, 1618 battles/h, about 28 min left (ends ~01:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.8 overall, first 100 24.7, last 100 15.9; engine disables 41.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 266 | 0 | 78.66 | - | - | - | 17.8 |
| aa | 265 | 0 | 78.84 | +0.17 (126 robots) | ±0.63 | -0.79 .. +1.14 | 18.4 |
| sp | 266 | 0 | 79.41 | +0.67 (126 robots) | ±0.64 | -0.32 .. +1.65 | 17.3 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c +0.17 pts over 126 robots; 1% band ±0.72 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 797 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms sp` | halt | ok | 15.7 a battle over the last 100 (first 100: 20.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 751 battles unrun (about 28 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:04:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:04:23 start prep
00:04:26 progress pushed to origin claude/pc-span-aim-progress (every 15 min)
00:06:26 prep exit=0 in 123 s
00:06:26 start livematch
00:06:26 watching livematch: 3 stop rule(s)
00:07:25 progress livematch: 36/248 (15%) battles, 2221/h, ETA 6 min, 0 failed, skips 7.0/battle (last 100), bb +0.15
00:20:15 livematch exit=0 in 828 s
00:20:15 start screen
00:20:15 watching screen: 4 stop rule(s)
00:37:41 progress screen: 503/1548 (32%) battles, 1731/h, ETA 36 min, 0 failed, skips 16.3/battle (last 100), aa +0.30, sp +0.43
```
