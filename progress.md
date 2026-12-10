# Queue pc-tempo-b: progress

Updated 2026-12-10 14:45:09 PC time (14:45 UTC), runner pid 130820.

- `prep` done, exit 0 in 10 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 907 battles/h, about 0 min left (ends ~14:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.5, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.99 | - | - | - | 11.8 |
| bb | 62 | 0 | 84.21 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.47 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 596 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 583 h before this step started: check it is not stale

### screen

**2504 of 2576 battles** (97%), 0 failed. Running 42 min, 3562 battles/h, about 1 min left (ends ~14:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 15.1, last 100 2.3; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 182 | 0 | 84.43 | - | - | - | 5.6 |
| aa | 178 | 0 | 84.34 | -0.00 (23 robots) | ±0.01 | -0.02 .. +0.02 | 5.5 |
| t01 | 181 | 0 | 83.94 | -0.01 (23 robots) | ±0.01 | -0.03 .. +0.01 | 5.4 |
| t02 | 180 | 0 | 83.72 | -0.01 (23 robots) | ±0.01 | -0.03 .. +0.00 | 5.7 |
| t03 | 176 | 0 | 82.24 | -0.04 (23 robots) | ±0.02 | -0.07 .. -0.01 | 6.0 |
| t04 | 177 | 0 | 78.04 | -0.12 (23 robots) | ±0.03 | -0.16 .. -0.08 | 5.4 |
| t05 | 180 | 0 | 79.85 | -0.09 (23 robots) | ±0.02 | -0.12 .. -0.05 | 5.3 |
| t06 | 180 | 0 | 83.95 | -0.01 (23 robots) | ±0.01 | -0.03 .. +0.01 | 5.5 |
| t07 | 178 | 0 | 83.29 | -0.02 (23 robots) | ±0.01 | -0.04 .. -0.00 | 5.8 |
| t08 | 179 | 0 | 82.36 | -0.04 (23 robots) | ±0.02 | -0.07 .. -0.01 | 5.7 |
| t09 | 176 | 0 | 74.82 | -0.18 (23 robots) | ±0.02 | -0.22 .. -0.14 | 5.3 |
| t10 | 180 | 0 | 84.91 | +0.01 (23 robots) | ±0.01 | -0.01 .. +0.03 | 5.6 |
| t11 | 179 | 0 | 78.38 | -0.11 (23 robots) | ±0.02 | -0.15 .. -0.08 | 5.6 |
| t12 | 178 | 0 | 84.28 | -0.00 (23 robots) | ±0.01 | -0.02 .. +0.01 | 5.7 |

APS = mean difference over the robots read x 23 panel robots / 1217 pairings.
A/A: aa - c -0.09 pts over 23 robots; 1% band ±0.87 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2504 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 4.4 a battle over the last 24 (first 24: 16.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 72 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:44:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:44:26 start prep
13:44:28 progress pushed to origin claude/pc-tempo-b-progress (every 15 min)
13:54:43 prep exit=0 in 617 s
13:54:43 start livematch
13:54:43 watching livematch: 3 stop rule(s)
13:55:32 progress livematch: 21/124 (17%) battles, 1528/h, ETA 4 min, 0 failed, skips 6.8/battle (last 100), bb +0.33
14:02:55 livematch exit=0 in 492 s
14:02:55 start screen
14:02:55 watching screen: 4 stop rule(s)
14:25:54 progress screen: 1329/2576 (52%) battles, 3470/h, ETA 22 min, 0 failed, skips 2.1/battle (last 100), aa -0.00, t01 -0.02, t02 -0.02, t03 -0.04, t04 -0.13, t05 -0.09, t06 -0.01, t07 -0.02, t08 -0.04, t09 -0.20, t10 +0.01, t11 -0.12, t12 +0.00
```
