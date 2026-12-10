# Queue pc-plan-pad: progress

Updated 2026-12-10 08:16:53 PC time (08:16 UTC), runner pid 129984.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 914 battles/h, about 0 min left (ends ~08:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 4.9, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 9.6 |
| bb | 62 | 0 | 84.41 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 590 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 577 h before this step started: check it is not stale

### scan

**142 of 1728 battles** (8%), 0 failed. Running 2 min, 3737 battles/h, about 25 min left (ends ~08:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 14.3, last 100 13.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 26 | 0 | 88.23 | - | - | - | 13.9 |
| aa | 24 | 0 | 88.63 | -0.65 (15 robots) | ±2.57 | -4.57 .. +3.28 | 13.6 |
| pla | 21 | 0 | 89.52 | -0.94 (14 robots) | ±1.31 | -2.95 .. +1.07 | 13.7 |
| pp3 | 24 | 0 | 87.92 | -0.61 (15 robots) | ±1.77 | -3.33 .. +2.10 | 13.9 |
| pp6 | 22 | 0 | 88.09 | -1.32 (14 robots) | ±0.81 | -2.56 .. -0.07 | 14.5 |
| pp12 | 25 | 0 | 86.18 | -2.54 (14 robots) | ±2.32 | -6.09 .. +1.01 | 13.6 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.65 pts over 15 robots; 1% band ±2.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 142 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 26 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1586 battles unrun (about 25 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:01:44 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:01:44 start prep
08:01:47 progress pushed to origin claude/pc-plan-pad-progress (every 15 min)
08:06:27 prep exit=0 in 283 s
08:06:27 start livematch
08:06:27 watching livematch: 3 stop rule(s)
08:06:47 progress livematch: 3/124 (2%) battles, 562/h, ETA 13 min, 0 failed, skips 4.7/battle (last 100)
08:14:36 livematch exit=0 in 488 s
08:14:36 start scan
08:14:36 watching scan: 4 stop rule(s)
```
