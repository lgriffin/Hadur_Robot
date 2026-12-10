# Queue pc-tempo-a: progress

Updated 2026-12-10 19:47:04 PC time (19:47 UTC), runner pid 115364.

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

**1187 of 3136 battles** (38%), 0 failed. Running 28 min, 2542 battles/h, about 46 min left (ends ~20:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 100 12.6, last 100 12.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 82 | 0 | 76.86 | - | - | - | 13.0 |
| aa | 83 | 0 | 77.20 | +0.01 (26 robots) | ±0.04 | -0.06 .. +0.07 | 12.6 |
| t01 | 82 | 0 | 76.84 | -0.00 (26 robots) | ±0.03 | -0.05 .. +0.04 | 12.5 |
| t02 | 84 | 0 | 76.30 | -0.02 (26 robots) | ±0.02 | -0.05 .. +0.01 | 13.4 |
| t03 | 87 | 0 | 71.15 | -0.14 (26 robots) | ±0.04 | -0.19 .. -0.08 | 12.4 |
| t04 | 87 | 0 | 64.90 | -0.28 (26 robots) | ±0.07 | -0.39 .. -0.17 | 12.6 |
| t05 | 86 | 0 | 65.23 | -0.27 (26 robots) | ±0.06 | -0.37 .. -0.18 | 12.0 |
| t06 | 85 | 0 | 77.18 | +0.00 (26 robots) | ±0.03 | -0.04 .. +0.05 | 12.9 |
| t07 | 86 | 0 | 73.93 | -0.07 (26 robots) | ±0.04 | -0.13 .. -0.02 | 13.0 |
| t08 | 83 | 0 | 71.43 | -0.13 (26 robots) | ±0.04 | -0.19 .. -0.07 | 12.5 |
| t09 | 86 | 0 | 65.79 | -0.26 (26 robots) | ±0.05 | -0.33 .. -0.19 | 13.0 |
| t10 | 85 | 0 | 77.64 | +0.01 (26 robots) | ±0.03 | -0.03 .. +0.06 | 12.8 |
| t11 | 84 | 0 | 69.43 | -0.18 (26 robots) | ±0.04 | -0.24 .. -0.11 | 12.7 |
| t12 | 87 | 0 | 76.94 | -0.00 (26 robots) | ±0.04 | -0.06 .. +0.05 | 12.7 |

APS = mean difference over the robots read x 28 panel robots / 1217 pairings.
A/A: aa - c +0.34 pts over 26 robots; 1% band ±1.29 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1187 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.5 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c +0.34 pts over 26 robots, stop band ±2.82 (observed spread) |

Stopping now would leave 1949 battles unrun (about 46 min); every battle already fought is kept and a rerun resumes from it.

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
```
