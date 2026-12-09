# Queue pc-plan-floor: progress

Updated 2026-12-09 02:16:20 PC time (02:16 UTC), runner pid 128984.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 911 battles/h, about 0 min left (ends ~01:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.90 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.41 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 560 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 547 h before this step started: check it is not stale

### scan

**780 of 1440 battles** (54%), 0 failed. Running 18 min, 2549 battles/h, about 16 min left (ends ~02:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.6 overall, first 100 12.1, last 100 11.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 154 | 0 | 84.83 | - | - | - | 11.6 |
| aa | 154 | 0 | 85.43 | +0.59 (24 robots) | ±0.81 | -0.65 .. +1.84 | 11.6 |
| pla | 158 | 0 | 85.53 | +0.39 (24 robots) | ±0.67 | -0.64 .. +1.42 | 11.9 |
| pf5 | 157 | 0 | 83.45 | -1.69 (24 robots) | ±3.38 | -6.86 .. +3.49 | 11.4 |
| pf10 | 157 | 0 | 81.37 | -3.77 (24 robots) | ±4.55 | -10.73 .. +3.19 | 11.3 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.59 pts over 24 robots; 1% band ±0.94 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 780 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 154 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 660 battles unrun (about 16 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:46:02 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
01:46:02 start prep
01:46:04 progress pushed to origin claude/pc-plan-floor-progress (every 15 min)
01:49:48 prep exit=0 in 226 s
01:49:48 start livematch
01:49:48 watching livematch: 3 stop rule(s)
01:50:03 progress livematch: 2/124 (2%) battles, 477/h, ETA 15 min, 0 failed, skips 0.5/battle (last 100)
01:57:58 livematch exit=0 in 489 s
01:57:58 start scan
01:57:58 watching scan: 4 stop rule(s)
```
