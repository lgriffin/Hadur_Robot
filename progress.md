# Queue pc-pair: progress

Updated 2026-12-31 03:17:55 PC time (03:17 UTC), runner pid 16092.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan-pr` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1051 battles/h, about 0 min left (ends ~02:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.5, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.51 | - | - | - | 13.1 |
| bb | 124 | 0 | 84.00 | +0.32 (31 robots) | ±0.06 | +0.22 .. +0.41 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1089 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1076 h before this step started: check it is not stale

### screen

**1217 of 1548 battles** (79%), 0 failed. Running 44 min, 1674 battles/h, about 12 min left (ends ~03:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.5 overall, first 100 26.5, last 100 22.3; engine disables 73.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 403 | 0 | 78.69 | - | - | - | 19.9 |
| aa | 408 | 0 | 78.93 | +0.24 (129 robots) | ±0.59 | -0.67 .. +1.15 | 18.7 |
| pr | 406 | 0 | 79.82 | +1.02 (129 robots) | ±0.77 | -0.15 .. +2.19 | 19.9 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c +0.24 pts over 129 robots; 1% band ±0.58 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1217 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms pr` | halt | ok | 19.2 a battle over the last 100 (first 100: 21.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 331 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:17:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:17:22 start prep
02:17:25 progress pushed to origin claude/pc-pair-progress (every 15 min)
02:19:27 prep exit=0 in 124 s
02:19:27 start livematch
02:19:27 watching livematch: 3 stop rule(s)
02:20:23 progress livematch: 23/248 (9%) battles, 1469/h, ETA 9 min, 0 failed, skips 8.3/battle (last 100), bb +0.34
02:33:36 livematch exit=0 in 849 s
02:33:36 start screen
02:33:36 watching screen: 4 stop rule(s)
02:50:39 progress screen: 450/1548 (29%) battles, 1583/h, ETA 42 min, 0 failed, skips 18.0/battle (last 100), aa +0.12, pr +1.14
```
