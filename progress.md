# Queue pc-cross: progress

Updated 2026-12-08 04:46:14 PC time (04:46 UTC), runner pid 132772.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 4 min
- `screen` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 941 battles/h, about 0 min left (ends ~04:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.93 | - | - | - | 10.2 |
| bb | 62 | 0 | 84.66 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.45 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 539 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 526 h before this step started: check it is not stale

### pilot

**80 of 80 battles** (100%), 0 failed. Running 4 min, 1306 battles/h, about 0 min left (ends ~04:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 80 11.9, last 80 11.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 75.84 | - | - | - | 11.2 |
| aa | 16 | 0 | 75.88 | +0.04 (8 robots) | ±1.46 | -2.20 .. +2.27 | 11.8 |
| sv | 16 | 0 | 79.25 | +3.39 (8 robots) | ±7.61 | -8.26 .. +15.04 | 11.4 |
| svk | 16 | 0 | 85.01 | +9.15 (8 robots) | ±7.28 | -1.99 .. +20.29 | 13.3 |
| cx | 16 | 0 | 82.27 | +6.41 (8 robots) | ±11.32 | -10.92 .. +23.73 | 11.8 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c +0.04 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 80 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### screen

**17 of 3816 battles** (0%), 0 failed. Running 1 min, 1901 battles/h, about 2.0 h left (ends ~06:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 17 12.7, last 17 12.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 6 | 0 | 85.25 | - | - | - | 12.5 |
| aa | 3 | 0 | 90.54 | +0.20 (1 robots) | - | - | 12.3 |
| sv | 4 | 0 | 88.09 | +14.68 (1 robots) | - | - | 18.8 |
| svk | 2 | 0 | 94.53 | - | - | - | 14.5 |
| cx | 0 | 0 | - | - | - | - | - |
| ru | 2 | 0 | 94.72 | +11.78 (1 robots) | - | - | 0.0 |

APS = mean difference over the robots read x 53 panel robots / 53 pairings.
A/A: aa - c +0.20 pts over 1 robots; 1% band ±11.68 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 17 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | waiting | 6 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3799 battles unrun (about 2.0 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm ru's jar opponents/rival.jar was built 63 h before this step started: check it is not stale

### Queue log (last lines)

```
04:31:07 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
04:31:07 start prep
04:31:09 progress pushed to origin claude/pc-cross-progress (every 15 min)
04:34:07 prep exit=0 in 180 s
04:34:07 start livematch
04:34:07 watching livematch: 3 stop rule(s)
04:34:08 progress livematch: 0/124 (0%) battles, 0 failed
04:42:01 livematch exit=0 in 474 s
04:42:01 start pilot
04:42:01 watching pilot: 3 stop rule(s)
04:45:42 pilot exit=0 in 220 s
04:45:42 start screen
04:45:42 watching screen: 4 stop rule(s)
```
