# Queue pc-plan-screen: progress

Updated 2026-12-07 00:54:06 PC time (00:54 UTC), runner pid 127428.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `pilot` running
- `learner` pending
- `field` pending
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 939 battles/h, about 0 min left (ends ~00:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.46 | - | - | - | 10.2 |
| bb | 62 | 0 | 83.73 | +0.36 (31 robots) | ±0.06 | +0.28 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 511 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 498 h before this step started: check it is not stale

### pilot

**662 of 672 battles** (99%), 0 failed. Running 18 min, 2207 battles/h, about 0 min left (ends ~00:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 100 13.7, last 100 11.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 84.36 | - | - | - | 11.6 |
| aa | 93 | 0 | 84.97 | +0.61 (24 robots) | ±1.28 | -1.35 .. +2.57 | 11.9 |
| pla | 95 | 0 | 80.71 | -3.92 (24 robots) | ±2.27 | -7.40 .. -0.45 | 11.4 |
| plb | 93 | 0 | 79.63 | -5.01 (24 robots) | ±2.05 | -8.15 .. -1.86 | 12.1 |
| plc | 94 | 0 | 80.05 | -4.59 (24 robots) | ±1.72 | -7.22 .. -1.96 | 12.2 |
| pld | 95 | 0 | 80.57 | -4.07 (24 robots) | ±2.32 | -7.63 .. -0.51 | 12.1 |
| ple | 96 | 0 | 81.06 | -3.57 (24 robots) | ±1.79 | -6.31 .. -0.83 | 12.3 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.61 pts over 24 robots; 1% band ±1.20 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 662 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 96 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 10 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:23:49 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:23:49 start prep
00:23:51 progress pushed to origin claude/pc-plan-screen-progress (every 15 min)
00:28:11 prep exit=0 in 262 s
00:28:11 start livematch
00:28:11 watching livematch: 3 stop rule(s)
00:28:51 progress livematch: 18/124 (15%) battles, 1649/h, ETA 4 min, 0 failed, skips 5.1/battle (last 100), bb +0.23
00:36:07 livematch exit=0 in 475 s
00:36:07 start pilot
00:36:07 watching pilot: 4 stop rule(s)
```
