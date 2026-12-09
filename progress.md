# Queue pc-plan-tie: progress

Updated 2026-12-09 20:02:04 PC time (20:02 UTC), runner pid 146044.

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

**801 of 1728 battles** (46%), 0 failed. Running 18 min, 2700 battles/h, about 21 min left (ends ~20:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.3 overall, first 100 14.7, last 100 11.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 136 | 0 | 85.94 | - | - | - | 12.1 |
| aa | 131 | 0 | 86.68 | +0.74 (24 robots) | ±0.60 | -0.17 .. +1.66 | 12.3 |
| pla | 132 | 0 | 85.69 | -0.62 (24 robots) | ±0.84 | -1.91 .. +0.67 | 12.3 |
| pt0 | 131 | 0 | 85.36 | -0.95 (24 robots) | ±0.76 | -2.12 .. +0.21 | 12.6 |
| pt5 | 136 | 0 | 85.32 | -1.00 (24 robots) | ±2.22 | -4.39 .. +2.40 | 12.2 |
| pt10 | 135 | 0 | 83.08 | -3.23 (24 robots) | ±4.00 | -9.36 .. +2.89 | 12.3 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.74 pts over 24 robots; 1% band ±1.01 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 801 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 136 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 927 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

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
