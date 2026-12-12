# Queue pc-flat-on3: progress

Updated 2026-12-12 15:33:39 PC time (15:33 UTC), runner pid 124760.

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

**1986 of 2124 battles** (94%), 0 failed. Running 35 min, 3358 battles/h, about 2 min left (ends ~15:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.7 overall, first 100 19.0, last 100 16.2; engine disables 54.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 662 | 0 | 90.41 | - | - | - | 17.7 |
| aa | 663 | 0 | 90.36 | -0.01 (177 robots) | ±0.03 | -0.06 .. +0.04 | 17.5 |
| fo | 661 | 0 | 90.51 | +0.02 (177 robots) | ±0.03 | -0.03 .. +0.07 | 18.0 |

APS = mean difference over the robots read x 177 panel robots / 1217 pairings.
A/A: aa - c -0.06 pts over 177 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1986 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 40 over 200` | halt | ok | 16.7 a battle over the last 200 (first 200: 18.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.06 pts over 177 robots, stop band ±0.53 |

Stopping now would leave 138 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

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
15:21:31 progress screen: 1310/2124 (62%) battles, 3466/h, ETA 14 min, 0 failed, skips 15.6/battle (last 100), aa -0.04, fo +0.03
```
