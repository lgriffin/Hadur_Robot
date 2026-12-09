# Queue pc-plan-tie: progress

Updated 2026-12-09 19:46:53 PC time (19:46 UTC), runner pid 146044.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 929 battles/h, about 0 min left (ends ~19:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.42 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.11 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 578 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 565 h before this step started: check it is not stale

### scan

**175 of 1728 battles** (10%), 0 failed. Running 3 min, 4033 battles/h, about 23 min left (ends ~20:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 100 14.7, last 100 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 30 | 0 | 85.31 | - | - | - | 14.1 |
| aa | 31 | 0 | 86.89 | +1.18 (15 robots) | ±1.77 | -1.53 .. +3.88 | 14.0 |
| pla | 28 | 0 | 86.86 | +0.45 (15 robots) | ±1.85 | -2.37 .. +3.28 | 14.5 |
| pt0 | 30 | 0 | 84.90 | -0.02 (15 robots) | ±2.52 | -3.87 .. +3.84 | 13.9 |
| pt5 | 29 | 0 | 86.21 | +0.28 (15 robots) | ±1.76 | -2.41 .. +2.97 | 14.2 |
| pt10 | 27 | 0 | 86.68 | +0.27 (15 robots) | ±2.87 | -4.13 .. +4.66 | 14.5 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +1.18 pts over 15 robots; 1% band ±2.13 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 175 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 30 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1553 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:31:44 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:31:44 start prep
19:31:46 progress pushed to origin claude/pc-plan-tie-progress (every 15 min)
19:36:15 prep exit=0 in 271 s
19:36:15 start livematch
19:36:15 watching livematch: 3 stop rule(s)
19:36:47 progress livematch: 13/124 (10%) battles, 1494/h, ETA 4 min, 0 failed, skips 6.6/battle (last 100), bb +0.20
19:44:16 livematch exit=0 in 480 s
19:44:16 start scan
19:44:16 watching scan: 4 stop rule(s)
```
