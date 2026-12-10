# Queue pc-tempo-b: progress

Updated 2026-12-10 14:29:57 PC time (14:29 UTC), runner pid 130820.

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

**1566 of 2576 battles** (61%), 0 failed. Running 27 min, 3475 battles/h, about 17 min left (ends ~14:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 15.1, last 100 2.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 111 | 0 | 84.55 | - | - | - | 7.9 |
| aa | 113 | 0 | 84.39 | -0.00 (23 robots) | ±0.02 | -0.03 .. +0.03 | 7.5 |
| t01 | 111 | 0 | 83.77 | -0.01 (23 robots) | ±0.02 | -0.04 .. +0.02 | 7.6 |
| t02 | 111 | 0 | 83.40 | -0.02 (23 robots) | ±0.02 | -0.04 .. +0.00 | 8.0 |
| t03 | 108 | 0 | 82.19 | -0.04 (23 robots) | ±0.02 | -0.08 .. -0.01 | 8.6 |
| t04 | 113 | 0 | 77.78 | -0.13 (23 robots) | ±0.03 | -0.18 .. -0.08 | 7.5 |
| t05 | 112 | 0 | 80.03 | -0.08 (23 robots) | ±0.03 | -0.12 .. -0.04 | 7.4 |
| t06 | 111 | 0 | 83.80 | -0.01 (23 robots) | ±0.02 | -0.04 .. +0.01 | 7.7 |
| t07 | 113 | 0 | 83.47 | -0.02 (23 robots) | ±0.02 | -0.04 .. +0.00 | 7.8 |
| t08 | 114 | 0 | 82.32 | -0.04 (23 robots) | ±0.02 | -0.08 .. -0.01 | 7.9 |
| t09 | 110 | 0 | 74.48 | -0.19 (23 robots) | ±0.03 | -0.23 .. -0.15 | 7.5 |
| t10 | 111 | 0 | 84.89 | +0.01 (23 robots) | ±0.01 | -0.01 .. +0.03 | 8.0 |
| t11 | 114 | 0 | 78.37 | -0.12 (23 robots) | ±0.02 | -0.15 .. -0.08 | 7.6 |
| t12 | 114 | 0 | 84.57 | +0.00 (23 robots) | ±0.01 | -0.01 .. +0.02 | 7.8 |

APS = mean difference over the robots read x 23 panel robots / 1217 pairings.
A/A: aa - c -0.15 pts over 23 robots; 1% band ±1.10 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1566 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 3.2 a battle over the last 24 (first 24: 16.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1010 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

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
