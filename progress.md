# Queue pc-rail: progress

Updated 2026-12-10 21:51:25 PC time (21:51 UTC), runner pid 141868.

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

**2242 of 2800 battles** (80%), 0 failed. Running 58 min, 2258 battles/h, about 15 min left (ends ~22:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.8 overall, first 100 17.4, last 100 12.0; engine disables 22.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 162 | 0 | 81.57 | - | - | - | 13.6 |
| aa | 158 | 0 | 81.77 | +0.01 (24 robots) | ±0.02 | -0.02 .. +0.04 | 14.4 |
| r01 | 159 | 0 | 81.22 | -0.01 (24 robots) | ±0.01 | -0.04 .. +0.01 | 14.0 |
| r02 | 161 | 0 | 81.24 | -0.01 (24 robots) | ±0.02 | -0.05 .. +0.02 | 13.9 |
| r03 | 161 | 0 | 81.63 | +0.00 (24 robots) | ±0.01 | -0.02 .. +0.03 | 13.6 |
| r04 | 162 | 0 | 81.83 | -0.00 (24 robots) | ±0.02 | -0.03 .. +0.02 | 12.9 |
| r05 | 160 | 0 | 81.89 | +0.00 (24 robots) | ±0.01 | -0.02 .. +0.02 | 14.1 |
| r06 | 161 | 0 | 81.17 | -0.01 (24 robots) | ±0.02 | -0.04 .. +0.02 | 13.9 |
| r07 | 161 | 0 | 81.49 | -0.01 (24 robots) | ±0.01 | -0.03 .. +0.01 | 13.8 |
| r08 | 160 | 0 | 81.45 | -0.01 (24 robots) | ±0.02 | -0.03 .. +0.02 | 13.9 |
| r09 | 158 | 0 | 81.86 | +0.01 (24 robots) | ±0.02 | -0.02 .. +0.04 | 13.4 |
| r10 | 161 | 0 | 82.40 | +0.01 (24 robots) | ±0.01 | -0.01 .. +0.03 | 13.8 |
| r11 | 158 | 0 | 81.70 | -0.00 (24 robots) | ±0.02 | -0.03 .. +0.02 | 13.9 |
| r12 | 160 | 0 | 80.53 | -0.02 (24 robots) | ±0.02 | -0.06 .. +0.02 | 13.3 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +0.53 pts over 24 robots; 1% band ±0.93 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2242 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 558 battles unrun (about 15 min); every battle already fought is kept and a rerun resumes from it.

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
21:46:21 progress screen: 2077/2800 (74%) battles, 2298/h, ETA 19 min, 0 failed, skips 12.9/battle (last 100), aa +0.01, r01 -0.01, r02 -0.01, r03 +0.01, r04 +0.01, r05 -0.00, r06 -0.01, r07 -0.01, r08 -0.01, r09 +0.01, r10 +0.01, r11 +0.00, r12 -0.02
```
