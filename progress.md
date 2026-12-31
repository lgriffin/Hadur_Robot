# Queue pc-dodge: progress

Updated 2026-12-31 09:09:08 PC time (09:09 UTC), runner pid 24396.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 15 min
- `screen` running
- `select` pending
- `scan-pd` pending
- `scan-pg` pending
- `read` pending
- `results` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1022 battles/h, about 0 min left (ends ~08:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.5, last 100 8.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.30 | - | - | - | 13.1 |
| bb | 124 | 0 | 83.78 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1094 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1081 h before this step started: check it is not stale

### screen

**1264 of 1936 battles** (65%), 0 failed. Running 43 min, 1748 battles/h, about 23 min left (ends ~09:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.6 overall, first 100 22.8, last 100 20.1; engine disables 63.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 315 | 0 | 79.23 | - | - | - | 19.5 |
| aa | 316 | 0 | 79.15 | -0.06 (120 robots) | ±0.67 | -1.09 .. +0.96 | 18.5 |
| pd | 318 | 0 | 81.39 | +2.18 (120 robots) | ±0.73 | +1.06 .. +3.30 | 18.5 |
| pg | 315 | 0 | 81.43 | +2.38 (120 robots) | ±0.91 | +1.00 .. +3.77 | 17.9 |

APS = mean difference over the robots read x 121 panel robots / 121 pairings.
A/A: aa - c -0.06 pts over 120 robots; 1% band ±0.66 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1264 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms pd` | halt | ok | 17.5 a battle over the last 100 (first 100: 19.5) |
| `skips 60 over 100 arms pg` | halt | ok | 18.5 a battle over the last 100 (first 100: 17.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 672 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:08:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
08:08:35 start prep
08:08:37 progress pushed to origin claude/pc-dodge-progress (every 15 min)
08:11:26 prep exit=0 in 171 s
08:11:26 start livematch
08:11:26 watching livematch: 3 stop rule(s)
08:11:36 progress livematch: 0/248 (0%) battles, 0 failed
08:26:00 livematch exit=0 in 873 s
08:26:00 start screen
08:26:00 watching screen: 5 stop rule(s)
08:41:52 progress screen: 468/1936 (24%) battles, 1770/h, ETA 50 min, 0 failed, skips 17.2/battle (last 100), aa -0.11, pd +2.01, pg +1.40
```
