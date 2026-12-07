# Queue pc-plan-screen: progress

Updated 2026-12-07 23:24:20 PC time (23:24 UTC), runner pid 134216.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 4 min
- `pilot` running
- `learner` pending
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

**396 of 480 battles** (82%), 0 failed. Running 8 min, 2960 battles/h, about 2 min left (ends ~23:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.7 overall, first 100 12.4, last 100 11.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 82 | 0 | 84.42 | - | - | - | 11.9 |
| aa | 78 | 0 | 84.51 | +0.09 (24 robots) | ±1.55 | -2.29 .. +2.46 | 11.5 |
| pla | 77 | 0 | 85.01 | -0.13 (23 robots) | ±0.47 | -0.84 .. +0.59 | 12.0 |
| plb | 80 | 0 | 84.15 | -0.33 (24 robots) | ±0.68 | -1.36 .. +0.71 | 11.6 |
| plc | 79 | 0 | 83.79 | -1.35 (23 robots) | ±0.64 | -2.33 .. -0.37 | 11.7 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.09 pts over 24 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 396 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 82 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 84 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:04:49 start livematch
19:04:49 watching livematch: 3 stop rule(s)
19:05:46 progress livematch: 29/124 (23%) battles, 1819/h, ETA 3 min, 0 failed, skips 6.2/battle (last 100), bb +0.25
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
```
