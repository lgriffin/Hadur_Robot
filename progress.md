# Queue pc-config1: progress

Updated 2026-12-03 06:24:16 PC time (06:24 UTC), runner pid 116884.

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

**841 of 9600 battles** (9%), 0 failed. Running 14 min, 3682 battles/h, about 2.4 h left (ends ~08:46 PC time). Last battle -0 min ago.
Skipped turns a battle: 15.4 overall, first 100 16.7, last 100 15.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 69 | 0 | 86.52 | - | - | - | 15.7 |
| aa | 72 | 0 | 86.07 | -0.04 (48 robots) | ±0.10 | -0.19 .. +0.12 | 15.5 |
| kdt | 69 | 0 | 86.05 | -0.02 (47 robots) | ±0.10 | -0.18 .. +0.13 | 15.3 |
| kc10 | 67 | 0 | 81.62 | -0.42 (47 robots) | ±0.30 | -0.88 .. +0.03 | 15.5 |
| kc15 | 69 | 0 | 85.41 | -0.13 (47 robots) | ±0.16 | -0.37 .. +0.12 | 15.6 |
| kf15 | 72 | 0 | 87.26 | +0.06 (48 robots) | ±0.11 | -0.11 .. +0.23 | 15.8 |
| kf25 | 71 | 0 | 86.34 | -0.05 (47 robots) | ±0.10 | -0.21 .. +0.10 | 15.5 |
| kd30 | 71 | 0 | 84.93 | -0.09 (47 robots) | ±0.12 | -0.28 .. +0.10 | 14.8 |
| kd45 | 71 | 0 | 87.71 | +0.12 (48 robots) | ±0.07 | +0.00 .. +0.23 | 15.0 |
| kgt | 68 | 0 | 85.86 | -0.02 (46 robots) | ±0.13 | -0.21 .. +0.18 | 15.3 |
| kgu | 69 | 0 | 87.35 | +0.05 (47 robots) | ±0.09 | -0.09 .. +0.19 | 15.6 |
| kr15 | 73 | 0 | 86.89 | +0.02 (47 robots) | ±0.10 | -0.13 .. +0.18 | 15.8 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c -0.46 pts over 48 robots; 1% band ±1.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 841 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.5 a battle over the last 24 (first 24: 17.9) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 8759 battles unrun (about 2.4 h); every battle already fought is kept and a rerun resumes from it.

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
```
