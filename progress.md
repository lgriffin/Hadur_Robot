# Queue pc-span-aim: progress

Updated 2026-12-31 01:20:05 PC time (01:20 UTC), runner pid 20368.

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

**1546 of 1548 battles** (100%), 0 failed. Running 60 min, 1490 battles/h, about 0 min left (ends ~01:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.8 overall, first 100 24.7, last 100 17.7; engine disables 98.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 516 | 0 | 78.78 | - | - | - | 19.5 |
| aa | 515 | 0 | 78.80 | +0.02 (129 robots) | ±0.44 | -0.66 .. +0.69 | 18.9 |
| sp | 515 | 0 | 79.44 | +0.65 (129 robots) | ±0.40 | +0.04 .. +1.27 | 18.1 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c +0.02 pts over 129 robots; 1% band ±0.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1546 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms sp` | halt | ok | 18.7 a battle over the last 100 (first 100: 20.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
01:07:58 progress screen: 1327/1548 (86%) battles, 1638/h, ETA 8 min, 0 failed, skips 17.3/battle (last 100), aa +0.33, sp +0.55
```
