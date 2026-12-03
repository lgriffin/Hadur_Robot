# Queue pc-config1: progress

Updated 2026-12-03 07:54:54 PC time (07:54 UTC), runner pid 116884.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 901 battles/h, about 0 min left (ends ~06:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.1, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.26 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.15 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 420 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 407 h before this step started: check it is not stale

### screen

**6198 of 9600 battles** (65%), 0 failed. Running 1.7 h, 3260 battles/h, about 1.0 h left (ends ~08:57 PC time). Last battle -0 min ago.
Skipped turns a battle: 15.3 overall, first 100 16.7, last 100 16.3; engine disables 14.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 518 | 0 | 86.59 | - | - | - | 15.3 |
| aa | 516 | 0 | 86.84 | +0.02 (100 robots) | ±0.03 | -0.03 .. +0.07 | 15.3 |
| kdt | 515 | 0 | 86.23 | -0.04 (100 robots) | ±0.03 | -0.09 .. +0.01 | 15.3 |
| kc10 | 514 | 0 | 79.39 | -0.60 (100 robots) | ±0.23 | -0.95 .. -0.25 | 15.0 |
| kc15 | 515 | 0 | 83.89 | -0.23 (100 robots) | ±0.13 | -0.42 .. -0.04 | 15.1 |
| kf15 | 515 | 0 | 86.80 | +0.01 (100 robots) | ±0.03 | -0.04 .. +0.06 | 15.3 |
| kf25 | 520 | 0 | 86.47 | -0.02 (100 robots) | ±0.04 | -0.08 .. +0.04 | 15.2 |
| kd30 | 518 | 0 | 85.64 | -0.09 (100 robots) | ±0.05 | -0.16 .. -0.02 | 15.2 |
| kd45 | 519 | 0 | 86.81 | +0.01 (100 robots) | ±0.03 | -0.03 .. +0.05 | 15.7 |
| kgt | 517 | 0 | 86.74 | +0.00 (100 robots) | ±0.04 | -0.06 .. +0.06 | 15.4 |
| kgu | 516 | 0 | 86.66 | -0.00 (100 robots) | ±0.03 | -0.05 .. +0.04 | 15.3 |
| kr15 | 515 | 0 | 86.82 | +0.01 (100 robots) | ±0.03 | -0.04 .. +0.06 | 15.3 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c +0.25 pts over 100 robots; 1% band ±0.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6198 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.0 a battle over the last 24 (first 24: 17.9) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 3402 battles unrun (about 1.0 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:53:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:53:57 start prep
05:54:00 progress pushed to origin claude/pc-config1-progress (every 15 min)
06:02:18 prep exit=0 in 500 s
06:02:18 start livematch
06:02:18 watching livematch: 3 stop rule(s)
06:03:01 progress livematch: 18/124 (15%) battles, 1532/h, ETA 4 min, 0 failed, skips 4.9/battle (last 100), bb +0.16
06:10:33 livematch exit=0 in 495 s
06:10:33 start screen
06:10:33 watching screen: 4 stop rule(s)
06:33:22 progress screen: 1480/9600 (15%) battles, 3894/h, ETA 2.1 h, 0 failed, skips 15.9/battle (last 100), aa +0.01, kdt -0.04, kc10 -0.45, kc15 -0.18, kf15 +0.04, kf25 -0.05, kd30 -0.10, kd45 +0.04, kgt -0.00, kgu -0.02, kr15 +0.01
07:03:41 progress screen: 3203/9600 (33%) battles, 3410/h, ETA 1.9 h, 0 failed, skips 14.8/battle (last 100), aa +0.02, kdt -0.03, kc10 -0.56, kc15 -0.22, kf15 +0.03, kf25 -0.03, kd30 -0.09, kd45 -0.01, kgt -0.02, kgu +0.01, kr15 +0.01
07:33:48 progress screen: 5063/9600 (53%) battles, 3702/h, ETA 1.2 h, 0 failed, skips 14.5/battle (last 100), aa +0.03, kdt -0.05, kc10 -0.62, kc15 -0.23, kf15 +0.00, kf25 -0.02, kd30 -0.09, kd45 -0.01, kgt -0.01, kgu -0.00, kr15 +0.00
```
