# Queue pc-plan-stp: progress

Updated 2026-12-11 02:58:52 PC time (02:58 UTC), runner pid 158152.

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

**574 of 576 battles** (100%), 0 failed. Running 20 min, 1740 battles/h, about 0 min left (ends ~02:58 PC time). Last battle 1 min ago.
Skipped turns a battle: 12.9 overall, first 100 14.9, last 100 11.4; engine disables 8.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 143 | 0 | 86.01 | - | - | - | 12.9 |
| aa | 143 | 0 | 86.22 | +0.20 (24 robots) | ±0.63 | -0.76 .. +1.17 | 13.4 |
| pla | 144 | 0 | 86.09 | -0.03 (24 robots) | ±1.12 | -1.75 .. +1.69 | 12.9 |
| pls | 144 | 0 | 82.03 | -4.08 (24 robots) | ±2.17 | -7.40 .. -0.76 | 12.5 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.20 pts over 24 robots; 1% band ±0.98 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 574 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 12.0 a battle over the last 100 (first 100: 13.6) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
