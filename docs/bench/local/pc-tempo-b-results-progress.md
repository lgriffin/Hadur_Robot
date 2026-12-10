# Queue pc-tempo-b: progress

Updated 2026-12-10 14:49:11 PC time (14:49 UTC), runner pid 130820.

- `prep` done, exit 0 in 10 min
- `livematch` done, exit 0 in 8 min
- `screen` done, exit 0 in 46 min
- `gate` running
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

**2576 of 2576 battles** (100%), 0 failed. Running 46 min, 3260 battles/h, about 0 min left (ends ~14:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 15.1, last 100 4.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 184 | 0 | 84.44 | - | - | - | 5.5 |
| aa | 184 | 0 | 84.33 | -0.00 (23 robots) | ±0.01 | -0.02 .. +0.02 | 5.5 |
| t01 | 184 | 0 | 83.99 | -0.01 (23 robots) | ±0.01 | -0.03 .. +0.01 | 5.3 |
| t02 | 184 | 0 | 83.73 | -0.01 (23 robots) | ±0.01 | -0.03 .. +0.00 | 5.7 |
| t03 | 184 | 0 | 82.31 | -0.04 (23 robots) | ±0.02 | -0.07 .. -0.01 | 5.9 |
| t04 | 184 | 0 | 78.06 | -0.12 (23 robots) | ±0.03 | -0.16 .. -0.08 | 5.3 |
| t05 | 184 | 0 | 79.77 | -0.09 (23 robots) | ±0.03 | -0.13 .. -0.05 | 5.3 |
| t06 | 184 | 0 | 83.91 | -0.01 (23 robots) | ±0.01 | -0.03 .. +0.01 | 5.4 |
| t07 | 184 | 0 | 83.32 | -0.02 (23 robots) | ±0.01 | -0.04 .. -0.00 | 5.7 |
| t08 | 184 | 0 | 82.32 | -0.04 (23 robots) | ±0.02 | -0.07 .. -0.01 | 5.7 |
| t09 | 184 | 0 | 75.00 | -0.18 (23 robots) | ±0.03 | -0.22 .. -0.14 | 5.2 |
| t10 | 184 | 0 | 84.95 | +0.01 (23 robots) | ±0.01 | -0.01 .. +0.03 | 5.6 |
| t11 | 184 | 0 | 78.44 | -0.11 (23 robots) | ±0.02 | -0.15 .. -0.08 | 5.5 |
| t12 | 184 | 0 | 84.26 | -0.00 (23 robots) | ±0.01 | -0.02 .. +0.01 | 5.6 |

APS = mean difference over the robots read x 23 panel robots / 1217 pairings.
A/A: aa - c -0.11 pts over 23 robots; 1% band ±0.86 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 3.5 a battle over the last 24 (first 24: 16.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
14:49:09 screen exit=0 in 2774 s
14:49:09 start gate
```
