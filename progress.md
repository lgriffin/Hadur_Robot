# Queue pc-lines-zu: progress

Updated 2026-12-28 20:04:13 PC time (20:04 UTC), runner pid 9040.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1100 battles/h, about 0 min left (ends ~19:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 6.6, last 100 8.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.39 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.85 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 3.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1034 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1021 h before this step started: check it is not stale

### screen

**1120 of 1568 battles** (71%), 0 failed. Running 15 min, 4558 battles/h, about 6 min left (ends ~20:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 100 18.5, last 100 19.9; engine disables 30.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 560 | 0 | 94.13 | - | - | - | 18.1 |
| ln | 560 | 0 | 93.45 | -0.71 (193 robots) | ±0.46 | -1.42 .. -0.01 | 18.6 |

APS = mean difference over the robots read x 196 panel robots / 196 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1120 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 18.7 a battle over the last 24 (first 24: 18.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 448 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:33:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:33:54 start prep
19:33:56 progress pushed to origin claude/pc-lines-zu-progress (every 15 min)
19:35:57 prep exit=0 in 122 s
19:35:57 start livematch
19:35:57 watching livematch: 3 stop rule(s)
19:36:55 progress livematch: 22/248 (9%) battles, 1356/h, ETA 10 min, 0 failed, skips 7.7/battle (last 100), bb +0.33
19:49:28 livematch exit=0 in 811 s
19:49:28 start screen
19:49:28 watching screen: 4 stop rule(s)
```
