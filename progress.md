# Queue pc-flat-on3: progress

Updated 2026-12-12 15:18:28 PC time (15:18 UTC), runner pid 124760.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `screen` running
- `pick` pending
- `prep2` pending
- `confirm` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 860 battles/h, about 0 min left (ends ~14:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.75 | - | - | - | 10.7 |
| bb | 62 | 0 | 84.12 | +0.37 (31 robots) | ±0.08 | +0.25 .. +0.48 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 645 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 632 h before this step started: check it is not stale

### screen

**1149 of 2124 battles** (54%), 0 failed. Running 20 min, 3511 battles/h, about 17 min left (ends ~15:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.0 overall, first 100 19.0, last 100 17.7; engine disables 33.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 384 | 0 | 90.45 | - | - | - | 17.7 |
| aa | 384 | 0 | 90.04 | -0.04 (168 robots) | ±0.05 | -0.12 .. +0.04 | 18.1 |
| fo | 381 | 0 | 90.62 | +0.04 (167 robots) | ±0.05 | -0.04 .. +0.11 | 18.2 |

APS = mean difference over the robots read x 177 panel robots / 1217 pairings.
A/A: aa - c -0.26 pts over 168 robots; 1% band ±0.60 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1149 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 40 over 200` | halt | ok | 16.4 a battle over the last 200 (first 200: 18.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.26 pts over 168 robots, stop band ±0.69 |

Stopping now would leave 975 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:48:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:48:08 start prep
14:48:11 progress pushed to origin claude/pc-flat-on3-progress (every 15 min)
14:50:11 prep exit=0 in 122 s
14:50:11 start livematch
14:50:11 watching livematch: 3 stop rule(s)
14:51:10 progress livematch: 24/124 (19%) battles, 1478/h, ETA 4 min, 0 failed, skips 4.8/battle (last 100), bb +0.31
14:58:50 livematch exit=0 in 518 s
14:58:50 start screen
14:58:50 watching screen: 5 stop rule(s)
```
