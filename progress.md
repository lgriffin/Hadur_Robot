# Queue pc-tempo-b: progress

Updated 2026-12-10 14:14:45 PC time (14:14 UTC), runner pid 130820.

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

**707 of 2576 battles** (27%), 0 failed. Running 12 min, 3585 battles/h, about 31 min left (ends ~14:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.7 overall, first 100 15.1, last 100 14.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 53 | 0 | 84.57 | - | - | - | 14.5 |
| aa | 48 | 0 | 84.30 | -0.00 (21 robots) | ±0.04 | -0.06 .. +0.05 | 15.2 |
| t01 | 48 | 0 | 83.49 | -0.02 (21 robots) | ±0.03 | -0.06 .. +0.02 | 15.1 |
| t02 | 52 | 0 | 83.42 | -0.02 (21 robots) | ±0.02 | -0.06 .. +0.02 | 14.5 |
| t03 | 51 | 0 | 82.64 | -0.04 (21 robots) | ±0.03 | -0.09 .. +0.02 | 15.0 |
| t04 | 49 | 0 | 78.21 | -0.12 (20 robots) | ±0.05 | -0.19 .. -0.05 | 14.2 |
| t05 | 48 | 0 | 80.73 | -0.08 (20 robots) | ±0.03 | -0.12 .. -0.03 | 15.0 |
| t06 | 51 | 0 | 84.84 | +0.01 (21 robots) | ±0.03 | -0.04 .. +0.05 | 14.2 |
| t07 | 50 | 0 | 83.48 | -0.02 (21 robots) | ±0.02 | -0.06 .. +0.02 | 15.1 |
| t08 | 51 | 0 | 82.59 | -0.04 (21 robots) | ±0.03 | -0.09 .. +0.01 | 15.1 |
| t09 | 50 | 0 | 74.37 | -0.20 (21 robots) | ±0.04 | -0.25 .. -0.14 | 14.3 |
| t10 | 52 | 0 | 84.62 | +0.00 (20 robots) | ±0.01 | -0.02 .. +0.02 | 14.4 |
| t11 | 51 | 0 | 78.47 | -0.11 (21 robots) | ±0.04 | -0.17 .. -0.06 | 14.7 |
| t12 | 53 | 0 | 84.60 | -0.00 (21 robots) | ±0.02 | -0.03 .. +0.03 | 14.6 |

APS = mean difference over the robots read x 23 panel robots / 1217 pairings.
A/A: aa - c -0.10 pts over 21 robots; 1% band ±1.66 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 707 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.2 a battle over the last 24 (first 24: 16.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1869 battles unrun (about 31 min); every battle already fought is kept and a rerun resumes from it.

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
```
