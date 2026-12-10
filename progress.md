# Queue pc-tempo-a: progress

Updated 2026-12-10 20:32:35 PC time (20:32 UTC), runner pid 115364.

- `prep` done, exit 0 in 9 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 925 battles/h, about 0 min left (ends ~19:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.3, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.54 | - | - | - | 11.6 |
| bb | 62 | 0 | 84.27 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 601 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 588 h before this step started: check it is not stale

### screen

**3125 of 3136 battles** (100%), 0 failed. Running 1.2 h, 2546 battles/h, about 0 min left (ends ~20:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.8 overall, first 100 12.6, last 100 16.9; engine disables 86.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 224 | 0 | 77.30 | - | - | - | 14.8 |
| aa | 224 | 0 | 77.20 | -0.00 (28 robots) | ±0.02 | -0.03 .. +0.02 | 14.5 |
| t01 | 223 | 0 | 77.03 | -0.01 (28 robots) | ±0.02 | -0.03 .. +0.02 | 15.8 |
| t02 | 224 | 0 | 76.57 | -0.02 (28 robots) | ±0.01 | -0.03 .. +0.00 | 14.7 |
| t03 | 223 | 0 | 72.03 | -0.12 (28 robots) | ±0.03 | -0.16 .. -0.08 | 14.1 |
| t04 | 223 | 0 | 65.29 | -0.28 (28 robots) | ±0.05 | -0.35 .. -0.20 | 15.2 |
| t05 | 224 | 0 | 66.23 | -0.25 (28 robots) | ±0.06 | -0.34 .. -0.17 | 15.1 |
| t06 | 224 | 0 | 77.00 | -0.01 (28 robots) | ±0.01 | -0.02 .. +0.01 | 15.3 |
| t07 | 223 | 0 | 75.03 | -0.05 (28 robots) | ±0.02 | -0.08 .. -0.02 | 14.5 |
| t08 | 222 | 0 | 72.05 | -0.12 (28 robots) | ±0.03 | -0.16 .. -0.08 | 15.4 |
| t09 | 222 | 0 | 65.58 | -0.27 (28 robots) | ±0.04 | -0.33 .. -0.21 | 14.0 |
| t10 | 224 | 0 | 77.56 | +0.01 (28 robots) | ±0.02 | -0.02 .. +0.03 | 14.7 |
| t11 | 222 | 0 | 69.45 | -0.18 (28 robots) | ±0.03 | -0.23 .. -0.13 | 14.1 |
| t12 | 223 | 0 | 76.62 | -0.01 (28 robots) | ±0.01 | -0.04 .. +0.01 | 14.6 |

APS = mean difference over the robots read x 28 panel robots / 1217 pairings.
A/A: aa - c -0.09 pts over 28 robots; 1% band ±0.78 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3125 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.2 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.09 pts over 28 robots, stop band ±1.06 (observed spread) |

Stopping now would leave 11 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:01:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:01:33 start prep
19:01:36 progress pushed to origin claude/pc-tempo-a-progress (every 15 min)
19:11:00 prep exit=0 in 566 s
19:11:00 start livematch
19:11:00 watching livematch: 3 stop rule(s)
19:11:37 progress livematch: 16/124 (13%) battles, 1544/h, ETA 4 min, 0 failed, skips 7.3/battle (last 100), bb +0.19
19:19:02 livematch exit=0 in 482 s
19:19:02 start screen
19:19:02 watching screen: 5 stop rule(s)
19:41:59 progress screen: 990/3136 (32%) battles, 2589/h, ETA 50 min, 0 failed, skips 13.1/battle (last 100), aa +0.00, t01 -0.01, t02 -0.02, t03 -0.13, t04 -0.28, t05 -0.28, t06 +0.00, t07 -0.08, t08 -0.14, t09 -0.26, t10 +0.01, t11 -0.19, t12 -0.01
20:12:23 progress screen: 2273/3136 (72%) battles, 2534/h, ETA 20 min, 0 failed, skips 16.0/battle (last 100), aa -0.00, t01 -0.00, t02 -0.02, t03 -0.12, t04 -0.28, t05 -0.25, t06 -0.01, t07 -0.05, t08 -0.11, t09 -0.26, t10 +0.01, t11 -0.17, t12 -0.01
```
