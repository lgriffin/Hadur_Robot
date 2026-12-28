# Queue pc-new-form-screen: progress

Updated 2026-12-28 17:42:36 PC time (17:42 UTC), runner pid 53216.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1101 battles/h, about 0 min left (ends ~17:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.7, last 100 8.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.31 | - | - | - | 13.0 |
| bb | 124 | 0 | 83.90 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1032 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1019 h before this step started: check it is not stale

### screen

**529 of 696 battles** (76%), 0 failed. Running 14 min, 2240 battles/h, about 4 min left (ends ~17:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.9 overall, first 100 24.6, last 100 23.1; engine disables 65.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 265 | 0 | 89.49 | - | - | - | 25.0 |
| nf | 264 | 0 | 73.12 | -16.39 (263 robots) | ±1.25 | -18.31 .. -14.47 | 22.8 |

APS = mean difference over the robots read x 348 panel robots / 348 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 529 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 167 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:12:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:12:20 start prep
17:12:23 progress pushed to origin claude/pc-new-form-screen-progress (every 15 min)
17:14:55 prep exit=0 in 154 s
17:14:55 start livematch
17:14:55 watching livematch: 3 stop rule(s)
17:15:22 progress livematch: 8/248 (3%) battles, 1058/h, ETA 14 min, 0 failed, skips 9.1/battle (last 100), bb +0.20
17:28:26 livematch exit=0 in 811 s
17:28:26 start screen
17:28:26 watching screen: 3 stop rule(s)
```
