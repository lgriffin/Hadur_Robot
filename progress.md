# Queue pc-plan-tie: progress

Updated 2026-12-09 20:17:17 PC time (20:17 UTC), runner pid 146044.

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

**1343 of 1728 battles** (78%), 0 failed. Running 33 min, 2300 battles/h, about 10 min left (ends ~20:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 100 14.7, last 100 11.6; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 224 | 0 | 86.05 | - | - | - | 11.9 |
| aa | 225 | 0 | 86.59 | +0.54 (24 robots) | ±0.57 | -0.33 .. +1.41 | 11.9 |
| pla | 221 | 0 | 85.73 | -0.59 (24 robots) | ±0.59 | -1.49 .. +0.31 | 11.9 |
| pt0 | 224 | 0 | 85.68 | -0.64 (24 robots) | ±0.42 | -1.28 .. -0.00 | 12.1 |
| pt5 | 222 | 0 | 85.16 | -1.16 (24 robots) | ±2.26 | -4.63 .. +2.31 | 11.9 |
| pt10 | 227 | 0 | 83.14 | -3.18 (24 robots) | ±3.86 | -9.10 .. +2.73 | 11.8 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.54 pts over 24 robots; 1% band ±0.78 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1343 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 11.6 a battle over the last 200 (first 200: 11.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 385 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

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
20:07:08 progress scan: 953/1728 (55%) battles, 2500/h, ETA 19 min, 0 failed, skips 11.1/battle (last 100), aa +0.67, pla -0.72, pt0 -0.92, pt5 -1.18, pt10 -3.29
```
