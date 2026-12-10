# Queue pc-tempo-a: progress

Updated 2026-12-10 20:17:27 PC time (20:17 UTC), runner pid 115364.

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

**2506 of 3136 battles** (80%), 0 failed. Running 58 min, 2606 battles/h, about 15 min left (ends ~20:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 12.6, last 100 17.0; engine disables 22.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 179 | 0 | 77.24 | - | - | - | 13.5 |
| aa | 182 | 0 | 77.22 | -0.00 (28 robots) | ±0.02 | -0.03 .. +0.02 | 13.8 |
| t01 | 179 | 0 | 76.96 | -0.01 (28 robots) | ±0.02 | -0.03 .. +0.02 | 13.9 |
| t02 | 181 | 0 | 76.45 | -0.02 (28 robots) | ±0.02 | -0.04 .. +0.01 | 14.1 |
| t03 | 179 | 0 | 72.02 | -0.12 (28 robots) | ±0.03 | -0.16 .. -0.08 | 13.0 |
| t04 | 179 | 0 | 65.30 | -0.27 (28 robots) | ±0.05 | -0.36 .. -0.19 | 13.8 |
| t05 | 178 | 0 | 66.10 | -0.26 (28 robots) | ±0.06 | -0.34 .. -0.17 | 13.0 |
| t06 | 177 | 0 | 77.02 | -0.00 (28 robots) | ±0.01 | -0.03 .. +0.02 | 14.4 |
| t07 | 179 | 0 | 74.92 | -0.05 (28 robots) | ±0.03 | -0.09 .. -0.01 | 13.4 |
| t08 | 179 | 0 | 72.21 | -0.12 (28 robots) | ±0.03 | -0.17 .. -0.07 | 13.3 |
| t09 | 179 | 0 | 65.91 | -0.26 (28 robots) | ±0.04 | -0.33 .. -0.19 | 13.3 |
| t10 | 177 | 0 | 77.49 | +0.01 (28 robots) | ±0.02 | -0.02 .. +0.03 | 13.3 |
| t11 | 179 | 0 | 69.59 | -0.18 (28 robots) | ±0.03 | -0.23 .. -0.12 | 13.2 |
| t12 | 179 | 0 | 76.76 | -0.01 (28 robots) | ±0.02 | -0.04 .. +0.02 | 13.8 |

APS = mean difference over the robots read x 28 panel robots / 1217 pairings.
A/A: aa - c -0.02 pts over 28 robots; 1% band ±0.87 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2506 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.0 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.02 pts over 28 robots, stop band ±1.08 (observed spread) |

Stopping now would leave 630 battles unrun (about 15 min); every battle already fought is kept and a rerun resumes from it.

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
