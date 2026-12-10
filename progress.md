# Queue pc-rail: progress

Updated 2026-12-10 21:20:59 PC time (21:20 UTC), runner pid 141868.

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

**1095 of 2800 battles** (39%), 0 failed. Running 28 min, 2364 battles/h, about 43 min left (ends ~22:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.7 overall, first 100 17.4, last 100 13.1; engine disables 22.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 80 | 0 | 80.94 | - | - | - | 14.2 |
| aa | 77 | 0 | 82.39 | +0.03 (24 robots) | ±0.02 | -0.00 .. +0.06 | 16.0 |
| r01 | 78 | 0 | 81.22 | -0.01 (24 robots) | ±0.03 | -0.06 .. +0.03 | 15.1 |
| r02 | 78 | 0 | 80.37 | -0.03 (24 robots) | ±0.03 | -0.08 .. +0.02 | 14.6 |
| r03 | 78 | 0 | 82.21 | +0.01 (24 robots) | ±0.01 | -0.01 .. +0.03 | 14.4 |
| r04 | 79 | 0 | 81.88 | +0.00 (24 robots) | ±0.02 | -0.03 .. +0.04 | 13.3 |
| r05 | 81 | 0 | 81.72 | -0.01 (24 robots) | ±0.02 | -0.04 .. +0.03 | 15.1 |
| r06 | 79 | 0 | 81.52 | -0.01 (24 robots) | ±0.02 | -0.04 .. +0.03 | 15.1 |
| r07 | 78 | 0 | 81.10 | -0.01 (24 robots) | ±0.02 | -0.04 .. +0.02 | 14.8 |
| r08 | 79 | 0 | 81.72 | -0.01 (24 robots) | ±0.02 | -0.03 .. +0.02 | 15.3 |
| r09 | 77 | 0 | 81.94 | +0.01 (24 robots) | ±0.02 | -0.03 .. +0.04 | 14.2 |
| r10 | 76 | 0 | 82.04 | +0.01 (24 robots) | ±0.02 | -0.03 .. +0.04 | 15.1 |
| r11 | 78 | 0 | 81.79 | +0.00 (24 robots) | ±0.02 | -0.02 .. +0.03 | 14.5 |
| r12 | 77 | 0 | 80.53 | -0.02 (24 robots) | ±0.03 | -0.06 .. +0.02 | 13.8 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +1.46 pts over 24 robots; 1% band ±1.32 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1095 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.5 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1705 battles unrun (about 43 min); every battle already fought is kept and a rerun resumes from it.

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
21:15:55 progress screen: 912/2800 (33%) battles, 2408/h, ETA 47 min, 0 failed, skips 12.4/battle (last 100), aa +0.03, r01 -0.00, r02 -0.02, r03 +0.01, r04 +0.01, r05 +0.00, r06 +0.00, r07 -0.01, r08 -0.01, r09 +0.01, r10 +0.02, r11 +0.01, r12 -0.01
```
