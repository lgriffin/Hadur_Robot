# Queue pc-yield-close: progress

Updated 2026-12-30 00:32:47 PC time (00:32 UTC), runner pid 56560.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1073 battles/h, about 0 min left (ends ~00:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.2, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.08 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.50 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.42 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1062 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1049 h before this step started: check it is not stale

### screen

**1467 of 2416 battles** (61%), 0 failed. Running 30 min, 2982 battles/h, about 19 min left (ends ~00:51 PC time). Last battle -0 min ago.
Skipped turns a battle: 21.6 overall, first 100 21.4, last 100 20.4; engine disables 146.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 733 | 0 | 96.64 | - | - | - | 21.7 |
| ln | 734 | 0 | 96.50 | -0.14 (151 robots) | ±0.26 | -0.54 .. +0.25 | 21.4 |

APS = mean difference over the robots read x 151 panel robots / 151 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1467 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.8 a battle over the last 24 (first 24: 24.2) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 949 battles unrun (about 19 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:47:19 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:47:19 start prep
23:47:22 progress pushed to origin claude/pc-yield-close-progress (every 15 min)
23:49:24 prep exit=0 in 124 s
23:49:24 start livematch
23:49:24 watching livematch: 3 stop rule(s)
23:50:21 progress livematch: 30/248 (12%) battles, 1884/h, ETA 7 min, 0 failed, skips 6.3/battle (last 100), bb +0.36
00:03:15 livematch exit=0 in 831 s
00:03:15 start screen
00:03:15 watching screen: 4 stop rule(s)
00:20:39 progress screen: 884/2416 (37%) battles, 3049/h, ETA 30 min, 0 failed, skips 22.6/battle (last 100), ln -0.14
```
