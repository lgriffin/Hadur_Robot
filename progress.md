# Queue pc-dodge: progress

Updated 2026-12-31 08:38:51 PC time (08:38 UTC), runner pid 24396.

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

**380 of 1936 battles** (20%), 0 failed. Running 13 min, 1776 battles/h, about 53 min left (ends ~09:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.9 overall, first 100 22.8, last 100 16.9; engine disables 21.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 95 | 0 | 79.99 | - | - | - | 20.5 |
| aa | 93 | 0 | 79.93 | -0.60 (67 robots) | ±0.98 | -2.09 .. +0.90 | 18.1 |
| pd | 96 | 0 | 81.75 | +1.75 (67 robots) | ±0.96 | +0.28 .. +3.21 | 19.6 |
| pg | 96 | 0 | 81.00 | +1.20 (67 robots) | ±1.55 | -1.17 .. +3.56 | 17.6 |

APS = mean difference over the robots read x 121 panel robots / 121 pairings.
A/A: aa - c -0.60 pts over 67 robots; 1% band ±1.22 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 380 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms pd` | halt | waiting | 96 of 100 battles to read |
| `skips 60 over 100 arms pg` | halt | waiting | 96 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1556 battles unrun (about 53 min); every battle already fought is kept and a rerun resumes from it.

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
```
