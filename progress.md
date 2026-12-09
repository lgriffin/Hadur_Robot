# Queue pc-plan-floor: progress

Updated 2026-12-09 02:31:32 PC time (02:31 UTC), runner pid 128984.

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

**1408 of 1440 battles** (98%), 0 failed. Running 34 min, 2518 battles/h, about 1 min left (ends ~02:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.1, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 281 | 0 | 84.81 | - | - | - | 11.6 |
| aa | 282 | 0 | 85.12 | +0.31 (24 robots) | ±0.48 | -0.42 .. +1.05 | 11.6 |
| pla | 281 | 0 | 84.58 | -0.39 (24 robots) | ±0.91 | -1.78 .. +1.01 | 11.8 |
| pf5 | 281 | 0 | 83.15 | -1.82 (24 robots) | ±3.51 | -7.19 .. +3.56 | 11.5 |
| pf10 | 283 | 0 | 81.08 | -3.89 (24 robots) | ±4.68 | -11.06 .. +3.28 | 11.2 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.31 pts over 24 robots; 1% band ±0.70 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1408 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 11.6 a battle over the last 200 (first 200: 11.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 32 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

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
02:20:23 progress scan: 958/1440 (67%) battles, 2564/h, ETA 11 min, 0 failed, skips 11.7/battle (last 100), aa +0.48, pla +0.15, pf5 -1.64, pf10 -3.72
```
