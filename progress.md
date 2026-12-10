# Queue pc-rail-b: progress

Updated 2026-12-10 23:58:52 PC time (23:58 UTC), runner pid 68212.

- `prep` done, exit 0 in 9 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 904 battles/h, about 0 min left (ends ~23:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.48 | - | - | - | 10.6 |
| bb | 62 | 0 | 83.80 | +0.31 (31 robots) | ±0.05 | +0.23 .. +0.39 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 606 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 593 h before this step started: check it is not stale

### screen

**1220 of 2800 battles** (44%), 0 failed. Running 28 min, 2617 battles/h, about 36 min left (ends ~00:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.2 overall, first 100 11.7, last 100 9.7; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 85 | 0 | 81.78 | - | - | - | 13.9 |
| aa | 85 | 0 | 81.60 | -0.00 (25 robots) | ±0.03 | -0.05 .. +0.04 | 13.3 |
| b01 | 89 | 0 | 60.92 | -0.43 (25 robots) | ±0.09 | -0.57 .. -0.28 | 11.1 |
| b02 | 86 | 0 | 44.97 | -0.75 (24 robots) | ±0.13 | -0.94 .. -0.55 | 9.1 |
| b03 | 88 | 0 | 54.03 | -0.57 (25 robots) | ±0.12 | -0.76 .. -0.38 | 10.9 |
| b04 | 88 | 0 | 61.65 | -0.41 (25 robots) | ±0.10 | -0.57 .. -0.26 | 11.2 |
| b05 | 88 | 0 | 43.26 | -0.79 (25 robots) | ±0.15 | -1.01 .. -0.56 | 8.9 |
| b06 | 89 | 0 | 42.68 | -0.80 (25 robots) | ±0.13 | -1.00 .. -0.60 | 9.8 |
| b07 | 89 | 0 | 53.10 | -0.59 (25 robots) | ±0.12 | -0.77 .. -0.40 | 10.3 |
| b08 | 87 | 0 | 42.89 | -0.80 (25 robots) | ±0.15 | -1.02 .. -0.57 | 9.3 |
| b09 | 88 | 0 | 42.32 | -0.81 (25 robots) | ±0.14 | -1.03 .. -0.59 | 8.7 |
| b10 | 85 | 0 | 42.78 | -0.80 (25 robots) | ±0.15 | -1.02 .. -0.58 | 8.7 |
| b11 | 87 | 0 | 42.85 | -0.80 (25 robots) | ±0.14 | -1.01 .. -0.58 | 9.0 |
| b12 | 86 | 0 | 42.94 | -0.80 (25 robots) | ±0.15 | -1.03 .. -0.56 | 9.2 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c -0.18 pts over 25 robots; 1% band ±1.27 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1220 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 13.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1580 battles unrun (about 36 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:13:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:13:22 start prep
23:13:24 progress pushed to origin claude/pc-rail-b-progress (every 15 min)
23:22:39 prep exit=0 in 557 s
23:22:39 start livematch
23:22:39 watching livematch: 3 stop rule(s)
23:23:26 progress livematch: 23/124 (19%) battles, 1786/h, ETA 3 min, 0 failed, skips 5.0/battle (last 100), bb +0.27
23:30:53 livematch exit=0 in 493 s
23:30:53 start screen
23:30:53 watching screen: 4 stop rule(s)
23:53:48 progress screen: 1011/2800 (36%) battles, 2648/h, ETA 41 min, 0 failed, skips 9.0/battle (last 100), aa -0.00, b01 -0.43, b02 -0.74, b03 -0.57, b04 -0.41, b05 -0.79, b06 -0.80, b07 -0.59, b08 -0.80, b09 -0.80, b10 -0.80, b11 -0.79, b12 -0.80
```
