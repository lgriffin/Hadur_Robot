# Queue pc-flat-on3: progress

Updated 2026-12-12 15:03:17 PC time (15:03 UTC), runner pid 124760.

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

**286 of 2124 battles** (13%), 0 failed. Running 4 min, 3867 battles/h, about 29 min left (ends ~15:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.1 overall, first 100 19.0, last 100 17.4; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 93 | 0 | 91.52 | - | - | - | 18.4 |
| aa | 98 | 0 | 90.99 | -0.03 (74 robots) | ±0.09 | -0.17 .. +0.11 | 17.8 |
| fo | 95 | 0 | 90.66 | -0.02 (73 robots) | ±0.08 | -0.14 .. +0.11 | 17.9 |

APS = mean difference over the robots read x 177 panel robots / 1217 pairings.
A/A: aa - c -0.19 pts over 74 robots; 1% band ±1.20 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 286 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 40 over 200` | halt | ok | 17.7 a battle over the last 200 (first 200: 18.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 13%) |

Stopping now would leave 1838 battles unrun (about 29 min); every battle already fought is kept and a rerun resumes from it.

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
