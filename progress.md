# Queue pc-config1: progress

Updated 2026-12-03 06:39:27 PC time (06:39 UTC), runner pid 116884.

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

**1819 of 9600 battles** (19%), 0 failed. Running 29 min, 3779 battles/h, about 2.1 h left (ends ~08:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.5 overall, first 100 16.7, last 100 14.9; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 153 | 0 | 86.53 | - | - | - | 15.6 |
| aa | 153 | 0 | 86.72 | -0.01 (77 robots) | ±0.06 | -0.10 .. +0.07 | 15.3 |
| kdt | 152 | 0 | 85.92 | -0.04 (77 robots) | ±0.06 | -0.14 .. +0.06 | 15.4 |
| kc10 | 153 | 0 | 80.63 | -0.49 (77 robots) | ±0.24 | -0.86 .. -0.13 | 15.3 |
| kc15 | 148 | 0 | 84.05 | -0.21 (77 robots) | ±0.14 | -0.43 .. +0.00 | 15.5 |
| kf15 | 152 | 0 | 86.85 | +0.04 (77 robots) | ±0.07 | -0.07 .. +0.14 | 15.5 |
| kf25 | 149 | 0 | 86.28 | -0.04 (76 robots) | ±0.08 | -0.16 .. +0.08 | 15.3 |
| kd30 | 153 | 0 | 85.36 | -0.09 (77 robots) | ±0.08 | -0.21 .. +0.03 | 15.2 |
| kd45 | 153 | 0 | 86.85 | +0.02 (77 robots) | ±0.05 | -0.05 .. +0.09 | 16.3 |
| kgt | 152 | 0 | 86.55 | -0.01 (77 robots) | ±0.07 | -0.12 .. +0.11 | 15.8 |
| kgu | 150 | 0 | 86.48 | +0.00 (77 robots) | ±0.06 | -0.09 .. +0.10 | 15.6 |
| kr15 | 151 | 0 | 86.65 | +0.02 (77 robots) | ±0.07 | -0.08 .. +0.12 | 15.6 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c -0.15 pts over 77 robots; 1% band ±0.95 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1819 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.5 a battle over the last 24 (first 24: 17.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7781 battles unrun (about 2.1 h); every battle already fought is kept and a rerun resumes from it.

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
