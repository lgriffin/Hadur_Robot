# Queue pc-rail-b: progress

Updated 2026-12-11 00:44:28 PC time (00:44 UTC), runner pid 68212.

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

**2792 of 2800 battles** (100%), 0 failed. Running 1.2 h, 1770 battles/h, about 0 min left (ends ~00:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.4 overall, first 100 11.7, last 100 8.1; engine disables 13.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 199 | 0 | 81.89 | - | - | - | 13.6 |
| aa | 199 | 0 | 81.62 | -0.01 (25 robots) | ±0.02 | -0.03 .. +0.02 | 13.2 |
| b01 | 200 | 0 | 61.83 | -0.41 (25 robots) | ±0.09 | -0.55 .. -0.27 | 11.6 |
| b02 | 199 | 0 | 42.89 | -0.80 (25 robots) | ±0.14 | -1.01 .. -0.58 | 9.0 |
| b03 | 200 | 0 | 54.51 | -0.56 (25 robots) | ±0.12 | -0.74 .. -0.38 | 10.9 |
| b04 | 199 | 0 | 61.84 | -0.41 (25 robots) | ±0.10 | -0.56 .. -0.26 | 12.0 |
| b05 | 199 | 0 | 43.10 | -0.79 (25 robots) | ±0.14 | -1.01 .. -0.57 | 9.6 |
| b06 | 199 | 0 | 42.20 | -0.81 (25 robots) | ±0.13 | -1.01 .. -0.61 | 9.4 |
| b07 | 200 | 0 | 53.76 | -0.58 (25 robots) | ±0.12 | -0.76 .. -0.39 | 10.5 |
| b08 | 199 | 0 | 42.86 | -0.80 (25 robots) | ±0.14 | -1.02 .. -0.58 | 9.1 |
| b09 | 200 | 0 | 42.67 | -0.80 (25 robots) | ±0.14 | -1.02 .. -0.58 | 9.0 |
| b10 | 199 | 0 | 43.16 | -0.79 (25 robots) | ±0.15 | -1.01 .. -0.57 | 9.9 |
| b11 | 200 | 0 | 43.30 | -0.79 (25 robots) | ±0.14 | -1.00 .. -0.58 | 9.0 |
| b12 | 200 | 0 | 43.03 | -0.80 (25 robots) | ±0.15 | -1.02 .. -0.57 | 9.0 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c -0.27 pts over 25 robots; 1% band ±0.83 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2792 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.5 a battle over the last 24 (first 24: 13.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
00:24:12 progress screen: 2306/2800 (82%) battles, 2554/h, ETA 12 min, 0 failed, skips 10.4/battle (last 100), aa -0.01, b01 -0.41, b02 -0.79, b03 -0.56, b04 -0.41, b05 -0.79, b06 -0.80, b07 -0.56, b08 -0.80, b09 -0.80, b10 -0.79, b11 -0.79, b12 -0.80
```
