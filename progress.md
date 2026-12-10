# Queue pc-rail: progress

Updated 2026-12-10 21:05:47 PC time (21:05 UTC), runner pid 141868.

- `prep` done, exit 0 in 9 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~20:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.98 | - | - | - | 13.5 |
| bb | 62 | 0 | 83.67 | +0.35 (31 robots) | ±0.07 | +0.23 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 603 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 590 h before this step started: check it is not stale

### screen

**552 of 2800 battles** (20%), 0 failed. Running 13 min, 2630 battles/h, about 51 min left (ends ~21:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.0 overall, first 100 17.4, last 100 14.5; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 37 | 0 | 79.75 | - | - | - | 15.8 |
| aa | 40 | 0 | 81.78 | +0.04 (21 robots) | ±0.03 | -0.01 .. +0.09 | 17.2 |
| r01 | 40 | 0 | 80.75 | -0.01 (21 robots) | ±0.03 | -0.05 .. +0.03 | 17.4 |
| r02 | 42 | 0 | 80.00 | -0.02 (21 robots) | ±0.04 | -0.07 .. +0.04 | 16.1 |
| r03 | 40 | 0 | 81.76 | +0.02 (21 robots) | ±0.02 | -0.02 .. +0.05 | 16.0 |
| r04 | 40 | 0 | 81.33 | +0.01 (21 robots) | ±0.03 | -0.04 .. +0.06 | 13.8 |
| r05 | 39 | 0 | 81.33 | +0.00 (21 robots) | ±0.04 | -0.06 .. +0.07 | 16.3 |
| r06 | 42 | 0 | 81.36 | +0.00 (21 robots) | ±0.03 | -0.05 .. +0.05 | 16.1 |
| r07 | 40 | 0 | 80.08 | -0.01 (21 robots) | ±0.03 | -0.06 .. +0.03 | 16.1 |
| r08 | 37 | 0 | 80.65 | +0.00 (20 robots) | ±0.02 | -0.03 .. +0.04 | 18.4 |
| r09 | 38 | 0 | 82.33 | +0.03 (20 robots) | ±0.02 | -0.00 .. +0.07 | 16.2 |
| r10 | 39 | 0 | 81.87 | +0.02 (21 robots) | ±0.03 | -0.02 .. +0.07 | 15.6 |
| r11 | 40 | 0 | 81.59 | +0.01 (21 robots) | ±0.03 | -0.03 .. +0.06 | 15.1 |
| r12 | 38 | 0 | 79.89 | -0.02 (20 robots) | ±0.04 | -0.08 .. +0.04 | 14.4 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +2.03 pts over 21 robots; 1% band ±1.88 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 552 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.1 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2248 battles unrun (about 51 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:35:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:35:27 start prep
20:35:30 progress pushed to origin claude/pc-rail-progress (every 15 min)
20:44:51 prep exit=0 in 563 s
20:44:51 start livematch
20:44:51 watching livematch: 3 stop rule(s)
20:45:32 progress livematch: 20/124 (16%) battles, 1740/h, ETA 4 min, 0 failed, skips 9.3/battle (last 100), bb +0.11
20:53:11 livematch exit=0 in 500 s
20:53:11 start screen
20:53:11 watching screen: 4 stop rule(s)
```
