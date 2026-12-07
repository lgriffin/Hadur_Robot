# Queue pc-plan-screen: progress

Updated 2026-12-07 23:39:29 PC time (23:39 UTC), runner pid 134216.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 4 min
- `pilot` done, exit 0 in 17 min
- `learner` running
- `field` pending
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed, 117 read back from an earlier run. Running 4 min, 104 battles/h, about 0 min left (ends ~23:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 7 5.4, last 7 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.03 | - | - | - | 10.8 |
| bb | 62 | 0 | 84.70 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 533 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 521 h before this step started: check it is not stale

### pilot

**480 of 480 battles** (100%), 0 failed. Running 17 min, 1647 battles/h, about 0 min left (ends ~23:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.4, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 84.62 | - | - | - | 11.6 |
| aa | 96 | 0 | 84.57 | -0.04 (24 robots) | ±1.32 | -2.06 .. +1.98 | 11.2 |
| pla | 96 | 0 | 84.41 | -0.19 (24 robots) | ±0.44 | -0.86 .. +0.49 | 11.9 |
| plb | 96 | 0 | 84.16 | -0.44 (24 robots) | ±0.61 | -1.37 .. +0.49 | 11.4 |
| plc | 96 | 0 | 83.38 | -1.22 (24 robots) | ±0.60 | -2.14 .. -0.30 | 11.4 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.04 pts over 24 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 480 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 96 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### learner

**295 of 2880 battles** (10%), 0 failed. Running 6 min, 3113 battles/h, about 50 min left (ends ~00:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.3 overall, first 100 12.6, last 100 12.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 59 | 0 | 85.54 | - | - | - | 11.8 |
| aa | 61 | 0 | 85.42 | -0.12 (23 robots) | ±1.23 | -2.00 .. +1.77 | 12.4 |
| pla | 59 | 0 | 85.25 | -0.24 (23 robots) | ±1.61 | -2.70 .. +2.21 | 12.3 |
| plb | 58 | 0 | 83.47 | -1.52 (23 robots) | ±1.33 | -3.56 .. +0.53 | 12.0 |
| plc | 58 | 0 | 82.98 | -2.51 (23 robots) | ±1.88 | -5.38 .. +0.37 | 13.1 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.12 pts over 23 robots; 1% band ±1.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 295 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 59 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2585 battles unrun (about 50 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:10:39 livematch exit=130 in 350 s (stopped)
19:10:39 stopped; rerun to resume from the interrupted steps
23:09:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:09:11 start prep
23:09:14 progress pushed to origin claude/pc-plan-screen-progress (every 15 min)
23:12:15 prep exit=0 in 183 s
23:12:15 start livematch
23:12:15 watching livematch: 3 stop rule(s)
23:13:13 progress livematch: 118/124 (95%) battles, 63/h, ETA 6 min, 0 failed, skips 11.0/battle (last 100), bb +0.37
23:16:18 livematch exit=0 in 242 s
23:16:18 start pilot
23:16:18 watching pilot: 4 stop rule(s)
23:33:47 pilot exit=0 in 1049 s
23:33:47 start learner
23:33:47 watching learner: 4 stop rule(s)
```
