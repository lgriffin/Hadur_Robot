# Queue pc-cigaret: progress

Updated 2026-12-11 05:35:02 PC time (05:35 UTC), runner pid 115500.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 7 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 996 battles/h, about 0 min left (ends ~05:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.5, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.40 | - | - | - | 10.5 |
| bb | 62 | 0 | 83.67 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 612 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 599 h before this step started: check it is not stale

### screen

**121 of 128 battles** (95%), 0 failed. Running 4 min, 1687 battles/h, about 0 min left (ends ~05:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 11.3, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 30 | 0 | 74.83 | - | - | - | 11.0 |
| aa | 31 | 0 | 73.85 | -0.00 (2 robots) | ±0.01 | -0.01 .. +0.01 | 11.5 |
| sa | 30 | 0 | 78.53 | +0.01 (2 robots) | ±0.02 | -0.03 .. +0.04 | 10.5 |
| sx | 30 | 0 | 88.39 | +0.02 (2 robots) | ±0.03 | -0.02 .. +0.06 | 11.4 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.
A/A: aa - c -0.98 pts over 2 robots; 1% band ±2.11 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 121 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 13.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:20:55 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:20:55 start prep
05:20:57 progress pushed to origin claude/pc-cigaret-progress (every 15 min)
05:23:15 prep exit=0 in 140 s
05:23:15 start livematch
05:23:15 watching livematch: 3 stop rule(s)
05:23:56 progress livematch: 15/124 (12%) battles, 1337/h, ETA 5 min, 0 failed, skips 5.0/battle (last 100), bb +0.42
05:30:44 livematch exit=0 in 448 s
05:30:44 start screen
05:30:44 watching screen: 4 stop rule(s)
```
