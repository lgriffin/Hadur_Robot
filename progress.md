# Queue pc-config1: progress

Updated 2026-12-03 06:54:37 PC time (06:54 UTC), runner pid 116884.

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

**2662 of 9600 battles** (28%), 0 failed. Running 44 min, 3590 battles/h, about 1.9 h left (ends ~08:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.4 overall, first 100 16.7, last 100 16.4; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 223 | 0 | 86.57 | - | - | - | 15.3 |
| aa | 220 | 0 | 86.56 | +0.00 (89 robots) | ±0.05 | -0.08 .. +0.08 | 15.3 |
| kdt | 223 | 0 | 85.99 | -0.04 (89 robots) | ±0.05 | -0.11 .. +0.03 | 15.4 |
| kc10 | 222 | 0 | 79.80 | -0.56 (89 robots) | ±0.23 | -0.91 .. -0.20 | 15.2 |
| kc15 | 222 | 0 | 83.79 | -0.23 (89 robots) | ±0.14 | -0.44 .. -0.02 | 15.4 |
| kf15 | 222 | 0 | 87.03 | +0.04 (89 robots) | ±0.06 | -0.05 .. +0.13 | 15.4 |
| kf25 | 221 | 0 | 86.16 | -0.03 (89 robots) | ±0.06 | -0.12 .. +0.05 | 15.2 |
| kd30 | 221 | 0 | 85.45 | -0.09 (89 robots) | ±0.06 | -0.18 .. +0.01 | 15.2 |
| kd45 | 224 | 0 | 86.27 | -0.02 (89 robots) | ±0.04 | -0.08 .. +0.04 | 16.1 |
| kgt | 221 | 0 | 86.25 | -0.02 (89 robots) | ±0.05 | -0.11 .. +0.06 | 15.5 |
| kgu | 221 | 0 | 86.54 | +0.00 (89 robots) | ±0.04 | -0.07 .. +0.07 | 15.4 |
| kr15 | 222 | 0 | 86.71 | +0.02 (89 robots) | ±0.04 | -0.05 .. +0.08 | 15.2 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c +0.01 pts over 89 robots; 1% band ±0.79 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2662 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.4 a battle over the last 24 (first 24: 17.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6938 battles unrun (about 1.9 h); every battle already fought is kept and a rerun resumes from it.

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
```
