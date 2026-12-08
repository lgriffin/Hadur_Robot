# Queue pc-plan-screen: progress

Updated 2026-12-08 00:25:02 PC time (00:25 UTC), runner pid 134216.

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

**2071 of 2880 battles** (72%), 0 failed. Running 51 min, 2272 battles/h, about 21 min left (ends ~00:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.6 overall, first 100 12.6, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 413 | 0 | 84.65 | - | - | - | 11.5 |
| aa | 413 | 0 | 84.40 | -0.25 (24 robots) | ±0.71 | -1.34 .. +0.84 | 11.6 |
| pla | 413 | 0 | 84.34 | -0.19 (24 robots) | ±0.65 | -1.18 .. +0.80 | 11.6 |
| plb | 417 | 0 | 83.61 | -0.92 (24 robots) | ±0.50 | -1.68 .. -0.15 | 11.6 |
| plc | 415 | 0 | 83.18 | -1.34 (24 robots) | ±0.77 | -2.52 .. -0.17 | 11.6 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.25 pts over 24 robots; 1% band ±0.57 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2071 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 11.5 a battle over the last 200 (first 200: 11.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 809 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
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
23:43:31 progress learner: 486/2880 (17%) battles, 2996/h, ETA 48 min, 0 failed, skips 11.9/battle (last 100), aa +0.52, pla -0.34, plb -0.82, plc -1.77
00:13:54 progress learner: 1728/2880 (60%) battles, 2454/h, ETA 28 min, 0 failed, skips 11.2/battle (last 100), aa -0.26, pla -0.17, plb -0.94, plc -1.32
```
