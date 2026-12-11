# Queue pc-plan-stp: progress

Updated 2026-12-11 02:43:43 PC time (02:43 UTC), runner pid 158152.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 7 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 992 battles/h, about 0 min left (ends ~02:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.1, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.97 | - | - | - | 11.9 |
| bb | 62 | 0 | 83.86 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.45 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 609 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 596 h before this step started: check it is not stale

### scan

**263 of 576 battles** (46%), 0 failed. Running 5 min, 3399 battles/h, about 6 min left (ends ~02:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.7 overall, first 100 14.9, last 100 12.1; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 63 | 0 | 86.09 | - | - | - | 14.0 |
| aa | 69 | 0 | 86.82 | +0.68 (21 robots) | ±1.31 | -1.32 .. +2.68 | 14.7 |
| pla | 66 | 0 | 86.42 | +0.01 (21 robots) | ±1.60 | -2.44 .. +2.46 | 13.0 |
| pls | 65 | 0 | 83.33 | -3.08 (21 robots) | ±1.54 | -5.44 .. -0.73 | 13.0 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.68 pts over 21 robots; 1% band ±1.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 263 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | waiting | 63 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 313 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:28:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
02:28:35 start prep
02:28:37 progress pushed to origin claude/pc-plan-stp-progress (every 15 min)
02:31:35 prep exit=0 in 179 s
02:31:35 start livematch
02:31:35 watching livematch: 3 stop rule(s)
02:31:36 progress livematch: 0/124 (0%) battles, 0 failed
02:39:04 livematch exit=0 in 449 s
02:39:04 start scan
02:39:04 watching scan: 4 stop rule(s)
```
